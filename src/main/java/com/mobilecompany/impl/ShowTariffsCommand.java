package com.mobilecompany.impl;

import com.mobilecompany.Command;
import com.mobilecompany.model.Tariff;
import com.mobilecompany.repository.TariffRepository;
import java.util.List;
import java.util.Locale;
import org.apache.logging.log4j.LogManager;

public class ShowTariffsCommand implements Command {
    private static final org.apache.logging.log4j.Logger LOGGER =
            LogManager.getLogger(AddClientCommand.class);

    private final TariffRepository tariffRepository;

    public ShowTariffsCommand(TariffRepository tariffRepository) {
        this.tariffRepository = tariffRepository;
    }

    @Override
    public void execute(String[] args) {
        LOGGER.info("Виконання команди: Показати всі тарифи");
        List<Tariff> tariffs = tariffRepository.findAll();
        if (tariffs.isEmpty()) {
            System.out.println("Тарифи відсутні");
            LOGGER.warn("Список тарифів порожній.");
            return;
        }

        System.out.println("СПИСОК ТАРИФІВ:");
        for (int i = 0; i < tariffs.size(); i++) {
            Tariff tariff = tariffs.get(i);
            System.out.printf(Locale.US, "%d. %s - %.2f грн/міс, %d клієнтів, %d хв, %d SMS, %.1f ГБ\n",
                    i + 1, tariff.getName(), tariff.getMonthlyPrice(),
                    tariff.getClientCount(), tariff.getIncludedMinutes(),
                    tariff.getIncludedSms(), tariff.getIncludedInternetGB());
        }

        int totalClients = tariffs.stream().mapToInt(Tariff::getClientCount).sum();
        System.out.printf("Загальна кількість клієнтів: %d\n", totalClients);
        LOGGER.info("Показано {} тарифів. Загальна кількість клієнтів: {}", tariffs.size(), totalClients);
    }

    @Override
    public String getDescription() {
        return "Показати всі тарифи";
    }
}