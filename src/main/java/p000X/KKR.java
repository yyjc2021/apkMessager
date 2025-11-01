package p000X;

import android.content.Context;
import android.view.animation.Interpolator;
import com.facebook.secure.strictmodedi.StrictModeDI;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KKR implements InterfaceC44386Kvp {
    public S2E A00;
    public Integer A01;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "X_SMALL";
            case 2:
                return "SMALL";
            case 3:
                return "MEDIUM";
            case 4:
                return "LARGE";
            case 5:
                return "X_LARGE";
            case 6:
                return "XX_LARGE";
            default:
                return "XX_SMALL";
        }
    }

    @Override // p000X.InterfaceC44386Kvp
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        int i;
        boolean zA0V = C24750yX.A0V(context, interfaceC44222Kt4);
        switch (this.A01.intValue()) {
            case 1:
                i = 20;
                break;
            case 2:
                i = 24;
                break;
            case 3:
                i = 32;
                break;
            case 4:
                i = 48;
                break;
            case 5:
                i = 60;
                break;
            case 6:
                i = 72;
                break;
            default:
                i = 16;
                break;
        }
        int iA0A = AbstractC36438HSt.A0A(context, i, zA0V ? 1 : 0);
        Interpolator interpolator = C36974HgO.A09;
        C36974HgO c36974HgO = new C36974HgO(context, AbstractC41928Jrt.A01(this.A00, interfaceC44222Kt4), iA0A);
        J9D j9d = new J9D();
        j9d.A00 = i;
        j9d.A01 = c36974HgO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j9d;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KKR) {
                KKR kkr = (KKR) obj;
                if (this.A00 != kkr.A00 || this.A01 != kkr.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = C18N.A06(this.A00);
        Integer num = this.A01;
        return iA06 + C18Q.A03(num, A00(num));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CdsSpinnerVariant(color=");
        sbA0k.append(this.A00);
        sbA0k.append(", size=");
        Integer num = this.A01;
        return AbstractC22360AkL.A0t(num != null ? A00(num) : StrictModeDI.empty, sbA0k);
    }
}
