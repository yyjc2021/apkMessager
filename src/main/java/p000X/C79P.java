package p000X;

import android.content.Context;
import android.telephony.SubscriptionManager;
import java.util.List;
import java.util.Map;

/* renamed from: X.79P, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C79P {
    public static C79P A03;
    public static final Object A04 = new Object();
    public final Context A00;
    public final SubscriptionManager A01;
    public final C56952gp A02;

    public C79P(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.A00 = applicationContext;
        Object systemService = applicationContext.getSystemService("telephony_subscription_service");
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.telephony.SubscriptionManager");
            throw C0RU.createAndThrow();
        }
        this.A01 = (SubscriptionManager) systemService;
        this.A02 = C8NM.A00(applicationContext);
    }

    public static final void A00(EnumC64292vh enumC64292vh, Map map, int i) {
        if (i != -1) {
            Integer numValueOf = Integer.valueOf(i);
            if (map.get(numValueOf) == null) {
                map.put(numValueOf, AnonymousClass001.A0t());
            }
            List list = (List) map.get(numValueOf);
            if (list != null) {
                list.add(enumC64292vh);
            }
        }
    }
}
