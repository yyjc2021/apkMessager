package p000X;

import com.google.common.collect.ImmutableMultimap;

/* renamed from: X.6EP */
/* loaded from: classes4.dex */
public final class C6EP implements InterfaceC118405he {
    public final ImmutableMultimap A00;
    public final Long A01;
    public final boolean A02;

    public C6EP(ImmutableMultimap immutableMultimap, Long l, boolean z) {
        this.A02 = z;
        if (immutableMultimap == null) {
            C2N6.A07(immutableMultimap, "reactions");
            throw C0RU.createAndThrow();
        }
        this.A00 = immutableMultimap;
        this.A01 = l;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6EP) {
                C6EP c6ep = (C6EP) obj;
                if (this.A02 != c6ep.A02 || !C24750yX.areEqual(this.A00, c6ep.A00) || !C24750yX.areEqual(this.A01, c6ep.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A00, (this.A02 ? 1231 : 1237) + 31));
    }
}
