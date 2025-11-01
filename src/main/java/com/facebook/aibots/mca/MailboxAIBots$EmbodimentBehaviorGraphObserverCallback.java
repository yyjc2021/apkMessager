package com.facebook.aibots.mca;

import com.facebook.msys.mci.CQLResultSet;
import p000X.AbstractC89134Dp;
import p000X.EPK;
import p000X.F8L;
import p000X.F8M;
import p000X.F8N;
import p000X.FWI;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class MailboxAIBots$EmbodimentBehaviorGraphObserverCallback {
    private void callbackJNI(CQLResultSet cQLResultSet, CQLResultSet cQLResultSet2, CQLResultSet cQLResultSet3) {
        F8L f8l = cQLResultSet == null ? null : new F8L(cQLResultSet);
        F8M f8m = cQLResultSet2 == null ? null : new F8M(cQLResultSet2);
        F8N f8n = cQLResultSet3 != null ? new F8N(cQLResultSet3) : null;
        AbstractC89134Dp abstractC89134Dp = ((EPK) this).A00;
        FWI fwi = new FWI();
        fwi.A00 = f8l;
        fwi.A01 = f8m;
        fwi.A02 = f8n;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractC89134Dp.setResult(fwi);
    }
}
