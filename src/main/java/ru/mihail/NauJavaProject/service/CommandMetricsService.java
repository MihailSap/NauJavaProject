package ru.mihail.NauJavaProject.service;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CommandMetricsService {

    private final MeterRegistry meterRegistry;

    private final Map<String, Counter> commandCounters = new HashMap<>();

    @Autowired
    public CommandMetricsService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    public void incrementCommandCounter(String command) {
        var counter = commandCounters.get(command);
        if (counter == null) {
            counter = Counter.builder("commands.executed")
                    .description("Количество вызовов команды")
                    .tag("command", command)
                    .register(meterRegistry);
            commandCounters.put(command, counter);
        }
        counter.increment();
    }

    public void printCommandMetrics() {
        System.out.println("СТАТИСТИКА ВЫЗОВОВ КОМАНД:");
        for(String command : commandCounters.keySet()) {
            Counter counter = commandCounters.get(command);
            System.out.printf(
                    "Команда '%s' вызвана %s раз%n",
                    command, counter.count());
        }
    }
}
