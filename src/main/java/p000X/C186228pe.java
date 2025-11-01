package p000X;

/* renamed from: X.8pe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186228pe extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f402$t;
    public final int A00;

    public C186228pe(int i, int i2) {
        this.f402$t = i2;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f402$t) {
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
            default:
                if (this == obj) {
                    return true;
                }
                i = 2;
                break;
        }
        if (!(obj instanceof C186228pe)) {
            return false;
        }
        C186228pe c186228pe = (C186228pe) obj;
        return c186228pe.f402$t == i && this.A00 == c186228pe.A00;
    }

    public int hashCode() {
        return this.A00;
    }
}
