package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cq5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27174Cq5 {
    public int A00;
    public Integer A01;

    @NeverInline
    public C27174Cq5(Integer num, int i) {
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
