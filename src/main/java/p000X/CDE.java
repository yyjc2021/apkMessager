package p000X;

/* loaded from: classes6.dex */
public final class CDE extends QR8 {
    public final Integer A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CDE(Integer num) {
        super(null, C0RG.A05, C0RG.A0C, num, "no_wifi_promote_mobile_data_usage", null, null, 112);
        C24750yX.A0G(num, 1);
        this.A00 = num;
    }

    @Override // p000X.QR8
    public Integer A01() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CDE) && this.A00 == ((CDE) obj).A00);
    }

    public int hashCode() {
        return QT0.A00(this.A00);
    }
}
