package p000X;

import android.net.Uri;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.wearable.airshield.security.PublicKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes6.dex */
public final class BTI extends C0JW {

    /* renamed from: $t */
    public final int f1111$t;
    public Object A00;
    public Object A01;

    public static boolean A00(int i, Object obj) {
        return (obj instanceof BTI) && ((BTI) obj).f1111$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i2;
        BTI bti;
        switch (this.f1111$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (A00(i, obj)) {
                    return false;
                }
                BTI bti2 = (BTI) obj;
                if (!C24750yX.areEqual(this.A00, bti2.A00)) {
                    return false;
                }
                obj4 = this.A01;
                obj5 = bti2.A01;
                return C24750yX.areEqual(obj4, obj5);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!A00(1, obj)) {
                    return false;
                }
                BTI bti3 = (BTI) obj;
                if (!C24750yX.areEqual(this.A01, bti3.A01)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = bti3.A00;
                return obj2 != obj3;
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
                if (!A00(3, obj)) {
                    return false;
                }
                BTI bti4 = (BTI) obj;
                if (!C24750yX.areEqual(this.A00, bti4.A00)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = bti4.A01;
                if (obj2 != obj3) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i2 = 4;
                if (!A00(i2, obj)) {
                    return false;
                }
                bti = (BTI) obj;
                if (this.A01 != bti.A01) {
                    return false;
                }
                obj4 = this.A00;
                obj5 = bti.A00;
                if (C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i2 = 5;
                if (!A00(i2, obj)) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i2 = 6;
                if (!A00(i2, obj)) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                if (!A00(7, obj)) {
                    return false;
                }
                bti = (BTI) obj;
                if (!C24750yX.areEqual(this.A01, bti.A01)) {
                    return false;
                }
                obj4 = this.A00;
                obj5 = bti.A00;
                if (C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iHashCode;
        int iA06;
        Object obj;
        String str;
        int iA00;
        String str2;
        switch (this.f1111$t) {
            case 0:
                iA00 = AnonymousClass001.A00(this.A00) * 31;
                iA06 = AbstractC93734aB.A02(this.A01);
                return iA00 + iA06;
            case 1:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                iA00 = obj.hashCode();
                return iA00 + iA06;
            case 2:
                iA06 = C18N.A06(this.A00);
                obj = this.A01;
                iA00 = obj.hashCode();
                return iA00 + iA06;
            case 3:
                iA06 = C18N.A06(this.A00);
                obj = this.A01;
                iA00 = obj.hashCode();
                return iA00 + iA06;
            case 4:
                int iA01 = AnonymousClass001.A01(this.A01);
                switch (iA01) {
                    case 1:
                        str2 = "GENERATE_THEME_ENTRY";
                        break;
                    case 2:
                        str2 = "CUSTOM_THEME_ENTRY";
                        break;
                    default:
                        str2 = "THEME";
                        break;
                }
                iHashCode = AbstractC22353AkE.A04(str2, iA01);
                iA06 = iHashCode * 31;
                iA00 = AnonymousClass001.A00(this.A00);
                return iA00 + iA06;
            case 5:
                int iA012 = AnonymousClass001.A01(this.A01);
                switch (iA012) {
                    case 1:
                        str = "ICON";
                        break;
                    case 2:
                        str = "STOCK_IMAGE";
                        break;
                    default:
                        str = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                        break;
                }
                iA06 = AbstractC22353AkE.A04(str, iA012) * 31;
                obj = this.A00;
                iA00 = obj.hashCode();
                return iA00 + iA06;
            case 6:
                iA06 = C18N.A06(this.A01);
                obj = this.A00;
                iA00 = obj.hashCode();
                return iA00 + iA06;
            case 7:
                iHashCode = Arrays.hashCode((byte[]) this.A01);
                iA06 = iHashCode * 31;
                iA00 = AnonymousClass001.A00(this.A00);
                return iA00 + iA06;
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        StringBuilder sbA0k;
        String str;
        String str2;
        switch (this.f1111$t) {
            case 4:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("ThreadThemeTileItem(type=");
                Number number = (Number) this.A01;
                if (number != null) {
                    switch (number.intValue()) {
                        case 1:
                            str2 = "GENERATE_THEME_ENTRY";
                            break;
                        case 2:
                            str2 = "CUSTOM_THEME_ENTRY";
                            break;
                        default:
                            str2 = "THEME";
                            break;
                    }
                } else {
                    str2 = StrictModeDI.empty;
                }
                sbA0k.append(str2);
                str = ", themeInfo=";
                break;
            case 5:
            default:
                return super.toString();
            case 6:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("LinkStateWithReason(state=");
                sbA0k.append(this.A01);
                str = ", reason=";
                break;
        }
        sbA0k.append(str);
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public BTI(PublicKey publicKey, byte[] bArr) {
        this.f1111$t = 7;
        this.A01 = bArr;
        this.A00 = publicKey;
    }

    public BTI(BT8 bt8, EnumC39827IvY enumC39827IvY) {
        this.f1111$t = 6;
        C24750yX.A0G(bt8, 2);
        this.A01 = enumC39827IvY;
        this.A00 = bt8;
    }

    public BTI(HMI hmi, Integer num) {
        this.f1111$t = 5;
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = hmi;
    }

    public BTI(ThreadThemeInfo threadThemeInfo, Integer num) {
        this.f1111$t = 4;
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = threadThemeInfo;
    }

    public BTI(EnumC190538yA enumC190538yA, List list) {
        this.f1111$t = 3;
        C18P.A1I(list, enumC190538yA);
        this.A00 = list;
        this.A01 = enumC190538yA;
    }

    @NeverInline
    public BTI(Uri uri, EnumC198339Yo enumC198339Yo) {
        this.f1111$t = 1;
        C24750yX.A0G(enumC198339Yo, 2);
        this.A01 = uri;
        this.A00 = enumC198339Yo;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTI(int i) {
        this(0, null, null);
        this.f1111$t = i;
        this.f1111$t = 0;
    }

    @NeverInline
    public BTI(int i, Object obj, Object obj2) {
        this.f1111$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public BTI(BTD btd) {
        this(0, btd, null);
        this.f1111$t = 0;
    }
}
