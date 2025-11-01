package p000X;

/* renamed from: X.9ID, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9ID extends C0JW implements InterfaceC1519178w, AnonymousClass859, InterfaceC22344Ak5 {

    /* renamed from: $t */
    public final int f680$t;
    public final Object A00;
    public final String A01;

    public C9ID(String str) {
        this.f680$t = 0;
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = C6FS.A05;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C9ID) && ((C9ID) obj).f680$t == i;
    }

    @Override // p000X.InterfaceC1519178w
    public C6FS AX7() {
        return (C6FS) this.A00;
    }

    @Override // p000X.InterfaceC1519178w
    public /* synthetic */ int BAW() {
        return ((C6FS) this.A00).requiredCapability;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        C9ID c9id;
        int i;
        int i2;
        switch (this.f680$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!A00(0, obj)) {
                    return false;
                }
                c9id = (C9ID) obj;
                return !C24750yX.areEqual(this.A01, c9id.A01);
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (A00(i, obj)) {
                    return false;
                }
                c9id = (C9ID) obj;
                if (this.A00 != c9id.A00) {
                    return false;
                }
                if (!C24750yX.areEqual(this.A01, c9id.A01)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                if (A00(i, obj)) {
                }
                break;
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
                i2 = 5;
                if (A00(i2, obj)) {
                    return false;
                }
                C9ID c9id2 = (C9ID) obj;
                return C24750yX.areEqual(this.A01, c9id2.A01) && this.A00 == c9id2.A00;
            case 6:
                if (this == obj) {
                    return true;
                }
                i2 = 6;
                if (A00(i2, obj)) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                i = 7;
                if (A00(i, obj)) {
                }
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                i = 8;
                if (A00(i, obj)) {
                }
                break;
            case 9:
                if (this == obj) {
                    return true;
                }
                i = 9;
                if (A00(i, obj)) {
                }
                break;
            default:
                if (this == obj) {
                    return true;
                }
                i = 10;
                if (A00(i, obj)) {
                }
                break;
        }
    }

    @Override // p000X.AnonymousClass859
    public /* bridge */ /* synthetic */ CharSequence getText() {
        return this.A01;
    }

    public int hashCode() {
        int iA03;
        int iHashCode;
        switch (this.f680$t) {
            case 0:
                return this.A01.hashCode();
            case 1:
            case 2:
            case 3:
            case 4:
            default:
                iA03 = C18N.A06(this.A00);
                iHashCode = this.A01.hashCode();
                break;
            case 5:
            case 6:
                iA03 = AbstractC93734aB.A03(this.A01);
                iHashCode = this.A00.hashCode();
                break;
        }
        return iA03 + iHashCode;
    }

    public C9ID(C6FS c6fs, String str, int i) {
        this.f680$t = i;
        this.A00 = c6fs;
        this.A01 = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C9ID(String str, int i) {
        C6FS c6fs;
        int i2;
        this.f680$t = i;
        if (5 - i != 0) {
            c6fs = C6FS.A1D;
            i2 = 6;
        } else {
            c6fs = C6FS.A29;
            i2 = 5;
        }
        this(str, c6fs, i2);
    }

    public C9ID(String str, C6FS c6fs, int i) {
        this.f680$t = i;
        this.A01 = str;
        this.A00 = c6fs;
    }
}
