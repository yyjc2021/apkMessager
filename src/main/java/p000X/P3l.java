package p000X;

import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P3l extends QR8 {
    public final Integer A00;
    public final Map A01;

    public P3l(Integer num, Map map) {
        C24750yX.A0G(num, 1);
        Integer num2 = C0RG.A04;
        Integer num3 = C0RG.A0C;
        List listA07 = C24750yX.A07(PeC.A03);
        C51806P3n c51806P3n = C51806P3n.A00;
        this.A04 = "ui_update";
        this.A02 = num2;
        this.A03 = num3;
        super.A01 = num;
        super.A00 = c51806P3n;
        this.A05 = listA07;
        this.A06 = map;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = num;
        this.A01 = map;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P3l) {
                P3l p3l = (P3l) obj;
                if (this.A00 != p3l.A00 || !C24750yX.areEqual(this.A01, p3l.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        return C18N.A07(this.A01, C18Q.A03(num, QT0.A01(num)) * 31);
    }
}
