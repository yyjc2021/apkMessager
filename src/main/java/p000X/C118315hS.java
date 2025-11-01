package p000X;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;

/* renamed from: X.5hS */
/* loaded from: classes4.dex */
public final class C118315hS {
    public final C273418w A00 = C273518x.A00(16518);

    public static final int A00(CJW cjw) {
        int iOrdinal = cjw.ordinal();
        if (iOrdinal != 1) {
            return iOrdinal != 2 ? 10 : 2;
        }
        return 19;
    }

    public static final int A01(EnumC28021Bz enumC28021Bz) {
        switch (enumC28021Bz.ordinal()) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 87:
            case 88:
            case 94:
            case 95:
                return 97;
            case 71:
                return 2;
            case 73:
                return 1;
            case 79:
                return 66;
            case 93:
                return 4;
            case 114:
                return 3;
            case 124:
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
            case 126:
                return 62;
            default:
                return 16;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A02(String str) {
        String str2;
        if (str != null) {
            switch (str.hashCode()) {
                case -855114483:
                    str2 = "thread_details";
                    if (!str.equals(str2)) {
                        return 8;
                    }
                    break;
                case -348845384:
                    str2 = "thread_settings";
                    if (!str.equals(str2)) {
                    }
                    break;
                case 1931090874:
                    if (str.equals("thread_view")) {
                        return 7;
                    }
                    break;
                case 1970277318:
                    if (str.equals("chat_creation_sheet")) {
                        return 5;
                    }
                    break;
            }
        }
        return 10;
    }

    public static final CO7 A03(EnumC28021Bz enumC28021Bz) {
        int iOrdinal = enumC28021Bz.ordinal();
        if (iOrdinal != 94 && iOrdinal != 95) {
            if (iOrdinal == 33) {
                return CO7.A0P;
            }
            if (iOrdinal != 87) {
                if (iOrdinal == 47) {
                    return CO7.A0H;
                }
                if (iOrdinal != 88) {
                    return CO7.A0Y;
                }
            }
        }
        return CO7.A04;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final CO7 A04(String str) {
        String str2;
        if (str != null) {
            switch (str.hashCode()) {
                case -855114483:
                    str2 = "thread_details";
                    if (str.equals(str2)) {
                        return CO7.A0V;
                    }
                    break;
                case -348845384:
                    str2 = "thread_settings";
                    if (str.equals(str2)) {
                    }
                    break;
                case 1931090874:
                    if (str.equals("thread_view")) {
                        return CO7.A0Y;
                    }
                    break;
                case 1970277318:
                    if (str.equals("chat_creation_sheet")) {
                        return CO7.A0Q;
                    }
                    break;
            }
        }
        return CO7.A0a;
    }

    public static final String A05(CJW cjw) {
        int i;
        int iOrdinal = cjw.ordinal();
        if (iOrdinal == 1) {
            i = 109;
        } else {
            if (iOrdinal != 2) {
                return XplatRemoteAsset.UNKNOWN;
            }
            i = 110;
        }
        return AbstractC50862Ofx.A00(i);
    }

    public static final String A06(EnumC28021Bz enumC28021Bz) {
        switch (enumC28021Bz.ordinal()) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return AbstractC50862Ofx.A00(111);
            case 47:
                return "public_chats:highlights_tab";
            case 71:
            case 126:
                return "public_chats:link_open_external";
            case 79:
                return "notifications";
            case 87:
                return "public_chats:channels_directory";
            case 88:
                return "public_chats:channels_directory_see_more";
            case 94:
                return "public_chats:search_null_state";
            case 95:
                return "public_chats:search_channels_directory";
            case 114:
                return "public_chats:channel_list";
            case 124:
                return "public_chats:direct_invite_received_notification";
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                return AbstractC50862Ofx.A00(40);
            default:
                return null;
        }
    }

    public static final void A07(int i) {
        C22369AkV.A01(CO7.A02, 351, i);
    }

    @NeverInline
    public static final void A08(int i, int i2, long j) {
        C22369AkV.A03(CO7.A0Y, Long.valueOf(j), 270, i, i2, C22369AkV.A00());
    }

    public static final void A09(int i, long j) {
        C22369AkV.A03(CO7.A0Y, Long.valueOf(j), 249, i, 62, 3);
    }

    public static final void A0A(CO7 co7, int i) {
        C22369AkV.A01(co7, 40, i);
    }

    public static final void A0B(CO7 co7, int i, long j, boolean z) {
        C22369AkV.A05(co7, Long.valueOf(j), C18O.A0x("is_success", z ? "Y" : "N"), 41, i, C22369AkV.A00());
    }

    public final void A0C(CO7 co7, FbUserSession fbUserSession, Long l, String str, String str2) {
        AbstractC93754aD.A1K(fbUserSession, str);
        C24750yX.A0G(co7, 3);
        HashMap mapA03 = C05A.A03(AbstractC93754aD.A1b("entry_point", str));
        if (str2 != null) {
            mapA03.put("thread_view_source", str2);
        }
        C22369AkV.A05(co7, l, mapA03, 3, 1, 3);
    }

    public final void A0D(FbUserSession fbUserSession, EnumC28201Db enumC28201Db, EnumC28021Bz enumC28021Bz, Long l) {
        C24750yX.A0G(fbUserSession, 0);
        CO7 co7A03 = enumC28201Db == EnumC28201Db.A0O ? A03(enumC28021Bz) : CO7.A0a;
        String strA06 = A06(enumC28021Bz);
        C22369AkV.A05(co7A03, l, C05A.A03(strA06 != null ? C18N.A17("entry_point", strA06) : C18N.A17("thread_view_source", enumC28021Bz.name())), 136, A01(enumC28021Bz), C22369AkV.A00());
    }

    public final void A0E(FbUserSession fbUserSession, EnumC28201Db enumC28201Db, EnumC28021Bz enumC28021Bz, Long l, String str) {
        CO7 co7A03;
        C24750yX.A0G(fbUserSession, 0);
        if (enumC28201Db == EnumC28201Db.A0O) {
            co7A03 = A03(enumC28021Bz);
        } else {
            int iOrdinal = enumC28201Db.ordinal();
            co7A03 = iOrdinal != 12 ? iOrdinal != 0 ? CO7.A0a : CO7.A01 : CO7.A05;
        }
        C22369AkV.A05(co7A03, l, C05A.A03(str != null ? C18N.A17("entry_point", str) : C18N.A17("thread_view_source", enumC28021Bz.name())), 1, A01(enumC28021Bz), C22369AkV.A00());
    }

    public final void A0F(FbUserSession fbUserSession, EnumC28021Bz enumC28021Bz, String str, long j) {
        AbstractC93754aD.A1K(fbUserSession, enumC28021Bz);
        C22369AkV.A05(A03(enumC28021Bz), Long.valueOf(j), C05A.A03(AbstractC93754aD.A1b("entry_point", str)), 136, A01(enumC28021Bz), C22369AkV.A00());
    }

    public final void A0G(FbUserSession fbUserSession, String str, String str2, long j) {
        AbstractC93764aE.A0j(0, fbUserSession, str, str2);
        C22369AkV.A05(CO7.A0B, Long.valueOf(j), AbstractC93754aD.A0y("prompt_id", str, C18N.A17(AbstractC22351AkC.A00(82), str2)), 312, 161, C22369AkV.A00());
    }

    public final void A0H(Integer num, long j, boolean z) {
        int i;
        C24750yX.A0G(num, 2);
        int iIntValue = num.intValue();
        if (iIntValue != 4) {
            i = 167;
            if (iIntValue != 1) {
                i = 16;
            }
        } else {
            i = 166;
        }
        C22369AkV.A08(Long.valueOf(j), C18O.A0x(AbstractC165597oP.A00(144), z ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT), 329, i, C22369AkV.A00());
    }

    public final void A0I(Integer num, long j, boolean z) {
        int i;
        C24750yX.A0G(num, 2);
        int iIntValue = num.intValue();
        if (iIntValue != 4) {
            i = 167;
            if (iIntValue != 1) {
                i = 16;
            }
        } else {
            i = 166;
        }
        C22369AkV.A04(CO7.A0Y, Long.valueOf(j), null, null, C18O.A0x(AbstractC165597oP.A00(144), z ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT), 328, 2, i, C22369AkV.A00());
    }
}
