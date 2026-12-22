package org.example.model;

    public abstract class Item {
        String name;
        int year;


        public Item(String name, int year) {
            this.name = name;
            this.year = year;
        }


        public abstract void CalcularMulta(int diasATraso);

        
    }
