package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.BtS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25272BtS extends C4DG {
    public final Function1 A02;
    public final C29X A04;
    public final int A03 = -1;
    public final int A00 = 5;
    public final int A01 = 10;

    public C25272BtS(C29X c29x, Function1 function1) {
        this.A04 = c29x;
        this.A02 = function1;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        Object objA00 = C2J4.A00(c49352Fl, new C36442HSy(this, 37), AbstractC22355AkG.A1b(c49352Fl));
        long jA02 = c49352Fl.A02();
        return new C2G1(this.A04, AbstractC26563Cfm.A00(C22403Al3.A02(this, objA00, 1), this.A03, jA02));
    }
}
