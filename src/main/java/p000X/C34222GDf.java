package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.GDf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34222GDf {
    public final int A00;
    public final int A01;
    public final FN5 A02;
    public final ImmutableList A03;
    public final Integer A04;
    public final boolean A05;
    public final boolean A06;

    public C34222GDf(FN5 fn5, ImmutableList immutableList, Integer num, int i, int i2, boolean z, boolean z2) {
        this.A05 = z;
        this.A06 = z2;
        this.A04 = num;
        this.A00 = i;
        this.A01 = i2;
        this.A03 = immutableList;
        this.A02 = fn5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C34222GDf) {
                C34222GDf c34222GDf = (C34222GDf) obj;
                if (this.A05 != c34222GDf.A05 || this.A06 != c34222GDf.A06 || !C24750yX.areEqual(this.A04, c34222GDf.A04) || this.A00 != c34222GDf.A00 || this.A01 != c34222GDf.A01 || !C24750yX.areEqual(this.A03, c34222GDf.A03) || this.A02 != c34222GDf.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A03, (((C2N6.A04(this.A04, C2N6.A02(C2N6.A05(this.A05), this.A06)) * 31) + this.A00) * 31) + this.A01);
        return (iA04 * 31) + AbstractC165647oU.A08(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NullStateInput{dedupRecentsAndSuggested=");
        sbA0k.append(this.A05);
        sbA0k.append(", excludeRestrictedContacts=");
        sbA0k.append(this.A06);
        sbA0k.append(", maxAiBots=");
        sbA0k.append(this.A04);
        sbA0k.append(", maxRecentSearches=");
        sbA0k.append(this.A00);
        sbA0k.append(", maxSuggestions=");
        sbA0k.append(this.A01);
        sbA0k.append(", selectedUsersFbIds=");
        sbA0k.append(this.A03);
        sbA0k.append(", tabType=");
        return AbstractC165637oT.A0v(this.A02, sbA0k);
    }
}
