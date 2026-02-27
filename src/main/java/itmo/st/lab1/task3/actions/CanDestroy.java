package itmo.st.lab1.task3.actions;

import itmo.st.lab1.task3.things.Thing;

public interface CanDestroy<T extends Thing> {
     void destroy(T thing);
}
