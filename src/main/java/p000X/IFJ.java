package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes8.dex */
public final class IFJ extends C0JW {

    /* renamed from: $t */
    public final int f2248$t;
    public int A00;
    public boolean A01;

    @NeverInline
    public IFJ(int i, boolean z, int i2) {
        this.f2248$t = i2;
        this.A00 = i;
        this.A01 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        switch (this.f2248$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (!(obj instanceof IFJ)) {
                    return false;
                }
                IFJ ifj = (IFJ) obj;
                if (ifj.f2248$t != i || this.A00 != ifj.A00) {
                    return false;
                }
                boolean z3 = this.A01;
                z2 = ifj.A01;
                z = z3;
                return z != z2;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (!(obj instanceof IFJ)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i2 = 2;
                if (obj instanceof IFJ) {
                    return false;
                }
                IFJ ifj2 = (IFJ) obj;
                if (ifj2.f2248$t != i2 || this.A01 != ifj2.A01) {
                    return false;
                }
                int i3 = this.A00;
                z2 = ifj2.A00;
                z = i3;
                if (z != z2) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i2 = 3;
                if (obj instanceof IFJ) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i = 4;
                if (!(obj instanceof IFJ)) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i2 = 5;
                if (obj instanceof IFJ) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i2 = 6;
                if (obj instanceof IFJ) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA06;
        int iA02;
        switch (this.f2248$t) {
            case 0:
            case 1:
            case 4:
                iA06 = this.A00 * 31;
                iA02 = AbstractC56782gY.A02(this.A01);
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                iA06 = AbstractC93734aB.A06(this.A01);
                iA02 = this.A00;
                break;
            default:
                return super.hashCode();
        }
        return iA06 + iA02;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IFJ(int i) {
        this(0, false, 3);
        this.f2248$t = i;
        if (i != 0) {
            this.f2248$t = 3;
        } else {
            this.f2248$t = 0;
            this(0, true, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public IFJ(DefaultConstructorMarker defaultConstructorMarker, int i, int i2, int i3, boolean z) {
        this(i, false, 4);
        this.f2248$t = 4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IFJ(boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker, int i3) {
        this(0, false, 3);
        this.f2248$t = 3;
    }
}
