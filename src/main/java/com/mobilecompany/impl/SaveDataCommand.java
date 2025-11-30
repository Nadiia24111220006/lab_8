package com.mobilecompany.impl;

import com.mobilecompany.Command;
import com.mobilecompany.util.FileManager;
import com.mobilecompany.repository.TariffRepository;
import com.mobilecompany.repository.ClientRepository;

import java.util.Scanner;
import org.apache.logging.log4j.LogManager;

public class SaveDataCommand implements Command {
    private static final org.apache.logging.log4j.Logger LOGGER =
            LogManager.getLogger(AddClientCommand.class);

    private final FileManager fileManager;
    private final TariffRepository tariffRepository;
    private final ClientRepository clientRepository;
    private final Scanner scanner;

    public SaveDataCommand(FileManager fileManager, TariffRepository tariffRepository,
                           ClientRepository clientRepository, Scanner scanner) {
        this.fileManager = fileManager;
        this.tariffRepository = tariffRepository;
        this.clientRepository = clientRepository;
        this.scanner = scanner;
    }

    @Override
    public void execute(String[] args) {
        LOGGER.info("Виконання команди: Збереження даних");
        System.out.println("\n=== Збереження даних ===");

        try {
            String filename;
            if (args.length > 0) {
                filename = args[0];
            } else {
                System.out.print("Введіть ім'я файлу: ");
                filename = scanner.nextLine();
            }

            fileManager.saveData(tariffRepository, clientRepository, filename);
            System.out.println("Дані успішно збережено.");
            LOGGER.info("Дані успішно збережено у файл: {}", filename);

        } catch (Exception e) {
            System.out.println("Помилка при збереженні даних: " + e.getMessage());
            LOGGER.fatal("Критична помилка при збереженні даних.", e);
        }
    }

    @Override
    public String getDescription() {
        return "Зберегти дані у файл";
    }
}