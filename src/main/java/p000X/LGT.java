package p000X;

import android.database.Cursor;
import android.graphics.PorterDuff;
import com.facebook.messaging.neue.nux.businessrtc.NeueNuxBusinessRTCNuxFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxCaaLoginSaveCredentialsFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxContactImportFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxDeactivationsFragment;
import com.facebook.messaging.neue.nux.messenger.NuxAccountSwitchCompleteFragment;
import com.facebook.messaging.neue.nux.phoneconfirmation.RequestCodeFragment;
import com.facebook.messaging.neue.nux.profilepic.PartialNuxProfilePicFragment;
import com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux.AndroidTNotificationPermissionPostPromptNuxFragment;
import com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux.BackgroundAccountNotificationNuxBottomSheet;
import com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux.BackgroundAccountNotificationNuxFragment;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LGT extends HashMap {

    /* renamed from: $t */
    public final int f2706$t;

    public LGT(int i) {
        Object objA00;
        Object obj;
        Object obj2;
        Object objAsList;
        String[] strArr;
        this.f2706$t = i;
        switch (i) {
            case 0:
                A01(EnumC52240Phk.A1W, "arservicesoptional", "slam", this);
                A01(EnumC52240Phk.A06, "arservicesoptional", "slam", this);
                A01(EnumC52240Phk.A0Y, "pytorch", "arservicesoptional", this);
                put(EnumC52240Phk.A0x, AbstractC93744aC.A0y("arservicesoptional"));
                A01(EnumC52240Phk.A0y, "pytorch", "arservicesoptional", this);
                put(EnumC52240Phk.A1T, AbstractC93744aC.A0y("arservicesoptional"));
                A01(EnumC52240Phk.A0K, "pytorch", "arservicesoptional", this);
                obj2 = EnumC52240Phk.A0W;
                strArr = new String[]{"pytorch", "arservicesoptional"};
                objAsList = Arrays.asList(strArr);
                put(obj2, objAsList);
                break;
            case 1:
                EnumC52240Phk enumC52240Phk = EnumC52240Phk.A0W;
                String strA00 = AnonymousClass000.A00(115);
                put(enumC52240Phk, AbstractC93744aC.A0y(strA00));
                put(EnumC52240Phk.A0y, AbstractC93744aC.A0y(strA00));
                put(EnumC52240Phk.A0K, AbstractC93744aC.A0y("arservicesforexpressionfitting"));
                obj2 = EnumC52240Phk.A19;
                strArr = new String[]{"arservicesforruntimerigmapping"};
                objAsList = Arrays.asList(strArr);
                put(obj2, objAsList);
                break;
            case 2:
                put("CLEAR", PorterDuff.Mode.CLEAR);
                obj2 = "SRC_OVER";
                objAsList = PorterDuff.Mode.SRC_OVER;
                put(obj2, objAsList);
                break;
            case 3:
            case 4:
            case 7:
            case 10:
            case 12:
            default:
                C56Y c56y = C56Y.A02;
                EnumC1081956b enumC1081956b = EnumC1081956b.A03;
                A02(c56y, this, enumC1081956b);
                A02(C56Y.A03, this, enumC1081956b);
                C56Y c56y2 = C56Y.A0A;
                EnumC1081956b enumC1081956b2 = EnumC1081956b.A0B;
                A02(c56y2, this, enumC1081956b2);
                A02(C56Y.A0B, this, enumC1081956b2);
                put(C56Y.A05, new OJS());
                put(C56Y.A08, new OJT());
                put(C56Y.A07, new OJU());
                put(C56Y.A0H, new OJV());
                put(C56Y.A09, new OJU());
                C56Y c56y3 = C56Y.A0G;
                EnumC1081956b enumC1081956b3 = EnumC1081956b.A0G;
                OJR ojr = new OJR();
                ojr.A00 = enumC1081956b3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                put(c56y3, ojr);
                C56Y c56y4 = C56Y.A0D;
                EnumC1081956b enumC1081956b4 = EnumC1081956b.A0E;
                OJR ojr2 = new OJR();
                ojr2.A00 = enumC1081956b4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                put(c56y4, ojr2);
                C56Y c56y5 = C56Y.A0E;
                EnumC1081956b enumC1081956b5 = EnumC1081956b.A0F;
                OJR ojr3 = new OJR();
                ojr3.A00 = enumC1081956b5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                put(c56y5, ojr3);
                A02(C56Y.A06, this, enumC1081956b);
                A02(C56Y.A04, this, enumC1081956b);
                obj2 = C56Y.A0I;
                objAsList = new OJW();
                put(obj2, objAsList);
                break;
            case 5:
                AnonymousClass001.A1E(AbstractC22354AkF.A0r(), this, 2132020224);
                AnonymousClass001.A1E(-16777216, this, 2132020198);
                AnonymousClass001.A1E(-13068304, this, 2132020199);
                AnonymousClass001.A1E(-9387952, this, 2132020206);
                AnonymousClass001.A1E(-144548, this, 2132020225);
                AnonymousClass001.A1E(-160462, this, 2132020214);
                AnonymousClass001.A1E(-1226410, this, 2132020215);
                AnonymousClass001.A1E(-3078039, this, 2132020221);
                AnonymousClass001.A1E(-6092870, this, 2132020218);
                AnonymousClass001.A1E(-1245165, this, 2132020219);
                AnonymousClass001.A1E(-1210994, this, 2132020220);
                AnonymousClass001.A1E(-11565, this, 2132020217);
                AnonymousClass001.A1E(-9292, this, 2132020197);
                AnonymousClass001.A1E(-15486, this, 2132020216);
                AnonymousClass001.A1E(-2977978, this, 2132020207);
                AnonymousClass001.A1E(-6724551, this, 2132020200);
                AnonymousClass001.A1E(-12377308, this, 2132020201);
                AnonymousClass001.A1E(-14923223, this, 2132020205);
                AnonymousClass001.A1E(-14277082, this, 2132020204);
                AnonymousClass001.A1E(-13224394, this, 2132020203);
                AnonymousClass001.A1E(-11184811, this, 2132020202);
                AnonymousClass001.A1E(-9211021, this, 2132020213);
                AnonymousClass001.A1E(-6710887, this, 2132020212);
                AnonymousClass001.A1E(-5066062, this, 2132020211);
                AnonymousClass001.A1E(-3684409, this, 2132020210);
                AnonymousClass001.A1E(-2368549, this, 2132020209);
                AnonymousClass001.A1E(-1052689, this, 2132020208);
                obj2 = -16724271;
                objAsList = 2132020223;
                put(obj2, objAsList);
                break;
            case 6:
                put(PartialNuxProfilePicFragment.class, "profile_picture");
                put(NeueNuxContactImportFragment.class, "contact_import");
                put(RequestCodeFragment.class, "phone_confirmation");
                put(NuxAccountSwitchCompleteFragment.class, "account_switch_complete");
                put(NeueNuxDeactivationsFragment.class, "deactivation");
                put(NeueNuxBusinessRTCNuxFragment.class, ECE.A00(442));
                put(NeueNuxCaaLoginSaveCredentialsFragment.class, "caa_login_save_credentials");
                objA00 = "after_inbox";
                put(BackgroundAccountNotificationNuxFragment.class, "after_inbox");
                put(BackgroundAccountNotificationNuxBottomSheet.class, "after_inbox");
                obj = AndroidTNotificationPermissionPostPromptNuxFragment.class;
                put(obj, objA00);
                break;
            case 8:
                put("qt_client_checksum", new NzY());
                put("qt_server_checksum", new NzZ());
                objA00 = new C49797Nza();
                obj = "qt_count";
                put(obj, objA00);
                break;
            case 9:
                objA00 = A00("Georgia-BoldItalic", A00("Georgia-Bold", A00("Georgia", A00("Helvetica-Oblique", A00("Helvetica-LightOblique", A00("Helvetica-Light", A00("Helvetica-BoldOblique", A00("Helvetica-Bold", A00("Helvetica", A00("HelveticaNeue-ThinItalic", A00("HelveticaNeue-Thin", A00("HelveticaNeue-UltraLightItalic", A00("HelveticaNeue-UltraLight", A00("HelveticaNeue-MediumItalic", A00("HelveticaNeue-Medium", A00("HelveticaNeue-LightItalic", A00("HelveticaNeue-Light", A00("HelveticaNeue-Italic", A00("HelveticaNeue-CondensedBold", A00("HelveticaNeue-CondensedBlack", A00("HelveticaNeue-BoldItalic", A00("HelveticaNeue-Bold", A00("HelveticaNeue", new C47372Mh2(), this), this), this), this), this), this), this), this), this), this), this), this), this), this), this), this), this), this), this), this), this), this), this);
                obj = "Georgia-Italic";
                put(obj, objA00);
                break;
            case 11:
            case 13:
            case 14:
            case 15:
                obj2 = "resolver_type";
                objAsList = "content_provider";
                put(obj2, objAsList);
                break;
        }
    }

    public static C47372Mh2 A00(Object obj, Object obj2, AbstractMap abstractMap) {
        abstractMap.put(obj, obj2);
        return new C47372Mh2();
    }

    public static void A01(Object obj, String str, String str2, AbstractMap abstractMap) {
        abstractMap.put(obj, Arrays.asList(str, str2));
    }

    public static void A02(Object obj, AbstractMap abstractMap, EnumC1081956b enumC1081956b) {
        OJQ ojq = new OJQ();
        ojq.A00 = enumC1081956b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractMap.put(obj, ojq);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        switch (this.f2706$t) {
            case 2:
                if (obj == null || (obj instanceof String)) {
                    return super.containsKey(obj);
                }
                return false;
            case 3:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 4:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 5:
                if (obj instanceof Integer) {
                    return super.containsKey(obj);
                }
                return false;
            case 6:
            default:
                return super.containsKey(obj);
            case 7:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 8:
                if (obj == null || (obj instanceof String)) {
                    return super.containsKey(obj);
                }
                return false;
            case 9:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 10:
                if (obj instanceof Integer) {
                    return super.containsKey(obj);
                }
                return false;
            case 11:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 12:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 13:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 14:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 15:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 16:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 17:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 18:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 19:
                if (obj instanceof String) {
                    return super.containsKey(obj);
                }
                return false;
            case 20:
                if (obj == null || (obj instanceof C56Y)) {
                    return super.containsKey(obj);
                }
                return false;
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        switch (this.f2706$t) {
            case 2:
                if (obj == null || (obj instanceof PorterDuff.Mode)) {
                    return super.containsValue(obj);
                }
                return false;
            case 3:
                if (obj instanceof String) {
                    return super.containsValue(obj);
                }
                return false;
            case 4:
                if (obj instanceof String) {
                    return super.containsValue(obj);
                }
                return false;
            case 5:
                if (obj instanceof Integer) {
                    return super.containsValue(obj);
                }
                return false;
            case 6:
            default:
                return super.containsValue(obj);
            case 7:
                if (obj instanceof String) {
                    return super.containsValue(obj);
                }
                return false;
            case 8:
                if (obj == null || (obj instanceof InterfaceC162787jN)) {
                    return super.containsValue(obj);
                }
                return false;
            case 9:
                if (obj instanceof C47372Mh2) {
                    return super.containsValue(obj);
                }
                return false;
            case 10:
                if (obj instanceof QR4) {
                    return super.containsValue(obj);
                }
                return false;
            case 11:
                if (obj instanceof String) {
                    return super.containsValue(obj);
                }
                return false;
            case 12:
                if (obj instanceof String) {
                    return super.containsValue(obj);
                }
                return false;
            case 13:
                if (obj instanceof String) {
                    return super.containsValue(obj);
                }
                return false;
            case 14:
                if (obj instanceof String) {
                    return super.containsValue(obj);
                }
                return false;
            case 15:
                if (obj instanceof String) {
                    return super.containsValue(obj);
                }
                return false;
            case 16:
                if (obj instanceof String) {
                    return super.containsValue(obj);
                }
                return false;
            case 17:
                if (obj instanceof String) {
                    return super.containsValue(obj);
                }
                return false;
            case 18:
                if (obj instanceof String) {
                    return super.containsValue(obj);
                }
                return false;
            case 19:
                if (obj instanceof String) {
                    return super.containsValue(obj);
                }
                return false;
            case 20:
                if (obj == null || (obj instanceof OYY)) {
                    return super.containsValue(obj);
                }
                return false;
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set entrySet() {
        switch (this.f2706$t) {
            case 2:
                return super.entrySet();
            case 3:
                return super.entrySet();
            case 4:
                return super.entrySet();
            case 5:
                return super.entrySet();
            case 6:
            default:
                return super.entrySet();
            case 7:
                return super.entrySet();
            case 8:
                return super.entrySet();
            case 9:
                return super.entrySet();
            case 10:
                return super.entrySet();
            case 11:
                return super.entrySet();
            case 12:
                return super.entrySet();
            case 13:
                return super.entrySet();
            case 14:
                return super.entrySet();
            case 15:
                return super.entrySet();
            case 16:
                return super.entrySet();
            case 17:
                return super.entrySet();
            case 18:
                return super.entrySet();
            case 19:
                return super.entrySet();
            case 20:
                return super.entrySet();
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        switch (this.f2706$t) {
            case 2:
                if (obj == null || (obj instanceof String)) {
                    return super.get(obj);
                }
                return null;
            case 3:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 4:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 5:
                if (obj instanceof Integer) {
                    return super.get(obj);
                }
                return null;
            case 6:
            default:
                return super.get(obj);
            case 7:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 8:
                if (obj == null || (obj instanceof String)) {
                    return super.get(obj);
                }
                return null;
            case 9:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 10:
                if (obj instanceof Integer) {
                    return super.get(obj);
                }
                return null;
            case 11:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 12:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 13:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 14:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 15:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 16:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 17:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 18:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 19:
                if (obj instanceof String) {
                    return super.get(obj);
                }
                return null;
            case 20:
                if (obj == null || (obj instanceof C56Y)) {
                    return super.get(obj);
                }
                return null;
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        switch (this.f2706$t) {
            case 2:
                return (obj == null || (obj instanceof String)) ? super.getOrDefault(obj, obj2) : obj2;
            case 3:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 4:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 5:
                if (obj instanceof Integer) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 6:
            default:
                return super.getOrDefault(obj, obj2);
            case 7:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 8:
                return (obj == null || (obj instanceof String)) ? super.getOrDefault(obj, obj2) : obj2;
            case 9:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 10:
                if (obj instanceof Integer) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 11:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 12:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 13:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 14:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 15:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 16:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 17:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 18:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 19:
                if (obj instanceof String) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
            case 20:
                if (obj == null || (obj instanceof C56Y)) {
                    return super.getOrDefault(obj, obj2);
                }
                return obj2;
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set keySet() {
        switch (this.f2706$t) {
            case 2:
                return super.keySet();
            case 3:
                return super.keySet();
            case 4:
                return super.keySet();
            case 5:
                return super.keySet();
            case 6:
            default:
                return super.keySet();
            case 7:
                return super.keySet();
            case 8:
                return super.keySet();
            case 9:
                return super.keySet();
            case 10:
                return super.keySet();
            case 11:
                return super.keySet();
            case 12:
                return super.keySet();
            case 13:
                return super.keySet();
            case 14:
                return super.keySet();
            case 15:
                return super.keySet();
            case 16:
                return super.keySet();
            case 17:
                return super.keySet();
            case 18:
                return super.keySet();
            case 19:
                return super.keySet();
            case 20:
                return super.keySet();
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        switch (this.f2706$t) {
            case 2:
                if (obj == null || (obj instanceof String)) {
                    return super.remove(obj);
                }
                return null;
            case 3:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 4:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 5:
                if (obj instanceof Integer) {
                    return super.remove(obj);
                }
                return null;
            case 6:
            default:
                return super.remove(obj);
            case 7:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 8:
                if (obj == null || (obj instanceof String)) {
                    return super.remove(obj);
                }
                return null;
            case 9:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 10:
                if (obj instanceof Integer) {
                    return super.remove(obj);
                }
                return null;
            case 11:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 12:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 13:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 14:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 15:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 16:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 17:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 18:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 19:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return null;
            case 20:
                if (obj == null || (obj instanceof C56Y)) {
                    return super.remove(obj);
                }
                return null;
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        switch (this.f2706$t) {
            case 2:
                return super.size();
            case 3:
                return super.size();
            case 4:
                return super.size();
            case 5:
                return super.size();
            case 6:
            default:
                return super.size();
            case 7:
                return super.size();
            case 8:
                return super.size();
            case 9:
                return super.size();
            case 10:
                return super.size();
            case 11:
                return super.size();
            case 12:
                return super.size();
            case 13:
                return super.size();
            case 14:
                return super.size();
            case 15:
                return super.size();
            case 16:
                return super.size();
            case 17:
                return super.size();
            case 18:
                return super.size();
            case 19:
                return super.size();
            case 20:
                return super.size();
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection values() {
        switch (this.f2706$t) {
            case 2:
                return super.values();
            case 3:
                return super.values();
            case 4:
                return super.values();
            case 5:
                return super.values();
            case 6:
            default:
                return super.values();
            case 7:
                return super.values();
            case 8:
                return super.values();
            case 9:
                return super.values();
            case 10:
                return super.values();
            case 11:
                return super.values();
            case 12:
                return super.values();
            case 13:
                return super.values();
            case 14:
                return super.values();
            case 15:
                return super.values();
            case 16:
                return super.values();
            case 17:
                return super.values();
            case 18:
                return super.values();
            case 19:
                return super.values();
            case 20:
                return super.values();
        }
    }

    public LGT(Cursor cursor, int i, int i2) {
        String string;
        this.f2706$t = i2;
        put("resolver_type", "content_provider");
        if (i != -1) {
            string = cursor.getString(i);
        } else {
            string = C58E.A03.toString();
        }
        put("upsell_holdout_status", string);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        boolean z;
        switch (this.f2706$t) {
            case 2:
                if (obj != null && !(obj instanceof String)) {
                    return false;
                }
                if (obj2 == null || (obj2 instanceof PorterDuff.Mode)) {
                    return super.remove(obj, obj2);
                }
                return false;
            case 3:
                z = false;
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 4:
                z = false;
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 5:
                z = false;
                if ((obj instanceof Integer) && (obj2 instanceof Integer)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 6:
            default:
                return super.remove(obj, obj2);
            case 7:
                z = false;
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 8:
                if (obj != null && !(obj instanceof String)) {
                    return false;
                }
                if (obj2 == null || (obj2 instanceof InterfaceC162787jN)) {
                    return super.remove(obj, obj2);
                }
                return false;
            case 9:
                z = false;
                if ((obj instanceof String) && (obj2 instanceof C47372Mh2)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 10:
                z = false;
                if ((obj instanceof Integer) && (obj2 instanceof QR4)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 11:
                z = false;
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 12:
                z = false;
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 13:
                z = false;
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 14:
                z = false;
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 15:
                z = false;
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 16:
                z = false;
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 17:
                z = false;
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 18:
                z = false;
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 19:
                z = false;
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    return super.remove(obj, obj2);
                }
                return z;
            case 20:
                if (obj != null && !(obj instanceof C56Y)) {
                    return false;
                }
                if (obj2 == null || (obj2 instanceof OYY)) {
                    return super.remove(obj, obj2);
                }
                return false;
        }
    }

    public LGT(C03G c03g, C03G c03g2) {
        this.f2706$t = 12;
        put("name", c03g.element);
        put("profile_pic_url", c03g2.element);
        put("resolver_type", "account_manager");
    }

    public LGT(JSONObject jSONObject, int i) throws JSONException {
        String string;
        this.f2706$t = i;
        if (jSONObject.has("name")) {
            string = jSONObject.getString("name");
        } else {
            string = "";
        }
        put("name", string);
        put("profile_pic_url", jSONObject.has("profilePicUrl") ? jSONObject.getString("profilePicUrl") : "");
        put("resolver_type", "account_manager");
    }

    public LGT(int i, int i2) {
        this.f2706$t = 7;
        AbstractC44810L6p.A1M("tray_index", this, i);
    }

    public LGT(C2L6 c2l6, int i) {
        this.f2706$t = i;
        AbstractC93744aC.A1M(c2l6, "params", this);
    }

    public LGT(RB8 rb8) {
        this.f2706$t = 10;
        put(AbstractC93734aB.A10(), rb8.A05);
    }
}
