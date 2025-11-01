package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.widget.FbImageView;

/* renamed from: X.IhW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39155IhW extends AbstractC36482HUz {
    public C0M4 A00;
    public C0M4 A01;
    public VideoPlayerParams A02;
    public C115545c3 A03;
    public C39140IhC A04;
    public C39141IhD A05;
    public FbImageView A06;

    public static void A00(C39155IhW c39155IhW, boolean z) {
        AbstractC36436HSr.A1G(c39155IhW.A06, z ? EnumC34131dQ.A0o : EnumC34131dQ.A0p, (C45761zk) AbstractC22354AkF.A0u());
    }

    public static boolean A01(C39155IhW c39155IhW) {
        VideoPlayerParams videoPlayerParams;
        String str;
        PlayerOrigin playerOrigin;
        L6R l6r = ((AbstractC36482HUz) c39155IhW).A07;
        if (l6r != null) {
            return l6r.BZT();
        }
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) c39155IhW).A09;
        if (anonymousClass899 != null && (videoPlayerParams = c39155IhW.A02) != null && (str = videoPlayerParams.A0u) != null && (playerOrigin = ((AbstractC36482HUz) c39155IhW).A03) != null) {
            return anonymousClass899.A0A(playerOrigin, str);
        }
        ((C36831iR) c39155IhW.A01.get()).A08(C0RG.A15, "", "Can not determine mute status.");
        return false;
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        this.A02 = null;
        setVisibility(8);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0T(C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899) {
        super.A0T(c6i3, playerOrigin, c167227rv, c6j9, c6ic, l6q, anonymousClass899);
        A00(this, A01(this));
    }

    @Override // p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        this.A02 = c6j9.A03;
        setVisibility(0);
    }
}
