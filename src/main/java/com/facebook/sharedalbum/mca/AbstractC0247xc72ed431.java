package com.facebook.sharedalbum.mca;

import com.facebook.msys.mci.CQLResultSet;
import p000X.AbstractC89134Dp;
import p000X.C25763CCb;
import p000X.C25764CCc;
import p000X.C26134CTf;
import p000X.CCZ;
import p000X.CEo;
import redex.C$StoreFenceHelper;

/* renamed from: com.facebook.sharedalbum.mca.MailboxSharedAlbum$SharedAlbumContributionsWithRangeAndMetadataObserverCallback */
/* loaded from: classes6.dex */
public abstract class AbstractC0247xc72ed431 {
    private void callbackJNI(CQLResultSet cQLResultSet, CQLResultSet cQLResultSet2, CQLResultSet cQLResultSet3) {
        CCZ ccz = cQLResultSet == null ? null : new CCZ(cQLResultSet);
        C25763CCb c25763CCb = cQLResultSet2 == null ? null : new C25763CCb(cQLResultSet2);
        C25764CCc c25764CCc = cQLResultSet3 != null ? new C25764CCc(cQLResultSet3) : null;
        AbstractC89134Dp abstractC89134Dp = ((CEo) this).A00;
        C26134CTf c26134CTf = new C26134CTf();
        c26134CTf.A00 = ccz;
        c26134CTf.A01 = c25763CCb;
        c26134CTf.A02 = c25764CCc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractC89134Dp.setResult(c26134CTf);
    }
}
