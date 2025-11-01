package p000X;

/* renamed from: X.9IA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9IA extends C0JW implements InterfaceC1519178w, InterfaceC22343Ak4, InterfaceC22344Ak5 {

    /* renamed from: $t */
    public final int f677$t;
    public final int A00;
    public final Object A01;
    public final String A02;

    public C9IA(String str, int i, int i2) {
        C6FS c6fs;
        int i3;
        this.f677$t = i2;
        if (i2 != 0) {
            c6fs = C6FS.A24;
            i3 = 1;
        } else {
            c6fs = C6FS.A0g;
            i3 = 0;
        }
        this.f677$t = i3;
        this.A02 = str;
        this.A00 = i;
        this.A01 = c6fs;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C9IA) && ((C9IA) obj).f677$t == i;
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        C9IA c9ia;
        switch (this.f677$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (A00(i, obj)) {
                    return false;
                }
                c9ia = (C9IA) obj;
                if (!C24750yX.areEqual(this.A02, c9ia.A02) || this.A00 != c9ia.A00) {
                    return false;
                }
                return this.A01 != c9ia.A01;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (A00(i, obj)) {
                }
                break;
            default:
                if (this == obj) {
                    return true;
                }
                if (!A00(2, obj)) {
                    return false;
                }
                c9ia = (C9IA) obj;
                if (this.A00 != c9ia.A00 || !C24750yX.areEqual(this.A02, c9ia.A02)) {
                    return false;
                }
                if (this.A01 != c9ia.A01) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA03;
        int iHashCode;
        if (2 - this.f677$t != 0) {
            iA03 = AbstractC93734aB.A03(this.A02);
            iHashCode = this.A00;
        } else {
            iA03 = this.A00 * 31;
            iHashCode = this.A02.hashCode();
        }
        return C18N.A07(this.A01, (iA03 + iHashCode) * 31);
    }

    public C9IA(String str, int i) {
        this.f677$t = 2;
        C6FS c6fs = C6FS.A1E;
        this.f677$t = 2;
        this.A00 = i;
        this.A02 = str;
        this.A01 = c6fs;
    }
}
