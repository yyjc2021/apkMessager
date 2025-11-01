package com.facebook.odinusecases.metaai.intentclassifier.m4a;

import p000X.AbstractC19000nL;
import p000X.C19p;
import p000X.C272118f;
import p000X.N26;
import p000X.NtV;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M4AIntentClassifierMLAppJob {
    public static final void A00() {
        try {
            NtV ntV = new NtV(((C19p) C272118f.A01(66011)).A02());
            N26 n26 = new N26();
            n26.A00 = ntV;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            n26.A01();
        } catch (Exception e) {
            AbstractC19000nL.A04("M4AIntentClassifierMLAppJob", "Failed to initialize M4A intent classifier", e);
        }
    }
}
