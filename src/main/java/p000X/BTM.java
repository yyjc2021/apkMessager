package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes6.dex */
public final class BTM extends C0JW {

    /* renamed from: $t */
    public final int f1115$t;
    public final Object A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public static boolean A00(int i, Object obj) {
        return (obj instanceof BTM) && ((BTM) obj).f1115$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:278:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:288:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:291:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:293:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:305:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        BTM btm;
        String str;
        String str2;
        BTM btm2;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        BTM btm3;
        String str3;
        String str4;
        BTM btm4;
        Object obj8;
        Object obj9;
        switch (this.f1115$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!A00(0, obj)) {
                    return false;
                }
                btm = (BTM) obj;
                if (!C24750yX.areEqual(this.A01, btm.A01)) {
                    return false;
                }
                str = this.A03;
                str2 = btm.A03;
                if (C24750yX.areEqual(str, str2)) {
                    return false;
                }
                obj4 = this.A00;
                obj5 = btm.A00;
                if (C24750yX.areEqual(obj4, obj5)) {
                    return false;
                }
                obj6 = this.A02;
                obj7 = btm.A02;
                return !C24750yX.areEqual(obj6, obj7);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!A00(1, obj)) {
                    return false;
                }
                btm2 = (BTM) obj;
                if (!C24750yX.areEqual(this.A01, btm2.A01) || !C24750yX.areEqual(this.A02, btm2.A02)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = btm2.A00;
                if (C24750yX.areEqual(obj2, obj3)) {
                    return false;
                }
                obj6 = this.A03;
                obj7 = btm2.A03;
                if (!C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!A00(2, obj)) {
                    return false;
                }
                btm = (BTM) obj;
                if (this.A00 != btm.A00 || !C24750yX.areEqual(this.A03, btm.A03)) {
                    return false;
                }
                obj4 = this.A01;
                obj5 = btm.A01;
                if (C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!A00(3, obj)) {
                    return false;
                }
                btm2 = (BTM) obj;
                if (!C24750yX.areEqual(this.A01, btm2.A01) || !C24750yX.areEqual(this.A00, btm2.A00)) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = btm2.A02;
                if (C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 4:
            case 5:
            default:
                return super.equals(obj);
            case 6:
                if (this == obj) {
                    return true;
                }
                if (!A00(6, obj)) {
                    return false;
                }
                btm3 = (BTM) obj;
                if (!C24750yX.areEqual(this.A02, btm3.A02) || !C24750yX.areEqual(this.A03, btm3.A03)) {
                    return false;
                }
                str3 = this.A01;
                str4 = btm3.A01;
                if (C24750yX.areEqual(str3, str4)) {
                    return false;
                }
                obj6 = this.A00;
                obj7 = btm3.A00;
                if (!C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                if (!A00(7, obj)) {
                    return false;
                }
                btm = (BTM) obj;
                if (!C24750yX.areEqual(this.A03, btm.A03)) {
                    return false;
                }
                str = this.A01;
                str2 = btm.A01;
                if (C24750yX.areEqual(str, str2)) {
                }
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                if (!A00(8, obj)) {
                    return false;
                }
                btm4 = (BTM) obj;
                if (!C24750yX.areEqual(this.A03, btm4.A03) || !C24750yX.areEqual(this.A02, btm4.A02)) {
                    return false;
                }
                obj8 = this.A00;
                obj9 = btm4.A00;
                if (C24750yX.areEqual(obj8, obj9)) {
                    return false;
                }
                obj6 = this.A01;
                obj7 = btm4.A01;
                if (!C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            case 9:
                if (this == obj) {
                    return true;
                }
                if (!A00(9, obj)) {
                    return false;
                }
                btm3 = (BTM) obj;
                if (!C24750yX.areEqual(this.A01, btm3.A01) || !C24750yX.areEqual(this.A03, btm3.A03)) {
                    return false;
                }
                str3 = this.A02;
                str4 = btm3.A02;
                if (C24750yX.areEqual(str3, str4)) {
                }
                break;
            case 10:
                if (this == obj) {
                    return true;
                }
                if (!A00(10, obj)) {
                    return false;
                }
                btm4 = (BTM) obj;
                if (!C24750yX.areEqual(this.A00, btm4.A00) || !C24750yX.areEqual(this.A02, btm4.A02)) {
                    return false;
                }
                obj8 = this.A03;
                obj9 = btm4.A03;
                if (C24750yX.areEqual(obj8, obj9)) {
                }
                break;
            case 11:
                if (this == obj) {
                    return true;
                }
                if (!A00(11, obj)) {
                    return false;
                }
                BTM btm5 = (BTM) obj;
                return C24750yX.areEqual(this.A03, btm5.A03) && C24750yX.areEqual(this.A02, btm5.A02) && C24750yX.areEqual(this.A01, btm5.A01) && this.A00 == btm5.A00;
        }
    }

    public int hashCode() {
        int iA04;
        String str;
        int iA042;
        String str2;
        String str3;
        int iA043;
        switch (this.f1115$t) {
            case 0:
                iA043 = ((C18P.A05(this.A01) * 31) + C18P.A05(this.A03)) * 31;
                iA042 = (iA043 + AnonymousClass001.A00(this.A00)) * 31;
                str3 = this.A02;
                iA04 = AbstractC93734aB.A04(str3);
                return iA042 + iA04;
            case 1:
                iA042 = ((((C18P.A05(this.A01) * 31) + C18P.A05(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31;
                str3 = this.A03;
                iA04 = AbstractC93734aB.A04(str3);
                return iA042 + iA04;
            case 2:
                iA04 = AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A03, C18N.A06(this.A00)));
                str2 = this.A02;
                iA042 = str2 == null ? 0 : str2.hashCode();
                return iA042 + iA04;
            case 3:
                iA04 = AnonymousClass001.A04(this.A02, AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A01)));
                str2 = this.A03;
                return iA042 + iA04;
            case 4:
            case 5:
            default:
                return super.hashCode();
            case 6:
                iA04 = AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A02)));
                iA042 = this.A00.hashCode();
                return iA042 + iA04;
            case 7:
                iA043 = AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A03));
                iA042 = (iA043 + AnonymousClass001.A00(this.A00)) * 31;
                str3 = this.A02;
                iA04 = AbstractC93734aB.A04(str3);
                return iA042 + iA04;
            case 8:
                iA042 = ((((C18P.A05(this.A03) * 31) + C18P.A05(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31;
                str3 = this.A01;
                iA04 = AbstractC93734aB.A04(str3);
                return iA042 + iA04;
            case 9:
                iA042 = ((((C18P.A05(this.A01) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A02)) * 31;
                iA04 = AbstractC93734aB.A02(this.A00);
                return iA042 + iA04;
            case 10:
                iA04 = AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A02, C18N.A06(this.A00)));
                str2 = this.A01;
                return iA042 + iA04;
            case 11:
                iA04 = AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A03)));
                int iA01 = AnonymousClass001.A01(this.A00);
                switch (iA01) {
                    case 1:
                        str = "COMPOSER_TEXT";
                        break;
                    case 2:
                        str = "COMPOSER_AUDIO";
                        break;
                    case 3:
                        str = "COMPOSER_AUDIO_FROM_PREVIEW";
                        break;
                    case 4:
                        str = "COMPOSER_MEDIA_PICKER_GALLERY";
                        break;
                    case 5:
                        str = "COMPOSER_HOT_LIKE";
                        break;
                    case 6:
                        str = "COMPOSER_GIF";
                        break;
                    case 7:
                        str = "COMPOSER_STICKER";
                        break;
                    case 8:
                        str = "COMPOSER_SUGGESTED_GIF";
                        break;
                    case 9:
                        str = "COMPOSER_SUGGESTED_STICKER";
                        break;
                    case 10:
                        str = "COMPOSER_POWER_UP";
                        break;
                    case 11:
                        str = "COMPOSER_INPUT_CONTENT";
                        break;
                    case 12:
                        str = "COMPOSER_ATTACHMENT_PREVIEW";
                        break;
                    case 13:
                        str = "REACTION";
                        break;
                    case 14:
                        str = "SAVED_REPLY";
                        break;
                    case 15:
                        str = "BUMP";
                        break;
                    case 16:
                        str = "QUICK_REPLY";
                        break;
                    case 17:
                        str = "PERSISTENT_MENU";
                        break;
                    case 18:
                        str = "COMPOSER_MONTAGE_CAM_TAB";
                        break;
                    case 19:
                        str = "INLINE_ENTITY";
                        break;
                    case 20:
                        str = "GET_STARTED";
                        break;
                    case 21:
                        str = "SHARE_SHEET_SHARE";
                        break;
                    case 22:
                        str = "GBF_SHARE";
                        break;
                    case 23:
                        str = "META_AI_INVOCATION";
                        break;
                    default:
                        str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                        break;
                }
                iA042 = AbstractC22353AkE.A04(str, iA01);
                return iA042 + iA04;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @NeverInline
    public BTM(Integer num, String str, String str2, String str3, int i) {
        String str4 = str3;
        Integer num2 = num;
        String str5 = str2;
        String str6 = str;
        this.f1115$t = 8;
        str6 = (i & 1) != 0 ? null : str6;
        this((Object) ((i & 4) != 0 ? null : num2), (i & 8) != 0 ? null : str4, (i & 2) != 0 ? null : str5, str6, 8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTM(String str, String str2, String str3, List list, DefaultConstructorMarker defaultConstructorMarker, int i, int i2) {
        this((i & 1) != 0 ? "" : str, str2, (i & 8) != 0 ? "" : str3, list, 3);
        this.f1115$t = 3;
    }

    public BTM(List list, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker, int i2) {
        this.f1115$t = 10;
        str2 = (i & 4) != 0 ? "" : str2;
        str3 = (i & 8) != 0 ? "" : str3;
        this.f1115$t = 10;
        AbstractC93764aE.A0k(1, list, str2, str3);
        this.A00 = list;
        this.A02 = str;
        this.A03 = str2;
        this.A01 = str3;
    }

    public BTM(String str, String str2, Integer num, String str3) {
        this.f1115$t = 11;
        C24750yX.A0G(num, 4);
        this.A03 = str;
        this.A02 = str2;
        this.A01 = str3;
        this.A00 = num;
    }

    public BTM(String str, String str2, String str3, List list, int i) {
        this.f1115$t = 3;
        AbstractC22360AkL.A1N(str, str3);
        this.A01 = str;
        this.A00 = list;
        this.A02 = str2;
        this.A03 = str3;
    }

    public BTM(C27120CpC c27120CpC, String str, String str2, String str3) {
        this.f1115$t = 4;
        this.A00 = c27120CpC;
        this.A03 = str;
        this.A02 = str2;
        this.A01 = str3;
    }

    public BTM(C27121CpD c27121CpD, String str, String str2, String str3) {
        this.f1115$t = 5;
        this.A00 = c27121CpD;
        this.A03 = str;
        this.A02 = str2;
        this.A01 = str3;
    }

    public BTM(String str, String str2, Boolean bool, String str3) {
        this.f1115$t = 7;
        this.A03 = str;
        this.A01 = str2;
        this.A00 = bool;
        this.A02 = str3;
    }

    public BTM(EnumC34131dQ enumC34131dQ, String str, String str2, String str3) {
        this.f1115$t = 2;
        this.A00 = enumC34131dQ;
        this.A03 = str;
        this.A01 = str2;
        this.A02 = str3;
    }

    public BTM(String str, String str2, String str3, List list) {
        this.f1115$t = 6;
        this.A02 = str;
        this.A03 = str2;
        this.A01 = str3;
        this.A00 = list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTM(String str, String str2) {
        this(str, str2, AnonymousClass001.A0K(), "cancel_friend_request_button");
        this.f1115$t = 7;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BTM(int i) {
        int i2;
        this.f1115$t = i;
        switch (i) {
            case 0:
                i2 = 0;
                break;
            case 1:
                i2 = 1;
                break;
            default:
                i2 = 8;
                break;
        }
        this.f1115$t = i2;
        this((Object) null, (String) null, (String) null, (String) null, i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTM() {
        this((Object) null, (String) null, (String) null, (String) null, 1);
        this.f1115$t = 1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTM(String str, String str2, List list) {
        this(list, str, (String) null, str2, 0);
        this.f1115$t = 0;
    }

    @NeverInline
    public BTM(Object obj, String str, String str2, String str3, int i) {
        this.f1115$t = i;
        this.A01 = str;
        this.A02 = str2;
        this.A00 = obj;
        this.A03 = str3;
    }
}
