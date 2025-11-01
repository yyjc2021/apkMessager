package p000X;

/* renamed from: X.SHf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56548SHf extends C0JW implements InterfaceC60065U6a {

    /* renamed from: $t */
    public final int f3322$t;
    public final int A00;
    public final boolean A01;

    public C56548SHf(boolean z, int i) {
        int i2;
        this.f3322$t = i;
        this.A01 = z;
        switch (i) {
            case 0:
                i2 = 1;
                break;
            case 1:
                i2 = 3;
                break;
            default:
                i2 = 2;
                break;
        }
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f3322$t) {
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
        if (!(obj instanceof C56548SHf)) {
            return false;
        }
        C56548SHf c56548SHf = (C56548SHf) obj;
        return c56548SHf.f3322$t == i && this.A01 == c56548SHf.A01;
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A01);
    }
}
