package org.example.finalproj;

import java.time.LocalDate;



public class Operation {
    public enum Type{
        INCOME("Доход"),
        EXPENSE("Расход");

        private final String label;

        Type(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private final Type type;
    private final String title;
    private final double ammount;
    private final LocalDate date;

    public Operation(Type type, String title, double ammount, LocalDate date) {
        this.type = type;
        this.ammount = ammount;
        this.date = date;
        this.title = title;
    }

    public Type getType() { return  type; }
    public String getTitle() { return title; }
    public double getAmmount() { return ammount; }
    public LocalDate getDate() { return date; }


    public String toFileString() {
        return type.name() + ";" + title.replace(";",",") + ";" + ammount + ";" + date;
    }

    public static Operation fromFileString(String line) {
        String[] parts = line.split(";");
        return new Operation(
                Type.valueOf(parts[0]),
                parts[1],
                Double.parseDouble((parts[2])),
                LocalDate.parse(parts[3])
        );
    }
}