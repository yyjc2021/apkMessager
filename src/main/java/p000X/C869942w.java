package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* renamed from: X.42w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C869942w extends AbstractC88894Cm {
    public C41681s6 A00;
    public C869842v A01;
    public final BitSet A02;
    public final String[] A03;

    @NeverInline
    public C869942w(C41681s6 c41681s6, C869842v c869842v) {
        super(c869842v, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c869842v;
        this.A00 = c41681s6;
        bitSet.clear();
    }
}
