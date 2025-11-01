package p000X;

import android.util.Log;
import com.facebook.analytics.mobileconfigreliability.MobileConfigSampledAccessListenerImpl;
import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import com.facebook.mobileconfig.init.MobileConfigInit;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.tigon.tigonhuc.HucClient;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.OBp */
/* loaded from: classes9.dex */
public final class RunnableC50077OBp implements Runnable {
    public static final String __redex_internal_original_name = "MobileConfigPersistentComponent$1";
    public final /* synthetic */ C45143LQj A00;
    public final /* synthetic */ AnonymousClass473 A01;

    public RunnableC50077OBp(C45143LQj c45143LQj, AnonymousClass473 anonymousClass473) {
        this.A00 = c45143LQj;
        this.A01 = anonymousClass473;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00a2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        C45143LQj c45143LQj = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        try {
            Set set = c45143LQj.A06;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((MobileConfigSampledAccessListenerImpl) it.next()).A01(C0RG.A0u);
            }
            InterfaceC90144Im interfaceC90144ImAxm = ((C49Q) c45143LQj.A07.get()).Axm();
            MobileConfigInit mobileConfigInit = (MobileConfigInit) c45143LQj.A04.get();
            C0M4 c0m4 = c45143LQj.A05;
            C18N.A0U(c0m4).markerPoint(13631504, "got_manager_holder");
            mobileConfigInit.login((String) AbstractC272018e.A05(66278), anonymousClass473);
            C18N.A0U(c0m4).markerPoint(13631504, "managerHolder_logged_in");
            boolean zA00 = AbstractC28171Cy.A00();
            int i = MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS;
            if (zA00) {
                i = HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
            }
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                ((MobileConfigSampledAccessListenerImpl) it2.next()).A01(C0RG.A00);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zTryUpdateConfigsSynchronously = interfaceC90144ImAxm.tryUpdateConfigsSynchronously(i);
            C18N.A0U(c0m4).markerAnnotate(13631504, "syncFetchTimeoutMs", i);
            C18N.A0U(c0m4).markerPoint(13631504, "sync_fetched");
            if (AbstractC28171Cy.A00()) {
                MobileConfigManagerHolderImpl mobileConfigManagerHolderImplA00 = C1Ao.A00(interfaceC90144ImAxm);
                if (mobileConfigManagerHolderImplA00 != null) {
                    boolean z = mobileConfigManagerHolderImplA00.isNetworkServiceSet();
                    String strA00 = AnonymousClass000.A00(95);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("MobileConfig sync update. result? ");
                    sbA0k.append(zTryUpdateConfigsSynchronously);
                    sbA0k.append(", isFetchNeeded? ");
                    sbA0k.append(interfaceC90144ImAxm.isFetchNeeded());
                    sbA0k.append(", isNetworkServiceSet? ");
                    sbA0k.append(z);
                    sbA0k.append(", time? ");
                    sbA0k.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    Log.w(strA00, AnonymousClass001.A0e("ms", sbA0k));
                }
            }
            if (!zTryUpdateConfigsSynchronously && AbstractC28171Cy.A00() && interfaceC90144ImAxm.isFetchNeeded()) {
                C18960nH.A02(C45143LQj.class, String.format("Unable to finish downloading config values after: %d ms", Integer.valueOf(i)));
            }
            Iterator it3 = set.iterator();
            while (it3.hasNext()) {
                ((MobileConfigSampledAccessListenerImpl) it3.next()).A01(zTryUpdateConfigsSynchronously ? C0RG.A0C : C0RG.A01);
            }
            Map map = ((C49072Ej) c45143LQj.A00.get()).A00;
            synchronized (map) {
                map.clear();
            }
            ((AbstractC36448HTg) c45143LQj.A02.get()).A04(new C49290NlQ());
            C18N.A0U(c0m4).markerEnd(13631504, (short) 2);
        } catch (Exception e) {
            C0M4 c0m42 = c45143LQj.A05;
            C18N.A0U(c0m42).markerAnnotate(13631504, "exception", AnonymousClass001.A0X(e));
            C18N.A0U(c0m42).markerEnd(13631504, (short) 3);
            if (e instanceof IOException) {
                return;
            }
            ((C1072952e) c45143LQj.A03.get()).A01(C45143LQj.class.toString(), e, 13636332);
        }
    }
}
