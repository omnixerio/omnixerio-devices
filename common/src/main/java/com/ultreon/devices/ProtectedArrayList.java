package com.ultreon.devices;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.function.Predicate;

public class ProtectedArrayList<T> extends ArrayList<T> {
    private final transient StackWalker stackWalker = StackWalker.getInstance(EnumSet.of(StackWalker.Option.RETAIN_CLASS_REFERENCE));
    private boolean frozen = false;

    public void freeze() {
        frozen = true;
    }

    private void freezeCheck() {
        if (frozen) throw new IllegalStateException("Already frozen!");
    }

    @Override
    public boolean add(T t) {
        freezeCheck();
        if (stackWalker.getCallerClass() != Devices.class) {
            throw new IllegalCallerException("Should be called from Devices Mod main class.");
        }
        return super.add(t);
    }

    @Override
    public boolean addAll(Collection<? extends T> c) {
        freezeCheck();
        if (stackWalker.getCallerClass() != Devices.class) {
            throw new IllegalCallerException("Should be called from Devices Mod main class.");
        }
        return super.addAll(c);
    }

    @Override
    public void add(int index, T element) {
        freezeCheck();
        if (stackWalker.getCallerClass() != Devices.class) {
            throw new IllegalCallerException("Should be called from Devices Mod main class.");
        }
        super.add(index, element);
    }

    @Override
    protected void removeRange(int fromIndex, int toIndex) {
        freezeCheck();
        if (stackWalker.getCallerClass() != Devices.class) {
            throw new IllegalCallerException("Should be called from Devices Mod main class.");
        }
        super.removeRange(fromIndex, toIndex);
    }

    @Override
    public boolean remove(Object o) {
        freezeCheck();
        if (stackWalker.getCallerClass() != Devices.class) {
            throw new IllegalCallerException("Should be called from Devices Mod main class.");
        }
        return super.remove(o);
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        freezeCheck();
        if (stackWalker.getCallerClass() != Devices.class) {
            throw new IllegalCallerException("Should be called from Devices Mod main class.");
        }
        return super.removeAll(c);
    }

    @Override
    public boolean removeIf(Predicate<? super T> filter) {
        freezeCheck();
        if (stackWalker.getCallerClass() != Devices.class) {
            throw new IllegalCallerException("Should be called from Devices Mod main class.");
        }
        return super.removeIf(filter);
    }

    @Override
    public T remove(int index) {
        freezeCheck();
        if (stackWalker.getCallerClass() != Devices.class) {
            throw new IllegalCallerException("Should be called from Devices Mod main class.");
        }
        return super.remove(index);
    }
}
