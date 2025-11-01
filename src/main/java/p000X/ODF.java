package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.effectmetadatamanager.models.EffectAssetMetadataWithLastFetchTimestamp;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.SettableFuture;
import com.google.gson.Gson;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ODF implements Runnable {
    public static final String __redex_internal_original_name = "MessengerWithoutMsysARDeliveryFacadeFactory$getARDeliveryFacadeAsync$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ OTQ A01;
    public final /* synthetic */ MY6 A02;

    public ODF(FbUserSession fbUserSession, OTQ otq, MY6 my6) {
        this.A02 = my6;
        this.A01 = otq;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MY6 my6 = this.A02;
        if (my6.A07 == null) {
            FbUserSession fbUserSession = this.A00;
            synchronized (my6) {
                if (my6.A07 == null) {
                    SettableFuture settableFutureA0f = C18N.A0f();
                    ((NiS) AbstractC165617oR.A0m(my6.A01, fbUserSession, 131779)).AlB(new Ni0(settableFutureA0f));
                    SettableFuture settableFutureA0f2 = C18N.A0f();
                    Context context = my6.A00;
                    C175138Fk c175138Fk = (C175138Fk) C273418w.A0D(my6.A02);
                    C4JT c4jt = (C4JT) AbstractC165617oR.A0m(my6.A01, fbUserSession, 16586);
                    ExecutorService executorServiceA18 = ECH.A18(my6.A03);
                    C49277NlB c49277NlB = C49277NlB.A00;
                    LVw lVw = (LVw) C273418w.A0D(my6.A04);
                    C24750yX.A0G(context, 1);
                    AbstractC22363AkO.A1V(c175138Fk, c4jt, executorServiceA18, c49277NlB, lVw);
                    MYG myg = new MYG();
                    myg.A01 = context;
                    myg.A06 = c175138Fk;
                    myg.A05 = c4jt;
                    myg.A09 = executorServiceA18;
                    myg.A04 = c49277NlB;
                    myg.A03 = lVw;
                    Map mapA1D = AbstractC44812L6r.A1D();
                    C24750yX.A0C(mapA1D);
                    myg.A08 = mapA1D;
                    SharedPreferences sharedPreferences = context.getSharedPreferences("asset_metadata_sharedpref_key", 0);
                    C24750yX.A0C(sharedPreferences);
                    myg.A02 = sharedPreferences;
                    myg.A07 = new Gson();
                    AbstractC93764aE.A0g();
                    myg.A00 = C18N.A0B(C1CO.A08(), 36597321840004903L);
                    SharedPreferences sharedPreferences2 = myg.A02;
                    Map<String, ?> all = sharedPreferences2.getAll();
                    SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                    long jNow = myg.A04.now();
                    C24750yX.A0F(all);
                    Iterator itA12 = AnonymousClass001.A12(all);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        String strA0j = AnonymousClass001.A0j(entryA13);
                        EffectAssetMetadataWithLastFetchTimestamp effectAssetMetadataWithLastFetchTimestamp = (EffectAssetMetadataWithLastFetchTimestamp) myg.A07.A06((String) entryA13.getValue(), EffectAssetMetadataWithLastFetchTimestamp.class);
                        if (effectAssetMetadataWithLastFetchTimestamp == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (effectAssetMetadataWithLastFetchTimestamp.lastFetchTimestamp + myg.A00 <= jNow) {
                            editorEdit.remove(strA0j);
                        } else {
                            myg.A08.put(strA0j, effectAssetMetadataWithLastFetchTimestamp);
                        }
                    }
                    editorEdit.apply();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    settableFutureA0f2.set(myg);
                    try {
                        try {
                            Object obj = settableFutureA0f2.get();
                            if (obj == null) {
                                throw AnonymousClass001.A0O();
                            }
                            MYG myg2 = (MYG) obj;
                            Object obj2 = settableFutureA0f.get();
                            if (obj2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            NjK njK = (NjK) obj2;
                            QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(my6.A05);
                            C18Q.A0W(myg2, njK, quickPerformanceLoggerA0C);
                            C48015Ms7 c48015Ms7 = new C48015Ms7();
                            c48015Ms7.A00 = myg2;
                            c48015Ms7.A01 = njK;
                            c48015Ms7.A02 = quickPerformanceLoggerA0C;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            my6.A07 = c48015Ms7;
                        } catch (InterruptedException e) {
                            C18960nH.A0J("MessengerWithoutMsysARDeliveryFacadeFactory", "error constructing underlying components", e);
                        }
                    } catch (ExecutionException e2) {
                        C18960nH.A0J("MessengerWithoutMsysARDeliveryFacadeFactory", "error constructing underlying components", e2);
                    }
                }
            }
            if (my6.A07 == null) {
                return;
            }
        }
        this.A01.Bwe(my6.A07);
    }
}
