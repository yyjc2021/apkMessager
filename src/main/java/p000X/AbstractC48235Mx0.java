package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbpay.w3c.api.FbW3CGraphApi;
import com.facebook.user.model.User;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Mx0 */
/* loaded from: classes9.dex */
public abstract class AbstractC48235Mx0 {
    public static final LiveData A07(Context context, String str, String str2, Map map, Set set, boolean z) {
        C24750yX.A0G(context, 0);
        N0O n0oA0A = C95914eP.A0A();
        C24750yX.A0C(n0oA0A);
        NCU ncuA0D = C95914eP.A0D();
        C24750yX.A0C(ncuA0D);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("session_id", AbstractC104534v3.A01());
        mapA0w.put("flow_name", str);
        mapA0w.put("ptt_generation_type", "legacy");
        mapA0w.put("ptt_operation", "SEND_E2EE_DATA");
        if (z) {
            mapA0w.put("ptt_generation_type", "modular");
            NGW ngw = new NGW(null, null, null, str, null, mapA0w, false);
            LinkedHashMap linkedHashMapA10 = AbstractC36438HSt.A10(map);
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA0z = AbstractC44810L6p.A0z(itA12);
                Object key = entryA0z.getKey();
                Object value = entryA0z.getValue();
                AbstractC44810L6p.A1J(value);
                linkedHashMapA10.put(key, value);
            }
            return AbstractC48467N6h.A00(context, ngw, "SEND_E2EE_DATA", linkedHashMapA10, set);
        }
        NM4 nm4 = n0oA0A.A01;
        C24750yX.A0C(nm4);
        MRZ mrz = new MRZ();
        mrz.A00 = map;
        mrz.A01 = set;
        C46905MVr c46905MVrA00 = AbstractC47415Mhk.A00(NHT.A00(new C49866O1s(nm4), C18170lm.A00), mrz, "SEND_E2EE_DATA", str2, null, null, str, mapA0w, null);
        NOo nOoA03 = C95914eP.A03();
        C24750yX.A0C(nOoA03);
        M7S m7sA02 = NHU.A02(nOoA03, n0oA0A, ncuA0D, c46905MVrA00);
        NKp.A03(m7sA02);
        C45036LLe c45036LLe = ((NKp) m7sA02).A03;
        C24750yX.A0F(c45036LLe);
        return c45036LLe;
    }

    public M7O A08(String str, String str2, String str3) {
        C48398N2q[] c48398N2qArr;
        FbW3CGraphApi fbW3CGraphApi = (FbW3CGraphApi) this;
        boolean zA1W = AbstractC93744aC.A1W(str2);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(fbW3CGraphApi.A06);
        C41598JkE c41598JkE = new C41598JkE();
        C49872O1y c49872O1yA00 = FbW3CGraphApi.A00(fbUserSessionA04, fbW3CGraphApi, str, str2, str3, AbstractC44812L6r.A16(new M7X("autofill_key").A02()));
        if (C18N.A1V(C1DO.A09, AbstractC93744aC.A0L(fbW3CGraphApi.A01.A00), 36324788986468250L)) {
            MX4 mx4A00 = N6Z.A00("OK");
            synchronized (c41598JkE) {
                C24750yX.A0G(mx4A00, zA1W ? 1 : 0);
                c41598JkE.A00 = mx4A00;
                C41598JkE.A00(c41598JkE);
            }
            c48398N2qArr = new C48398N2q[]{new C48398N2q(c49872O1yA00, new HV6(c41598JkE, 3))};
        } else {
            User userAwz = ((C4BJ) C273418w.A0D(fbW3CGraphApi.A03)).Awz();
            c48398N2qArr = new C48398N2q[]{new C48398N2q(FbW3CGraphApi.A00(fbUserSessionA04, fbW3CGraphApi, str, str2, str3, AbstractC44812L6r.A16(new M7X(userAwz != null ? userAwz.A17 : null).A02())), new HV6(c41598JkE, 4)), new C48398N2q(c49872O1yA00, new HV6(c41598JkE, 5))};
        }
        M7O m7o = new M7O();
        int length = c48398N2qArr.length;
        int i = 0;
        do {
            C48398N2q c48398N2q = c48398N2qArr[i];
            c48398N2q.A00.A6q(new O21(c48398N2q, m7o, zA1W ? 1 : 0));
            i++;
        } while (i < length);
        return m7o;
    }
}
