package p000X;

import java.util.BitSet;

/* renamed from: X.95E, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C95E extends AbstractC88894Cm {
    public C41681s6 A00;
    public C95C A01;
    public final BitSet A02;
    public final String[] A03;

    public C95E(C41681s6 c41681s6, C95C c95c) {
        super(c95c, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "fragmentManager", "listener", "message", "shouldShowDownloadButton", "videoAttachmentData"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        this.A02 = bitSetA1D;
        this.A01 = c95c;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 6);
        return this.A01;
    }
}
