package com.invoice.main.enumeration;

public enum Town {
    PSKOV("Псков"),
    PALKINO("Палкино"),
    VLUKI("В. Луки"),
    GDOV("Гдов"),
    PECHORY("Печеры"),

    NOVOSOKOLNIKI("Новосокольники"),
    PUSTOSHKA("Пустошка"),
    STRUGI_KRASNIE("Струги Красные"),
    PLUSSA("Плюсса"),
    BEZHANIZI("Бежаницы"),
    LOKNYA("Локня"),
    OPOCHKA("Опочка"),
    KRASNOGORODSK("Красногородск"),

    SEBEZH("Себеж"),
    IDRIZA("Идрица"),
    NEVEL("Невель"),
    USVYATY("Усвяты"),
    PORHOV("Порхов"),
    DNO("Дно"),

    PUSHKINSKIE_GORI("Пушкинские горы"),
    NOVORZHEV("Новоржев");

    private String name;

    Town(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
