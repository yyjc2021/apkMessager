package p000X;

import java.util.BitSet;

/* renamed from: X.8u2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8u2 extends AbstractC88894Cm {
    public C41681s6 A00;
    public HUc A01;
    public final BitSet A02;
    public final String[] A03;

    public C8u2(C41681s6 c41681s6, HUc hUc) {
        super(hUc, c41681s6, 0, 0);
        this.A03 = new String[]{"boundRichVideoPlayerEventBus", "fbUserSession", "logTag", "playerOrigin", "playerType", "pluginPacks", "richVideoPlayerParams", "videoPlaybackStatusProvider", "videoState"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(9);
        this.A02 = bitSetA1D;
        this.A01 = hUc;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 9);
        return this.A01;
    }
}
