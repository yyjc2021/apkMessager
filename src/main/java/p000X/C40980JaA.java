package p000X;

import android.view.View;
import java.util.Set;

/* renamed from: X.JaA */
/* loaded from: classes8.dex */
public final class C40980JaA {
    public static final C865641e A0A = C865641e.A01();
    public View A00;
    public C113475Ty A01;
    public C113475Ty A02;
    public C113475Ty A03;
    public C113475Ty A04;
    public C113475Ty A05;
    public C865641e A06;
    public C113465Tw A07;
    public Set A08;
    public boolean A09;

    public void A00(float f) {
        C113475Ty c113475Ty = this.A01;
        if (c113475Ty == null) {
            c113475Ty = new C113475Ty(this.A07);
            c113475Ty.A06(this.A00.getAlpha());
            c113475Ty.A0A(new IYI(this, C0RG.A00, 0));
            this.A01 = c113475Ty;
        }
        c113475Ty.A09(this.A06);
        c113475Ty.A05 = this.A09;
        c113475Ty.A07(f);
    }

    public void A01(float f) {
        C113475Ty c113475Ty = this.A04;
        if (c113475Ty == null) {
            c113475Ty = new C113475Ty(this.A07);
            c113475Ty.A06(this.A00.getTranslationX());
            c113475Ty.A0A(new IYI(this, C0RG.A0u, 3));
            this.A04 = c113475Ty;
        }
        c113475Ty.A09(this.A06);
        c113475Ty.A05 = this.A09;
        c113475Ty.A07(f);
    }

    public void A02(float f) {
        C113475Ty c113475Ty = this.A05;
        if (c113475Ty == null) {
            c113475Ty = new C113475Ty(this.A07);
            c113475Ty.A06(this.A00.getTranslationY());
            c113475Ty.A0A(new IYI(this, C0RG.A15, 4));
            this.A05 = c113475Ty;
        }
        c113475Ty.A09(this.A06);
        c113475Ty.A05 = this.A09;
        c113475Ty.A07(f);
    }

    public final void A03(float f) {
        C113475Ty c113475Ty = this.A02;
        if (c113475Ty == null) {
            c113475Ty = new C113475Ty(this.A07);
            c113475Ty.A06(this.A00.getScaleX());
            c113475Ty.A0A(new IYI(this, C0RG.A0Y, 1));
            this.A02 = c113475Ty;
        }
        c113475Ty.A09(this.A06);
        c113475Ty.A05 = this.A09;
        double d = f;
        c113475Ty.A07(d);
        C113475Ty c113475Ty2 = this.A03;
        if (c113475Ty2 == null) {
            c113475Ty2 = new C113475Ty(this.A07);
            c113475Ty2.A06(this.A00.getScaleY());
            c113475Ty2.A0A(new IYI(this, C0RG.A0j, 2));
            this.A03 = c113475Ty2;
        }
        c113475Ty2.A09(this.A06);
        c113475Ty2.A05 = this.A09;
        c113475Ty2.A07(d);
    }
}
