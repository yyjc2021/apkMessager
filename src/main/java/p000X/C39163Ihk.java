package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.Ihk */
/* loaded from: classes8.dex */
public final class C39163Ihk extends AbstractC36470HUl {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.L6U
    public Integer AYz() {
        return C0RG.A0u;
    }

    @Override // p000X.L6U
    public String Awp() {
        return "MediaSyncAdCountdownPluginDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        C24750yX.A0G(c6j9, 0);
        Boolean bool = (Boolean) c6j9.A02("IsNonInteractable");
        return bool != null && bool.booleanValue();
    }
}
