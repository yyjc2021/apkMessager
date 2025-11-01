package com.facebook.papaya.p085fb.messenger;

import android.content.Context;
import android.os.Bundle;
import androidx.work.WorkerParameters;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker;
import com.facebook.papaya.client.transport.batch.ITransport;
import com.facebook.papaya.p085fb.client.executor.analytics.mldwfalco.AnalyticsMldwFalcoExecutorFactory;
import com.facebook.papaya.p085fb.client.transport.batch.FBTransport;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC10760Rg;
import p000X.AbstractC118225hH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC44838L7w;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C118725iW;
import p000X.C118735iX;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1F6;
import p000X.C271818c;
import p000X.C47291Mfe;
import p000X.C48609NCd;
import p000X.ECF;
import p000X.HTL;

/* loaded from: classes9.dex */
public class MessengerPapayaBatchFederatedAnalyticsWorker extends FederatedAnalyticsWorker {
    public static final String BATCH_ENGINE_QPL_ANNOTATION = "batch";
    public static final String TAG = "MessengerPapayaBatchFederatedAnalyticsWorker";
    public final C0M4 fbCask;
    public final C0M4 mMessengerPapayaBatchSharedPreferences;
    public final C118735iX mPigeonLogger;
    public final C118725iW mQPLLogger;
    public final C0M4 mScheduledExecutorService;

    public MessengerPapayaBatchFederatedAnalyticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.mScheduledExecutorService = C271818c.A00(16431);
        this.fbCask = C271818c.A00(131131);
        this.mMessengerPapayaBatchSharedPreferences = C271818c.A00(131455);
        HTL htlA0s = AbstractC36435HSq.A0s(772);
        HTL htlA0s2 = AbstractC36435HSq.A0s(773);
        String strA0k = AbstractC10760Rg.A0k(getPopulationName(), "_", BATCH_ENGINE_QPL_ANNOTATION);
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        this.mQPLLogger = htlA0s.A1A(fbUserSessionA0N, strA0k);
        this.mPigeonLogger = htlA0s2.A1B(fbUserSessionA0N, strA0k);
    }

    private AnalyticsMldwFalcoExecutorFactory getAnalyticsMldwFalcoExecutorFactory(FbUserSession fbUserSession) {
        try {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("mldw_store_path", AbstractC10760Rg.A0Z(AbstractC44838L7w.A00(fbUserSession, this.fbCask), "/falco.db"));
            bundleA0G.putBoolean("enforce_secure_aggregation", false);
            C47291Mfe c47291Mfe = AnalyticsMldwFalcoExecutorFactory.Companion;
            return new AnalyticsMldwFalcoExecutorFactory(this.mAppContext, bundleA0G);
        } catch (IOException e) {
            C18960nH.A0H(TAG, "Failed to create mldw store path", e);
            return null;
        }
    }

    @Override // com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker
    public ImmutableSet getClientTags(FbUserSession fbUserSession) {
        C1F6 c1f6 = new C1F6();
        String strA0v = C18N.A0v(C1CO.A08(), 36879840497697773L);
        if (!strA0v.isEmpty()) {
            c1f6.A08(strA0v);
        }
        return c1f6.build();
    }

    @Override // com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker
    public ImmutableMap getExecutorFactories(FbUserSession fbUserSession) {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        AnalyticsMldwFalcoExecutorFactory analyticsMldwFalcoExecutorFactory = getAnalyticsMldwFalcoExecutorFactory(fbUserSession);
        if (analyticsMldwFalcoExecutorFactory != null) {
            builderA0O.put(C18N.A0v(C1CO.A08(), 36879840497959918L), analyticsMldwFalcoExecutorFactory);
        }
        return builderA0O.build();
    }

    @Override // com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker
    public String getExecutorName(FbUserSession fbUserSession) {
        return C18N.A0v(C1CO.A08(), 36879840497959918L);
    }

    @Override // com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker
    public String getLocalDataDirectoryPath(FbUserSession fbUserSession) {
        try {
            return AbstractC44838L7w.A00(fbUserSession, this.fbCask);
        } catch (IOException e) {
            throw C18N.A0r("Failed to create local data directory", e);
        }
    }

    @Override // com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker
    public ImmutableMap getLogSinks() {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.put("papaya_m4a_pigeon_logger", this.mPigeonLogger);
        return ECF.A16(builderA0O, "papaya_m4a_qpl_logger", this.mQPLLogger);
    }

    @Override // com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker
    public String getPopulationName() {
        AbstractC93764aE.A0i();
        return C18N.A0v(C1CO.A08(), 36879840498090991L);
    }

    @Override // com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker
    public ScheduledExecutorService getScheduledExecutorService() {
        return (ScheduledExecutorService) this.mScheduledExecutorService.get();
    }

    @Override // com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker
    public String getSharedDataDirectoryPath() {
        try {
            return AbstractC44838L7w.A00(AbstractC22358AkJ.A0N(this.mAppContext), this.fbCask);
        } catch (IOException e) {
            throw C18N.A0r("Failed to create shared data directory", e);
        }
    }

    @Override // com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker
    public C48609NCd getSharedPreferences() {
        return (C48609NCd) this.mMessengerPapayaBatchSharedPreferences.get();
    }

    @Override // com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker
    public ITransport getTransport(FbUserSession fbUserSession) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("access_token", ((ViewerContext) AbstractC272018e.A07(this.mAppContext, 66264)).mAuthToken);
        bundleA0G.putString("user_agent", (String) AbstractC272018e.A05(98450));
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        bundleA0G.putInt("acs_config", AbstractC118225hH.A00(mobileConfigUnsafeContext.Ac4(2342159899756343156L) ? mobileConfigUnsafeContext.Ac4(2342159899756408693L) ? C0RG.A0C : C0RG.A01 : C0RG.A00));
        bundleA0G.putBoolean("singleton_http_client", false);
        bundleA0G.getString("base_url_override", "");
        return new FBTransport(this.mAppContext, bundleA0G);
    }

    @Override // com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker
    public boolean isFederatedAnalyticsEnabled(FbUserSession fbUserSession) {
        return false;
    }

    @Override // com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker
    public void onWorkComplete(boolean z, Throwable th) {
        C118725iW c118725iW = this.mQPLLogger;
        if (z) {
            c118725iW.A01();
        } else {
            Preconditions.checkNotNull(th);
            c118725iW.A04(th);
        }
    }

    @Override // com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker
    public void onWorkStart() {
        this.mQPLLogger.A02();
        this.mQPLLogger.A03("engine", BATCH_ENGINE_QPL_ANNOTATION);
    }
}
