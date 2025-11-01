package com.facebook.messaging.threadview.hotlikes.plugins.core.messagelistitem;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.C18O;
import p000X.C195239Iw;
import p000X.C24750yX;
import p000X.C41681s6;
import p000X.C6T5;
import p000X.C8ZL;
import p000X.C9PS;
import p000X.InterfaceC22329Ajq;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class HotLikePreviewMessageListItem {
    public static final C9PS A00(FbUserSession fbUserSession, C41681s6 c41681s6, C6T5 c6t5, InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(c6t5, 0);
        C18O.A1M(c41681s6, 1, fbUserSession);
        C9PS c9ps = new C9PS();
        C195239Iw c195239Iw = new C195239Iw(c9ps, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "hotLikesAnimationManager", "item"};
        c195239Iw.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c195239Iw.A02 = bitSetA1D;
        c195239Iw.A01 = c9ps;
        c195239Iw.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9ps.A00 = fbUserSession;
        bitSetA1D.set(0);
        c9ps.A02 = (C8ZL) interfaceC22329Ajq;
        bitSetA1D.set(2);
        c9ps.A01 = c6t5;
        bitSetA1D.set(1);
        AbstractC88894Cm.A03(bitSetA1D, strArr);
        c195239Iw.A0D();
        C9PS c9ps2 = c195239Iw.A01;
        C24750yX.A0C(c9ps2);
        return c9ps2;
    }
}
