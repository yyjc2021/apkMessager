package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class D47 {
    public static final D47 A00 = new D47();
    public static final HashMap A01;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("public_profile", 1);
        mapA0w.put("gaming_user_picture", 1);
        mapA0w.put("gaming_profile", AbstractC22354AkF.A0s());
        mapA0w.put("gaming_user_locale", AbstractC165607oQ.A11());
        mapA0w.put("email", 4);
        mapA0w.put("user_friends", 5);
        mapA0w.put("page_messaging", 6);
        A01 = mapA0w;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A00(Context context, EnumC46568MFv enumC46568MFv, String str, String str2, List list, Map map, Map map2, Map map3) throws Resources.NotFoundException {
        String str3;
        Object obj;
        C24750yX.A0G(context, 0);
        C18P.A1K(enumC46568MFv, map);
        String strA0t = C18N.A0t(context, 2132029005);
        List listA00 = C22559Ane.A00(list, 1);
        if (!listA00.contains("public_profile") && !listA00.contains("gaming_profile")) {
            listA00 = AbstractC12100Xa.A0e(listA00, C24750yX.A07("public_profile"));
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj2 : listA00) {
            if (!C24750yX.areEqual(obj2, "gaming_user_picture") || enumC46568MFv == EnumC46568MFv.A04) {
                arrayListA0t.add(obj2);
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj3 : arrayListA0t) {
            if (C24750yX.areEqual(obj3, "gaming_profile") || C24750yX.areEqual(obj3, "public_profile") || C24750yX.areEqual(obj3, "gaming_user_picture")) {
                arrayListA0t2.add(obj3);
            }
        }
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        for (Object obj4 : arrayListA0t2) {
            if (C24750yX.areEqual(obj4, "gaming_profile") || C24750yX.areEqual(obj4, "public_profile")) {
                boolean zContains = arrayListA0t.contains("gaming_user_picture");
                int size = arrayListA0t.size();
                obj = map.get(zContains ? size == 2 ? "real_profile_text_with_and_delimiter" : "real_profile_text_with_comma_delimiter" : size == 1 ? "gaming_profile_text_with_and_delimiter" : "gaming_profile_text_with_comma_delimiter");
                if (obj != null) {
                }
            } else {
                obj = "";
            }
            arrayListA0t3.add(obj);
        }
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        for (Object obj5 : arrayListA0t3) {
            if (((String) obj5).length() > 0) {
                arrayListA0t4.add(obj5);
            }
        }
        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
        for (Object obj6 : arrayListA0t) {
            if (!C24750yX.areEqual(obj6, "gaming_profile") && !C24750yX.areEqual(obj6, "gaming_user_picture") && !C24750yX.areEqual(obj6, "public_profile")) {
                arrayListA0t5.add(obj6);
            }
        }
        ArrayList arrayListA0t6 = AnonymousClass001.A0t();
        Iterator it = arrayListA0t5.iterator();
        while (it.hasNext()) {
            Object obj7 = map2.get(it.next());
            if (obj7 != null) {
                arrayListA0t6.add(obj7);
            }
        }
        String strA02 = ((C53762aQ) AbstractC272018e.A05(65553)).A02(AbstractC12100Xa.A0e(arrayListA0t6, arrayListA0t4));
        switch (str2.hashCode()) {
            case -595646709:
                if (str2.equals("ONLY_ME")) {
                    str3 = ConstantsKt.CAMERA_ID_FRONT;
                    break;
                } else {
                    str3 = "";
                    break;
                }
            case -291702466:
                if (str2.equals("FRIENDS_AND_MUTUAL_GAME_PLAYERS")) {
                    str3 = "3";
                    break;
                }
                break;
            case 117888373:
                if (str2.equals("FRIENDS")) {
                    str3 = ConstantsKt.CAMERA_ID_BACK;
                    break;
                }
                break;
            case 1064604011:
                if (str2.equals("EVERYONE")) {
                    str3 = "2";
                    break;
                }
                break;
        }
        Object obj8 = map3.get(str3);
        if (obj8 == null) {
            obj8 = "";
        }
        return StringLocaleUtil.A00(strA0t, str, strA02, obj8);
    }
}
