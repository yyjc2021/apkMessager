package com.facebook.account.login.helper.credentialmanager;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC42681u7;
import p000X.AbstractC46779MPl;
import p000X.AbstractC47435Mi5;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass039;
import p000X.C072509z;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K8;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18170lm;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C22613AoX;
import p000X.C22797Arp;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C44957LEe;
import p000X.C44958LEg;
import p000X.C45016LKk;
import p000X.InterfaceC09350Kg;
import p000X.L8B;
import p000X.L8C;
import p000X.LEU;
import p000X.LEX;
import p000X.LKP;
import p000X.LKR;
import p000X.LKS;
import p000X.LKU;
import p000X.LKe;
import p000X.MME;
import p000X.MO9;
import p000X.OXV;

/* loaded from: classes9.dex */
public final class CredentialManagerFetchHelper {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(CredentialManagerFetchHelper.class, "credentialManagerLogger", "getCredentialManagerLogger()Lcom/facebook/account/login/helper/credentialmanager/CredentialManagerLogger;"), new C072509z(CredentialManagerFetchHelper.class, "caaLoginNativeLogger", "getCaaLoginNativeLogger()Lcom/facebook/caa/login/logging/CAALoginNativeLogger;"), new C072509z(CredentialManagerFetchHelper.class, "configHelper", "getConfigHelper()Lcom/facebook/account/login/helper/credentialmanager/CredentialManagerConfigHelper;")};
    public OXV retrieveCredentialResultListener;
    public final String PROVIDER_PACKAGE = SignInWithGoogleFetchHelper.PROVIDER_PACKAGE;
    public final String PROVIDER_CLASS = SignInWithGoogleFetchHelper.PROVIDER_CLASS;
    public final C273418w credentialManagerLogger$delegate = C273318u.A00(132394);
    public final C273418w caaLoginNativeLogger$delegate = C273318u.A00(131826);
    public final C273418w configHelper$delegate = C273518x.A00(132393);

    /* JADX WARN: Removed duplicated region for block: B:195:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchCredential(Context context, FbUserSession fbUserSession, List list, boolean z, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoX;
        OXV oxv;
        CredentialManagerFetchHelper credentialManagerFetchHelper;
        OXV oxv2;
        LKR lkrA00;
        if (C22613AoX.A03(7, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoX.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(this, interfaceC09350Kg, 7);
            }
        }
        Object credential = c22613AoX.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoX.A00;
        if (i2 == 0) {
            if (credential instanceof C0AK) {
                C0AX.A01(credential);
            }
            if (getConfigHelper().isCredentialManagerEnabled()) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (list.contains("password")) {
                    arrayListA0t.add(new C44958LEg(C18170lm.A00, C18N.A13(new ComponentName(this.PROVIDER_PACKAGE, this.PROVIDER_CLASS))));
                }
                if (list.contains("google_token") && getConfigHelper().isGoogleIdTokenEnabled()) {
                    try {
                        String googleClientId = getConfigHelper().getGoogleClientId();
                        if (googleClientId.length() > 0) {
                            arrayListA0t.add(new LKU(googleClientId));
                        }
                    } catch (Exception unused) {
                    }
                }
                if (!arrayListA0t.isEmpty()) {
                    LEU leu = new LEU(z ? new ComponentName(this.PROVIDER_PACKAGE, this.PROVIDER_CLASS) : null, AbstractC12100Xa.A0m(new ArrayList(arrayListA0t)), false);
                    try {
                        getCredentialManagerLogger().A01("fetch_attempted");
                        C24750yX.A0G(context, 0);
                        LEX lex = new LEX(context);
                        C22613AoX.A01(this, fbUserSession, c22613AoX, 1);
                        credential = lex.getCredential(context, leu, c22613AoX);
                        if (credential == c0ay) {
                            return c0ay;
                        }
                        credentialManagerFetchHelper = this;
                    } catch (MME e) {
                        e = e;
                        credentialManagerFetchHelper = this;
                        credentialManagerFetchHelper.getCredentialManagerLogger().A01("fetch_failed");
                        L8B caaLoginNativeLogger = credentialManagerFetchHelper.getCaaLoginNativeLogger();
                        String message = e.getMessage();
                        Integer num = C0RG.A0H;
                        Integer num2 = C0RG.A01;
                        L8B.A01(L8C.A03, caaLoginNativeLogger, num, num2, num2, C0RG.A15, null, message, null);
                        oxv2 = credentialManagerFetchHelper.retrieveCredentialResultListener;
                        if (oxv2 != null) {
                            e.getMessage();
                            oxv2.Byu();
                            credentialManagerFetchHelper.getCredentialManagerLogger().A02(e instanceof LKe ? ((LKe) e).type : e instanceof C45016LKk ? ((C45016LKk) e).type : e.type, e.getMessage());
                            return C0Es.A00;
                        }
                        C24750yX.A0O("retrieveCredentialResultListener");
                        throw C0RU.createAndThrow();
                    }
                }
            }
            oxv = this.retrieveCredentialResultListener;
            if (oxv != null) {
                oxv.Byt();
                return C0Es.A00;
            }
            C24750yX.A0O("retrieveCredentialResultListener");
            throw C0RU.createAndThrow();
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        credentialManagerFetchHelper = (CredentialManagerFetchHelper) c22613AoX.A01;
        try {
            C0AX.A01(credential);
        } catch (MME e2) {
            e = e2;
            credentialManagerFetchHelper.getCredentialManagerLogger().A01("fetch_failed");
            L8B caaLoginNativeLogger2 = credentialManagerFetchHelper.getCaaLoginNativeLogger();
            String message2 = e.getMessage();
            Integer num3 = C0RG.A0H;
            Integer num22 = C0RG.A01;
            L8B.A01(L8C.A03, caaLoginNativeLogger2, num3, num22, num22, C0RG.A15, null, message2, null);
            oxv2 = credentialManagerFetchHelper.retrieveCredentialResultListener;
            if (oxv2 != null) {
            }
            C24750yX.A0O("retrieveCredentialResultListener");
            throw C0RU.createAndThrow();
        }
        AbstractC46779MPl abstractC46779MPl = ((MO9) credential).A00;
        boolean z2 = abstractC46779MPl instanceof LKP;
        String strA00 = C18M.A00(90);
        if (z2) {
            credentialManagerFetchHelper.getCredentialManagerLogger().A01(strA00);
            L8B caaLoginNativeLogger3 = credentialManagerFetchHelper.getCaaLoginNativeLogger();
            Integer num4 = C0RG.A0G;
            Integer num5 = C0RG.A01;
            L8B.A00(L8C.A03, caaLoginNativeLogger3, num4, num5, num5, C0RG.A15);
            QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
            quickPerformanceLoggerA0m.markerStart(2293785);
            quickPerformanceLoggerA0m.markerAnnotate(2293785, "credential_type", "credential_manager");
            OXV oxv3 = credentialManagerFetchHelper.retrieveCredentialResultListener;
            if (oxv3 != null) {
                LKP lkp = (LKP) abstractC46779MPl;
                oxv3.Byv(lkp.A00, lkp.A01);
                C44957LEe credentialManagerLogger = credentialManagerFetchHelper.getCredentialManagerLogger();
                AbstractC93744aC.A0O(credentialManagerLogger.A01).flowEndSuccess(credentialManagerLogger.A00);
                credentialManagerLogger.A00 = 0L;
                return C0Es.A00;
            }
            C24750yX.A0O("retrieveCredentialResultListener");
            throw C0RU.createAndThrow();
        }
        if (!(abstractC46779MPl instanceof LKS) || !C24750yX.areEqual(abstractC46779MPl.A01, "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL")) {
            oxv = credentialManagerFetchHelper.retrieveCredentialResultListener;
            if (oxv != null) {
            }
            C24750yX.A0O("retrieveCredentialResultListener");
            throw C0RU.createAndThrow();
        }
        try {
            lkrA00 = AbstractC47435Mi5.A00(abstractC46779MPl.A00);
            credentialManagerFetchHelper.getCredentialManagerLogger().A01(strA00);
            L8B caaLoginNativeLogger4 = credentialManagerFetchHelper.getCaaLoginNativeLogger();
            Integer num6 = C0RG.A0G;
            Integer num7 = C0RG.A01;
            L8B.A00(L8C.A03, caaLoginNativeLogger4, num6, num7, num7, C0RG.A15);
            QuickPerformanceLogger quickPerformanceLoggerA0m2 = AbstractC22359AkK.A0m();
            quickPerformanceLoggerA0m2.markerStart(2293785);
            quickPerformanceLoggerA0m2.markerAnnotate(2293785, "credential_type", "credential_manager");
        } catch (Exception e3) {
            credentialManagerFetchHelper.getCredentialManagerLogger().A01("fetch_failed");
            OXV oxv4 = credentialManagerFetchHelper.retrieveCredentialResultListener;
            if (oxv4 != null) {
                e3.getMessage();
                oxv4.Byu();
                credentialManagerFetchHelper.getCredentialManagerLogger().A02("google_id_token_parse_error", e3.getMessage());
            }
        }
        if (credentialManagerFetchHelper.retrieveCredentialResultListener == null) {
            C24750yX.A0O("retrieveCredentialResultListener");
            throw C0RU.createAndThrow();
        }
        Uri uri = lkrA00.A00;
        if (uri != null) {
            uri.toString();
        }
        C44957LEe credentialManagerLogger2 = credentialManagerFetchHelper.getCredentialManagerLogger();
        AbstractC93744aC.A0O(credentialManagerLogger2.A01).flowEndSuccess(credentialManagerLogger2.A00);
        credentialManagerLogger2.A00 = 0L;
        return C0Es.A00;
    }

    private final L8B getCaaLoginNativeLogger() {
        return (L8B) C273418w.A0D(this.caaLoginNativeLogger$delegate);
    }

    private final CredentialManagerConfigHelper getConfigHelper() {
        return (CredentialManagerConfigHelper) C273418w.A0D(this.configHelper$delegate);
    }

    private final C44957LEe getCredentialManagerLogger() {
        return (C44957LEe) C273418w.A0D(this.credentialManagerLogger$delegate);
    }

    private final void handleGetCredentialException(FbUserSession fbUserSession, MME mme) {
        OXV oxv = this.retrieveCredentialResultListener;
        if (oxv == null) {
            C24750yX.A0O("retrieveCredentialResultListener");
            throw C0RU.createAndThrow();
        }
        mme.getMessage();
        oxv.Byu();
        C44957LEe credentialManagerLogger = getCredentialManagerLogger();
        String str = mme instanceof LKe ? ((LKe) mme).type : mme instanceof C45016LKk ? ((C45016LKk) mme).type : mme.type;
        String message = mme.getMessage();
        C24750yX.A0G(str, 1);
        AbstractC93744aC.A0O(credentialManagerLogger.A01).flowMarkError(credentialManagerLogger.A00, str, message);
    }

    public static /* synthetic */ void initCredentialManagerFetch$default(CredentialManagerFetchHelper credentialManagerFetchHelper, Context context, OXV oxv, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            list = C24750yX.A07("password");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        credentialManagerFetchHelper.initCredentialManagerFetch(context, oxv, list, z);
    }

    public final void initCredentialManagerFetch(Context context, OXV oxv, List list, boolean z) {
        C24750yX.A0G(context, 0);
        C18P.A1I(oxv, list);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        getCredentialManagerLogger().A00();
        getCredentialManagerLogger().A01("init_fetch");
        L8B caaLoginNativeLogger = getCaaLoginNativeLogger();
        Integer num = C0RG.A0F;
        Integer num2 = C0RG.A01;
        L8B.A00(L8C.A03, caaLoginNativeLogger, num, num2, num2, C0RG.A15);
        this.retrieveCredentialResultListener = oxv;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) AnonymousClass039.A00(context, LifecycleOwner.class);
        if (lifecycleOwner == null) {
            throw AnonymousClass001.A0P("Context is not a LifecycleOwner");
        }
        AbstractC42681u7.A02(null, null, new C22797Arp(this, context, fbUserSessionA08, list, null, 0, z), AbstractC22356AkH.A13(lifecycleOwner), 3);
    }
}
