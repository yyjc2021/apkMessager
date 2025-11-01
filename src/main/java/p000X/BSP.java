package p000X;

import android.graphics.Bitmap;
import com.facebook.orca.R;

/* loaded from: classes6.dex */
public final class BSP extends C0JW {

    /* renamed from: $t */
    public final int f1075$t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final Object A04;

    public BSP(int i) {
        this.f1075$t = 2;
        C08O c08oA1G = AbstractC93734aB.A1G(C23069Awa.class);
        this.f1075$t = 2;
        this.A02 = i;
        this.A03 = R.id._name_removed__res_0x7f0b1821;
        this.A01 = R.id._name_removed__res_0x7f0b0127;
        this.A00 = R.id._name_removed__res_0x7f0b01e1;
        this.A04 = c08oA1G;
    }

    public boolean equals(Object obj) {
        switch (this.f1075$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSP)) {
                    return false;
                }
                BSP bsp = (BSP) obj;
                return bsp.f1075$t == 0 && this.A02 == bsp.A02 && this.A03 == bsp.A03 && this.A00 == bsp.A00 && this.A01 == bsp.A01 && C24750yX.areEqual(this.A04, bsp.A04);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSP)) {
                    return false;
                }
                BSP bsp2 = (BSP) obj;
                return bsp2.f1075$t == 1 && this.A03 == bsp2.A03 && this.A01 == bsp2.A01 && this.A02 == bsp2.A02 && this.A00 == bsp2.A00 && this.A04 == bsp2.A04;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int i;
        String str;
        int iA04;
        switch (this.f1075$t) {
            case 0:
                i = ((((((this.A02 * 31) + this.A03) * 31) + this.A00) * 31) + this.A01) * 31;
                iA04 = this.A04.hashCode();
                break;
            case 1:
                i = ((((((this.A03 * 31) + this.A01) * 31) + this.A02) * 31) + this.A00) * 31;
                int iA01 = AnonymousClass001.A01(this.A04);
                switch (iA01) {
                    case 1:
                        str = "AUDIO";
                        break;
                    case 2:
                        str = "LINK";
                        break;
                    case 3:
                        str = "NONE";
                        break;
                    default:
                        str = "VIDEO";
                        break;
                }
                iA04 = AbstractC22353AkE.A04(str, iA01);
                break;
            default:
                return super.hashCode();
        }
        return i + iA04;
    }

    public BSP(Bitmap bitmap, int i, int i2, int i3, int i4) {
        this.f1075$t = 0;
        this.A02 = i;
        this.A03 = i2;
        this.A00 = i3;
        this.A01 = i4;
        this.A04 = bitmap;
    }

    public BSP(Integer num, int i, int i2, int i3, int i4) {
        this.f1075$t = 1;
        C24750yX.A0G(num, 5);
        this.A03 = i;
        this.A01 = i2;
        this.A02 = i3;
        this.A00 = i4;
        this.A04 = num;
    }
}
