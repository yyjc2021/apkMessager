package p000X;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes6.dex */
public final class BT0 extends C0JW {

    /* renamed from: $t */
    public final int f1097$t;
    public String A00;
    public boolean A01;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public BT0(int i) {
        String str;
        int i2;
        boolean z;
        int i3;
        this.f1097$t = i;
        switch (i) {
            case 0:
                this.f1097$t = 0;
                this(false, (String) null, 0);
                return;
            case 6:
                this.f1097$t = 6;
                this(false, (String) null, 6);
                return;
            case 8:
                str = null;
                i2 = 3;
                z = false;
                i3 = 8;
                break;
            default:
                str = null;
                i2 = 3;
                z = false;
                i3 = 9;
                break;
        }
        this(i2, str, z, i3, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        switch (this.f1097$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (!(obj instanceof BT0)) {
                    return false;
                }
                BT0 bt0 = (BT0) obj;
                return bt0.f1097$t == i && this.A01 == bt0.A01 && C24750yX.areEqual(this.A00, bt0.A00);
            case 1:
                if (this == obj) {
                    return true;
                }
                i2 = 1;
                if (!(obj instanceof BT0)) {
                    return false;
                }
                BT0 bt02 = (BT0) obj;
                return bt02.f1097$t == i2 && C24750yX.areEqual(this.A00, bt02.A00) && this.A01 == bt02.A01;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                if (!(obj instanceof BT0)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (!(obj instanceof BT0)) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i2 = 4;
                if (!(obj instanceof BT0)) {
                }
                break;
            case 5:
            case 8:
            case 9:
            default:
                return super.equals(obj);
            case 6:
                if (this == obj) {
                    return true;
                }
                i = 6;
                if (!(obj instanceof BT0)) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                i2 = 7;
                if (!(obj instanceof BT0)) {
                }
                break;
            case 10:
                if (this == obj) {
                    return true;
                }
                i = 10;
                if (!(obj instanceof BT0)) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA03;
        int iA02;
        switch (this.f1097$t) {
            case 0:
            case 2:
            case 3:
            case 6:
            case 10:
                iA03 = AbstractC93734aB.A06(this.A01);
                iA02 = C18P.A05(this.A00);
                break;
            case 1:
            case 4:
            case 7:
                iA03 = AbstractC93734aB.A03(this.A00);
                iA02 = AbstractC56782gY.A02(this.A01);
                break;
            case 5:
            case 8:
            case 9:
            default:
                return super.hashCode();
        }
        return iA03 + iA02;
    }

    public String toString() {
        if (7 - this.f1097$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PromptForEndCallEventData(reason=");
        sbA0k.append(this.A00);
        sbA0k.append(", clearUiState=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BT0(int i, String str, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z2;
        String str2;
        int i3;
        this.f1097$t = i2;
        switch (i2) {
            case 0:
                z2 = false;
                str2 = null;
                i3 = 0;
                break;
            case 6:
                z2 = false;
                str2 = null;
                i3 = 6;
                break;
            case 8:
                z2 = true;
                str2 = null;
                i3 = 8;
                break;
            default:
                z2 = true;
                str2 = null;
                i3 = 9;
                break;
        }
        this(z2, str2, i3);
    }

    public BT0(String str, boolean z, int i) {
        this.f1097$t = i;
        this.A00 = str;
        this.A01 = z;
    }

    public BT0(boolean z, String str, int i) {
        this.f1097$t = i;
        this.A01 = z;
        this.A00 = str;
    }
}
