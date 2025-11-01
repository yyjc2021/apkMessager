package p000X;

import android.os.SystemClock;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public final class KWI implements Runnable {
    public static final String __redex_internal_original_name = "FxFBMasterAccountCacheHelper$genCacheAccessQplEvent$1";
    public final /* synthetic */ C39710Itf A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ Map A02;

    public KWI(C39710Itf c39710Itf, String str, Map map) {
        this.A00 = c39710Itf;
        this.A01 = str;
        this.A02 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C39710Itf c39710Itf = this.A00;
        C273418w.A0C(c39710Itf.A09).markerStart(444803545);
        C273418w.A0C(c39710Itf.A09).markerAnnotate(444803545, "time_since_app_start_ms", SystemClock.uptimeMillis() - AbstractC18730mj.A00());
        C273418w.A0C(c39710Itf.A09).markerAnnotate(444803545, AbstractC93724aA.A00(12), this.A01);
        C273418w.A0C(c39710Itf.A09).markerAnnotate(444803545, "is_aic_query", true);
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c39710Itf.A09);
        Map map = this.A02;
        quickPerformanceLoggerA0C.markerAnnotate(444803545, "total_account_count", AbstractC12100Xa.A0F(map.values()));
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            C273418w.A0C(c39710Itf.A09).markerAnnotate(444803545, AbstractC10760Rg.A0Z(C24750yX.A04(strA0h), "_account_count"), C18P.A03(C18N.A0m(strA0h, map)));
        }
        QuickPerformanceLogger quickPerformanceLoggerA0C2 = C273418w.A0C(c39710Itf.A09);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) c39710Itf.A00;
        quickPerformanceLoggerA0C2.markerAnnotate(444803545, "is_primary_profile", C24750yX.areEqual(fbUserSessionImpl.A02, fbUserSessionImpl.A01));
        C273418w.A0C(c39710Itf.A09).markerAnnotate(444803545, "is_cache_expired", c39710Itf.A0D());
        C273418w.A0C(c39710Itf.A09).markerEnd(444803545, (short) 467);
    }
}
