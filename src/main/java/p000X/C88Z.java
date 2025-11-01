package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.BitSet;

/* renamed from: X.88Z */
/* loaded from: classes5.dex */
public final class C88Z extends AbstractC88894Cm {
    public C41681s6 A00;
    public C88Y A01;
    public final BitSet A02;
    public final String[] A03;

    public C88Z(C41681s6 c41681s6, C88Y c88y) {
        super(c88y, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "grootVideoComponentSettings", "playerOrigin", "playerType", "richVideoPlayerParams", "videoPlayerAspectRatio"};
        BitSet bitSet = new BitSet(6);
        this.A02 = bitSet;
        this.A01 = c88y;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C88Y A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 6);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(float f) {
        this.A01.A00 = f;
        this.A02.set(5);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A04 = fbUserSession;
        this.A02.set(0);
    }

    public void A2R(C6I3 c6i3) {
        this.A01.A08 = c6i3;
        this.A02.set(3);
    }

    public void A2S(PlayerOrigin playerOrigin) {
        this.A01.A09 = playerOrigin;
        this.A02.set(2);
    }

    public void A2T(AbstractC188128tk abstractC188128tk) {
        this.A01.A0C = abstractC188128tk;
        this.A02.set(1);
    }

    public void A2U(C6J9 c6j9) {
        this.A01.A0F = c6j9;
        this.A02.set(4);
    }

    public void A2V(boolean z) {
        this.A01.A0P = z;
    }

    public void A2W(boolean z) {
        this.A01.A0R = z;
    }
}
