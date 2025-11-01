package com.facebook.messaging.business.inboxads.plugins.inboxads.itemviewbinder;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import p000X.AbstractC272018e;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.C0X0;
import p000X.C120355lp;
import p000X.C120375lr;
import p000X.C24750yX;
import p000X.C41681s6;
import p000X.C44791xx;
import p000X.C65B;
import p000X.C65C;
import p000X.C65D;
import p000X.InterfaceC877646s;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class InboxAdsItemViewBinderImplementation {
    public final C120375lr A00;

    public InboxAdsItemViewBinderImplementation(Context context, C0X0 c0x0, FbUserSession fbUserSession, C44791xx c44791xx) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c0x0, 2);
        C24750yX.A0G(fbUserSession, 4);
        AbstractC272018e.A05(68680);
        C120355lp c120355lp = new C120355lp(fbUserSession, context);
        c120355lp.A00 = c44791xx;
        AbstractC272018e.A05(147706);
        this.A00 = new C120375lr(context, c0x0, fbUserSession, c120355lp);
    }

    public final C65B A00(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC877646s interfaceC877646s, MigColorScheme migColorScheme) {
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C65B c65b = new C65B();
        C65C c65c = new C65C(c65b, c41681s6, 0, 0);
        String[] strArr = {"colorScheme", "fbUserSession", "item", "listener", "tapContext"};
        c65c.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c65c.A02 = bitSetA1D;
        c65c.A01 = c65b;
        c65c.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c65b.A01 = (InboxAdsItem) interfaceC877646s;
        bitSetA1D.set(2);
        c65b.A04 = migColorScheme;
        bitSetA1D.set(0);
        c65b.A03 = this.A00;
        bitSetA1D.set(3);
        c65b.A02 = C65D.A03;
        bitSetA1D.set(4);
        c65b.A00 = fbUserSession;
        bitSetA1D.set(zA0Q ? 1 : 0);
        AbstractC88894Cm.A04(bitSetA1D, strArr);
        c65c.A0D();
        C65B c65b2 = c65c.A01;
        C24750yX.A0C(c65b2);
        return c65b2;
    }
}
