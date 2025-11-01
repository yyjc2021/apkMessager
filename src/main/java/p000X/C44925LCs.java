package p000X;

import com.facebook.rsys.syncedclock.helpers.RtcCallFetchServerTimePostResult;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.LCs */
/* loaded from: classes9.dex */
public final class C44925LCs implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "RtcCallFetchServerTime";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        c864640tA0G.A0D = "fetch_server_time";
        c864640tA0G.A0F = "msgr_rtc_fetch_server_time";
        c864640tA0G.A02();
        c864640tA0G.A0E = "POST";
        return AbstractC44812L6r.A0V(c864640tA0G, (ImmutableList) obj);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        try {
            c867842a.A03();
        } catch (C79183m8 e) {
            C78343kV.A03.A02(__redex_internal_original_name, "Api error in synced clock", e, C18N.A1Z());
        }
        Iterator itA1H = c867842a.A00().A1H(RtcCallFetchServerTimePostResult.class);
        if (itA1H != null) {
            return itA1H.next();
        }
        C06D.A02(itA1H);
        throw C0RU.createAndThrow();
    }
}
