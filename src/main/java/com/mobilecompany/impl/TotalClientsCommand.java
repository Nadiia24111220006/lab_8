package com.mobilecompany.impl;

import com.mobilecompany.Command;
import com.mobilecompany.repository.ClientRepository;
import org.apache.logging.log4j.LogManager;

public class TotalClientsCommand implements Command {
    private static final org.apache.logging.log4j.Logger LOGGER =
            LogManager.getLogger(AddClientCommand.class);

    private final ClientRepository clientRepository;

    public TotalClientsCommand(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public void execute(String[] args) {
        LOGGER.info("Виконання команди: Показати загальну кількість клієнтів");
        int totalClients = clientRepository.findAll().size();
        System.out.println("Загальна кількість клієнтів: " + totalClients);
        LOGGER.info("Загальна кількість клієнтів: {}", totalClients);
    }

    @Override
    public String getDescription() {
        return "Показати загальну кількість клієнтів";
    }
}