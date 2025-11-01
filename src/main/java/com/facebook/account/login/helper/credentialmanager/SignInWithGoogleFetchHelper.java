package com.facebook.account.login.helper.credentialmanager;

import android.content.ComponentName;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22356AkH;
import p000X.AbstractC42681u7;
import p000X.AbstractC46779MPl;
import p000X.AbstractC47435Mi5;
import p000X.AbstractC47637Mlg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass039;
import p000X.C072509z;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K8;
import p000X.C0RU;
import p000X.C18170lm;
import p000X.C18N;
import p000X.C1Ed;
import p000X.C22460Am0;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C44958LEg;
import p000X.ECG;
import p000X.InterfaceC09350Kg;
import p000X.L74;
import p000X.LEU;
import p000X.LEX;
import p000X.LKP;
import p000X.LKS;
import p000X.LKU;
import p000X.MME;
import p000X.MO9;
import p000X.MaL;
import p000X.ORH;

/* loaded from: classes9.dex */
public final class SignInWithGoogleFetchHelper {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(SignInWithGoogleFetchHelper.class, "sessionlessMobileConfig", "getSessionlessMobileConfig()Lcom/facebook/mobileconfig/factory/module/SessionlessMetaConfig;"), new C072509z(SignInWithGoogleFetchHelper.class, "fbSharedPreferences", "getFbSharedPreferences()Lcom/facebook/prefs/shared/FbSharedPreferences;")};
    public static final MaL Companion = new MaL();
    public static final String FB4A_CLIENT_ID = "15057814354-80cg059cn49j6kmhhkjam4b00on1gb2n.apps.googleusercontent.com";
    public static final String PROVIDER_CLASS = "com.google.android.gms.auth.api.credentials.credman.service.PasswordAndPasskeyService";
    public static final String PROVIDER_PACKAGE = "com.google.android.gms";
    public ORH retrieveCredentialResultListener;
    public final C273418w sessionlessMobileConfig$delegate = ECG.A0M();
    public final C273418w fbSharedPreferences$delegate = C18N.A0L();

    /* JADX WARN: Removed duplicated region for block: B:41:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchSignInWithGoogleCredentials(Context context, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        SignInWithGoogleFetchHelper signInWithGoogleFetchHelper;
        if (C22460Am0.A02(12, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 12);
            }
        }
        Object credential = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(credential);
                C44958LEg c44958LEg = new C44958LEg(C18170lm.A00, C18N.A13(new ComponentName(PROVIDER_PACKAGE, PROVIDER_CLASS)));
                LKU lku = new LKU(FB4A_CLIENT_ID);
                ArrayList arrayListA15 = ECG.A15(c44958LEg);
                ComponentName componentName = new ComponentName(PROVIDER_PACKAGE, PROVIDER_CLASS);
                if (isSignInWithGoogleOptionEnabled()) {
                    arrayListA15.add(lku);
                }
                LEU leu = new LEU(componentName, AbstractC12100Xa.A0m(arrayListA15), false);
                C24750yX.A0G(context, 0);
                LEX lex = new LEX(context);
                c22460Am0.A01 = this;
                c22460Am0.A00 = 1;
                credential = lex.getCredential(context, leu, c22460Am0);
                if (credential == c0ay) {
                    return c0ay;
                }
                signInWithGoogleFetchHelper = this;
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                signInWithGoogleFetchHelper = (SignInWithGoogleFetchHelper) c22460Am0.A01;
                C0AX.A01(credential);
            }
            signInWithGoogleFetchHelper.processGetCredentialResponse((MO9) credential);
            throw C0RU.createAndThrow();
        } catch (MME unused) {
            return C0Es.A00;
        }
    }

    private final FbSharedPreferences getFbSharedPreferences() {
        return C273418w.A0B(this.fbSharedPreferences$delegate);
    }

    private final C1Ed getSessionlessMobileConfig() {
        return (C1Ed) C273418w.A0D(this.sessionlessMobileConfig$delegate);
    }

    private final boolean isNoAccountFoundCoolDownPassed() {
        long jAxM = C273418w.A0B(this.fbSharedPreferences$delegate).AxM(AbstractC47637Mlg.A0U, -1L);
        return jAxM < 0 || TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) - jAxM > TimeUnit.DAYS.toSeconds(30L);
    }

    public final void initSignInWithGoogleFetch(Context context, ORH orh) {
        C24750yX.A0I(context, orh);
        this.retrieveCredentialResultListener = orh;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) AnonymousClass039.A00(context, LifecycleOwner.class);
        if (lifecycleOwner == null) {
            throw AnonymousClass001.A0P("Context is not a LifecycleOwner");
        }
        AbstractC42681u7.A02(null, null, new L74(this, context, null, 41), AbstractC22356AkH.A13(lifecycleOwner), 3);
    }

    public final boolean isSignInWithGoogleOptionEnabled() {
        return isNoAccountFoundCoolDownPassed() && getSessionlessMobileConfig().Ac4(18312263081417921L);
    }

    public final boolean isSignInWithGoogleSDKSupported() {
        return true;
    }

    public final void processGetCredentialResponse(MO9 mo9) {
        C24750yX.A0G(mo9, 0);
        AbstractC46779MPl abstractC46779MPl = mo9.A00;
        if (!(abstractC46779MPl instanceof LKP) && (abstractC46779MPl instanceof LKS) && C24750yX.areEqual(abstractC46779MPl.A01, "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL")) {
            try {
                AbstractC47435Mi5.A00(abstractC46779MPl.A00);
                C24750yX.A0O("retrieveCredentialResultListener");
                throw C0RU.createAndThrow();
            } catch (Exception unused) {
            }
        }
        C24750yX.A0O("retrieveCredentialResultListener");
        throw C0RU.createAndThrow();
    }
}
