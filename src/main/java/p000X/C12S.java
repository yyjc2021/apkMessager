package p000X;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.12S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C12S implements Future {
    public static final C12S A01;
    public Object A00;

    static {
        C12S c12s = new C12S();
        c12s.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c12s;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.A00;
    }
}
