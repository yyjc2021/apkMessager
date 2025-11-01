package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.70H, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70H implements InterfaceC21900AcK {
    public final int A00;
    public final int A01;
    public final ImmutableList A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    /* JADX WARN: Multi-variable type inference failed */
    public C70H(C70G c70g) {
        this.A05 = c70g.A05;
        this.A06 = c70g.A06;
        this.A07 = c70g.A07;
        this.A00 = c70g.A00;
        this.A08 = c70g.A08;
        String str = c70g.A03;
        String str2 = "stickerImpressionId";
        String str3 = str;
        if (str != null) {
            this.A03 = str;
            String str4 = c70g.A04;
            str2 = "stickerRankingId";
            str3 = str4;
            if (str4 != null) {
                this.A04 = str4;
                ImmutableList immutableList = c70g.A02;
                str2 = "stickerTabs";
                str3 = immutableList;
                if (immutableList != 0) {
                    this.A02 = immutableList;
                    this.A01 = c70g.A01;
                    return;
                }
            }
        }
        C2N6.A07(str3, str2);
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70H) {
                C70H c70h = (C70H) obj;
                if (this.A05 != c70h.A05 || this.A06 != c70h.A06 || this.A07 != c70h.A07 || this.A00 != c70h.A00 || this.A08 != c70h.A08 || !C24750yX.areEqual(this.A03, c70h.A03) || !C24750yX.areEqual(this.A04, c70h.A04) || !C24750yX.areEqual(this.A02, c70h.A02) || this.A01 != c70h.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A02, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02((C2N6.A02(C2N6.A02(C2N6.A05(this.A05), this.A06), this.A07) * 31) + this.A00, this.A08)))) * 31) + this.A01;
    }
}
