package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.IInterface;
import android.os.StrictMode;
import android.util.Log;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.flags.zzb;
import java.util.concurrent.Callable;
import p000X.AbstractC44812L6r;
import p000X.C0DX;
import p000X.MNW;
import p000X.OH3;
import p000X.OH7;
import p000X.OH8;
import p000X.OH9;
import p000X.OHA;

/* loaded from: classes9.dex */
public class FlagProviderImpl extends zzb implements IInterface {
    public SharedPreferences A00;
    public boolean A01;

    public FlagProviderImpl(int i) {
        int iA03 = C0DX.A03(579507904);
        attachInterface(this, "com.google.android.gms.flags.IFlagProvider");
        C0DX.A09(-948036037, iA03);
        C0DX.A09(908346635, C0DX.A03(2060808163));
    }

    public static Object A00(Callable callable) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        try {
            StrictMode.setThreadPolicy(StrictMode.ThreadPolicy.LAX);
            return callable.call();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public boolean getBooleanFlagValue(String str, boolean z, int i) {
        Boolean bool;
        int iA03 = C0DX.A03(-2070042418);
        if (!this.A01) {
            C0DX.A09(1788763518, iA03);
            return z;
        }
        SharedPreferences sharedPreferences = this.A00;
        Boolean boolValueOf = Boolean.valueOf(z);
        try {
            bool = (Boolean) A00(new OH7(sharedPreferences, boolValueOf, str));
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            Log.w("FlagDataUtils", AbstractC44812L6r.A10(strValueOf.length(), "Flag value not available, returning default: ", strValueOf));
            bool = boolValueOf;
        }
        boolean zBooleanValue = bool.booleanValue();
        C0DX.A09(1630667707, iA03);
        return zBooleanValue;
    }

    public int getIntFlagValue(String str, int i, int i2) {
        Integer num;
        int iA03 = C0DX.A03(2065136014);
        if (!this.A01) {
            C0DX.A09(-697527951, iA03);
            return i;
        }
        SharedPreferences sharedPreferences = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        try {
            num = (Integer) A00(new OH8(sharedPreferences, numValueOf, str));
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            Log.w("FlagDataUtils", AbstractC44812L6r.A10(strValueOf.length(), "Flag value not available, returning default: ", strValueOf));
            num = numValueOf;
        }
        int iIntValue = num.intValue();
        C0DX.A09(716281568, iA03);
        return iIntValue;
    }

    public long getLongFlagValue(String str, long j, int i) {
        Long l;
        int iA03 = C0DX.A03(-2136135437);
        if (!this.A01) {
            C0DX.A09(1634664166, iA03);
            return j;
        }
        SharedPreferences sharedPreferences = this.A00;
        Long lValueOf = Long.valueOf(j);
        try {
            l = (Long) A00(new OH9(sharedPreferences, lValueOf, str));
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            Log.w("FlagDataUtils", AbstractC44812L6r.A10(strValueOf.length(), "Flag value not available, returning default: ", strValueOf));
            l = lValueOf;
        }
        long jLongValue = l.longValue();
        C0DX.A09(-2105866292, iA03);
        return jLongValue;
    }

    public String getStringFlagValue(String str, String str2, int i) {
        String str3;
        int iA03 = C0DX.A03(-1939083101);
        if (!this.A01) {
            C0DX.A09(440927957, iA03);
            return str2;
        }
        try {
            str3 = (String) A00(new OHA(this.A00, str, str2));
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            Log.w("FlagDataUtils", AbstractC44812L6r.A10(strValueOf.length(), "Flag value not available, returning default: ", strValueOf));
            str3 = str2;
        }
        C0DX.A09(-1556420234, iA03);
        return str3;
    }

    public void init(IObjectWrapper iObjectWrapper) throws PackageManager.NameNotFoundException {
        int i;
        SharedPreferences sharedPreferences;
        int iA03 = C0DX.A03(-1400581887);
        Context context = (Context) ObjectWrapper.A00(iObjectWrapper);
        if (this.A01) {
            i = 1138904607;
        } else {
            try {
                Context contextCreatePackageContext = context.createPackageContext(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, 0);
                synchronized (SharedPreferences.class) {
                    sharedPreferences = MNW.A00;
                    if (sharedPreferences == null) {
                        sharedPreferences = (SharedPreferences) A00(new OH3(contextCreatePackageContext));
                        MNW.A00 = sharedPreferences;
                    }
                }
                this.A00 = sharedPreferences;
                this.A01 = true;
                i = -752775161;
            } catch (PackageManager.NameNotFoundException unused) {
                C0DX.A09(190901158, iA03);
                return;
            } catch (Exception e) {
                String strValueOf = String.valueOf(e.getMessage());
                Log.w("FlagProviderImpl", AbstractC44812L6r.A10(strValueOf.length(), "Could not retrieve sdk flags, continuing with defaults: ", strValueOf));
                i = -537315490;
            }
        }
        C0DX.A09(i, iA03);
    }

    public FlagProviderImpl() {
        this(0);
        int iA03 = C0DX.A03(-1741199633);
        this.A01 = false;
        C0DX.A09(-1023645763, iA03);
    }
}
