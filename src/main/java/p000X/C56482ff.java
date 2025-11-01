package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.2ff */
/* loaded from: classes2.dex */
public final class C56482ff implements C46b {
    public final int A00;
    public final int A01;
    public final ImmutableList A02;
    public final boolean A03;
    public final boolean A04;

    public C56482ff(C56472fe c56472fe) {
        this.A03 = c56472fe.A03;
        this.A04 = c56472fe.A04;
        this.A00 = c56472fe.A00;
        ImmutableList immutableList = c56472fe.A02;
        if (immutableList == null) {
            C2N6.A07(immutableList, "trayListItemModels");
            throw C0RU.createAndThrow();
        }
        this.A02 = immutableList;
        this.A01 = c56472fe.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56482ff) {
                C56482ff c56482ff = (C56482ff) obj;
                if (this.A03 != c56482ff.A03 || this.A04 != c56482ff.A04 || this.A00 != c56482ff.A00 || !C24750yX.areEqual(this.A02, c56482ff.A02) || this.A01 != c56482ff.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A02, (C2N6.A02(C2N6.A05(this.A03), this.A04) * 31) + this.A00) * 31) + this.A01;
    }
}
