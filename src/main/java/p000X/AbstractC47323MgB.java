package p000X;

import android.content.Context;
import com.facebook.fbpay.deviceinfo.diinterfaces.BlueDeviceInfoProvider;
import com.facebookpay.cardptt.CardPttPayload;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.MgB, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47323MgB {
    public static final MZJ A00(Context context, String str, String str2, String str3, String str4, String str5) {
        C48643NDz c48643NDzA05;
        C46905MVr c46905MVrA00;
        String str6;
        String str7;
        String str8 = str5;
        if (str5 == null) {
            str8 = "";
        }
        String str9 = str8.length() > 0 ? "UPDATE" : "CREATE";
        String strA01 = AbstractC47523Mjl.A00.A01(str, "");
        String strA0N = str3;
        if (str3 != null && str3.length() == 1) {
            strA0N = AbstractC10760Rg.A0N(str3, '0');
        }
        String strA0Z = AbstractC10760Rg.A0Z(strA0N, str4);
        C24750yX.A0G(strA0Z, 0);
        AbstractC18130li.A0F(C24750yX.A05(strA0Z, 0, 2), 2);
        String strA0Z2 = AbstractC10760Rg.A0Z("20", AbstractC18130li.A0F(AbstractC93734aB.A18(strA0Z, 2), 2));
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("session_id", AbstractC104534v3.A01());
        mapA0w.put("flow_name", "FBPAY_HUB");
        mapA0w.put("ptt_generation_type", "legacy");
        if (str9.equals("CREATE")) {
            mapA0w.put("ptt_operation", "ADD_CARD");
            C24750yX.A0G(strA0Z2, 6);
            List listA1H = AbstractC16250gj.A1H("CHARGE", "SEND_MONEY", "CREATE_CONTAINER");
            try {
                c48643NDzA05 = N0O.A00().A05("PAN", listA1H);
            } catch (Exception e) {
                C18960nH.A0H("DefaultAuthTicketManager", "create AT Safe", e);
                c48643NDzA05 = null;
            }
            Nq0 nq0A00 = BlueDeviceInfoProvider.A00(context);
            C24750yX.A0C(nq0A00);
            HashMap map = new HashMap(mapA0w);
            String str10 = null;
            if (c48643NDzA05 != null && (str7 = c48643NDzA05.A04) != null) {
                map.put("ptt_auth_ticket_type", str7);
            }
            NM4 nm4A00 = N0O.A00();
            C24750yX.A0C(nm4A00);
            String strA00 = nq0A00.A00();
            String packageName = context.getPackageName();
            C24750yX.A0C(packageName);
            if (c48643NDzA05 != null) {
                str6 = c48643NDzA05.A08;
                str10 = c48643NDzA05.A04;
            } else {
                str6 = null;
            }
            CardPttPayload cardPttPayload = new CardPttPayload(strA00, packageName, null, null, strA01, str2, str3, strA0Z2, str6, null, str10, listA1H);
            if (c48643NDzA05 == null) {
                throw AnonymousClass001.A0O();
            }
            HashSet hashSetA0o = AbstractC44815L6u.A0o(c48643NDzA05);
            c46905MVrA00 = AbstractC47415Mhk.A00(NHT.A00(new C49866O1s(nm4A00), hashSetA0o), cardPttPayload, "ADD_CARD", null, null, null, null, map, hashSetA0o);
        } else {
            if (!str9.equals("UPDATE")) {
                throw AbstractC10760Rg.A04("MutationType is not yet supported + ", str9);
            }
            mapA0w.put("ptt_operation", "EDIT_CARD");
            c48643NDzA05 = null;
            C24750yX.A0G(strA0Z2, 7);
            NM4 nm4A002 = N0O.A00();
            C24750yX.A0C(nm4A002);
            String strA002 = BlueDeviceInfoProvider.A00(context).A00();
            String packageName2 = context.getPackageName();
            C24750yX.A0C(packageName2);
            CardPttPayload cardPttPayload2 = new CardPttPayload(strA002, packageName2, null, null, strA01, str2, str3, strA0Z2, null, str8, null, null);
            C18170lm c18170lm = C18170lm.A00;
            c46905MVrA00 = AbstractC47415Mhk.A00(NHT.A00(new C49866O1s(nm4A002), c18170lm), cardPttPayload2, "EDIT_CARD", null, null, null, null, mapA0w, c18170lm);
        }
        C24750yX.A0G(c46905MVrA00, 2);
        MZJ mzj = new MZJ();
        mzj.A00 = c48643NDzA05;
        mzj.A01 = c46905MVrA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mzj;
    }
}
