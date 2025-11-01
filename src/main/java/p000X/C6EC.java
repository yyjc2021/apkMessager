package p000X;

import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6EC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6EC extends C0JW implements InterfaceC118405he {
    public final int A00;
    public final long A01;
    public final ImmutableList A02;
    public final Long A03;
    public final boolean A04;

    @NeverInline
    public C6EC(ImmutableList immutableList, Long l, int i, long j, boolean z) {
        this.A00 = i;
        this.A04 = z;
        this.A01 = j;
        this.A03 = l;
        this.A02 = immutableList;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6EC) {
                C6EC c6ec = (C6EC) obj;
                if (this.A00 != c6ec.A00 || this.A04 != c6ec.A04 || this.A01 != c6ec.A01 || !C24750yX.areEqual(this.A03, c6ec.A03) || !C24750yX.areEqual(this.A02, c6ec.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = ((this.A00 * 31) + AbstractC56782gY.A02(this.A04)) * 31;
        long j = this.A01;
        int i = (iA02 + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.A03;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        ImmutableList immutableList = this.A02;
        return iHashCode + (immutableList != null ? immutableList.hashCode() : 0);
    }
}
