package ru.yandex.practicum.contacts.presentation.base;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;
public class BaseListDiffCallback <primObj extends ListDiffInterface<primObj>> extends DiffUtil.ItemCallback<primObj> {
    // Дженерик класс с ограничением параметра типа на обязательную реализацию интерфейса
    //extends ListDiffInterface говорит primObj может быть любым типом, но только если он реализует ListDiffInterface
    // extends DiffUtil.ItemCallback говорим DiffUtil, с каким типом данных мы работаем
    @Override
    public boolean areItemsTheSame(@NonNull primObj oldItem, @NonNull primObj newItem) { //спрашиваем тот ли это элемент из списка
        return oldItem.theSameAs(newItem);
    }

    @Override
    public boolean areContentsTheSame(@NonNull primObj oldItem, @NonNull primObj newItem) { // спрашиваем изменилось ли содержимое
        return oldItem.equals(newItem); // используем equals потому что он точно переопределён в ListDiffInterface
    }

    @Nullable // обозначаем что метод может вернуть нам null
    @Override
    public Object getChangePayload(@NonNull primObj oldItem, @NonNull primObj newItem) { // возвращаем новое значение payload
        return newItem;
    }

}
