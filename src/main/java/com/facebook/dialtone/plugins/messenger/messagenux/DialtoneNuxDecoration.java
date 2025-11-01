package com.facebook.dialtone.plugins.messenger.messagenux;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import java.util.BitSet;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C0K4;
import p000X.C181488gO;
import p000X.C182088hX;
import p000X.C1GB;
import p000X.C21062A0q;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26T;
import p000X.C26u;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C41681s6;
import p000X.C9IX;
import p000X.C9P2;
import p000X.EnumC182458iJ;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class DialtoneNuxDecoration {
    public static final C26T A00(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6, C181488gO c181488gO) {
        int iA04 = AbstractC93754aD.A04(fbUserSession, c1gb, 0);
        C24750yX.A0G(c181488gO, 3);
        C21062A0q c21062A0q = (C21062A0q) C272118f.A01(69556);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2P(c1gb);
        C9P2 c9p2 = new C9P2();
        C9IX c9ix = new C9IX(c9p2, c41681s6, 0, 0);
        String[] strArr = {"dialtoneContentNuxManager", "fbUserSession", "message"};
        c9ix.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c9ix.A02 = bitSetA1D;
        c9ix.A00 = c9p2;
        c9ix.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9p2.A00 = fbUserSession;
        bitSetA1D.set(1);
        c9p2.A02 = c181488gO.A03;
        bitSetA1D.set(iA04);
        c9p2.A01 = c21062A0q;
        AbstractC93744aC.A1G(c9ix, bitSetA1D, strArr, 0, 3);
        return AbstractC165607oQ.A0X(c26uA00, c9ix.A00);
    }

    public static final boolean A01(Context context, FbUserSession fbUserSession, C181488gO c181488gO, EnumC182458iJ enumC182458iJ) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(c181488gO, 1);
        C24750yX.A0G(enumC182458iJ, 2);
        C24750yX.A0G(fbUserSession, 3);
        if (enumC182458iJ != EnumC182458iJ.A0L) {
            return false;
        }
        C21062A0q c21062A0q = (C21062A0q) C272118f.A01(69556);
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        String str = message.A1f;
        if (str == null || str.length() == 0 || !c21062A0q.A01.A05("free_messenger_admin_message")) {
            return false;
        }
        C0K4 c0k4 = c21062A0q.A02;
        return (((List) c0k4.getValue()).size() < 3 || AbstractC12100Xa.A15((Iterable) c0k4.getValue(), str)) && !((C182088hX) C28231Dh.A01(context, 68367)).A01(fbUserSession, c181488gO, null);
    }
}
