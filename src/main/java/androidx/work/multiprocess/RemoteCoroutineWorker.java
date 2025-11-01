package androidx.work.multiprocess;

import android.content.Context;
import com.facebook.advancedcryptotransport.backgroundsync.daemon.BackgroundSyncDaemon;
import com.facebook.advancedcryptotransport.backgroundsync.worker.BackgroundSyncCoroutineWorker;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messenger.mcp.integration.MCPPluginsRegistryIntegration;
import com.facebook.messenger.mcp.sessionlesscontext.MessengerSessionlessMCPContext;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC44810L6p;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C09O;
import p000X.C09a;
import p000X.C0K9;
import p000X.C0OQ;
import p000X.C0PP;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C19p;
import p000X.C23940wd;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C42668KGm;
import p000X.C48084MtM;
import p000X.C48153Mum;
import p000X.C48970NeH;
import p000X.C48971NeI;
import p000X.C48972NeJ;
import p000X.C48973NeK;
import p000X.C48974NeL;
import p000X.C82913sv;
import p000X.InterfaceC09350Kg;
import p000X.L9C;
import p000X.MaP;
import p000X.NBV;
import p000X.NBW;
import p000X.OZC;
import p000X.OZD;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class RemoteCoroutineWorker extends RemoteListenableWorker {
    public Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        BackgroundSyncCoroutineWorker backgroundSyncCoroutineWorker = (BackgroundSyncCoroutineWorker) this;
        String strA01 = backgroundSyncCoroutineWorker.mWorkerParams.A02.A01("userId");
        if (strA01 == null || strA01.length() == 0) {
            throw AnonymousClass001.A0P("User Id must not be null or empty");
        }
        String strA012 = backgroundSyncCoroutineWorker.mWorkerParams.A02.A01("payload");
        HashMap map = null;
        if (strA012 != null) {
            try {
                JSONObject jSONObjectA18 = C18N.A18(strA012);
                Iterator<String> itKeys = jSONObjectA18.keys();
                C24750yX.A0C(itKeys);
                map = new HashMap(C05A.A0C(C09O.A0A(new L9C(jSONObjectA18, 27), C09O.A05(new L9C(jSONObjectA18, 26), C0K9.A0C(itKeys)))));
            } catch (JSONException e) {
                C18960nH.A0H("ArmadilloNotificationPayloadHelper", "Failed to parse notification payload into HashMap.", e);
            }
        }
        String strA013 = backgroundSyncCoroutineWorker.mWorkerParams.A02.A01("requestLoggingContext");
        HashMap map2 = null;
        if (strA013 != null) {
            try {
                HashMap mapA0w = AnonymousClass001.A0w();
                JSONObject jSONObjectA182 = C18N.A18(strA013);
                Iterator<String> itKeys2 = jSONObjectA182.keys();
                C24750yX.A0C(itKeys2);
                while (itKeys2.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itKeys2);
                    mapA0w.put(strA0h, jSONObjectA182.get(strA0h));
                }
                map2 = mapA0w;
            } catch (JSONException e2) {
                C18960nH.A0H("BackgroundSyncCoroutineWorker", "Failed to parse background sync worker logging context into HashMap", e2);
            }
        }
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(backgroundSyncCoroutineWorker.A00);
        OZC ozc = NBV.A00;
        if (ozc != null) {
            AbstractC93764aE.A0h();
            C82913sv.A02((C82913sv) C273418w.A0D(((C48970NeH) ozc).A00), null, C0RG.A0J, null, null, C48970NeH.A00(map), C48970NeH.A01(map), null, null);
        }
        C0PP c0ppA15 = AbstractC22357AkI.A15(interfaceC09350Kg);
        MaP maP = C48153Mum.A06;
        Context context = backgroundSyncCoroutineWorker.mAppContext;
        C24750yX.A0C(context);
        synchronized (maP) {
            if (C48153Mum.A05 == null) {
                FbUserSession fbUserSessionA0A = AbstractC44810L6p.A0A(AbstractC272018e.A07(context, 65552));
                C48153Mum c48153Mum = new C48153Mum();
                c48153Mum.A04 = fbUserSessionA0A;
                c48153Mum.A00 = context;
                c48153Mum.A02 = C48972NeJ.A00;
                c48153Mum.A03 = C48973NeK.A00;
                c48153Mum.A01 = C48971NeI.A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C48153Mum.A05 = c48153Mum;
                OZD ozd = NBW.A00;
                if (ozd == null) {
                    throw AnonymousClass001.A0O();
                }
                L9C l9c = new L9C(c48153Mum, 25);
                MCPPluginsRegistryIntegration.nativePreregisterMCPPluginsRegistry((MessengerSessionlessMCPContext) C273418w.A0D(((C48974NeL) ozd).A01));
                C09a.A00();
                C23940wd.A04(context, new C0OQ(new C42668KGm(l9c, 1)));
                String str = (String) AbstractC272018e.A07(context, 66274);
                BackgroundSyncDaemon.LoginCallback loginCallback = c48153Mum.A02;
                BackgroundSyncDaemon.LogoutCallback logoutCallback = c48153Mum.A03;
                BackgroundSyncDaemon.HandlingCompletionCallback handlingCompletionCallback = c48153Mum.A01;
                AbstractC93764aE.A0j(1, loginCallback, logoutCallback, handlingCompletionCallback);
                BackgroundSyncDaemon.initialize(str, loginCallback, logoutCallback, handlingCompletionCallback);
            }
            if (C48153Mum.A05 == null) {
                throw AnonymousClass001.A0O();
            }
        }
        BackgroundSyncDaemon.handlePushNotificationWithConfigs(strA01, map, new C48084MtM(backgroundSyncCoroutineWorker, fbUserSessionA04, map, c0ppA15), map2);
        return c0ppA15.A00();
    }
}
