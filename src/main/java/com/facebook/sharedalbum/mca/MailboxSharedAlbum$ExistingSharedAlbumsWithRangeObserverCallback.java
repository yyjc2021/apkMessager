package com.facebook.sharedalbum.mca;

import com.facebook.msys.mci.CQLResultSet;
import p000X.AbstractC89134Dp;
import p000X.C25762CCa;
import p000X.C25765CCd;
import p000X.C25822CEn;
import p000X.CT0;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class MailboxSharedAlbum$ExistingSharedAlbumsWithRangeObserverCallback {
    private void callbackJNI(CQLResultSet cQLResultSet, CQLResultSet cQLResultSet2) {
        C25762CCa c25762CCa = cQLResultSet == null ? null : new C25762CCa(cQLResultSet);
        C25765CCd c25765CCd = cQLResultSet2 != null ? new C25765CCd(cQLResultSet2) : null;
        AbstractC89134Dp abstractC89134Dp = ((C25822CEn) this).A00;
        CT0 ct0 = new CT0();
        ct0.A00 = c25762CCa;
        ct0.A01 = c25765CCd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractC89134Dp.setResult(ct0);
    }
}
