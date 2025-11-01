package p000X;

import java.util.Map;

/* loaded from: classes6.dex */
public final class CDF extends QR8 {
    public final Integer A00;
    public final Map A01;

    /* JADX WARN: Illegal instructions before constructor call */
    public CDF(Integer num, Map map) {
        C24750yX.A0G(num, 1);
        Integer num2 = C0RG.A00;
        super(null, num2, num2, num, "install_button_clicked", null, map, 48);
        this.A00 = num;
        this.A01 = map;
    }

    @Override // p000X.QR8
    public Integer A01() {
        return this.A00;
    }

    @Override // p000X.QR8
    public Map A02() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CDF) {
                CDF cdf = (CDF) obj;
                if (this.A00 != cdf.A00 || !C24750yX.areEqual(this.A01, cdf.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, QT0.A00(this.A00) * 31);
    }
}
