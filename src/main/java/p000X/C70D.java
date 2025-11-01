package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.70D, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70D implements InterfaceC21900AcK {
    public final int A00;
    public final ImmutableList A01;
    public final ImmutableList A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    public C70D(ImmutableList immutableList, ImmutableList immutableList2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        if (immutableList != null) {
            this.A01 = immutableList;
            this.A03 = z;
            this.A04 = z2;
            this.A05 = z3;
            this.A06 = z4;
            this.A00 = i;
            if (immutableList2 != null) {
                this.A02 = immutableList2;
                return;
            }
            C2N6.A07(immutableList2, "topEmojiList");
        } else {
            C2N6.A07(immutableList, "emojiSets");
        }
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70D) {
                C70D c70d = (C70D) obj;
                if (!C24750yX.areEqual(this.A01, c70d.A01) || this.A03 != c70d.A03 || this.A04 != c70d.A04 || this.A05 != c70d.A05 || this.A06 != c70d.A06 || this.A00 != c70d.A00 || !C24750yX.areEqual(this.A02, c70d.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, (C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A03(this.A01), this.A03), this.A04), this.A05), this.A06) * 31) + this.A00);
    }
}
