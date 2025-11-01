package p000X;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.8aJ */
/* loaded from: classes5.dex */
public final class C178518aJ {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;

    public C178518aJ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(32879);
        this.A02 = C273518x.A00(32785);
        this.A03 = C273518x.A00(66644);
        this.A04 = C273318u.A00(100080);
        this.A05 = C273318u.A00(68328);
    }

    public final Point A00(Context context, int i, int i2, int i3, int i4, boolean z) {
        int iA02;
        int iA01 = i4;
        if (i2 == 0 || i3 == 0) {
            return new Point();
        }
        int size = View.MeasureSpec.getSize(i);
        C138536eE c138536eE = (C138536eE) this.A05.A00.get();
        if (c138536eE.A01() == 0 || c138536eE.A00() == 0) {
            C0M4 c0m4 = this.A03.A00;
            C5R1 c5r1 = (C5R1) c0m4.get();
            iA02 = i2 > i3 ? c5r1.A02() : c5r1.A04();
            double d = iA02;
            int i5 = (int) (d * (i2 / i3));
            int iMin = Math.min(size, ((C5R1) c0m4.get()).A03());
            if (i5 > iMin) {
                iA02 = (int) (d * (iMin / i5));
                iA01 = iMin;
            } else if (i5 < iA01) {
                iA02 = (int) (d * (iA01 / i5));
            } else {
                iA01 = i5;
            }
        } else {
            iA01 = size;
            int iA04 = (AbstractC165627oS.A04(context) * 2) + context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190014);
            if (z) {
                iA01 = (int) (size * (((C138536eE) r9.get()).A01() / 100.0f));
            }
            double d2 = i3;
            double d3 = i2;
            double d4 = d2 / d3;
            iA02 = (int) (iA01 * d4);
            if (iA02 < iA04) {
                return new Point(Double.valueOf(iA04 * (d3 / d2)).intValue(), iA04);
            }
            int dimensionPixelOffset = (int) (context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190013) * (((C138536eE) r9.get()).A00() / 100.0f));
            if (i3 >= i2 || iA02 > dimensionPixelOffset) {
                int iIntValue = Double.valueOf(dimensionPixelOffset * (d3 / d2)).intValue();
                if (iIntValue < iA04) {
                    dimensionPixelOffset = (int) (iA04 * d4);
                } else {
                    iA04 = iIntValue;
                }
                return new Point(iA04, dimensionPixelOffset);
            }
        }
        return new Point(iA01, iA02);
    }
}
