package p000X;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Mho */
/* loaded from: classes9.dex */
public abstract class AbstractC47419Mho {
    public static M8F A00(Context context, Looper looper, GoogleApiAvailability googleApiAvailability, L7I l7i, String str, ArrayList arrayList, ArrayList arrayList2, Map map, Map map2, Set set, Set set2) {
        C1ZW.A08(!map2.isEmpty(), "must call addApi() to add at least one API");
        C34941f0 c34941f0 = C34941f0.A00;
        Object obj = AbstractC47626MlV.A04;
        if (map2.containsKey(obj)) {
            c34941f0 = (C34941f0) map2.get(obj);
        }
        C33511cA c33511cA = null;
        C34951f2 c34951f2 = new C34951f2(c34941f0, str, map, set);
        Map map3 = c34951f2.A03;
        C06A c06aA0E = ECF.A0E(0);
        C06A c06aA0E2 = ECF.A0E(0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA0v = C18O.A0v(map2);
        while (itA0v.hasNext()) {
            C33511cA c33511cA2 = (C33511cA) itA0v.next();
            Object obj2 = map2.get(c33511cA2);
            boolean zA1S = AnonymousClass001.A1S(map3.get(c33511cA2));
            C18N.A1O(c33511cA2, zA1S, c06aA0E);
            O2C o2c = new O2C();
            o2c.A00 = c33511cA2;
            o2c.A02 = zA1S;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(o2c);
            L7I l7i2 = c33511cA2.A00;
            C1ZW.A02(l7i2);
            InterfaceC880048b interfaceC880048bA01 = l7i2.A01(context, looper, o2c, o2c, c34951f2, obj2);
            c06aA0E2.put(c33511cA2.A01, interfaceC880048bA01);
            if (interfaceC880048bA01.Cjk()) {
                if (c33511cA != null) {
                    throw C18O.A0X(c33511cA2.A02, " cannot be used with ", c33511cA.A02);
                }
                c33511cA = c33511cA2;
            }
        }
        if (c33511cA != null) {
            Object[] objArr = {c33511cA.A02};
            if (!set.equals(set2)) {
                throw AnonymousClass001.A0P(String.format("Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", objArr));
            }
        }
        Iterator it = c06aA0E2.values().iterator();
        while (it.hasNext()) {
            ((InterfaceC880048b) it.next()).Crm();
        }
        M8F m8fA00 = NRR.A00(context, looper, googleApiAvailability);
        m8fA00.A00 = -1;
        m8fA00.A0H = c06aA0E;
        m8fA00.A0G = c06aA0E2;
        m8fA00.A0F = arrayListA0t;
        m8fA00.A0A = new NDC();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            m8fA00.A0D.A01((C4H9) it2.next());
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            m8fA00.A0D.A02((InterfaceC881648u) it3.next());
        }
        m8fA00.A0B = c34951f2;
        m8fA00.A05 = l7i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Set set3 = L7H.A00;
        synchronized (set3) {
            set3.add(m8fA00);
        }
        return m8fA00;
    }
}
