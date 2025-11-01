package p000X;

/* renamed from: X.8tx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188248tx extends AbstractC131886Ir {

    /* renamed from: $t */
    public final int f558$t;
    public final String A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C188248tx(String str, int i) {
        super(false);
        this.f558$t = i;
        this.A00 = str;
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        String str;
        int i = this.f558$t;
        C6IN c6in = (C6IN) interfaceC21871Abq;
        C24750yX.A0G(c6in, 0);
        C6IX c6ix = c6in.A01;
        if (i != 0) {
            if (c6ix == null) {
                return;
            } else {
                str = c6in.A02;
            }
        } else if (c6ix == null || (str = c6in.A02) == null) {
            return;
        }
        String str2 = this.A00;
        if (C24750yX.areEqual(str, str2)) {
            C188728ux c188728ux = (C188728ux) C272118f.A01(69208);
            int iHashCode = str2.hashCode();
            if (C18N.A1X(C1CO.A0B(AbstractC165637oT.A0G(C18P.A0H()), 0), 36322997986217659L)) {
                C273418w c273418w = c188728ux.A00;
                C273418w.A0C(c273418w).markerPoint(595469632, iHashCode, "status", c6ix.value);
                int iOrdinal = c6ix.ordinal();
                if (iOrdinal == 9 || iOrdinal == 7 || iOrdinal == 8) {
                    C273418w.A0C(c273418w).markerEnd(595469632, iHashCode, (short) 2);
                } else if (iOrdinal == 10) {
                    C273418w.A0C(c273418w).markerEnd(595469632, iHashCode, (short) 3);
                }
            }
        }
    }
}
