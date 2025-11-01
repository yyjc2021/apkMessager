package p000X;

import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mrt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48002Mrt {
    public static final C48002Mrt A02;
    public static final C48002Mrt A03;
    public ImmutableList A00;
    public Integer A01;

    static {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        Integer num = C0RG.A0C;
        C48002Mrt c48002Mrt = new C48002Mrt();
        c48002Mrt.A00 = immutableListM410of;
        c48002Mrt.A01 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c48002Mrt;
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        Integer num2 = C0RG.A01;
        C48002Mrt c48002Mrt2 = new C48002Mrt();
        c48002Mrt2.A00 = immutableListM410of2;
        c48002Mrt2.A01 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c48002Mrt2;
    }
}
