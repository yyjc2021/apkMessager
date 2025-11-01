package p000X;

import java.util.BitSet;

/* renamed from: X.8u3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8u3 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C89I A01;
    public final BitSet A02;
    public final String[] A03;

    public C8u3(C41681s6 c41681s6, C89I c89i) {
        super(c89i, c41681s6, 0, 0);
        this.A03 = new String[]{"channelEligibility", "defaultVideoState", "fbGrootPlayer", "fbGrootPlayerEventListenersHelper", "playerOrigin", "richVideoPlayerEventBus", "richVideoPlayerParams", "videoPlayerAspectRatio"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(8);
        this.A02 = bitSetA1D;
        this.A01 = c89i;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 8);
        return this.A01;
    }
}
