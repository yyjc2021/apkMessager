package p000X;

import java.util.BitSet;

/* renamed from: X.8ym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190898ym extends AbstractC88894Cm {
    public C41681s6 A00;
    public C190888yl A01;
    public final BitSet A02;
    public final String[] A03;

    public C190898ym(C41681s6 c41681s6, C190888yl c190888yl) {
        super(c190888yl, c41681s6, 0, 0);
        this.A03 = new String[]{"attachmentIconRes", "textColor"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        this.A02 = bitSetA1D;
        this.A01 = c190888yl;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}
