package com.mobilecompany.impl;

import com.mobilecompany.Command;
import com.mobilecompany.model.Tariff;
import com.mobilecompany.repository.TariffRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import org.apache.logging.log4j.LogManager;

public class SearchTariffsCommand implements Command {
    private static final org.apache.logging.log4j.Logger LOGGER =
            LogManager.getLogger(AddClientCommand.class);

    private final TariffRepository tariffRepository;
    private final Scanner scanner;

    public SearchTariffsCommand(TariffRepository tariffRepository, Scanner scanner, Scanner scanner1) {
        this.tariffRepository = tariffRepository;
        this.scanner = scanner1;
    }

    public SearchTariffsCommand(TariffRepository tariffRepository, Scanner scanner) {

        this.tariffRepository = null;
        this.scanner = null;
    }

    @Override
    public void execute(String[] args) {
        LOGGER.info("Виконання команди: Пошук тарифів за ціною");
        System.out.println("\n=== ПОШУК ТАРИФІВ ЗА ЦІНОЮ ===");

        try {
            System.out.print("Мінімальна ціна (грн): ");
            double minPrice = Double.parseDouble(scanner.nextLine());

            System.out.print("Максимальна ціна (грн): ");
            double maxPrice = Double.parseDouble(scanner.nextLine());

            LOGGER.debug("Пошук у діапазоні: {} - {}", minPrice, maxPrice);

            List<Tariff> foundTariffs = new ArrayList<>();
            for (Tariff tariff1 : tariffRepository.findAll()) {
                if (tariff1.getMonthlyPrice() >= minPrice &&
                        tariff1.getMonthlyPrice() <= maxPrice) {
                    foundTariffs.add(tariff1);
                }
            }

            if (foundTariffs.isEmpty()) {
                System.out.println("Тарифи не знайдено у вказаному діапазоні цін");
                LOGGER.info("Тарифи не знайдено для діапазону: {} - {}", minPrice, maxPrice);
            } else {
                System.out.println("ЗНАЙДЕНІ ТАРИФИ:");
                for (int i = 0; i < foundTariffs.size(); i++) {
                    Tariff tariff = foundTariffs.get(i);
                    System.out.printf("%d. %s - %.2f грн/міс, %d клієнтів\n",
                            i + 1, tariff.getName(), tariff.getMonthlyPrice(), tariff.getClientCount());
                }
                LOGGER.info("Знайдено {} тарифів.", foundTariffs.size());
            }

        } catch (NumberFormatException e) {
            System.out.println("Помилка: Введіть коректні числа для цін!");
            LOGGER.error("Помилка формату числа при пошуку тарифів.", e);
        } catch (Exception e) {
            System.out.println("Помилка при пошуку: " + e.getMessage());
            LOGGER.fatal("Критична помилка при пошуку тарифів.", e);
        }
    }

    @Override
    public String getDescription() {
        return "Знайти тариф за діапазоном цін";
    }
}