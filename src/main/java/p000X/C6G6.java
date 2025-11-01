package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* renamed from: X.6G6 */
/* loaded from: classes4.dex */
public final class C6G6 extends C4DG {
    public final float A00;
    public final int A01;
    public final int A02;
    public final Drawable A03;
    public final C45441zC A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final C29X A09;

    public C6G6(Drawable drawable, C45441zC c45441zC, C29X c29x, float f, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A03 = drawable;
        this.A01 = i;
        this.A02 = i2;
        this.A00 = f;
        this.A07 = z;
        this.A08 = z2;
        this.A05 = z3;
        this.A06 = z4;
        this.A04 = c45441zC;
        this.A09 = c29x;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        return new C2G1(this.A09, AnonymousClass663.A00, new C49402Fq(new C49392Fp(C49382Fo.A00, new InterfaceC90334Jk() { // from class: X.6G7
            @Override // p000X.InterfaceC90334Jk
            public /* bridge */ /* synthetic */ Object A8C(Context context) {
                return new C6G9();
            }
        }, 3, false), new C186668qQ(0, c49352Fl, this), c49352Fl.A02()));
    }

    public C6G6() {
        this(null, null, null, 0.0f, -1, 0, false, false, false, false);
    }
}
