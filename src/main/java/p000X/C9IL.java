package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9IL, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9IL extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f682$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C9IL(int i, Object obj, Object obj2) {
        this.f682$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f682$t != 0) {
            if (this == obj) {
                return true;
            }
            i = 1;
        } else {
            if (this == obj) {
                return true;
            }
            i = 0;
        }
        if (!(obj instanceof C9IL)) {
            return false;
        }
        C9IL c9il = (C9IL) obj;
        return c9il.f682$t == i && C24750yX.areEqual(this.A01, c9il.A01) && C24750yX.areEqual(this.A00, c9il.A00);
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A01) * 31) + AbstractC93734aB.A02(this.A00);
    }
}
