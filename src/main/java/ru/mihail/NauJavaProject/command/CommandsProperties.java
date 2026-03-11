package ru.mihail.NauJavaProject.command;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import ru.mihail.NauJavaProject.model.Command;

import java.util.List;

@Component
@ConfigurationProperties
public class CommandsProperties {

    private final int LINE_LENGTH = 20;

    private List<Command> commands;

    public List<Command> getCommands() {
        return commands;
    }

    public void setCommands(List<Command> commands) {
        this.commands = commands;
    }

    public void print(){
        System.out.println("СПИСОК КОМАНД:");
        System.out.println("~".repeat(LINE_LENGTH));

        for(Command command : commands){
            System.out.printf("Команда: %s\n", command.title());
            System.out.printf("Синтаксис: %s\n", command.syntax());
            System.out.println("~".repeat(LINE_LENGTH));
        }
    }
}
