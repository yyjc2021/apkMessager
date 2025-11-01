package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;

/* loaded from: classes6.dex */
public final class D3G {
    public final C0X0 A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;

    public D3G(C0X0 c0x0) {
        C24750yX.A0G(c0x0, 1);
        this.A00 = c0x0;
        this.A01 = C273318u.A00(164237);
        this.A03 = C273318u.A00(164239);
        this.A02 = C273318u.A00(164238);
    }

    public static final void A00(FbUserSession fbUserSession, C27542Cx3 c27542Cx3, D3G d3g, String str) {
        C24750yX.A0G(fbUserSession, 2);
        MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = new MsgrQuicksnapViewerFragment();
        msgrQuicksnapViewerFragment.A03 = c27542Cx3;
        C22490AmU c22490AmU = new C22490AmU(49, d3g, msgrQuicksnapViewerFragment);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("extra_bucket_to_show", str);
        msgrQuicksnapViewerFragment.setArguments(bundleA0G);
        C273418w.A0G(d3g.A01);
        CX5 cx5 = (CX5) AbstractC93734aB.A0L(fbUserSession, 82735).get();
        if (C18N.A05(C273418w.A0B(cx5.A01), ((C29071Hm) C273418w.A0D(cx5.A03)).A00("quicksnap_consumption_bottomsheet_nux")) >= 1) {
            c22490AmU.invoke();
        } else {
            AbstractC42681u7.A02(null, null, new C22378Ake(fbUserSession, c22490AmU, d3g, (InterfaceC09350Kg) null, 49), AbstractC93754aD.A10(), 3);
        }
    }
}
