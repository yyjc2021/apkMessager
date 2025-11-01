package p000X;

/* renamed from: X.8cm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C179818cm extends C0JW {
    public EnumC168497uK A00;
    public EnumC198269Yh A01;
    public boolean A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C179818cm) {
                C179818cm c179818cm = (C179818cm) obj;
                if (this.A03 != c179818cm.A03 || this.A01 != c179818cm.A01 || this.A02 != c179818cm.A02 || this.A00 != c179818cm.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, (AbstractC93734aB.A06(this.A03) + AbstractC56782gY.A00()) * 31), this.A02) + AnonymousClass001.A00(this.A00);
    }
}
