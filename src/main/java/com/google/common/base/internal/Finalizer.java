package com.google.common.base.internal;

import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18O;

/* loaded from: classes10.dex */
public class Finalizer implements Runnable {
    public static final Constructor bigThreadConstructor;
    public static final Field inheritableThreadLocals;
    public static final Logger logger = AbstractC50863Ofy.A1A(Finalizer.class);
    public final WeakReference finalizableReferenceClassReference;
    public final PhantomReference frqReference;
    public final ReferenceQueue queue;

    static {
        Constructor bigThreadConstructor2 = getBigThreadConstructor();
        bigThreadConstructor = bigThreadConstructor2;
        inheritableThreadLocals = bigThreadConstructor2 == null ? getInheritableThreadLocalsField() : null;
    }

    public Finalizer(Class finalizableReferenceClass, ReferenceQueue queue, PhantomReference frqReference) {
        this.queue = queue;
        this.finalizableReferenceClassReference = AbstractC93734aB.A1C(finalizableReferenceClass);
        this.frqReference = frqReference;
    }

    private boolean cleanUp(Reference firstReference) {
        Method finalizeReferentMethod = getFinalizeReferentMethod();
        if (finalizeReferentMethod != null) {
            while (finalizeReference(firstReference, finalizeReferentMethod)) {
                firstReference = this.queue.poll();
                if (firstReference == null) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean finalizeReference(Reference reference, Method finalizeReferentMethod) {
        reference.clear();
        if (reference == this.frqReference) {
            return false;
        }
        try {
            finalizeReferentMethod.invoke(reference, null);
            return true;
        } catch (Throwable th) {
            logger.log(Level.SEVERE, "Error cleaning up after reference.", th);
            return true;
        }
    }

    public static Constructor getBigThreadConstructor() {
        try {
            return Thread.class.getConstructor(ThreadGroup.class, Runnable.class, String.class, Long.TYPE, Boolean.TYPE);
        } catch (Throwable unused) {
            return null;
        }
    }

    private Method getFinalizeReferentMethod() {
        Class cls = (Class) this.finalizableReferenceClassReference.get();
        if (cls == null) {
            return null;
        }
        try {
            return cls.getMethod("finalizeReferent", null);
        } catch (NoSuchMethodException e) {
            throw AnonymousClass001.A0J(e);
        }
    }

    public static Field getInheritableThreadLocalsField() {
        try {
            Field declaredField = Thread.class.getDeclaredField("inheritableThreadLocals");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            logger.log(Level.INFO, "Couldn't access Thread.inheritableThreadLocals. Reference finalizer threads will inherit thread local values.");
            return null;
        }
    }

    public static void startFinalizer(Class finalizableReferenceClass, ReferenceQueue queue, PhantomReference frqReference) {
        Thread thread;
        if (!finalizableReferenceClass.getName().equals("com.google.common.base.FinalizableReference")) {
            throw AnonymousClass001.A0L("Expected com.google.common.base.FinalizableReference.");
        }
        Finalizer finalizer = new Finalizer(finalizableReferenceClass, queue, frqReference);
        String name = Finalizer.class.getName();
        Constructor constructor = bigThreadConstructor;
        if (constructor != null) {
            try {
                thread = (Thread) constructor.newInstance(null, finalizer, name, C18O.A0Z(), false);
            } catch (Throwable th) {
                logger.log(Level.INFO, "Failed to create a thread without inherited thread-local values", th);
            }
            if (thread == null) {
                thread = new Thread(null, finalizer, name);
            }
        } else {
            thread = new Thread(null, finalizer, name);
        }
        thread.setDaemon(true);
        try {
            Field field = inheritableThreadLocals;
            if (field != null) {
                field.set(thread, null);
            }
        } catch (Throwable th2) {
            logger.log(Level.INFO, "Failed to clear thread local values inherited by reference finalizer thread.", th2);
        }
        thread.start();
    }

    @Override // java.lang.Runnable
    public void run() {
        while (cleanUp(this.queue.remove())) {
        }
    }
}
