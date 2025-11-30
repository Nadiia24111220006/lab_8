package com.mobilecompany.util;

import com.mobilecompany.model.Tariff;
import com.mobilecompany.model.Client;
import com.mobilecompany.repository.TariffRepository;
import com.mobilecompany.repository.ClientRepository;

import java.io.*;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FileManager {
    private static final Logger LOGGER = LogManager.getLogger(FileManager.class);

    public void saveData(TariffRepository tariffRepo, ClientRepository clientRepo, String filename) {
        LOGGER.info("Спроба збереження даних у файл: {}", filename);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {

            oos.writeObject(tariffRepo.findAll());
            oos.writeObject(clientRepo.findAll());

            System.out.println("Дані успішно збережено у файл: " + filename);
            LOGGER.info("Дані успішно збережено у файл: {}", filename);

        } catch (IOException e) {
            System.out.println("Помилка збереження даних: " + e.getMessage());
            LOGGER.fatal("Критична помилка I/O при збереженні даних у файл: {}", filename, e);
        }
    }

    public void loadData(TariffRepository tariffRepo, ClientRepository clientRepo, String filename) {
        LOGGER.info("Спроба завантаження даних із файлу: {}", filename);
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {

            @SuppressWarnings("unchecked")
            List<Tariff> tariffs = (List<Tariff>) ois.readObject();
            @SuppressWarnings("unchecked")
            List<Client> clients = (List<Client>) ois.readObject();

            for (Tariff tariff : tariffs) {
                if (!tariffRepo.exists(tariff.getId())) {
                    tariffRepo.save(tariff);
                }
            }
            for (Client client : clients) {
                if (!clientRepo.exists(client.getId())) {
                    clientRepo.save(client);
                }
            }

            System.out.println("Дані успішно завантажено з файлу: " + filename);
            LOGGER.info("Дані успішно завантажено з файлу: {}", filename);

        } catch (FileNotFoundException e) {
            System.out.println("Файл не знайдено: " + filename);
            LOGGER.warn("Файл для завантаження не знайдено: {}", filename);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Помилка завантаження даних: " + e.getMessage());
            LOGGER.fatal("Критична помилка при завантаженні даних із файлу: {}", filename, e);
        }
    }

    public void exportToCsv(TariffRepository tariffRepo, String filename) {
        LOGGER.info("Спроба експорту даних у CSV файл: {}", filename);
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("Назва;Ціна;Клієнти;Хвилини;SMS;Інтернет");
            for (Tariff tariff : tariffRepo.findAll()) {
                writer.printf("%s;%.2f;%d;%d;%d;%.2f\n",
                        tariff.getName(),
                        tariff.getMonthlyPrice(),
                        tariff.getClientCount(),
                        tariff.getIncludedMinutes(),
                        tariff.getIncludedSms(),
                        tariff.getIncludedInternetGB());
            }
            System.out.println("Дані експортовано у CSV файл: " + filename);
            LOGGER.info("Дані успішно експортовано у CSV файл: {}", filename);

        } catch (IOException e) {
            System.out.println("Помилка експорту даних: " + e.getMessage());
            LOGGER.fatal("Критична помилка I/O при експорті у CSV файл: {}", filename, e);
        }
    }
}