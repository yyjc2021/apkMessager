package p000X;

import java.util.BitSet;

/* loaded from: classes7.dex */
public final class EKS extends AbstractC88894Cm {
    public C41681s6 A00;
    public EKR A01;
    public final BitSet A02;
    public final String[] A03;

    public EKS(C41681s6 c41681s6, EKR ekr) {
        super(ekr, c41681s6, 0, 0);
        this.A03 = new String[]{"appNavigationDelegate", "bucket", "bucketEvents", "delegate", "fbUserSession", "interruptManager", "launchSource", "loggingDelegate", "montageLaunchSource", "overlayViewModel", "storyCard", "storyCardOverlay", "storyViewerContext", "viewerSessionId"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(14);
        this.A02 = bitSetA1D;
        this.A01 = ekr;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 14);
        return this.A01;
    }
}
