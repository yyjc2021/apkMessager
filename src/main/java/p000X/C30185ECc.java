package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.ECc */
/* loaded from: classes7.dex */
public final class C30185ECc {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0008 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A00(String str) {
        String str2;
        switch (str.hashCode()) {
            case -2007210406:
                return str.equals("messenger_inbox") ? 12 : 1;
            case -1591108576:
                if (str.equals("channel_delete_dialog")) {
                    return 15;
                }
                break;
            case -855114483:
                str2 = "thread_details";
                if (!str.equals(str2)) {
                    return 7;
                }
                break;
            case -348845384:
                str2 = "thread_settings";
                if (!str.equals(str2)) {
                }
                break;
            case 485049726:
                if (str.equals("long_press_menu")) {
                    return 13;
                }
                break;
            case 1931090874:
                if (str.equals("thread_view")) {
                    return 6;
                }
                break;
            case 1970277318:
                if (str.equals("chat_creation_sheet")) {
                    return 5;
                }
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A01(String str) {
        String str2;
        if (str != null) {
            switch (str.hashCode()) {
                case -855114483:
                    str2 = "thread_details";
                    if (!str.equals(str2)) {
                        return 11;
                    }
                    break;
                case -348845384:
                    str2 = "thread_settings";
                    if (!str.equals(str2)) {
                    }
                    break;
                case 1931090874:
                    if (str.equals("thread_view")) {
                        return 13;
                    }
                    break;
                case 1970277318:
                    if (str.equals("chat_creation_sheet")) {
                        return 2;
                    }
                    break;
            }
        }
        return 14;
    }

    public static final int A02(String str) {
        switch (str.hashCode()) {
            case -2008769395:
                return str.equals("channel_pause_confirmation_dialog") ? 50 : 49;
            case -1591108576:
                return str.equals("channel_delete_dialog") ? 48 : 49;
            case -855114483:
                return str.equals("thread_details") ? 11 : 49;
            case -353341921:
                return str.equals("long_press_options") ? 46 : 49;
            default:
                return 49;
        }
    }

    public static final void A03(FbUserSession fbUserSession, Long l, int i, int i2) {
        A0A(fbUserSession, l, null, null, null, i, 2, i2, 13, 1);
    }

    public static final void A04(FbUserSession fbUserSession, Long l, int i, int i2, int i3) {
        A0A(fbUserSession, l, null, null, null, i, 1, i2, i3, 1);
    }

    public static final void A05(FbUserSession fbUserSession, Long l, int i, int i2, int i3) {
        A0A(fbUserSession, l, null, null, null, i, 2, i2, i3, 1);
    }

    public static final void A06(FbUserSession fbUserSession, Long l, int i, long j, boolean z) {
        A0A(fbUserSession, l, null, AbstractC22360AkL.A0u(j), ECL.A0D(z), 9, 2, 36, i, 1);
    }

    public static final void A07(FbUserSession fbUserSession, Long l, int i, long j, boolean z) {
        A0A(fbUserSession, l, null, AbstractC22360AkL.A0u(j), ECL.A0D(z), 41, 2, 35, i, 1);
    }

    public static final void A08(FbUserSession fbUserSession, Long l, int i, long j, boolean z) {
        A0A(fbUserSession, l, null, AbstractC22360AkL.A0u(j), ECL.A0D(z), 70, 2, 37, i, 1);
    }

    public static final void A09(FbUserSession fbUserSession, Long l, String str, int i, boolean z, boolean z2, boolean z3) {
        AbstractC93754aD.A1K(fbUserSession, str);
        A0A(fbUserSession, l, null, null, AbstractC165637oT.A10("is_paused", z3 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT, AbstractC22357AkI.A14(AbstractC165597oP.A00(710), z), AbstractC22357AkI.A14("disabled", z2), C18N.A17("entry_point", str)), 36, 1, 21, i, 1);
    }

    public static final void A0A(FbUserSession fbUserSession, Long l, String str, List list, Map map, int i, int i2, int i3, int i4, int i5) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1701));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("user_id", Long.valueOf(AbstractC93754aD.A0A(AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession).A02))));
            C62112rg.A07(c62112rgA0A, "event", i);
            C62112rg.A07(c62112rgA0A, "action", i2);
            C62112rg.A07(c62112rgA0A, Property.SYMBOL_Z_ORDER_SOURCE, i3);
            C62112rg.A07(c62112rgA0A, "surface", i4);
            C62112rg.A07(c62112rgA0A, "parent_surface", i5);
            if (l != null) {
                c62112rgA0A.A6X("thread_fbid", l);
            }
            if (list != null) {
                c62112rgA0A.A7u("target_fbids", list);
            }
            if (map != null) {
                c62112rgA0A.A6Z("extra", map);
            }
            if (str != null) {
                AbstractC93734aB.A1L(c62112rgA0A, str);
            }
            c62112rgA0A.Beo();
        }
    }

    public static final void A0B(FbUserSession fbUserSession, Long l, List list, int i, int i2) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Long lA0g = AbstractC18180ln.A0g(AnonymousClass001.A0h(it));
            if (lA0g != null) {
                arrayListA0t.add(lA0g);
            }
        }
        A0A(fbUserSession, l, null, arrayListA0t, null, i, 2, i2, 8, 1);
    }

    public static final void A0C(FbUserSession fbUserSession, Long l, Map map, int i, int i2, int i3) {
        A0A(fbUserSession, l, null, null, map, i, 2, i2, i3, 1);
    }

    public static void A0D(BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment) {
        FbUserSession fbUserSession = baseMigBottomSheetDialogFragment.fbUserSession;
        C24750yX.A0G(fbUserSession, 0);
        A05(fbUserSession, null, 32, 20, 7);
    }

    @NeverInline
    public final void A0E(FbUserSession fbUserSession, Long l) {
        C24750yX.A0G(fbUserSession, 0);
        A04(fbUserSession, l, 34, 9, 13);
    }

    public final void A0F(FbUserSession fbUserSession, Long l, String str, boolean z, boolean z2) {
        C18O.A1M(fbUserSession, 0, str);
        A0C(fbUserSession, l, C05A.A03(AbstractC22357AkI.A14("require_approval", z), C18N.A17("success", z2 ? "true" : "false"), C18N.A17("entry_point", str)), 33, 7, 7);
    }

    public final void A0G(FbUserSession fbUserSession, Long l, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        A0C(fbUserSession, l, ECI.A15("is_success", z ? "true" : "false"), 102, 45, 11);
    }

    public final void A0H(FbUserSession fbUserSession, String str, long j) {
        C24750yX.A0G(fbUserSession, 0);
        A0C(fbUserSession, Long.valueOf(j), ECI.A15("entry_point", str), 165, 90, 37);
    }

    public final void A0I(FbUserSession fbUserSession, String str, long j) {
        C24750yX.A0G(fbUserSession, 0);
        A0C(fbUserSession, Long.valueOf(j), ECI.A15("entry_point", str), 166, 91, 37);
    }

    public final void A0J(FbUserSession fbUserSession, String str, String str2, long j) {
        C24750yX.A0G(fbUserSession, 0);
        A0A(fbUserSession, Long.valueOf(j), null, null, null, 187, 2, 106, A02(str2), A00(str));
    }

    public final void A0K(FbUserSession fbUserSession, String str, String str2, long j) {
        C24750yX.A0G(fbUserSession, 0);
        A0A(fbUserSession, Long.valueOf(j), null, null, null, 188, 2, 107, A02(str2), A00(str));
    }
}
