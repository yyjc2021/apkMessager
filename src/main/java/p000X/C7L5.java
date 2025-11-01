package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.7L5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7L5 extends AbstractC40273J7s {
    public InterfaceC162337iZ A00;
    public ImmutableList A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;

    @Override // p000X.AbstractC40273J7s
    public Integer A00() {
        return this.A03;
    }

    @Override // p000X.AbstractC40273J7s
    public String A01() {
        return this.A08;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7L5) {
                C7L5 c7l5 = (C7L5) obj;
                if (!C24750yX.areEqual(this.A08, c7l5.A08) || !C24750yX.areEqual(this.A07, c7l5.A07) || this.A03 != c7l5.A03 || !C24750yX.areEqual(this.A01, c7l5.A01) || !C24750yX.areEqual(this.A05, c7l5.A05) || !C24750yX.areEqual(this.A06, c7l5.A06) || this.A04 != c7l5.A04 || this.A09 != c7l5.A09 || !C24750yX.areEqual(this.A02, c7l5.A02) || !C24750yX.areEqual(this.A00, c7l5.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A05, AnonymousClass002.A03(this.A01, (((AbstractC93734aB.A03(this.A08) + C18P.A05(this.A07)) * 31) + AbstractC157317Zn.A00(this.A03)) * 31)));
        Integer num = this.A04;
        return ((AbstractC56782gY.A01((iA04 + C18Q.A03(num, AbstractC133786Qd.A01(num))) * 31, this.A09) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A00);
    }
}
