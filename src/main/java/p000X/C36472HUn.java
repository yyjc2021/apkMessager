package p000X;

import java.util.BitSet;

/* renamed from: X.HUn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36472HUn extends AbstractC88894Cm {
    public C41681s6 A00;
    public C36471HUm A01;
    public final BitSet A02;
    public final String[] A03;

    public C36472HUn(C41681s6 c41681s6, C36471HUm c36471HUm) {
        super(c36471HUm, c41681s6, 0, 0);
        this.A03 = new String[]{"boundRichVideoPlayerEventBus", "playbackController", "playerOrigin", "playerType", "richVideoPlayerParams", "videoPlaybackStatusProvider"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        this.A02 = bitSetA1D;
        this.A01 = c36471HUm;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 6);
        return this.A01;
    }
}
