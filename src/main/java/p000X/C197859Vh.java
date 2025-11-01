package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Vh */
/* loaded from: classes5.dex */
public final class C197859Vh extends AbstractC36470HUl {
    @Override // p000X.AbstractC36470HUl
    public C1GB A00(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        C18O.A1M(c6j9, 2, anonymousClass899);
        C24750yX.A0G(playerOrigin, 7);
        if (anonymousClass899.A06(playerOrigin, c6j9.A03()) != C6IX.A06) {
            return null;
        }
        int i = C196129Mh.A01;
        FbUserSession fbUserSession = c6j9.A01;
        C24750yX.A0B(fbUserSession);
        C196129Mh c196129Mh = new C196129Mh();
        c196129Mh.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c196129Mh;
    }

    @Override // p000X.L6U
    public Integer AYz() {
        return C0RG.A00;
    }

    @Override // p000X.L6U
    public String Awp() {
        return "MessengerXMAPlayButtonPluginDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        C24750yX.A0G(c6j9, 0);
        C24750yX.A0B(c6j9.A01);
        return C18N.A1X(C1CO.A08(), 36320159010471972L);
    }
}
