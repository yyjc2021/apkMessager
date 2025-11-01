package com.facebook.tigon.analyticslog;

import p000X.AbstractC76793hO;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18M;
import p000X.C1MV;
import p000X.C271818c;
import p000X.C59372mQ;
import p000X.C63082tI;

/* loaded from: classes4.dex */
public final class AppNetSessionIdLogger {
    public String A00;
    public final C0M4 A02 = C271818c.A00(66303);
    public final C0M4 A01 = C271818c.A00(66137);

    public void A00(C59372mQ c59372mQ) {
        String str = c59372mQ.A00;
        if (str.equals(this.A00)) {
            return;
        }
        this.A00 = str;
        C63082tI c63082tIA02 = C1MV.A02((C1MV) this.A02.get(), C0RG.A00, "AppNetSessionId", C18M.A00(946), false);
        if (c63082tIA02.A0F()) {
            c63082tIA02.A0D(AbstractC76793hO.A00(373), this.A00);
            c63082tIA02.A09();
        }
    }
}
