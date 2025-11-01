package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes6.dex */
public final class BSk extends C0JW {

    /* renamed from: $t */
    public final int f1082$t;
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BSk(int i) {
        this(4, false, false, true);
        this.f1082$t = i;
        switch (i) {
            case 0:
                this.f1082$t = 0;
                this(0, false, false, false);
                break;
            case 1:
                this.f1082$t = 1;
                this(1, false, false, false);
                break;
            default:
                this.f1082$t = 4;
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        BSk bSk;
        int i2;
        boolean z;
        boolean z2;
        switch (this.f1082$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i2 = 0;
                if (!(obj instanceof BSk)) {
                    return false;
                }
                bSk = (BSk) obj;
                if (bSk.f1082$t != i2 || this.A00 != bSk.A00) {
                    return false;
                }
                if (this.A02 == bSk.A02) {
                    return false;
                }
                z = this.A01;
                z2 = bSk.A01;
                return z == z2;
            case 1:
                if (this == obj) {
                    return true;
                }
                i2 = 1;
                if (!(obj instanceof BSk)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSk)) {
                    return false;
                }
                bSk = (BSk) obj;
                if (bSk.f1082$t != 2) {
                    return false;
                }
                if (this.A02 == bSk.A02) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (obj instanceof BSk) {
                    return false;
                }
                BSk bSk2 = (BSk) obj;
                if (bSk2.f1082$t != i || this.A00 != bSk2.A00 || this.A01 != bSk2.A01) {
                    return false;
                }
                z = this.A02;
                z2 = bSk2.A02;
                if (z == z2) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSk)) {
                    return false;
                }
                BSk bSk3 = (BSk) obj;
                if (bSk3.f1082$t != 4 || this.A02 != bSk3.A02 || this.A01 != bSk3.A01) {
                    return false;
                }
                z = this.A00;
                z2 = bSk3.A00;
                if (z == z2) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i2 = 5;
                if (!(obj instanceof BSk)) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i = 6;
                if (obj instanceof BSk) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA01;
        boolean z;
        int iA02;
        switch (this.f1082$t) {
            case 0:
            case 1:
            case 5:
                iA02 = AbstractC93734aB.A00(AbstractC93734aB.A06(this.A00), this.A02);
                iA01 = iA02 * 31;
                z = this.A01;
                return AbstractC93734aB.A00(iA01, z);
            case 2:
                iA02 = AbstractC56782gY.A02(this.A02);
                iA01 = iA02 * 31;
                z = this.A01;
                return AbstractC93734aB.A00(iA01, z);
            case 3:
            case 6:
                iA01 = AbstractC56782gY.A01(AbstractC93734aB.A06(this.A00), this.A01);
                z = this.A02;
                return AbstractC93734aB.A00(iA01, z);
            case 4:
                iA01 = AbstractC56782gY.A01(AbstractC93734aB.A06(this.A02), this.A01);
                z = this.A00;
                return AbstractC93734aB.A00(iA01, z);
            default:
                return super.hashCode();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x000f  */
    @NeverInline
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BSk(boolean z, boolean z2) {
        boolean z3;
        this.f1082$t = 2;
        this.A02 = z;
        this.A01 = z2;
        if (!z) {
            z3 = z2;
        }
        this.A00 = z3;
    }

    public BSk(int i, boolean z, boolean z2, boolean z3) {
        this.f1082$t = i;
        switch (i) {
            case 0:
            case 1:
            case 5:
                this.A00 = z;
                this.A02 = z2;
                this.A01 = z3;
                break;
            case 2:
            case 4:
            default:
                this.A02 = z;
                this.A01 = z2;
                this.A00 = z3;
                break;
            case 3:
            case 6:
                this.A00 = z;
                this.A01 = z2;
                this.A02 = z3;
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BSk(DefaultConstructorMarker defaultConstructorMarker, int i, int i2, boolean z, boolean z2, boolean z3) {
        boolean z4;
        int i3;
        this.f1082$t = i2;
        if (i2 != 0) {
            z4 = true;
            i3 = 4;
        } else {
            z4 = false;
            i3 = 0;
        }
        this(i3, false, false, z4);
    }
}
