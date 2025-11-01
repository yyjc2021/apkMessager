package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;

/* renamed from: X.OEy */
/* loaded from: classes9.dex */
public final class RunnableC50164OEy implements Runnable {
    public static final String __redex_internal_original_name = "InstantGamePaymentsQueryHelper$fetchPurchases$1";
    public final /* synthetic */ C45I A00;
    public final /* synthetic */ MUZ A01;
    public final /* synthetic */ C48354Mzs A02;
    public final /* synthetic */ Callable A03;

    public RunnableC50164OEy(C45I c45i, MUZ muz, C48354Mzs c48354Mzs, Callable callable) {
        this.A01 = muz;
        this.A03 = callable;
        this.A00 = c45i;
        this.A02 = c48354Mzs;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (ECH.A0d(this.A01.A03).A08(this.A00, "quicksilver_fetch_purchases_query", this.A03)) {
            return;
        }
        C48354Mzs c48354Mzs = this.A02;
        C48407N3n c48407N3n = c48354Mzs.A01;
        NPc nPcA0R = AbstractC44810L6p.A0R(c48407N3n.A03);
        FbUserSession fbUserSession = c48354Mzs.A00;
        String strA00 = C18M.A00(229);
        C24750yX.A0G(fbUserSession, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put(MJX.A07.value, strA00);
        NPc.A06(nPcA0R, linkedHashMapA10);
        c48407N3n.A07.C4g(c48354Mzs.A02, "Existing request pending", C0RG.A0N, "PENDING_REQUEST");
    }
}
