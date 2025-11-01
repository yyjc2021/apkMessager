package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* renamed from: X.3sP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82613sP extends AbstractC88894Cm {
    public C41681s6 A00;
    public C82603sO A01;
    public final BitSet A02;
    public final String[] A03;

    @NeverInline
    public C82613sP(C41681s6 c41681s6, C82603sO c82603sO) {
        super(c82603sO, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c82603sO;
        this.A00 = c41681s6;
        bitSet.clear();
    }
}
