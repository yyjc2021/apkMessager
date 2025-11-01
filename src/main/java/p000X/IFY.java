package p000X;

/* loaded from: classes8.dex */
public final class IFY extends C0JW implements InterfaceC44222Kt4 {

    /* renamed from: $t */
    public final int f2249$t = 1;
    public final Object A00;
    public final boolean A01;

    public IFY(EnumC36988Hgc enumC36988Hgc, boolean z) {
        C24750yX.A0G(enumC36988Hgc, 1);
        this.A00 = enumC36988Hgc;
        this.A01 = z;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof IFY) && ((IFY) obj).f2249$t == i;
    }

    @Override // p000X.InterfaceC44222Kt4
    public boolean BWM() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f2249$t != 0) {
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
        if (!A00(i, obj)) {
            return false;
        }
        IFY ify = (IFY) obj;
        return this.A00 == ify.A00 && this.A01 == ify.A01;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A06(this.A00), this.A01);
    }

    public IFY(EnumC84963xC enumC84963xC) {
        C24750yX.A0G(enumC84963xC, 1);
        this.A00 = enumC84963xC;
        this.A01 = false;
    }
}
