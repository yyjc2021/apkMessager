package com.facebook.zero.statechange;

import android.content.Context;
import p000X.AbstractC272018e;
import p000X.AbstractC41861sQ;
import p000X.AbstractC93754aD;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1NF;
import p000X.C1O2;
import p000X.C1OD;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C36881iW;
import p000X.C62112rg;
import p000X.C96154er;

/* loaded from: classes4.dex */
public final class ZeroStateChangeReporter {
    public C96154er A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Context A03;
    public final Object A04;
    public volatile boolean A05;

    public ZeroStateChangeReporter() {
        Context contextA0D = C18N.A0D();
        this.A03 = contextA0D;
        this.A02 = C27791Ba.A00(contextA0D, 65619);
        this.A01 = C273318u.A00(65997);
        this.A04 = new Object();
    }

    public static final void A00(ZeroStateChangeReporter zeroStateChangeReporter) {
        try {
            C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "zero_rating_state_change_fb4a");
            if (c62112rgA00.isSampled()) {
                synchronized (zeroStateChangeReporter.A04) {
                    C1O2 c1o2A01 = AbstractC41861sQ.A01((String) AbstractC272018e.A05(98317));
                    C24750yX.A0C(c1o2A01);
                    C96154er c96154er = new C96154er(((C36881iW) zeroStateChangeReporter.A01.A00.get()).A0C(c1o2A01), (Boolean) AbstractC272018e.A05(114732));
                    if (!c96154er.equals(zeroStateChangeReporter.A00)) {
                        zeroStateChangeReporter.A00 = c96154er;
                        c62112rgA00.A7f("eligibility_hash", c96154er.A01);
                        c62112rgA00.A5N("is_dialtone", c96154er.A00);
                        c62112rgA00.Beo();
                    }
                }
            }
        } catch (RuntimeException e) {
            C18960nH.A08(ZeroStateChangeReporter.class, "Error logging eligibility hash change", e, C18N.A1Z());
        }
    }
}
