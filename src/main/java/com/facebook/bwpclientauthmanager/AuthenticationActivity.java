package com.facebook.bwpclientauthmanager;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import p000X.AbstractC08940Hq;
import p000X.AbstractC21730s9;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22361AkM;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44812L6r;
import p000X.AbstractC76803hP;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0FX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C1OB;
import p000X.C21760sC;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C48431N4w;
import p000X.C48432N4x;
import p000X.C49384NnA;
import p000X.C49385NnB;
import p000X.C49932O4r;
import p000X.C49936O4v;
import p000X.ECI;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC89604Fx;
import p000X.NN8;

/* loaded from: classes9.dex */
public final class AuthenticationActivity extends FbFragmentActivity {
    public FbUserSession A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public Bundle A00 = new Bundle(0);
    public final C273418w A05 = C273518x.A00(131737);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) throws Exception {
        C24750yX.A0G(intent, 0);
        super.A30(intent);
        this.A02 = true;
        String stringExtra = intent.getStringExtra("code");
        String stringExtra2 = intent.getStringExtra("state");
        String stringExtra3 = intent.getStringExtra("error");
        if (stringExtra3 != null || stringExtra == null || stringExtra2 == null) {
            this.A00.putString("operation_type", "get_auth_code");
            boolean zAreEqual = C24750yX.areEqual(stringExtra3, "access_denied");
            C21760sC c21760sC = AbstractC21730s9.A00;
            if (zAreEqual) {
                c21760sC.A00(this, AbstractC76803hP.A03().putExtra("error", "LOGIN_CANCELED_BY_USER"), 0);
                NN8 nn8 = NN8.A00;
                if (this.A01 != null) {
                    nn8.A02(this.A00, AbstractC93754aD.A0K(), C0RG.A0Y, null, null, null);
                    finish();
                    return;
                }
            } else {
                c21760sC.A00(this, AbstractC44812L6r.A0A("error", stringExtra3), 0);
                NN8 nn82 = NN8.A00;
                if (this.A01 != null) {
                    nn82.A02(this.A00, AbstractC93754aD.A0K(), C0RG.A0j, stringExtra3, null, null);
                    finish();
                    return;
                }
            }
        } else {
            NN8 nn83 = NN8.A00;
            if (this.A01 != null) {
                nn83.A02(this.A00, AbstractC93754aD.A0K(), C0RG.A0C, null, null, null);
                FbUserSession fbUserSession = this.A01;
                if (fbUserSession != null) {
                    getApplicationContext();
                    C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
                    Executor executorA18 = ECI.A18();
                    try {
                        Object objA0s = AbstractC36438HSt.A0s(C48431N4w.class);
                        C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.facebook.bwpclientauthmanager.shared.AmazonBwpAccessTokenQuery.BuilderForAuthCode");
                        C49384NnA c49384NnA = (C49384NnA) objA0s;
                        GraphQlQueryParamSet graphQlQueryParamSet = c49384NnA.A01;
                        graphQlQueryParamSet.A06("auth_code", stringExtra);
                        graphQlQueryParamSet.A06("state", stringExtra2);
                        graphQlQueryParamSet.A01(NN8.A00(this.A00), "extra_data");
                        InterfaceC89604Fx interfaceC89604FxACR = c49384NnA.ACR();
                        interfaceC89604FxACR.setMaxToleratedCacheAgeMs(0L);
                        interfaceC89604FxACR.setEnsureCacheWrite(false);
                        SettableFuture settableFutureA06 = c1obA0M.A06(interfaceC89604FxACR);
                        this.A00.putString("operation_type", "get_access_token");
                        if (this.A01 != null) {
                            InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
                            Bundle bundle = this.A00;
                            Object objA0D = C273418w.A0D(this.A05);
                            boolean z = this.A04;
                            C24750yX.A0H(interfaceC12540aGA0K, 1, bundle);
                            C1E6.A0E(new C49932O4r(0, bundle, interfaceC12540aGA0K, this, objA0D, z), settableFutureA06, executorA18);
                            return;
                        }
                    } catch (Exception e) {
                        if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                            throw e;
                        }
                        throw AnonymousClass001.A0U(e);
                    }
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws Exception {
        super.A31(bundle);
        this.A01 = AbstractC22361AkM.A0B(this);
        Bundle bundleExtra = getIntent().getBundleExtra("iab_session_params");
        if (bundleExtra == null) {
            bundleExtra = new Bundle(0);
        }
        this.A00 = bundleExtra;
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession != null) {
            getApplicationContext();
            C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
            try {
                Object objA0n = AbstractC93754aD.A0n(C48432N4x.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.bwpclientauthmanager.shared.AmazonBwpLoginUrlQuery.Builder");
                C49385NnB c49385NnB = (C49385NnB) objA0n;
                c49385NnB.A01.A01(NN8.A00(this.A00), "extra_data");
                InterfaceC89604Fx interfaceC89604FxACR = c49385NnB.ACR();
                interfaceC89604FxACR.setMaxToleratedCacheAgeMs(0L);
                interfaceC89604FxACR.setEnsureCacheWrite(false);
                SettableFuture settableFutureA06 = c1obA0M.A06(interfaceC89604FxACR);
                if (this.A01 != null) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                    boolean zAc4 = mobileConfigUnsafeContext.Ac4(36323186962485245L);
                    boolean zAc42 = mobileConfigUnsafeContext.Ac4(36323186962616319L);
                    Intent intent = (Intent) getIntent().getParcelableExtra("iab_browser_intent");
                    this.A04 = intent == null;
                    this.A00.putString("operation_type", "get_login_url");
                    FbUserSession fbUserSession2 = this.A01;
                    if (fbUserSession2 != null) {
                        InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
                        Bundle bundle2 = this.A00;
                        C18O.A1M(interfaceC12540aGA0K, 2, bundle2);
                        C1E6.A0E(new C49936O4v(intent, bundle2, this, interfaceC12540aGA0K, fbUserSession2, zAc42, zAc4), settableFutureA06, ECI.A18());
                        return;
                    }
                }
            } catch (Exception e) {
                if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                    throw e;
                }
                throw AnonymousClass001.A0U(e);
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void onRestart() {
        int iA00 = C0DX.A00(-1567072400);
        AbstractC08940Hq.A02(this);
        super.onRestart();
        this.A03 = true;
        C0DX.A07(-835427397, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws C0FX {
        int iA00 = C0DX.A00(1558318034);
        super.onResume();
        if (this.A03 && !this.A02) {
            AbstractC21730s9.A00.A00(this, AbstractC76803hP.A03().putExtra("error", "LOGIN_CANCELED_BY_USER"), 0);
            NN8 nn8 = NN8.A00;
            if (this.A01 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            nn8.A02(this.A00, AbstractC93754aD.A0K(), C0RG.A0Y, null, null, null);
            finish();
        }
        C0DX.A07(-811609585, iA00);
    }
}
