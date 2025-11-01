package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class BW6 extends C0JW implements EB4 {
    public final C1GB A00;
    public final BT7 A01;
    public final BT7 A02;
    public final AbstractC26053CPw A03;
    public final CharSequence A04;
    public final CharSequence A05;
    public final List A06;
    public final CharSequence A07;
    public final Integer A08;
    public final Integer A09;
    public final boolean A0A;
    public final boolean A0B;

    public BW6(C1GB c1gb, BT7 bt7, BT7 bt72, AbstractC26053CPw abstractC26053CPw, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Integer num, Integer num2, List list, boolean z, boolean z2) {
        this.A07 = charSequence;
        this.A03 = abstractC26053CPw;
        this.A05 = charSequence2;
        this.A00 = c1gb;
        this.A06 = list;
        this.A01 = bt7;
        this.A04 = charSequence3;
        this.A08 = num;
        this.A09 = num2;
        this.A0B = z;
        this.A0A = z2;
        this.A02 = bt72;
        if (charSequence2 == null && c1gb == null && list == null) {
            throw AnonymousClass001.A0P("Must supply one of the following: subtitle, customContent, or items");
        }
        if (charSequence3 != null && bt7 == null) {
            throw AnonymousClass001.A0P("You can not use a footer without a button config");
        }
    }

    @Override // p000X.EB4
    public BT7 Acn() {
        return this.A01;
    }

    @Override // p000X.EB4
    public boolean AmJ() {
        return this.A0A;
    }

    @Override // p000X.EB4
    public boolean AmK() {
        return this.A0B;
    }

    @Override // p000X.EB4
    public CharSequence ApJ() {
        return this.A04;
    }

    @Override // p000X.EB4
    public AbstractC26053CPw AsM() {
        return this.A03;
    }

    @Override // p000X.EB4
    public Integer B42() {
        return this.A08;
    }

    @Override // p000X.EB4
    public Integer B43() {
        return this.A09;
    }

    @Override // p000X.EB4
    public CharSequence BGn() {
        return this.A05;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BW6) {
                BW6 bw6 = (BW6) obj;
                if (!C24750yX.areEqual(this.A07, bw6.A07) || !C24750yX.areEqual(this.A03, bw6.A03) || !C24750yX.areEqual(this.A05, bw6.A05) || !C24750yX.areEqual(this.A00, bw6.A00) || !C24750yX.areEqual(this.A06, bw6.A06) || !C24750yX.areEqual(this.A01, bw6.A01) || !C24750yX.areEqual(this.A04, bw6.A04) || !C24750yX.areEqual(this.A08, bw6.A08) || !C24750yX.areEqual(this.A09, bw6.A09) || this.A0B != bw6.A0B || this.A0A != bw6.A0A || !C24750yX.areEqual(this.A02, bw6.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.EB4
    public List getItems() {
        return this.A06;
    }

    @Override // p000X.EB4
    public CharSequence getTitle() {
        return this.A07;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC56782gY.A01(((((((((((((((((AnonymousClass001.A00(this.A07) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A09)) * 31, this.A0B), this.A0A) + AbstractC93734aB.A02(this.A02);
    }

    public BW6() {
        this(null, null, null, null, null, null, null, null, null, null, true, true);
        throw C0RU.createAndThrow();
    }
}
