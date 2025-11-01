package com.instagram.direct.modularsync.persistence.database;

import p000X.C79B;
import p000X.LA2;
import p000X.LMF;
import p000X.LMG;
import p000X.NOC;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class MDCoreDatabase extends C79B {
    public NOC A0H() {
        NOC noc;
        MDCoreDatabase_Impl mDCoreDatabase_Impl = (MDCoreDatabase_Impl) this;
        if (mDCoreDatabase_Impl.A00 != null) {
            return mDCoreDatabase_Impl.A00;
        }
        synchronized (mDCoreDatabase_Impl) {
            if (mDCoreDatabase_Impl.A00 == null) {
                NOC noc2 = new NOC();
                noc2.A0B = mDCoreDatabase_Impl;
                noc2.A05 = new LMG(noc2, 5);
                noc2.A06 = new LMG(noc2, 6);
                noc2.A04 = new LMG(noc2, 7);
                noc2.A00 = new LMF(noc2, 4);
                noc2.A01 = new LMF(noc2, 5);
                noc2.A03 = new LMF(noc2, 6);
                noc2.A02 = new LMF(noc2, 7);
                noc2.A09 = LA2.A00(new LMG(noc2, 8), noc2, 8);
                noc2.A0A = LA2.A00(new LMG(noc2, 2), noc2, 1);
                noc2.A07 = LA2.A00(new LMG(noc2, 3), noc2, 2);
                noc2.A08 = LA2.A00(new LMG(noc2, 4), noc2, 3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mDCoreDatabase_Impl.A00 = noc2;
            }
            noc = mDCoreDatabase_Impl.A00;
        }
        return noc;
    }
}
