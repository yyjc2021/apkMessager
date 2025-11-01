package p000X;

import android.content.Context;
import com.facebook.secure.strictmodedi.StrictModeDI;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KKT implements L6Z {
    public Integer A00;
    public Integer A01;

    @Override // p000X.InterfaceC44386Kvp
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        S2E s2e;
        Integer num;
        int i;
        int i2;
        boolean zA0Q = C24750yX.A0Q(0, context, interfaceC44222Kt4);
        int iIntValue = this.A00.intValue();
        if (iIntValue == 0) {
            s2e = S2E.A2G;
        } else {
            if (iIntValue != zA0Q) {
                throw C18N.A16();
            }
            s2e = S2E.A0O;
        }
        int iIntValue2 = this.A01.intValue();
        if (iIntValue2 == zA0Q) {
            num = C0RG.A1G;
        } else {
            if (iIntValue2 != 0) {
                throw C18N.A16();
            }
            num = C0RG.A15;
        }
        C42756KKd c42756KKd = new C42756KKd(s2e, num);
        Integer num2 = C0RG.A00;
        int iIntValue3 = this.A01.intValue();
        if (iIntValue3 == zA0Q) {
            i = 32;
        } else {
            if (iIntValue3 != 0) {
                throw C18N.A16();
            }
            i = 36;
        }
        C39393IoJ c39393IoJ = C39393IoJ.A00;
        if (iIntValue3 == zA0Q) {
            i2 = 6;
        } else {
            if (iIntValue3 != 0) {
                throw C18N.A16();
            }
            i2 = 4;
        }
        Integer num3 = C0RG.A01;
        KKZ kkz = new KKZ(num2, num3, num3);
        int iIntValue4 = this.A01.intValue();
        if (iIntValue4 != zA0Q) {
            if (iIntValue4 != 0) {
                throw C18N.A16();
            }
            num3 = C0RG.A0C;
        }
        C24750yX.A0G(num3, 2);
        KKR kkr = new KKR();
        kkr.A00 = s2e;
        kkr.A01 = num3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C40967JZw(kkr, c39393IoJ, kkz, c42756KKd, 6, 8, null, null, num2, null, null, 0.5f, i, 0, 0, 16, 16, i2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KKT) {
                KKT kkt = (KKT) obj;
                if (this.A00 != kkt.A00 || this.A01 != kkt.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iIntValue = this.A00.intValue();
        int iA04 = AbstractC22353AkE.A04(1 != iIntValue ? "DEFAULT" : "EMPHASIZED", iIntValue) * 31;
        int iIntValue2 = this.A01.intValue();
        return iA04 + AbstractC22353AkE.A04(1 != iIntValue2 ? "LARGE" : "MEDIUM", iIntValue2);
    }

    public String toString() {
        Integer num = this.A00;
        String str = num != null ? 1 - num.intValue() != 0 ? "DEFAULT" : "EMPHASIZED" : StrictModeDI.empty;
        Integer num2 = this.A01;
        return AbstractC36439HSu.A0s("CdsTextButtonVariant(color=", str, ", size=", num2 != null ? 1 - num2.intValue() != 0 ? "LARGE" : "MEDIUM" : StrictModeDI.empty);
    }
}
