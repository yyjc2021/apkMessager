package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class BW5 extends C0JW implements EB4 {
    public final BT7 A00;
    public final AbstractC26053CPw A01;
    public final CharSequence A02;
    public final CharSequence A03;
    public final CharSequence A04;
    public final List A05;
    public final boolean A06;
    public final boolean A07;

    public BW5(BT7 bt7, AbstractC26053CPw abstractC26053CPw, CharSequence charSequence, CharSequence charSequence2, String str, List list, boolean z, boolean z2) {
        this.A04 = str;
        this.A01 = abstractC26053CPw;
        this.A03 = charSequence;
        this.A05 = list;
        this.A00 = bt7;
        this.A02 = charSequence2;
        this.A07 = z;
        this.A06 = z2;
        if (list != null && list.size() > 3) {
            throw AnonymousClass001.A0P("No more than 3 items should be passed in, reach out to the on call if you have a special use case. ");
        }
        if (this.A05 == null && this.A03 == null) {
            throw AnonymousClass001.A0P("Need to pass in either a subtitle or list");
        }
    }

    public static BW5 A00(BT7 bt7, AbstractC26053CPw abstractC26053CPw, String str, List list) {
        return new BW5(bt7, abstractC26053CPw, null, null, str, list, true, true);
    }

    @Override // p000X.EB4
    public BT7 Acn() {
        return this.A00;
    }

    @Override // p000X.EB4
    public boolean AmJ() {
        return this.A06;
    }

    @Override // p000X.EB4
    public boolean AmK() {
        return this.A07;
    }

    @Override // p000X.EB4
    public CharSequence ApJ() {
        return this.A02;
    }

    @Override // p000X.EB4
    public AbstractC26053CPw AsM() {
        return this.A01;
    }

    @Override // p000X.EB4
    public Integer B42() {
        return null;
    }

    @Override // p000X.EB4
    public Integer B43() {
        return null;
    }

    @Override // p000X.EB4
    public CharSequence BGn() {
        return this.A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BW5) {
                BW5 bw5 = (BW5) obj;
                if (!C24750yX.areEqual(this.A04, bw5.A04) || !C24750yX.areEqual(this.A01, bw5.A01) || !C24750yX.areEqual(this.A03, bw5.A03) || !C24750yX.areEqual(this.A05, bw5.A05) || !C24750yX.areEqual(this.A00, bw5.A00) || !C24750yX.areEqual(this.A02, bw5.A02) || this.A07 != bw5.A07 || this.A06 != bw5.A06) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.EB4
    public List getItems() {
        return this.A05;
    }

    @Override // p000X.EB4
    public CharSequence getTitle() {
        return this.A04;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC56782gY.A01(((((((((((AnonymousClass001.A00(this.A04) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A02)) * 31 * 31 * 31, this.A07), this.A06);
    }
}
