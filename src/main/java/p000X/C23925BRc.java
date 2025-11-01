package p000X;

/* renamed from: X.BRc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23925BRc extends C0JW {

    /* renamed from: $t */
    public final int f1059$t = 0;
    public final Object A00;

    public C23925BRc(ECD ecd) {
        this.A00 = ecd;
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f1059$t != 0) {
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
        if (!(obj instanceof C23925BRc)) {
            return false;
        }
        C23925BRc c23925BRc = (C23925BRc) obj;
        return c23925BRc.f1059$t == i && C24750yX.areEqual(this.A00, c23925BRc.A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C23925BRc(InterfaceC44165Ks9 interfaceC44165Ks9) {
        C24750yX.A0G(interfaceC44165Ks9, 1);
        this.A00 = interfaceC44165Ks9;
    }
}
