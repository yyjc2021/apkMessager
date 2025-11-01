package p000X;

import android.view.animation.Interpolator;
import com.facebook.dsp.core.ColorData;
import redex.C$StoreFenceHelper;

/* renamed from: X.LDn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44943LDn {
    public static final C44945LDp A00(Interpolator interpolator, ColorData colorData, ColorData colorData2, OYW oyw, InterfaceC50496OVj interfaceC50496OVj, Boolean bool, Integer num, Integer num2) {
        C48399N2r c48399N2r;
        MZS mzs;
        MZC mzc = null;
        if (colorData == null && colorData2 == null) {
            c48399N2r = null;
        } else {
            c48399N2r = new C48399N2r();
            c48399N2r.A00 = colorData;
            c48399N2r.A01 = colorData2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        if (oyw != null) {
            mzs = new MZS();
            mzs.A01 = oyw;
            mzs.A02 = num;
            mzs.A00 = interpolator;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            mzs = null;
        }
        C44934LDc c44934LDc = num2 != null ? new C44934LDc(num2) : null;
        C44968LEt c44968LEt = interfaceC50496OVj != null ? new C44968LEt(interfaceC50496OVj) : null;
        if (bool != null) {
            mzc = new MZC();
            mzc.A00 = bool;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        C44945LDp c44945LDp = new C44945LDp();
        c44945LDp.A03 = mzs;
        c44945LDp.A04 = c44934LDc;
        c44945LDp.A01 = c48399N2r;
        c44945LDp.A00 = c44968LEt;
        c44945LDp.A02 = mzc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c44945LDp;
    }

    public static final C44945LDp A01(InterfaceC50496OVj interfaceC50496OVj, Integer num) {
        return A00(null, null, null, null, interfaceC50496OVj, null, null, num);
    }

    public static final C44945LDp A02(Integer num) {
        return A00(null, null, null, null, null, null, null, num);
    }
}
