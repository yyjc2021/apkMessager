package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.N6h, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48467N6h {
    public static final MutableLiveData A00(Context context, NGW ngw, String str, Map map, Set set) {
        C24750yX.A0G(context, 0);
        MutableLiveData mutableLiveData = new MutableLiveData();
        N0O n0oA0A = C95914eP.A0A();
        C24750yX.A0C(n0oA0A);
        Map map2 = ngw.A05;
        if (map2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Object obj = map2.get("session_id");
        AbstractC44810L6p.A1J(obj);
        String str2 = (String) obj;
        if (!set.isEmpty()) {
            Object obj2 = n0oA0A.A02.A03.get(C48170MvC.A06);
            C06D.A02(obj2);
            NPO.A04(((OXC) obj2).BDB(ngw), new C48894Ncq(context, mutableLiveData, ngw, n0oA0A, str2, str, map, set));
            return mutableLiveData;
        }
        String str3 = ngw.A04;
        if (str3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC47403MhY.A00(A01(context, mutableLiveData, n0oA0A, str3, str2, str, null, map, set));
        return mutableLiveData;
    }

    public static final C46983MZd A01(Context context, MutableLiveData mutableLiveData, N0O n0o, String str, String str2, String str3, List list, Map map, Set set) {
        boolean zA1a = AbstractC22357AkI.A1a(str2);
        AbstractC22361AkM.A0z(6, map, set, mutableLiveData);
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(set));
        for (Object obj : set) {
            linkedHashMapA0s.put(obj, obj);
        }
        O1N o1n = new O1N(mutableLiveData);
        C46983MZd c46983MZd = new C46983MZd();
        c46983MZd.A00 = context;
        c46983MZd.A02 = n0o;
        c46983MZd.A07 = str;
        c46983MZd.A08 = str2;
        c46983MZd.A03 = null;
        c46983MZd.A04 = null;
        c46983MZd.A05 = null;
        c46983MZd.A0A = list;
        c46983MZd.A06 = str3;
        c46983MZd.A0B = map;
        c46983MZd.A0C = linkedHashMapA0s;
        c46983MZd.A01 = o1n;
        c46983MZd.A09 = null;
        c46983MZd.A0D = zA1a;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46983MZd;
    }
}
