package p000X;

import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.Bnj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24930Bnj extends C1H4 {
    public static final CallerContext A03 = CallerContext.A0B("GenerativeAiImageComponent");
    public Uri A00;
    public Float A01;
    public Float A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        InterfaceC162197iL c5m2;
        C24750yX.A0G(c479229a, 0);
        C53G c53gA0P = AbstractC165627oS.A0P();
        Float f = this.A02;
        if (f != null) {
            AbstractC165607oQ.A1J(c53gA0P, AbstractC165617oR.A00(AbstractC22358AkJ.A0E(c479229a.A06), f.floatValue()));
        }
        C2CD c2cdA00 = C2CD.A00(this.A00);
        if (c2cdA00 != null) {
            c5m2 = C5LL.A01(c2cdA00.A05, null);
        } else {
            float[] fArr = new float[8];
            int i = 0;
            do {
                Float f2 = this.A02;
                fArr[i] = f2 != null ? AbstractC165617oR.A00(AbstractC22358AkJ.A0E(c479229a.A06), f2.floatValue()) : 0.0f;
                i++;
            } while (i < 8);
            ShapeDrawable shapeDrawableA0E = AbstractC165637oT.A0E(fArr);
            shapeDrawableA0E.getPaint().setColor(-7829368);
            c5m2 = new C5M2(shapeDrawableA0E);
        }
        C53E c53eA06 = C53C.A06(c479229a.A06);
        c53eA06.A2S(c5m2);
        AbstractC165617oR.A18(c53eA06, c53gA0P);
        c53eA06.A2T(A03);
        Float f3 = this.A01;
        if (f3 != null) {
            c53eA06.A0V(f3.floatValue());
        }
        c53eA06.A0b(100.0f);
        c53eA06.A0q(100.0f);
        return AbstractC165617oR.A0E(c53eA06);
    }
}
