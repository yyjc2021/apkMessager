package p000X;

/* renamed from: X.9IB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9IB extends C0JW implements InterfaceC1519178w, InterfaceC22343Ak4, InterfaceC22344Ak5 {

    /* renamed from: $t */
    public final int f678$t;
    public final int A00;
    public final Object A01;

    /* JADX WARN: Illegal instructions before constructor call */
    public C9IB(int i) {
        int i2;
        this.f678$t = i;
        switch (i) {
            case 2:
                i2 = 2;
                break;
            case 7:
                i2 = 7;
                break;
            case 9:
                i2 = 9;
                break;
            default:
                i2 = 10;
                break;
        }
        this(0, 3, i2);
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C9IB) && ((C9IB) obj).f678$t == i;
    }

    @Override // p000X.InterfaceC1519178w
    public C6FS AX7() {
        return (C6FS) this.A01;
    }

    @Override // p000X.InterfaceC1519178w
    public /* synthetic */ int BAW() {
        return ((C6FS) this.A01).requiredCapability;
    }

    @Override // p000X.InterfaceC22343Ak4
    public int BId() {
        return this.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0065 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        switch (this.f678$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (A00(i, obj)) {
                    return false;
                }
                C9IB c9ib = (C9IB) obj;
                return this.A00 == c9ib.A00 && this.A01 == c9ib.A01;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (A00(i, obj)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i2 = 2;
                if (A00(i2, obj)) {
                    return false;
                }
                C9IB c9ib2 = (C9IB) obj;
                return this.A01 == c9ib2.A01 && this.A00 == c9ib2.A00;
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (A00(i, obj)) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i = 4;
                if (A00(i, obj)) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i = 5;
                if (A00(i, obj)) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i = 6;
                if (A00(i, obj)) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                i2 = 7;
                if (A00(i2, obj)) {
                }
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                i2 = 8;
                if (A00(i2, obj)) {
                }
                break;
            case 9:
                if (this == obj) {
                    return true;
                }
                i2 = 9;
                if (A00(i2, obj)) {
                }
                break;
            case 10:
                if (this == obj) {
                    return true;
                }
                i2 = 10;
                if (A00(i2, obj)) {
                }
                break;
            case 11:
                if (this == obj) {
                    return true;
                }
                i2 = 11;
                if (A00(i2, obj)) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA06;
        int iHashCode;
        switch (this.f678$t) {
            case 0:
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
                iA06 = this.A00 * 31;
                iHashCode = this.A01.hashCode();
                break;
            case 2:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                iA06 = C18N.A06(this.A01);
                iHashCode = this.A00;
                break;
            default:
                return super.hashCode();
        }
        return iA06 + iHashCode;
    }

    public C9IB(int i, int i2, int i3) {
        C6FS c6fs;
        int i4;
        this.f678$t = i3;
        switch (i3) {
            case 2:
                c6fs = C6FS.A19;
                i = (i2 & 2) != 0 ? 2132023200 : i;
                i4 = 2;
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            default:
                c6fs = C6FS.A1y;
                i4 = 11;
                break;
            case 7:
                c6fs = C6FS.A15;
                i = (i2 & 2) != 0 ? 2132024526 : i;
                i4 = 7;
                break;
            case 8:
                c6fs = C6FS.A13;
                i4 = 8;
                break;
            case 9:
                c6fs = C6FS.A1A;
                i = (i2 & 2) != 0 ? 2132023200 : i;
                i4 = 9;
                break;
            case 10:
                c6fs = C6FS.A1B;
                i = (i2 & 2) != 0 ? 2132023200 : i;
                i4 = 10;
                break;
        }
        this.f678$t = i4;
        this.A01 = c6fs;
        this.A00 = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C9IB(int i, int i2) {
        C6FS c6fs;
        int i3;
        this.f678$t = i2;
        if (i2 != 0) {
            c6fs = C6FS.A1E;
            i3 = 1;
        } else {
            c6fs = C6FS.A29;
            i3 = 0;
        }
        this(c6fs, i, i3);
    }

    public C9IB(C6FS c6fs, int i, int i2) {
        this.f678$t = i2;
        this.A00 = i;
        this.A01 = c6fs;
    }
}
