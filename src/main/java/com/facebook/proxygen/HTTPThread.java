package com.facebook.proxygen;

import com.facebook.proxygen.utils.Preconditions;
import p000X.C0RU;

/* loaded from: classes2.dex */
public class HTTPThread implements Runnable {
    public EventBase mEventBase;
    public boolean mEventBaseInitError = false;
    public EvbExceptionHandler mExHandler;

    public synchronized boolean eventBaseInitErrored() {
        return this.mEventBaseInitError;
    }

    public EventBase getEventBase() {
        EventBase eventBase = this.mEventBase;
        if (eventBase != null) {
            return eventBase;
        }
        Preconditions.checkNotNull(eventBase, "EventBase has not been created yet");
        throw C0RU.createAndThrow();
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this) {
            try {
                try {
                    try {
                        this.mEventBase = new EventBase();
                    } catch (UnsatisfiedLinkError unused) {
                        this.mEventBaseInitError = true;
                    }
                } finally {
                    notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            EventBase eventBase = this.mEventBase;
            if (eventBase != null) {
                eventBase.loopForever();
            }
        } catch (Throwable th2) {
            EvbExceptionHandler evbExceptionHandler = this.mExHandler;
            if (evbExceptionHandler == null) {
                throw th2;
            }
            evbExceptionHandler.handle(th2);
        }
    }

    public HTTPThread setExceptionHandler(EvbExceptionHandler evbExceptionHandler) {
        this.mExHandler = evbExceptionHandler;
        return this;
    }

    public synchronized void waitForInitialization() {
        while (this.mEventBase == null && !this.mEventBaseInitError) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}
