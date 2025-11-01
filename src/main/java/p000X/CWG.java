package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CWG {
    public FbUserSession A00;

    public final List A00(List list) {
        C24750yX.A0G(list, 0);
        C26723CiW c26723CiW = (C26723CiW) C1Y5.A00("com_facebook_messaging_inbox_jewel_plugins_interfaces_aggregation_JewelAggregationInterfaceSpec", "All", new Object[]{this.A00});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ArrayList arrayListA0v = AnonymousClass001.A0v(list);
        C26135CTi c26135CTi = c26723CiW.A00;
        C1Y5.A04.getAndIncrement();
        C1YE c1ye = c26135CTi.A03;
        c1ye.A05("messaging.inbox.jewel.aggregation.JewelAggregationInterfaceSpec", "getAggregationTransformer");
        try {
            int i = c26135CTi.A00;
            int i2 = i;
            if (i == -1) {
                i = 0;
                c26135CTi.A00 = 0;
                i2 = 0;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            while (true) {
                int size = arrayListA0u.size();
                if (i2 == -1) {
                    c26135CTi.A00 = 0;
                    i2 = 0;
                }
                if (size >= i2) {
                    break;
                }
                arrayListA0u.add(null);
            }
            c1ye.A00();
            Iterator it = arrayListA0u.iterator();
            while (it.hasNext()) {
                it.next();
            }
            return C22559Ane.A00(arrayListA0v, 9);
        } catch (Throwable th) {
            c1ye.A00();
            throw th;
        }
    }
}
