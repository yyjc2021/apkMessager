package p000X;

import java.util.BitSet;

/* renamed from: X.8lD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184018lD extends AbstractC88894Cm {
    public C41681s6 A00;
    public C184008lC A01;
    public final BitSet A02;
    public final String[] A03;

    public C184018lD(C41681s6 c41681s6, C184008lC c184008lC) {
        super(c184008lC, c41681s6, 0, 0);
        this.A03 = new String[]{"colorStrategy", "fbUserSession", "hasUserReacted", "item"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c184008lC;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A02(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}
