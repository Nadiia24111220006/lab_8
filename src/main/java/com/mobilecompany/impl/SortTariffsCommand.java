package com.mobilecompany.impl;

import com.mobilecompany.Command;
import com.mobilecompany.model.Tariff;
import com.mobilecompany.repository.TariffRepository;
import java.util.Comparator;
import java.util.List;
import org.apache.logging.log4j.LogManager;

public class SortTariffsCommand implements Command {
    private static final org.apache.logging.log4j.Logger LOGGER =
            LogManager.getLogger(AddClientCommand.class);

    private final TariffRepository tariffRepository;

    public SortTariffsCommand(TariffRepository tariffRepository) {
        this.tariffRepository = tariffRepository;
    }

    @Override
    public void execute(String[] args) {
        LOGGER.info("Виконання команди: Сортування тарифів за ціною");
        System.out.println("\n=== СОРТУВАННЯ ТАРИФІВ ЗА ЦІНОЮ ===");

        List<Tariff> sortedTariffs = tariffRepository.findAll().stream()
                .sorted(Comparator.comparingDouble(Tariff::getMonthlyPrice))
                .toList();

        if (sortedTariffs.isEmpty()) {
            System.out.println("Тарифи відсутні");
            LOGGER.warn("Спроба сортування, але список тарифів порожній.");
            return;
        }

        System.out.println("ТАРИФИ ВІДСОРТОВАНІ ЗА ЦІНОЮ:");
        for (int i = 0; i < sortedTariffs.size(); i++) {
            Tariff tariff = sortedTariffs.get(i);
            System.out.printf("%d. %s - %.2f грн/міс\n",
                    i + 1, tariff.getName(), tariff.getMonthlyPrice());
        }
        LOGGER.info("Відсортовано {} тарифів.", sortedTariffs.size());
    }

    @Override
    public String getDescription() {
        return "Відсортувати тарифи за ціною";
    }
}