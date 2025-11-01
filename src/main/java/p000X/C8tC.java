package p000X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.8tC */
/* loaded from: classes5.dex */
public final class C8tC {
    public C8tE A00;
    public final View A01;
    public final int A02;
    public final int A03;

    public C8tC(Resources resources, View view) throws Resources.NotFoundException {
        this.A01 = view;
        int dimensionPixelSize = resources.getDimensionPixelSize(2132344944);
        this.A03 = dimensionPixelSize;
        this.A02 = dimensionPixelSize;
    }

    public final void A00(C209179ww c209179ww) {
        C89744Gn c89744Gn;
        float f = (float) (c209179ww.A05 ? c209179ww.A02 : c209179ww.A03).A09.A00;
        if (c209179ww.A06) {
            float f2 = EnumC1283662o.A04.sizeEndValue;
            f = (((f - f2) / (EnumC1283662o.A02.sizeEndValue - f2)) * (EnumC1283662o.A03.sizeEndValue - f2)) + f2;
        }
        int i = (int) (this.A03 * f);
        int i2 = (int) (f * this.A02);
        View view = this.A01;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        C8tE c8tE = this.A00;
        if (c8tE != null && (c89744Gn = (C89744Gn) c8tE.A00.get()) != null) {
            C9sM c9sM = new C9sM();
            c9sM.A00 = i;
            c9sM.A01 = i2;
            c89744Gn.A00(c9sM);
        }
        float fA01 = c209179ww.A05 ? AbstractC165647oU.A01(c209179ww.A00, (float) c209179ww.A02.A09.A00) : ((float) c209179ww.A01.A09.A00) * 100.0f;
        view.setPivotX(i * 0.5f);
        view.setPivotY(i2 * 0.5f);
        view.setRotation(fA01);
        view.requestLayout();
    }
}
