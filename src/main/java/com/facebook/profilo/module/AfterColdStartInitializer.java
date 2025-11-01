package com.facebook.profilo.module;

import com.facebook.profilo.provider.network.NetworkTigonLigerProvider;
import com.facebook.tigon.TigonXplatService;
import com.facebook.tigon.fbtigon.FBTigonService;
import java.util.Arrays;
import java.util.concurrent.Executor;
import p000X.AbstractC24870yj;
import p000X.AnonymousClass001;
import p000X.C01l;
import p000X.C0M4;
import p000X.C18N;
import p000X.C271818c;
import p000X.C82153rZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class AfterColdStartInitializer {
    public final C0M4 A02 = C271818c.A00(65859);
    public final C0M4 A01 = C271818c.A00(66314);
    public final C0M4 A00 = C271818c.A00(32866);

    public void A00() {
        if (C01l.A06()) {
            C01l c01lA00 = C01l.A00();
            if (!((C82153rZ) this.A00.get()).A01()) {
                c01lA00.A08();
            }
            TigonXplatService tigonXplatService = (TigonXplatService) this.A02.get();
            Executor executorA14 = C18N.A14(this.A01);
            NetworkTigonLigerProvider networkTigonLigerProvider = new NetworkTigonLigerProvider("profilo_network", new Runnable() { // from class: X.5gV
                public static final String __redex_internal_original_name = "NetworkTigonLigerProvider$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C20050pB.loadLibrary("profilo_network");
                }
            });
            if (tigonXplatService == null) {
                throw AnonymousClass001.A0L("Need exactly one of TigonVideoService or FBTigonService");
            }
            networkTigonLigerProvider.A00 = (FBTigonService) tigonXplatService;
            networkTigonLigerProvider.A01 = executorA14;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            synchronized (c01lA00) {
                if (networkTigonLigerProvider.requiresSynchronousCallbacks()) {
                    AbstractC24870yj[] abstractC24870yjArr = c01lA00.A06;
                    AbstractC24870yj[] abstractC24870yjArr2 = (AbstractC24870yj[]) Arrays.copyOf(abstractC24870yjArr, abstractC24870yjArr.length + 1);
                    abstractC24870yjArr2[abstractC24870yjArr2.length - 1] = networkTigonLigerProvider;
                    c01lA00.A06 = abstractC24870yjArr2;
                } else {
                    AbstractC24870yj[] abstractC24870yjArr3 = c01lA00.A05;
                    AbstractC24870yj[] abstractC24870yjArr4 = (AbstractC24870yj[]) Arrays.copyOf(abstractC24870yjArr3, abstractC24870yjArr3.length + 1);
                    abstractC24870yjArr4[abstractC24870yjArr4.length - 1] = networkTigonLigerProvider;
                    c01lA00.A05 = abstractC24870yjArr4;
                }
            }
        }
    }
}
