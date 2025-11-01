package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: X.IKj */
/* loaded from: classes8.dex */
public final class C38412IKj extends C1H4 {
    public C29X A00;
    public InterfaceC44796L6a A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        InterfaceC44222Kt4 interfaceC44222Kt4A02 = AbstractC41986JtH.A02(c479229a);
        InterfaceC44796L6a interfaceC44796L6a = this.A01;
        J9C j9c = (J9C) AbstractC41986JtH.A04(c479229a, interfaceC44796L6a);
        Drawable drawableA01 = AbstractC41132Jch.A01(c479229a, new C50368OOe(j9c, 48), new Object[]{interfaceC44796L6a, interfaceC44222Kt4A02});
        if (drawableA01 == null) {
            return null;
        }
        long jA05 = AbstractC22352AkD.A05(j9c.A00);
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC165647oU.A0P(null, C0RG.A00, 0, jA05);
        C29X c29x = this.A00;
        if (c29x != null) {
            c29xA0P = c29x.A00(c29xA0P);
        }
        return new C25269BtP(drawableA01, ImageView.ScaleType.CENTER_CROP, c29xA0P);
    }
}
