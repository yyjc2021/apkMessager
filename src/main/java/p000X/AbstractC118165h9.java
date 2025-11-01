package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.papaya.client.engine.impl.EngineFactory;
import com.facebook.papaya.client.type.PapayaRestrictions;
import com.facebook.papaya.p085fb.client.transport.FBTransport;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaExecutionJobService;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.MoreExecutors;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import redex.C$StoreFenceHelper;

/* renamed from: X.5h9 */
/* loaded from: classes4.dex */
public abstract class AbstractC118165h9 extends AbstractC878046y {
    public static final C118685iS A00(Object obj) throws IOException {
        List listAsList;
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
        C24750yX.A0G(anonymousClass473, 0);
        Context contextA00 = FbInjector.A00();
        C118175hA c118175hA = (C118175hA) C1C7.A02(null, anonymousClass473, 49300);
        try {
            ImmutableList immutableListA03 = c118175hA.A03();
            HashMap mapA0w = AnonymousClass001.A0w();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            Bundle bundleA0G = C18N.A0G();
            C4GG it = immutableListA03.iterator();
            while (it.hasNext()) {
                InterfaceC164607mT interfaceC164607mT = (InterfaceC164607mT) it.next();
                if (interfaceC164607mT.BX8()) {
                    mapA0w.put(interfaceC164607mT.getName(), interfaceC164607mT.AnE());
                    bundleA0G.putBundle(interfaceC164607mT.getName(), interfaceC164607mT.AnD() == null ? C18N.A0G() : interfaceC164607mT.AnD());
                    mapA0w2.put(interfaceC164607mT.getName(), interfaceC164607mT.AnG());
                }
            }
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A09(c118175hA.A07);
            long jAxI = mobileConfigUnsafeContext.AxI(36594268118452324L);
            long jAxI2 = mobileConfigUnsafeContext.AxI(36594268119107686L);
            long jAxI3 = mobileConfigUnsafeContext.AxI(36594268119042149L);
            boolean zAc4 = mobileConfigUnsafeContext.Ac4(2342155802356291326L);
            boolean zAc42 = mobileConfigUnsafeContext.Ac4(2342155802356750080L);
            boolean zAc43 = mobileConfigUnsafeContext.Ac4(2342155802356815617L);
            C118195hD c118195hD = new C118195hD();
            c118195hD.A01(EnumC118205hE.A04, jAxI);
            c118195hD.A01(EnumC118205hE.A05, jAxI2);
            c118195hD.A01(EnumC118205hE.A06, jAxI3 * 1048576);
            c118195hD.A01(EnumC118205hE.A02, AbstractC93754aD.A07(zAc4 ? 1 : 0));
            c118195hD.A01(EnumC118205hE.A0A, AbstractC93754aD.A07(zAc42 ? 1 : 0));
            c118195hD.A01(EnumC118205hE.A03, zAc43 ? 1L : 0L);
            PapayaRestrictions papayaRestrictionsA00 = c118195hD.A00();
            Bundle bundleA0G2 = C18N.A0G();
            bundleA0G2.putString("access_token", ((ViewerContext) c118175hA.A0C.get()).mAuthToken);
            bundleA0G2.putString("user_agent", (String) c118175hA.A0A.get());
            MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
            bundleA0G2.putInt("acs_config", AbstractC118225hH.A00(mobileConfigUnsafeContext2.Ac4(2342159899756343156L) ? mobileConfigUnsafeContext2.Ac4(2342159899756408693L) ? C0RG.A0C : C0RG.A01 : C0RG.A00));
            bundleA0G2.putBoolean(AbstractC44809L6o.A00(551), false);
            bundleA0G2.getString("base_url_override", "");
            if (C18N.A1X(C1CO.A03(), 72339846403722444L)) {
                C118655iP c118655iP = (C118655iP) c118175hA.A06.get();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                listAsList = arrayListA0t;
                if (c118655iP.A02) {
                    arrayListA0t.add(new Runnable() { // from class: X.O6m
                        public static final String __redex_internal_original_name = "PapayaUtils$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C28061Ce c28061Ce = C118655iP.A03;
                            C20050pB.loadLibrary("torch-code-gen", 16);
                        }
                    });
                    listAsList = arrayListA0t;
                }
            } else {
                listAsList = Arrays.asList(new Runnable[0]);
            }
            C1F6 c1f6 = new C1F6();
            String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36879840497697773L);
            if (!strBGD.isEmpty()) {
                c1f6.A08(strBGD);
            }
            ImmutableSet immutableSetBuild = c1f6.build();
            HybridData hybridData = HybridData.$redex_init_class;
            ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "federated", (Object) new EngineFactory(contextA00, mapA0w, bundleA0G, mapA0w2, listAsList, new FBTransport(contextA00, bundleA0G2), null));
            ComponentName componentName = new ComponentName(contextA00, (Class<?>) MessengerPapayaExecutionJobService.class);
            EnumC118635iH enumC118635iH = EnumC118635iH.INFO;
            String canonicalPath = ((File) c118175hA.A0B.get()).getCanonicalPath();
            String canonicalPath2 = ((File) c118175hA.A08.get()).getCanonicalPath();
            C24750yX.A0J(immutableSetBuild, immutableMapM424of);
            C118675iR c118675iR = new C118675iR();
            c118675iR.A06 = MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME;
            c118675iR.A04 = immutableSetBuild;
            c118675iR.A03 = immutableMapM424of;
            c118675iR.A01 = papayaRestrictionsA00;
            c118675iR.A00 = componentName;
            c118675iR.A02 = enumC118635iH;
            c118675iR.A05 = canonicalPath;
            c118675iR.A07 = canonicalPath2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C118685iS c118685iS = new C118685iS();
            C118695iT c118695iT = new C118695iT();
            c118685iS.A01 = c118695iT;
            C118705iU c118705iU = new C118705iU();
            c118685iS.A02 = c118705iU;
            c118685iS.A03 = MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor(new ThreadFactoryC51032Oiq("com.facebook.papaya.api_run_thread", 1)));
            c118685iS.A04 = MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor(new ThreadFactoryC51032Oiq("com.facebook.papaya.api_stop_thread", 1)));
            C24750yX.A0G(contextA00, 1);
            C118715iV c118715iV = new C118715iV();
            c118715iV.A02 = c118675iR;
            c118715iV.A03 = c118705iU;
            c118715iV.A01 = c118695iT;
            c118715iV.A00 = contextA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c118685iS.A00 = c118715iV;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ImmutableMap.Builder builderA0O = C18O.A0O();
            builderA0O.put("qpl_sink", C118175hA.A00(c118175hA));
            builderA0O.put("pigeon_sink", C118175hA.A01(c118175hA));
            C4GG c4ggA0e = C18N.A0e((ImmutableCollection) builderA0O.build().entrySet());
            while (c4ggA0e.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0e);
                C24750yX.A0F(entryA13);
                Object key = entryA13.getKey();
                Object value = entryA13.getValue();
                C24750yX.A0F(key);
                C118705iU c118705iU2 = c118685iS.A02;
                synchronized (c118705iU2) {
                    c118705iU2.A00.put(key, value);
                }
            }
            return c118685iS;
        } catch (Exception e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
