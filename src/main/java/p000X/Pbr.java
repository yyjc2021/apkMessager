package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Pbr extends Pd1 {
    public Pbr(String str, Throwable th, int i) {
        super(str, th);
        this.reason = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
