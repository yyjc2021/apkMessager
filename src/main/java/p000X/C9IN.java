package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.9IN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9IN extends C0JW implements InterfaceC118405he {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final EnumC198379Ys A04;
    public final String A05;
    public final List A06;
    public final boolean A07;

    @NeverInline
    public C9IN(EnumC198379Ys enumC198379Ys, String str, List list, int i, int i2, long j, long j2, boolean z) {
        C24750yX.A0G(list, 7);
        this.A02 = j;
        this.A03 = j2;
        this.A05 = str;
        this.A01 = i;
        this.A00 = i2;
        this.A04 = enumC198379Ys;
        this.A06 = list;
        this.A07 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9IN) {
                C9IN c9in = (C9IN) obj;
                if (this.A02 != c9in.A02 || this.A03 != c9in.A03 || !C24750yX.areEqual(this.A05, c9in.A05) || this.A01 != c9in.A01 || this.A00 != c9in.A00 || this.A04 != c9in.A04 || !C24750yX.areEqual(this.A06, c9in.A06) || this.A07 != c9in.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A02;
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A04, (((AnonymousClass001.A04(this.A05, AnonymousClass002.A01(this.A03, ((int) (j ^ (j >>> 32))) * 31)) + this.A01) * 31) + this.A00) * 31)), this.A07);
    }
}
