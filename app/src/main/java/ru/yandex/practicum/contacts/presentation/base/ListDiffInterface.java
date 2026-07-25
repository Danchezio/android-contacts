package ru.yandex.practicum.contacts.presentation.base;

public interface ListDiffInterface<primObj> { // Создал публичный интерфейс
    boolean theSameAs(primObj other); // Создал переменную theSameAs в виде булевого значения
                                      // Которая принимает в себя объект


    @Override boolean equals(Object obj); // Создал чтобы заставить обязательно реализовывать equals как в задаче
}
