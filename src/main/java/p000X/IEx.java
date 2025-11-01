package p000X;

/* loaded from: classes8.dex */
public final class IEx extends C0JW {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public AbstractC36968HgI A06;
    public EnumC44251wz A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IEx) {
                IEx iEx = (IEx) obj;
                if (this.A0A != iEx.A0A || this.A07 != iEx.A07 || !C24750yX.areEqual(this.A06, iEx.A06) || this.A04 != iEx.A04 || Float.compare(this.A00, iEx.A00) != 0 || this.A08 != iEx.A08 || this.A02 != iEx.A02 || this.A03 != iEx.A03 || this.A0B != iEx.A0B || this.A0C != iEx.A0C || this.A05 != iEx.A05 || this.A01 != iEx.A01 || this.A09 != iEx.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((AbstractC56782gY.A01(AbstractC56782gY.A01((((AbstractC56782gY.A01(C18N.A01((((AnonymousClass002.A03(this.A07, AbstractC93734aB.A06(this.A0A)) + AnonymousClass001.A00(this.A06)) * 31) + this.A04) * 31, this.A00), this.A08) + this.A02) * 31) + this.A03) * 31, this.A0B), this.A0C) + this.A05) * 31) + this.A01) * 31, this.A09);
    }
}
