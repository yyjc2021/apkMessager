package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CFX extends AbstractC36470HUl {
    @Override // p000X.AbstractC36470HUl
    public C1GB A00(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(c167227rv, c6j9, c6ic, anonymousClass899);
        AbstractC22360AkL.A1P(c6ix, playerOrigin);
        C24750yX.A0G(c6i3, 9);
        C25277Bte c25277Bte = new C25277Bte();
        c25277Bte.A02 = c167227rv;
        c25277Bte.A03 = c6j9;
        c25277Bte.A01 = playerOrigin;
        c25277Bte.A00 = c6i3;
        c25277Bte.A06 = anonymousClass899;
        c25277Bte.A05 = l6q;
        c25277Bte.A04 = c6ic;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25277Bte;
    }

    @Override // p000X.L6U
    public Integer AYz() {
        return C0RG.A0Y;
    }

    @Override // p000X.L6U
    public String Awp() {
        return "MessengerReelsViewerSeekBarPluginDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        return true;
    }
}
