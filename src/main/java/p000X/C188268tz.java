package p000X;

import java.util.BitSet;

/* renamed from: X.8tz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188268tz extends AbstractC88894Cm {
    public C41681s6 A00;
    public C188188tq A01;
    public final BitSet A02;
    public final String[] A03;

    public C188268tz(C41681s6 c41681s6, C188188tq c188188tq) {
        super(c188188tq, c41681s6, 0, 0);
        this.A03 = new String[]{"grootPluginPacks", "grootVideoComponentSettings", "needCentering", "playerOrigin", "richVideoPlayerParams", "shouldCropToFit", "videoPlayerAspectRatio"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        this.A02 = bitSetA1D;
        this.A01 = c188188tq;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C188188tq A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 7);
        return this.A01;
    }
}
