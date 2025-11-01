package p000X;

import java.util.BitSet;

/* renamed from: X.8vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189308vv extends AbstractC88894Cm {
    public C41681s6 A00;
    public C189318vw A01;
    public final BitSet A02;
    public final String[] A03;

    public C189308vv(C41681s6 c41681s6, C189318vw c189318vw) {
        super(c189318vw, c41681s6, 0, 0);
        this.A03 = new String[]{"cacheEfficiencyHelper", "fbUserSession", "loggingExtras", "messageId", "offlineThreadingId", "photo", "renderableMessage", "vaultContext"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(8);
        this.A02 = bitSetA1D;
        this.A01 = c189318vw;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 8);
        return this.A01;
    }
}
