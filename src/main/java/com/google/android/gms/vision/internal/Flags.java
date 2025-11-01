package com.google.android.gms.vision.internal;

import p000X.AnonymousClass001;
import p000X.C58521TKs;
import p000X.Seb;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class Flags {
    public static final Seb A00;

    static {
        C58521TKs c58521TKs;
        Boolean boolA0K = AnonymousClass001.A0K();
        Seb seb = new Seb();
        seb.A00 = boolA0K;
        synchronized (C58521TKs.class) {
            c58521TKs = C58521TKs.A01;
        }
        c58521TKs.A00.A00.add(seb);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = seb;
    }
}
