package com.mobilecompany.impl;

import com.mobilecompany.Command;
import com.mobilecompany.repository.TariffRepository;
import com.mobilecompany.util.FileManager;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ExportToCsvCommand implements Command {
    private static final Logger LOGGER = Logger.getLogger(ExportToCsvCommand.class.getName());

    private final FileManager fileManager;
    private final TariffRepository tariffRepository;
    private final Scanner scanner;

    public ExportToCsvCommand(FileManager fileManager, TariffRepository tariffRepository, Scanner scanner) {
        this.fileManager = fileManager;
        this.tariffRepository = tariffRepository;
        this.scanner = scanner;
    }

    @Override
    public void execute(String[] args) {
        LOGGER.log(Level.INFO, "Виконання команди: Експорт тарифів у CSV");
        System.out.println("\n=== ЕКСПОРТ ДАНИХ У CSV ===");

        try {
            String filename;
            if (args.length > 0) {
                filename = args[0];
            } else {
                System.out.print("Введіть ім'я CSV файлу (наприклад, tariffs.csv): ");
                filename = scanner.nextLine();
            }

            fileManager.exportToCsv(tariffRepository, filename);

        } catch (Exception e) {
            System.out.println("Непередбачена помилка при експорті: " + e.getMessage());
            LOGGER.log(Level.SEVERE, "Непередбачена критична помилка при експорті у CSV.", e);
        }
    }

    @Override
    public String getDescription() {
        return "Експортувати тарифи у CSV файл";
    }
}