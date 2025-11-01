package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CFZ extends AbstractC36470HUl {
    public CFZ(int i) {
    }

    @Override // p000X.AbstractC36470HUl
    public C1GB A00(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, c167227rv, c6j9, c6ic, anonymousClass899);
        AbstractC22360AkL.A1P(c6ix, playerOrigin);
        C24750yX.A0G(c6i3, 9);
        HUa hUa = new HUa();
        hUa.A00(c6ic);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0V(C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A00, C28u.CENTER, 1);
        BtX btX = new BtX();
        btX.A03 = c167227rv;
        btX.A06 = l6q;
        btX.A02 = playerOrigin;
        btX.A01 = c6i3;
        btX.A05 = hUa;
        btX.A04 = c6j9;
        btX.A07 = anonymousClass899;
        btX.A00 = c29xA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return btX;
    }

    @Override // p000X.L6U
    public Integer AYz() {
        return C0RG.A0N;
    }

    @Override // p000X.L6U
    public String Awp() {
        return "PlayIconBasePluginDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        return true;
    }

    public CFZ() {
    }
}
