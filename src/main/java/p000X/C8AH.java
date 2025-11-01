package p000X;

import java.util.BitSet;

/* renamed from: X.8AH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8AH extends AbstractC88894Cm {
    public C41681s6 A00;
    public C8AG A01;
    public final BitSet A02;
    public final String[] A03;

    public C8AH(C41681s6 c41681s6, C8AG c8ag) {
        super(c8ag, c41681s6, 0, 0);
        this.A03 = new String[]{"audioGatingConfig", "colorScheme", "eventPublisher", "fbUserSession", "isAuthorViewer", "isPrefetchEnabled", "messageOfflineId", "onAudioComponentLoaded", "renderableMessage", "repository", "threadKey", "willRecreateOnOrientationChange"};
        BitSet bitSet = new BitSet(12);
        this.A02 = bitSet;
        this.A01 = c8ag;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 12);
        return this.A01;
    }
}
