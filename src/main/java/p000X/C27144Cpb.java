package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cpb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27144Cpb {
    public int A00;
    public Integer A01;

    @NeverInline
    public C27144Cpb(Integer num, int i) {
        C24750yX.A0G(num, 2);
        this.A00 = i;
        this.A01 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
