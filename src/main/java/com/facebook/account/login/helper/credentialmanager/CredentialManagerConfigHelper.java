package com.facebook.account.login.helper.credentialmanager;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44812L6r;
import p000X.C0K8;
import p000X.C1Ed;
import p000X.C273418w;
import p000X.ECG;

/* loaded from: classes9.dex */
public final class CredentialManagerConfigHelper {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = AbstractC44812L6r.A1b(CredentialManagerConfigHelper.class, "sessionlessMobileConfig", "getSessionlessMobileConfig()Lcom/facebook/mobileconfig/factory/module/SessionlessMetaConfig;");
    public final C273418w sessionlessMobileConfig$delegate = ECG.A0M();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final String bloksAppIdToClientId(String str) {
        String str2;
        switch (str.hashCode()) {
            case 3134569:
                str2 = "fb4a";
                break;
            case 3228747:
                if (str.equals("ig4a")) {
                    return "894032761246-7f5ii0dscmtvqu9lcs7bquii0vb6ddc8.apps.googleusercontent.com";
                }
                throw AbstractC10760Rg.A04("Unsupported app ID: ", str);
            case 3354638:
                str2 = "mn4a";
                break;
            case 1646515095:
                if (str.equals("fblite4a")) {
                    return "37858054444-61gu2sctvhvn7tphd98vjuilkbq2aqvf.apps.googleusercontent.com";
                }
                throw AbstractC10760Rg.A04("Unsupported app ID: ", str);
            default:
                throw AbstractC10760Rg.A04("Unsupported app ID: ", str);
        }
        if (str.equals(str2)) {
            return SignInWithGoogleFetchHelper.FB4A_CLIENT_ID;
        }
        throw AbstractC10760Rg.A04("Unsupported app ID: ", str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    private final String getCurrentAppId() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls;
        Method method;
        String str = null;
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
            Object objInvoke2 = (objInvoke == null || (cls = objInvoke.getClass()) == null || (method = cls.getMethod("getPackageName", null)) == null) ? null : method.invoke(objInvoke, null);
            if (objInvoke2 instanceof String) {
                str = (String) objInvoke2;
            }
        } catch (Exception unused) {
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -662003450:
                    if (str.equals("com.instagram.android")) {
                        return "ig4a";
                    }
                    break;
                case 908042537:
                    if (str.equals("com.facebook.lite")) {
                        return "fblite4a";
                    }
                    break;
                case 908140028:
                    if (str.equals("com.facebook.orca")) {
                        return "mn4a";
                    }
                    break;
            }
        }
        return "fb4a";
    }

    private final C1Ed getSessionlessMobileConfig() {
        return (C1Ed) C273418w.A0D(this.sessionlessMobileConfig$delegate);
    }

    public final String getGoogleClientId() {
        return bloksAppIdToClientId(getCurrentAppId());
    }

    public final boolean isCredentialManagerEnabled() {
        return getSessionlessMobileConfig().Ac5(2324155194985766056L, true);
    }

    public final boolean isGoogleIdTokenEnabled() {
        return getSessionlessMobileConfig().Ac5(2324155194985700519L, true);
    }
}
