package org.example.model;

    public abstract class Item {
        String name;
        int year;


        public Item(String name, int year) {
            this.name = name;
            this.year = year;
        }


        public abstract int CalcularMulta(int diasATraso);

        public int GetYear(){
            return year;
        }

        public String GetName(){
            return name;
        }
    }
