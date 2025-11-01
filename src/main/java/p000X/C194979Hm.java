package p000X;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.9Hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C194979Hm extends C0JW {

    /* renamed from: $t */
    public final int f673$t;
    public final boolean A00;
    public final boolean A01;

    /* JADX WARN: Illegal instructions before constructor call */
    public C194979Hm(int i) {
        int i2;
        int i3;
        DefaultConstructorMarker defaultConstructorMarker;
        boolean z;
        int i4;
        this.f673$t = i;
        switch (i) {
            case 1:
                i2 = 1;
                break;
            case 6:
                i2 = 6;
                break;
            case 7:
                i2 = 7;
                break;
            case 10:
                i3 = 3;
                defaultConstructorMarker = null;
                z = false;
                i4 = 10;
                this(defaultConstructorMarker, i3, i4, z, z);
                return;
            default:
                i3 = 3;
                defaultConstructorMarker = null;
                z = false;
                i4 = 11;
                this(defaultConstructorMarker, i3, i4, z, z);
                return;
        }
        this.f673$t = i2;
        this(false, false, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0062 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        switch (this.f673$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (!(obj instanceof C194979Hm)) {
                    return false;
                }
                C194979Hm c194979Hm = (C194979Hm) obj;
                if (c194979Hm.f673$t != i || this.A00 != c194979Hm.A00) {
                    return false;
                }
                z = this.A01;
                z2 = c194979Hm.A01;
                return z != z2;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (!(obj instanceof C194979Hm)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                if (!(obj instanceof C194979Hm)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i2 = 3;
                if (obj instanceof C194979Hm) {
                    return false;
                }
                C194979Hm c194979Hm2 = (C194979Hm) obj;
                if (c194979Hm2.f673$t != i2 || this.A01 != c194979Hm2.A01) {
                    return false;
                }
                z = this.A00;
                z2 = c194979Hm2.A00;
                if (z != z2) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i2 = 4;
                if (obj instanceof C194979Hm) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i = 5;
                if (!(obj instanceof C194979Hm)) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i2 = 6;
                if (obj instanceof C194979Hm) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                i2 = 7;
                if (obj instanceof C194979Hm) {
                }
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                i = 8;
                if (!(obj instanceof C194979Hm)) {
                }
                break;
            case 9:
            default:
                return super.equals(obj);
            case 10:
                if (this == obj) {
                    return true;
                }
                i2 = 10;
                if (obj instanceof C194979Hm) {
                }
                break;
            case 11:
                if (this == obj) {
                    return true;
                }
                i2 = 11;
                if (obj instanceof C194979Hm) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA06;
        boolean z;
        switch (this.f673$t) {
            case 0:
            case 1:
            case 2:
            case 5:
            case 8:
                iA06 = AbstractC93734aB.A06(this.A00);
                z = this.A01;
                break;
            case 3:
            case 4:
            case 6:
            case 7:
            case 10:
            case 11:
                iA06 = AbstractC93734aB.A06(this.A01);
                z = this.A00;
                break;
            case 9:
            default:
                return super.hashCode();
        }
        return AbstractC93734aB.A00(iA06, z);
    }

    public String toString() {
        return 8 - this.f673$t != 0 ? super.toString() : AbstractC10760Rg.A1B("VolumeChangedUpdate(isMin=", ", wasIncreased=", this.A00, this.A01);
    }

    public C194979Hm(boolean z, boolean z2, int i) {
        this.f673$t = i;
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 5:
            case 8:
            case 9:
                this.A00 = z;
                this.A01 = z2;
                break;
            case 3:
            case 4:
            case 6:
            case 7:
            default:
                this.A01 = z;
                this.A00 = z2;
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C194979Hm(DefaultConstructorMarker defaultConstructorMarker, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        int i3;
        this.f673$t = i2;
        switch (i2) {
            case 1:
                z3 = false;
                z4 = false;
                i3 = 1;
                break;
            case 6:
                z3 = false;
                z4 = false;
                i3 = 6;
                break;
            case 7:
                z3 = false;
                z4 = false;
                i3 = 7;
                break;
            case 10:
                z3 = true;
                z4 = false;
                i3 = 10;
                break;
            default:
                z3 = false;
                z4 = false;
                i3 = 11;
                break;
        }
        this(z3, z4, i3);
    }
}
