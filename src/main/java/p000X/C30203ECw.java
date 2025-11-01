package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.location.providers.FbLocationStatusMonitor;
import com.facebook.messaging.captiveportal.CaptivePortalNotificationManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.push.mqtt.service.ClientSubscriptionAutoSubscriber;
import com.facebook.sync.SyncInitializer;
import com.facebook.zero.statechange.ZeroStateChangeReporter;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ECw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30203ECw implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f1612$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C30203ECw(Object obj, Object obj2, int i) {
        this.f1612$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00;
        int i;
        InterfaceC36395HQu interfaceC36395HQu;
        switch (this.f1612$t) {
            case 0:
                iA00 = C0D8.A00(1027960677);
                if (!c0nl.isInitialStickyBroadcast()) {
                    FbLocationStatusMonitor.A00((FbUserSession) this.A01, (FbLocationStatusMonitor) this.A00);
                }
                i = -1073945128;
                break;
            case 1:
                iA00 = C0D8.A00(851528783);
                C4C0 c4c0 = (C4C0) this.A01;
                ((FbSharedPreferences) C272118f.A01(65663)).edit().putBoolean(C1DM.A14, true).commit();
                c4c0.A05(C42271tO.A02);
                i = -598631036;
                break;
            case 2:
                iA00 = C18P.A04(intent, -1945780684);
                if (C24750yX.areEqual(EnumC28011By.A09.dbName, intent.getStringExtra("folder_name"))) {
                    C124135su.A00((FbUserSession) this.A00, (C124135su) this.A01);
                }
                i = -1869299570;
                break;
            case 3:
                iA00 = C0D8.A00(-1941243341);
                CaptivePortalNotificationManager.A00((FbUserSession) this.A00, (CaptivePortalNotificationManager) this.A01);
                i = 2011251652;
                break;
            case 4:
                iA00 = C18P.A04(intent, -529363900);
                if (C24750yX.areEqual(EnumC28011By.A0N.dbName, intent.getStringExtra("folder_name"))) {
                    C5t4 c5t4 = (C5t4) this.A01;
                    C5t4.A00(c5t4.A00, c5t4);
                }
                i = -181120418;
                break;
            case 5:
                iA00 = C0D8.A00(1746014091);
                C24750yX.A0G(intent, 1);
                C4C0 c4c02 = (C4C0) this.A01;
                Object obj = this.A00;
                int intExtra = intent.getIntExtra("EXTRA_BADGE_COUNT_MARKETPLACE", 0);
                C272118f.A01(100190);
                C24750yX.A0G(obj, 0);
                c4c02.A05((((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315249863501408L) && ((FbSharedPreferences) C272118f.A01(65663)).Ac7(C1DM.A2k, false)) ? new C42271tO(0, "RED_WITH_TEXT") : new C42271tO(intExtra, "RED_WITH_TEXT"));
                i = 1943022906;
                break;
            case 6:
                iA00 = C0D8.A00(-749303198);
                C8GR c8gr = (C8GR) this.A01;
                RunnableC35989HAj runnableC35989HAj = new RunnableC35989HAj(c8gr);
                if (C18N.A1X((InterfaceC90164Io) this.A00, 36320871975306166L)) {
                    C273418w.A07(c8gr.A0I).A06(runnableC35989HAj);
                } else {
                    runnableC35989HAj.run();
                }
                i = 259378024;
                break;
            case 7:
                iA00 = C0D8.A00(72178682);
                if (ECI.A0q(intent).intValue() == 1) {
                    ((C5RR) this.A00).A0K.execute(new HBC(this));
                }
                i = 1899985466;
                break;
            case 8:
                iA00 = C0D8.A00(1894044558);
                C24750yX.A0G(intent, 1);
                if (C24750yX.areEqual(EnumC28011By.A0V.dbName, intent.getStringExtra("folder_name"))) {
                    C124095sq.A01((FbUserSession) this.A00, (C124095sq) this.A01);
                }
                i = 1434414839;
                break;
            case 9:
                iA00 = C0D8.A00(-657896783);
                ((ClientSubscriptionAutoSubscriber) this.A00).A01();
                i = 1580751085;
                break;
            case 10:
                iA00 = C0D8.A00(1512208383);
                C97014gX.A01((C97014gX) this.A00, intent.getAction());
                i = -635413855;
                break;
            case 11:
                SyncInitializer syncInitializer = (SyncInitializer) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                if (((C96624fn) syncInitializer.A07.get()).A00()) {
                    String action = intent.getAction();
                    C79a c79a = (C79a) syncInitializer.A0A.get(action);
                    if (c79a == null || !c79a.isEnabled()) {
                        return;
                    }
                    c79a.Cls(fbUserSession, action);
                    return;
                }
                return;
            case 12:
                iA00 = C18P.A04(intent, 1918999206);
                C60K c60k = (C60K) this.A01;
                if (C24750yX.areEqual(c60k.A00, intent.getParcelableExtra("thread_key")) && (interfaceC36395HQu = c60k.A01) != null) {
                    interfaceC36395HQu.CFG(intent.getStringExtra("offline_threading_id"));
                }
                if (intent.getExtras() == null) {
                    new Bundle();
                } else {
                    intent.getExtras();
                }
                i = -476055502;
                break;
            default:
                iA00 = C0D8.A00(-1933588321);
                ZeroStateChangeReporter.A00((ZeroStateChangeReporter) this.A01);
                i = 404810044;
                break;
        }
        C0D8.A01(i, iA00);
    }
}
