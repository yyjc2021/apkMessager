package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.5jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C119355jx implements Comparable {
    public final int A00;
    public final C119105jB A01;

    public C119355jx(C119105jB c119105jB, int i) {
        this.A00 = i;
        this.A01 = c119105jB;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C119355jx c119355jx = (C119355jx) obj;
        if (c119355jx == null) {
            return -1;
        }
        return AbstractC119365jy.A00.A01(this.A00, c119355jx.A00).A02(this.A01.A02, c119355jx.A01.A02).A00();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C119355jx)) {
            return false;
        }
        C119355jx c119355jx = (C119355jx) obj;
        return this.A00 == c119355jx.A00 && C24750yX.areEqual(this.A01.A02, c119355jx.A01.A02);
    }

    public int hashCode() {
        return AbstractC93744aC.A03(Integer.valueOf(this.A00), this.A01.A02);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("rank", this.A00);
        stringHelper.add("LazyInterstitialControllerHolder", this.A01);
        return C24750yX.A03(stringHelper);
    }
}
