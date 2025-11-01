package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6Em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C131036Em extends C0JW implements InterfaceC118405he {
    public final BTS A00;
    public final EnumC113145Sj A01;

    @NeverInline
    public C131036Em(BTS bts, EnumC113145Sj enumC113145Sj) {
        C24750yX.A0G(enumC113145Sj, 1);
        this.A01 = enumC113145Sj;
        this.A00 = bts;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C131036Em) {
                C131036Em c131036Em = (C131036Em) obj;
                if (this.A01 != c131036Em.A01 || !C24750yX.areEqual(this.A00, c131036Em.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + AnonymousClass001.A00(this.A00);
    }
}
