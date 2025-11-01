package com.facebook.privacy.acs.falco;

import android.content.Context;
import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC272018e;
import p000X.AbstractC56249Ryy;
import p000X.C056102c;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1OB;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C42T;
import p000X.C42V;
import p000X.C44P;
import p000X.C4JT;
import p000X.C4T1;
import p000X.C56843SYg;
import p000X.InterfaceC056402f;
import p000X.InterfaceC60124U9c;
import p000X.InterfaceC90234Iy;

/* loaded from: classes2.dex */
public class FalcoACSProvider implements C44P {
    public static final String ACS_TOKEN_FORMAT_STRING = "anon_cred.{\\\"config_id\\\":\\\"%s\\\",\\\"cred\\\":\\\"%s\\\",\\\"tag\\\":\\\"%s\\\"}";
    public static final String CONFIG_ID = "config_id";
    public static final String CREDENTIAL = "cred";
    public static final String LOG_TAG = "FalcoACSProvider";
    public static final String PROJECT_NAME = "LOG_Falco";
    public static final String TAG = "tag";
    public static final int TOKEN_FETCH_TIMEOUT = 5000;
    public static final byte[] sData = new byte[0];
    public Context mContext;
    public C42V mFalcoAnonCredProvider;
    public C4T1 mRedeemableToken;
    public boolean mInit = false;
    public C0M4 mExecutorService = new C271818c(16437);

    public FalcoACSProvider(Context context) {
        this.mContext = context;
    }

    private void reedemToken(final CountDownLatch countDownLatch) throws C56843SYg {
        this.mFalcoAnonCredProvider.A00(new InterfaceC60124U9c() { // from class: X.3T6
            @Override // p000X.InterfaceC60124U9c
            public void CXw(C4T1 c4t1) {
                this.A00.mRedeemableToken = c4t1;
                countDownLatch.countDown();
            }

            @Override // p000X.InterfaceC60124U9c
            public void onFailure(Throwable th) {
                C18960nH.A0I(FalcoACSProvider.LOG_TAG, "Failed to redeem token", th);
                countDownLatch.countDown();
            }
        }, sData);
    }

    @Override // p000X.C44P
    public String getClaim() throws C56843SYg, InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        reedemToken(countDownLatch);
        try {
            countDownLatch.await(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            C18960nH.A0I(LOG_TAG, "timeout when redeeming token", e);
        }
        C4T1 c4t1 = this.mRedeemableToken;
        if (c4t1 != null) {
            return String.format(ACS_TOKEN_FORMAT_STRING, c4t1.A02, Base64.encodeToString(c4t1.A04, 2), Base64.encodeToString(this.mRedeemableToken.A06, 2));
        }
        return null;
    }

    @Override // p000X.C44P
    public void init() {
        InterfaceC056402f interfaceC056402fA00;
        if (this.mInit) {
            return;
        }
        try {
            Context applicationContext = this.mContext.getApplicationContext();
            C24750yX.A0G(applicationContext, 1);
            interfaceC056402fA00 = new C056102c(applicationContext).A00().A00("falco_anon_cred_provider");
        } catch (IllegalStateException e) {
            C18960nH.A0I(LOG_TAG, "Failed to create LSP store.", e);
            interfaceC056402fA00 = null;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(this.mContext, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C4JT c4jt = (C4JT) C1C7.A04(fbUserSessionA06, 16586);
        C0M4 c0m4 = this.mExecutorService;
        if (c0m4 != null) {
            C42T c42t = new C42T(fbUserSessionA06, c4jt, null, (ExecutorService) c0m4.get());
            final C1OB c1ob = (C1OB) C1C7.A04(fbUserSessionA06, 16586);
            c0m4 = this.mExecutorService;
            if (c0m4 != null) {
                final ExecutorService executorService = (ExecutorService) c0m4.get();
                this.mFalcoAnonCredProvider = new C42V(interfaceC056402fA00, new AbstractC56249Ryy(c1ob, executorService) { // from class: X.42U
                    public final String A00 = FalcoACSProvider.PROJECT_NAME;

                    @Override // p000X.AbstractC57295Ski
                    public /* bridge */ /* synthetic */ String A00(Object obj) {
                        return ((HT4) obj).A0t(99);
                    }

                    @Override // p000X.AbstractC57295Ski
                    public /* bridge */ /* synthetic */ String A01(Object obj) {
                        return ((HT4) obj).A0t(3076010);
                    }

                    @Override // p000X.AbstractC57295Ski
                    public /* bridge */ /* synthetic */ String A02(Object obj) {
                        return ((HT4) obj).A0t(115);
                    }

                    @Override // p000X.AbstractC56249Ryy
                    public /* bridge */ /* synthetic */ C84793wt A03(C57190SiM c57190SiM, ImmutableList immutableList) {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        C4GG it = immutableList.iterator();
                        while (it.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it);
                            C58472je c58472je = new C58472je(105);
                            c58472je.A0A("issue_data", strA0h);
                            builder.add((Object) c58472je);
                        }
                        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                        String str = c57190SiM.A05;
                        C24750yX.A0G(str, 0);
                        graphQlQueryParamSet.A06("configId", str);
                        String str2 = this.A00;
                        C24750yX.A0G(str2, 0);
                        graphQlQueryParamSet.A06("projectName", str2);
                        ImmutableList immutableListBuild = builder.build();
                        C24750yX.A0G(immutableListBuild, 0);
                        graphQlQueryParamSet.A07("issueElement", immutableListBuild);
                        return C18O.A0F(graphQlQueryParamSet, new C84783ws(C4Q3.class, null, "FalcoACSIssueQuery", null, "fbandroid", null, 1565947353, 0, 2815206551L, 2815206551L, false, true));
                    }

                    @Override // p000X.AbstractC56249Ryy
                    public /* bridge */ /* synthetic */ ImmutableList A04(InterfaceC39441nf interfaceC39441nf) {
                        C4Q3 c4q3 = (C4Q3) interfaceC39441nf;
                        if (c4q3.A0w() == null) {
                            return null;
                        }
                        ImmutableList immutableListA0c = c4q3.A0w().A0c(858523452, C4Pw.class, 61861153);
                        C24750yX.A0C(immutableListA0c);
                        return immutableListA0c;
                    }

                    @Override // p000X.AbstractC56249Ryy
                    public /* bridge */ /* synthetic */ ImmutableList A05(InterfaceC39441nf interfaceC39441nf) {
                        C4Q3 c4q3 = (C4Q3) interfaceC39441nf;
                        if (c4q3.A0w() == null) {
                            return null;
                        }
                        ImmutableList immutableListA0c = c4q3.A0w().A0c(106940740, C91704Px.class, 1791269295);
                        C24750yX.A0C(immutableListA0c);
                        return immutableListA0c;
                    }
                }, c42t, PROJECT_NAME);
                this.mInit = true;
                return;
            }
        }
        Preconditions.checkNotNull(c0m4);
        throw C0RU.createAndThrow();
    }

    public boolean isACSEnabled() {
        return true;
    }
}
