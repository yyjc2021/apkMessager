package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.8u9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8u9 extends AbstractC36470HUl {
    @Override // p000X.AbstractC36470HUl
    public C1GB A00(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, c167227rv, c6j9, c6ic, anonymousClass899);
        C18O.A1P(c6ix, 6, playerOrigin);
        C24750yX.A0G(c6i3, 9);
        C29Y c29y = C29X.A02;
        return new C8uC(C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A0Y, C2GD.ABSOLUTE, 1)), C0RG.A00, C28u.FLEX_END, 1), playerOrigin, null, null, c6j9, null, null, -16777216, null, "OverlayImageParamsKey", null);
    }

    @Override // p000X.L6U
    public Integer AYz() {
        return C0RG.A00;
    }

    @Override // p000X.L6U
    public String Awp() {
        return "OverlayImagePluginDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        C24750yX.A0G(c6j9, 0);
        return c6j9.A02("OverlayImageParamsKey") != null;
    }
}
