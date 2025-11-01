package p000X;

import android.content.res.Resources;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;

/* renamed from: X.BnY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24919BnY extends C1H4 {
    public final float A00;
    public final int A01;
    public final C29X A02;

    public C24919BnY(C29X c29x, float f, int i) {
        this.A01 = i;
        this.A00 = f;
        this.A02 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA1b = AbstractC93734aB.A1b(c479229a);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{this.A01, iA1b});
        gradientDrawable.setGradientType(1);
        gradientDrawable.setShape(1);
        C41681s6 c41681s6 = c479229a.A06;
        Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s6);
        float f = this.A00;
        gradientDrawable.setGradientRadius(AbstractC81593qX.A04(resourcesA0E, 0.35f * f));
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165647oU.A0P(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, gradientDrawable, 2)), num, iA1b, AbstractC22352AkD.A04(f));
        float f2 = f * 0.15f;
        float fA04 = AbstractC81593qX.A04(AbstractC22358AkJ.A0E(c479229a.AgU()), f2);
        float fA042 = AbstractC81593qX.A04(AbstractC22358AkJ.A0E(c479229a.AgU()), f2);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        if (Build.VERSION.SDK_INT >= 31) {
            c29xA0P = C61692qy.A01(c29xA0P, C0RG.A0K, (fA04 == 0.0f && fA042 == 0.0f) ? null : new C25240Bss(tileMode, fA04, fA042), 2);
        }
        return C2H5.A0Q(c41681s6, c29xA0P.A00(this.A02));
    }
}
