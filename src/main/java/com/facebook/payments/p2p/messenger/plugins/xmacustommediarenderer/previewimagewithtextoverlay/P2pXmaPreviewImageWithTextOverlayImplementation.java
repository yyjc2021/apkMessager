package com.facebook.payments.p2p.messenger.plugins.xmacustommediarenderer.previewimagewithtextoverlay;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.C0C4;
import p000X.C119085j7;
import p000X.C138736ef;
import p000X.C1D3;
import p000X.C272118f;
import p000X.C38676IUr;
import p000X.C41681s6;
import p000X.IIN;
import p000X.InterfaceC22305AjS;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class P2pXmaPreviewImageWithTextOverlayImplementation {
    public FbUserSession A00;
    public InterfaceC22305AjS A01;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C38676IUr A00(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        C119085j7 c119085j7A0y;
        String strA0t;
        boolean z;
        C138736ef c138736efAyI = this.A01.AyI();
        if (c138736efAyI == null || (c119085j7A0y = c138736efAyI.A0y()) == null || (strA0t = c119085j7A0y.A0t(116076)) == null) {
            return null;
        }
        Uri uriA0F = AbstractC93734aB.A0F(strA0t);
        String queryParameter = uriA0F.getQueryParameter("url");
        if (queryParameter != null) {
            uriA0F = C0C4.A04(queryParameter);
        }
        int intValue = c119085j7A0y.getIntValue(-1221029593);
        if (Integer.valueOf(intValue) != null) {
            z = intValue != 0;
        }
        String queryParameter2 = uriA0F.getQueryParameter("amount");
        String queryParameter3 = uriA0F.getQueryParameter("currency");
        String queryParameter4 = uriA0F.getQueryParameter("memo");
        C38676IUr c38676IUr = new C38676IUr();
        IIN iin = new IIN(c38676IUr, c41681s6, 0, 0);
        iin.A03 = new String[]{"amount", "colorScheme", "currency", "fbUserSession", "locales", "memo", "themeUri"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        iin.A02 = bitSetA1D;
        iin.A01 = c38676IUr;
        iin.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38676IUr.A01 = this.A00;
        bitSetA1D.set(3);
        C1D3 c1d3 = (C1D3) C272118f.A01(16469);
        C38676IUr c38676IUr2 = iin.A01;
        c38676IUr2.A02 = c1d3;
        BitSet bitSet = iin.A02;
        bitSet.set(4);
        c38676IUr2.A03 = migColorScheme;
        bitSet.set(1);
        c38676IUr2.A06 = queryParameter4;
        bitSet.set(5);
        c38676IUr2.A04 = queryParameter2;
        bitSet.set(0);
        c38676IUr2.A05 = queryParameter3;
        bitSet.set(2);
        c38676IUr2.A00 = z ? uriA0F : null;
        bitSet.set(6);
        AbstractC88894Cm.A05(bitSet, iin.A03, 7);
        iin.A0D();
        return iin.A01;
    }
}
