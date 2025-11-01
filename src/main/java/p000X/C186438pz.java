package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8pz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186438pz extends C0JW {

    /* renamed from: $t */
    public final int f423$t;
    public final String A00;
    public final String A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186438pz(int i) {
        this(null, null, 1);
        this.f423$t = i;
        this.f423$t = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        String str;
        String str2;
        switch (this.f423$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (obj instanceof C186438pz) {
                    return false;
                }
                C186438pz c186438pz = (C186438pz) obj;
                if (c186438pz.f423$t != i || !C24750yX.areEqual(this.A01, c186438pz.A01)) {
                    return false;
                }
                str = this.A00;
                str2 = c186438pz.A00;
                return !C24750yX.areEqual(str, str2);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C186438pz)) {
                    return false;
                }
                C186438pz c186438pz2 = (C186438pz) obj;
                if (c186438pz2.f423$t != 1 || !C24750yX.areEqual(this.A00, c186438pz2.A00)) {
                    return false;
                }
                str = this.A01;
                str2 = c186438pz2.A01;
                if (!C24750yX.areEqual(str, str2)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                if (obj instanceof C186438pz) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.f423$t) {
            case 0:
            case 2:
                return AbstractC93734aB.A05(this.A00, AbstractC93734aB.A03(this.A01));
            case 1:
                String str = this.A00;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.A01;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    @NeverInline
    public C186438pz(String str, String str2, int i) {
        this.f423$t = i;
        switch (i) {
            case 0:
            case 2:
                C18P.A1I(str, str2);
                this.A01 = str;
                this.A00 = str2;
                break;
            case 1:
            default:
                this.A00 = str;
                this.A01 = str2;
                break;
        }
    }
}
