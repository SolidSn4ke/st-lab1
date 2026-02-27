package itmo.st.lab1.task3.actions;

import itmo.st.lab1.task3.exception.CanNotSkreamOnSelfException;
import itmo.st.lab1.task3.living.Alive;

public interface Skreamable<T extends Alive> {
    void skream(T target) throws CanNotSkreamOnSelfException;
}
