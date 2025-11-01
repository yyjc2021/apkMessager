package com.facebook.messaging.xma.template.plugins.core.media.video;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C118265hN;
import p000X.C119085j7;
import p000X.C138736ef;
import p000X.C24750yX;
import p000X.C38321IGw;
import p000X.C41681s6;
import p000X.C58462jc;
import p000X.ITB;
import p000X.InterfaceC22305AjS;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class GenericXmaSinglePlayableMedia {
    public FbUserSession A00;

    public final ITB A00(C41681s6 c41681s6, InterfaceC22305AjS interfaceC22305AjS) {
        C138736ef c138736efAyI;
        C119085j7 c119085j7A0w;
        String strA0t;
        C24750yX.A0G(interfaceC22305AjS, 2);
        if (!(interfaceC22305AjS instanceof C118265hN) || (c138736efAyI = ((C118265hN) interfaceC22305AjS).AyI()) == null || (c119085j7A0w = c138736efAyI.A0w()) == null) {
            return null;
        }
        int intValue = c119085j7A0w.getIntValue(-1221029593);
        int intValue2 = c119085j7A0w.getIntValue(113126854);
        boolean zA1S = AnonymousClass001.A1S(c138736efAyI.A0L(-1421463617, C58462jc.class, -1912895114));
        String strA0m = c138736efAyI.A0m();
        if (strA0m == null) {
            return null;
        }
        int intValue3 = c138736efAyI.getIntValue(115581542);
        String strA0t2 = c119085j7A0w.A0t(116076);
        if (strA0t2 == null || (strA0t = c138736efAyI.A0t(752641086)) == null) {
            return null;
        }
        ITB itb = new ITB();
        C38321IGw c38321IGw = new C38321IGw(itb, c41681s6, 0, 0);
        String[] strArr = {"attachmentId", "fbUserSession", "isGif", "mediaAspectRatio", "mediaHeight", "mediaWidth", "playableDurationMs", "previewUri", "videoUri"};
        c38321IGw.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(9);
        c38321IGw.A02 = bitSetA1D;
        c38321IGw.A01 = itb;
        c38321IGw.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        itb.A04 = this.A00;
        bitSetA1D.set(1);
        itb.A09 = zA1S;
        bitSetA1D.set(2);
        itb.A05 = strA0m;
        bitSetA1D.set(0);
        itb.A03 = intValue3;
        bitSetA1D.set(6);
        itb.A02 = intValue2;
        bitSetA1D.set(5);
        itb.A01 = intValue;
        bitSetA1D.set(4);
        itb.A06 = strA0t2;
        bitSetA1D.set(7);
        itb.A07 = strA0t;
        bitSetA1D.set(8);
        itb.A00 = intValue2 / intValue;
        bitSetA1D.set(3);
        itb.A08 = zA1S;
        AbstractC88894Cm.A05(bitSetA1D, strArr, 9);
        c38321IGw.A0D();
        return c38321IGw.A01;
    }
}
