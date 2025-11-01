package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.LinkedHashMap;

/* loaded from: classes6.dex */
public final class BTF extends C0JW {

    /* renamed from: $t */
    public final int f1108$t;
    public int A00;
    public Object A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTF(int i) {
        this((Integer) null, -1, 7);
        this.f1108$t = i;
        this.f1108$t = 7;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0082 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        int i3;
        switch (this.f1108$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (!(obj instanceof BTF)) {
                    return false;
                }
                BTF btf = (BTF) obj;
                return btf.f1108$t == i && this.A00 == btf.A00 && C24750yX.areEqual(this.A01, btf.A01);
            case 1:
                if (this == obj) {
                    return true;
                }
                i2 = 1;
                if (!(obj instanceof BTF)) {
                    return false;
                }
                BTF btf2 = (BTF) obj;
                return btf2.f1108$t == i2 && C24750yX.areEqual(this.A01, btf2.A01) && this.A00 == btf2.A00;
            case 2:
                if (this == obj) {
                    return true;
                }
                i2 = 2;
                if (!(obj instanceof BTF)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i3 = 3;
                if (!(obj instanceof BTF)) {
                    return false;
                }
                BTF btf3 = (BTF) obj;
                return btf3.f1108$t == i3 && this.A00 == btf3.A00 && this.A01 == btf3.A01;
            case 4:
                if (this == obj) {
                    return true;
                }
                i2 = 4;
                if (!(obj instanceof BTF)) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i = 5;
                if (!(obj instanceof BTF)) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i = 6;
                if (!(obj instanceof BTF)) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                i = 7;
                if (!(obj instanceof BTF)) {
                }
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                i3 = 8;
                if (!(obj instanceof BTF)) {
                }
                break;
            case 9:
                if (this == obj) {
                    return true;
                }
                i = 9;
                if (!(obj instanceof BTF)) {
                }
                break;
            case 10:
            default:
                return super.equals(obj);
            case 11:
                if (this == obj) {
                    return true;
                }
                i3 = 11;
                if (!(obj instanceof BTF)) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA06;
        int iA04;
        Object obj;
        switch (this.f1108$t) {
            case 0:
            case 3:
            case 5:
            case 9:
                iA06 = this.A00 * 31;
                obj = this.A01;
                return iA06 + iA04;
            case 1:
            case 2:
            case 4:
                iA06 = C18N.A06(this.A01);
                iA04 = this.A00;
                return iA06 + iA04;
            case 6:
            case 7:
            case 8:
                iA06 = this.A00 * 31;
                obj = this.A01;
                iA04 = obj == null ? 0 : obj.hashCode();
                return iA06 + iA04;
            case 10:
            default:
                return super.hashCode();
            case 11:
                iA06 = this.A00 * 31;
                int iA01 = AnonymousClass001.A01(this.A01);
                iA04 = AbstractC22353AkE.A04(1 != iA01 ? "UNSET" : "MAX", iA01);
                return iA06 + iA04;
        }
    }

    public String toString() {
        StringBuilder sbA0k;
        String str;
        switch (this.f1108$t) {
            case 2:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("SizedValue(value=");
                sbA0k.append(this.A01);
                sbA0k.append(AnonymousClass000.A00(159));
                sbA0k.append(this.A00);
                return C18P.A0o(sbA0k);
            case 3:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("MerlinVisibilityUpdate(pct=");
                sbA0k.append(this.A00);
                str = ", status=";
                sbA0k.append(str);
                sbA0k.append(this.A01);
                return C18P.A0o(sbA0k);
            case 4:
            case 5:
            case 6:
            case 7:
            case 10:
            default:
                return super.toString();
            case 8:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("VersionResult(version=");
                sbA0k.append(this.A00);
                str = ", reason=";
                sbA0k.append(str);
                sbA0k.append(this.A01);
                return C18P.A0o(sbA0k);
            case 9:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("SocialProofData(totalOnboardedFriends=");
                sbA0k.append(this.A00);
                str = ", onboardedFriendsDetails=";
                sbA0k.append(str);
                sbA0k.append(this.A01);
                return C18P.A0o(sbA0k);
            case 11:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("CodecPerformanceSetting(codecPriority=");
                sbA0k.append(this.A00);
                sbA0k.append(", useMaxSupportedOperatingRate=");
                Number number = (Number) this.A01;
                sbA0k.append(number != null ? 1 - number.intValue() != 0 ? "UNSET" : "MAX" : StrictModeDI.empty);
                return C18P.A0o(sbA0k);
        }
    }

    public BTF(LinkedHashMap linkedHashMap, int i) {
        this.f1108$t = 0;
        this.A00 = i;
        this.A01 = linkedHashMap;
    }

    public BTF(Integer num, int i, int i2) {
        this.f1108$t = i2;
        switch (i2) {
            case 6:
            case 7:
                break;
            default:
                C24750yX.A0G(num, 2);
                break;
        }
        this.A00 = i;
        this.A01 = num;
    }

    public BTF(int i, int i2, Object obj) {
        this.f1108$t = i2;
        this.A00 = i;
        this.A01 = obj;
    }

    public BTF(Integer num, int i) {
        this.f1108$t = 10;
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = i;
    }

    public BTF(C2D2 c2d2, int i) {
        this.f1108$t = 2;
        this.A01 = c2d2;
        this.A00 = i;
    }

    public BTF(CKK ckk, int i) {
        this.f1108$t = 3;
        this.A00 = i;
        this.A01 = ckk;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTF() {
        this((Integer) null, -1, 7);
        this.f1108$t = 7;
    }
}
