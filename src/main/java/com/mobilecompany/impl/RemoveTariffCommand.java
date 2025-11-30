package com.mobilecompany.impl;

import com.mobilecompany.Command;
import com.mobilecompany.model.Tariff;
import com.mobilecompany.repository.TariffRepository;
import java.util.List;
import java.util.Scanner;
import org.apache.logging.log4j.LogManager;

public class RemoveTariffCommand implements Command {
    private static final org.apache.logging.log4j.Logger LOGGER =
            LogManager.getLogger(AddClientCommand.class);

    private final TariffRepository tariffRepository;
    private final Scanner scanner;

    public RemoveTariffCommand(TariffRepository tariffRepository, Scanner scanner) {
        this.tariffRepository = tariffRepository;
        this.scanner = scanner;
    }

    @Override
    public void execute(String[] args) {
        LOGGER.info("Виконання команди: Видалення тарифу");
        System.out.println("\n=== ВИДАЛЕННЯ ТАРИФУ ===");

        try {
            List<Tariff> tariffs = tariffRepository.findAll();
            if (tariffs.isEmpty()) {
                System.out.println("Тарифи відсутні");
                LOGGER.warn("Спроба видалити тариф, але список порожній.");
                return;
            }

            System.out.println("СПИСОК ТАРИФІВ:");
            for (int i = 0; i < tariffs.size(); i++) {
                Tariff tariff = tariffs.get(i);
                System.out.printf("%d. %s - %.2f грн/міс, %d клієнтів\n",
                        i + 1, tariff.getName(), tariff.getMonthlyPrice(), tariff.getClientCount());
            }

            System.out.print("Введіть номер тарифу для видалення: ");
            int choice = Integer.parseInt(scanner.nextLine());

            if (choice > 0 && choice <= tariffs.size()) {
                Tariff tariffToRemove = tariffs.get(choice - 1);
                boolean removed = tariffRepository.delete(tariffToRemove.getId());
                if (removed) {
                    System.out.println("Тариф успішно видалено: " + tariffToRemove.getName());
                    LOGGER.info("Тариф успішно видалено: {}", tariffToRemove.getId());
                } else {
                    LOGGER.error("Не вдалося видалити тариф: {}", tariffToRemove.getId());
                }
            } else {
                System.out.println("Невірний номер тарифу!");
                LOGGER.warn("Невірний номер тарифу для видалення: {}", choice);
            }

        } catch (NumberFormatException e) {
            System.out.println("Помилка: Введіть коректний номер!");
            LOGGER.error("Помилка формату числа при видаленні тарифу.", e);
        } catch (Exception e) {
            System.out.println("Помилка при видаленні тарифу: " + e.getMessage());
            LOGGER.fatal("Критична помилка при видаленні тарифу.", e);
        }
    }

    @Override
    public String getDescription() {
        return "Видалити тариф";
    }
}