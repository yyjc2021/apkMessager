package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.Ojq */
/* loaded from: classes10.dex */
public abstract class AbstractC51089Ojq implements InterfaceC162907ja {
    public Surface A00;
    public ViewGroup A01;
    public C51064OjR A02;

    public final int A02() {
        View viewA05 = A05();
        if (viewA05 != null) {
            return viewA05.getHeight();
        }
        return 0;
    }

    public final int A03() {
        View viewA05 = A05();
        if (viewA05 != null) {
            return viewA05.getWidth();
        }
        return 0;
    }

    public abstract Bitmap A04(double d, double d2);

    public abstract View A05();

    public abstract String A06();

    public abstract void A07();

    public abstract void A08(Matrix matrix);

    public abstract void A09(C51016Oia c51016Oia);

    public abstract void A0A(boolean z);

    public abstract boolean A0B();

    @Override // p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        String str;
        C24750yX.A0G(c6g2, 0);
        ViewGroup viewGroup = this.A01;
        String strA00 = AbstractC93724aA.A00(911);
        if (viewGroup == null) {
            c6g2.A05(strA00, "ParentViewGroupNull", "");
            c6g2.A03("ParentViewGroupNull", C0RG.A00);
        }
        Surface surface = this.A00;
        if (surface == null) {
            str = "SurfaceNull";
        } else {
            c6g2.A05(strA00, "SurfaceId", AbstractC165617oR.A0v(surface));
            Surface surface2 = this.A00;
            if (surface2 != null && surface2.isValid()) {
                return;
            } else {
                str = "SurfaceNotValid";
            }
        }
        c6g2.A05(strA00, str, "");
        c6g2.A03(str, C0RG.A00);
    }
}
