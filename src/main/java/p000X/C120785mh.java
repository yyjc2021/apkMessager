package p000X;

import java.util.BitSet;

/* renamed from: X.5mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120785mh extends AbstractC88894Cm {
    public C41681s6 A00;
    public C120775mg A01;
    public final BitSet A02;
    public final String[] A03;

    public C120785mh(C41681s6 c41681s6, C120775mg c120775mg) {
        super(c120775mg, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "isSelected", "title"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c120775mg;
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
