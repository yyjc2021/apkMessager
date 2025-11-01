package com.facebook.perf.startupstatemachine;

import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass001;

/* loaded from: classes2.dex */
public final class StartupStateMachine {
    public int A00 = 0;
    public int A02 = 0;
    public int A03 = 0;
    public int A01 = 0;

    public synchronized int A00() {
        return this.A00;
    }

    @NeverInline
    public synchronized void A01() {
        this.A00 = 1;
    }

    public synchronized void A02() {
        this.A03 = 1;
    }

    public synchronized boolean A03() {
        return this.A00 == 3;
    }

    @NeverInline
    public synchronized boolean A04() {
        return this.A02 == 3;
    }

    public synchronized boolean A05() {
        return this.A03 == 3;
    }

    public synchronized String toString() {
        StringBuilder sbA0k;
        sbA0k = AnonymousClass001.A0k();
        sbA0k.append(Integer.toString(this.A00));
        sbA0k.append(':');
        sbA0k.append(Integer.toString(this.A02));
        sbA0k.append(':');
        sbA0k.append(Integer.toString(this.A03));
        sbA0k.append(':');
        return AnonymousClass001.A0e(Integer.toString(this.A01), sbA0k);
    }
}
