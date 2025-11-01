package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.BSy */
/* loaded from: classes6.dex */
public final class C23961BSy extends C0JW {

    /* renamed from: $t */
    public final int f1095$t;
    public boolean A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public C23961BSy(int i) {
        int i2;
        boolean z;
        this.f1095$t = i;
        switch (i) {
            case 0:
                i2 = 0;
                this.f1095$t = i2;
                z = true;
                break;
            case 1:
                i2 = 1;
                this.f1095$t = 1;
                z = false;
                break;
            default:
                i2 = 7;
                this.f1095$t = i2;
                z = true;
                break;
        }
        this(z, i2);
    }

    @NeverInline
    public static boolean A00(int i, Object obj) {
        return (obj instanceof C23961BSy) && ((C23961BSy) obj).f1095$t == i;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f1095$t) {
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
            case 4:
            default:
                return super.equals(obj);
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
            case 8:
                if (this == obj) {
                    return true;
                }
                i = 8;
                break;
            case 9:
                if (this == obj) {
                    return true;
                }
                i = 9;
                break;
            case 10:
                if (this == obj) {
                    return true;
                }
                i = 10;
                break;
            case 11:
                if (this == obj) {
                    return true;
                }
                i = 11;
                break;
            case 12:
                if (this == obj) {
                    return true;
                }
                i = 12;
                break;
        }
        return A00(i, obj) && this.A00 == ((C23961BSy) obj).A00;
    }

    public int hashCode() {
        switch (this.f1095$t) {
            case 0:
            case 1:
            case 2:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                return AbstractC56782gY.A02(this.A00);
            case 3:
            case 4:
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        return 12 - this.f1095$t != 0 ? super.toString() : AbstractC10760Rg.A0T("ScreenShareInitiatingAction(isScreenShareInitiating=", ')', this.A00);
    }

    public C23961BSy(boolean z, int i) {
        this.f1095$t = i;
        this.A00 = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C23961BSy(DefaultConstructorMarker defaultConstructorMarker, int i, int i2, boolean z) {
        boolean z2;
        int i3;
        this.f1095$t = i2;
        switch (i2) {
            case 0:
                z2 = true;
                i3 = 0;
                break;
            case 1:
                z2 = false;
                i3 = 1;
                break;
            default:
                z2 = true;
                i3 = 7;
                break;
        }
        this(z2, i3);
    }
}
