package p000X;

/* renamed from: X.8pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186248pg extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f404$t;
    public final boolean A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186248pg(int i) {
        this(false, 5);
        this.f404$t = i;
        this.f404$t = 5;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f404$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i = 4;
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i = 5;
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i = 6;
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                i = 7;
                break;
            default:
                return super.equals(obj);
        }
        if (!(obj instanceof C186248pg)) {
            return false;
        }
        C186248pg c186248pg = (C186248pg) obj;
        return c186248pg.f404$t == i && this.A00 == c186248pg.A00;
    }

    public int hashCode() {
        switch (this.f404$t) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return AbstractC56782gY.A02(this.A00);
            default:
                return super.hashCode();
        }
    }

    public C186248pg(boolean z, int i) {
        this.f404$t = i;
        this.A00 = z;
    }
}
