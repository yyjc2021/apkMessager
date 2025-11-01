package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: X.ILf */
/* loaded from: classes8.dex */
public final class C38434ILf extends C1H4 {
    public Integer A00;
    public Integer A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Integer numValueOf;
        InterfaceC44222Kt4 interfaceC44222Kt4A02 = AbstractC41986JtH.A02(c479229a);
        int iIntValue = this.A00.intValue();
        if (iIntValue == 0) {
            numValueOf = Integer.valueOf(AbstractC41928Jrt.A01(S2E.A2n, interfaceC44222Kt4A02));
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            numValueOf = null;
        }
        Drawable drawableA01 = AbstractC41132Jch.A01(c479229a, new C22687Apn(34, c479229a, this, interfaceC44222Kt4A02, numValueOf), new Object[]{numValueOf});
        if (drawableA01 == null) {
            return null;
        }
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        C29Y c29y = C29X.A02;
        return new C25269BtP(drawableA01, scaleType, AbstractC165637oT.A0U(AbstractC165637oT.A0R(null, C0RG.A00, 0, this.A02), AbstractC480029j.A08(c479229a, 2132019384), 0));
    }
}
