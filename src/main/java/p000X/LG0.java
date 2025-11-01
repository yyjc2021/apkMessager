package p000X;

import android.accounts.Account;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.internal.auth.zzbv;
import com.google.android.gms.internal.auth.zzd;
import com.google.android.gms.internal.auth.zzf;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class LG0 {
    public static final String[] A02 = {"com.google", "com.google.work", "cn.google"};
    public static final ComponentName A00 = new ComponentName(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, "com.google.android.gms.auth.GetToken");
    public static final C48358Mzw A01 = new C48358Mzw("Auth", "GoogleAuthUtil");

    public static TokenData A00(Context context, Bundle bundle) throws MM4, IOException {
        EnumC46607MHp enumC46607MHp;
        ClassLoader classLoader = TokenData.class.getClassLoader();
        if (classLoader != null) {
            bundle.setClassLoader(classLoader);
        }
        Bundle bundle2 = bundle.getBundle("tokenDetails");
        if (bundle2 != null) {
            if (classLoader != null) {
                bundle2.setClassLoader(classLoader);
            }
            TokenData tokenData = (TokenData) bundle2.getParcelable("TokenData");
            if (tokenData != null) {
                return tokenData;
            }
        }
        String string = bundle.getString("Error");
        Intent intent = (Intent) bundle.getParcelable("userRecoveryIntent");
        Parcelable parcelable = bundle.getParcelable("userRecoveryPendingIntent");
        EnumC46607MHp[] enumC46607MHpArrValues = EnumC46607MHp.values();
        int length = enumC46607MHpArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumC46607MHp = EnumC46607MHp.A0I;
                break;
            }
            enumC46607MHp = enumC46607MHpArrValues[i];
            if (enumC46607MHp.zzal.equals(string)) {
                break;
            }
            i++;
        }
        C48358Mzw c48358Mzw = A01;
        c48358Mzw.A00(String.format("[GoogleAuthUtil] error status:%s with method:%s", enumC46607MHp, "getTokenWithDetails"), new Object[0]);
        if (!EnumC46607MHp.A0G.equals(enumC46607MHp) && !EnumC46607MHp.A0J.equals(enumC46607MHp) && !EnumC46607MHp.A0K.equals(enumC46607MHp) && !EnumC46607MHp.A0L.equals(enumC46607MHp) && !EnumC46607MHp.A0H.equals(enumC46607MHp) && !EnumC46607MHp.A0M.equals(enumC46607MHp) && !EnumC46607MHp.A0A.equals(enumC46607MHp) && !EnumC46607MHp.A02.equals(enumC46607MHp) && !EnumC46607MHp.A03.equals(enumC46607MHp) && !EnumC46607MHp.A04.equals(enumC46607MHp) && !EnumC46607MHp.A05.equals(enumC46607MHp) && !EnumC46607MHp.A06.equals(enumC46607MHp) && !EnumC46607MHp.A07.equals(enumC46607MHp) && !EnumC46607MHp.A09.equals(enumC46607MHp) && !EnumC46607MHp.A01.equals(enumC46607MHp) && !EnumC46607MHp.A08.equals(enumC46607MHp)) {
            if (EnumC46607MHp.A0D.equals(enumC46607MHp) || EnumC46607MHp.A0E.equals(enumC46607MHp) || EnumC46607MHp.A0F.equals(enumC46607MHp) || EnumC46607MHp.A0B.equals(enumC46607MHp) || EnumC46607MHp.A0C.equals(enumC46607MHp)) {
                throw AnonymousClass001.A0H(string);
            }
            throw new MM4(string);
        }
        LFu.A01(context);
        if (parcelable != null && intent != null) {
            MF9 mf9 = MF9.AUTH_INSTANTIATION;
            UserRecoverableAuthException userRecoverableAuthException = new UserRecoverableAuthException(string);
            userRecoverableAuthException.zza = intent;
            userRecoverableAuthException.zzb = mf9;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw userRecoverableAuthException;
        }
        int iA00 = GooglePlayServicesUtil.A00(context);
        if (iA00 >= 233800000 && parcelable == null) {
            Log.e("Auth", c48358Mzw.A01.concat(String.format("Recovery PendingIntent is missing on current Gms version: %s for method: %s. It should always be present on or above Gms version %s. This indicates a bug in Gms implementation.", Integer.valueOf(iA00), "getTokenWithDetails", 233800000)));
        }
        if (intent == null) {
            Log.e("Auth", c48358Mzw.A01.concat(String.format("no recovery Intent found with status=%s for method=%s. This shouldn't happen", string, "getTokenWithDetails")));
        }
        MF9 mf92 = MF9.LEGACY;
        UserRecoverableAuthException userRecoverableAuthException2 = new UserRecoverableAuthException(string);
        userRecoverableAuthException2.zza = intent;
        userRecoverableAuthException2.zzb = mf92;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        throw userRecoverableAuthException2;
    }

    public static zzf A01(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.auth.IAuthManagerService");
        if (iInterfaceQueryLocalInterface instanceof zzf) {
            return (zzf) iInterfaceQueryLocalInterface;
        }
        zzd zzdVar = new zzd("com.google.android.auth.IAuthManagerService", iBinder);
        C0DX.A09(81811183, C0DX.A03(1166281155));
        return zzdVar;
    }

    public static Object A02(AnonymousClass416 anonymousClass416, String str) throws Throwable {
        try {
            return C41N.A00(anonymousClass416);
        } catch (InterruptedException e) {
            String str2 = String.format("Interrupted while waiting for the task of %s to finish.", str);
            A01.A00(str2, new Object[0]);
            throw new IOException(str2, e);
        } catch (CancellationException e2) {
            String str3 = String.format("Canceled while waiting for the task of %s to finish.", str);
            A01.A00(str3, new Object[0]);
            throw new IOException(str3, e2);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof C682739i) {
                throw cause;
            }
            String str4 = String.format("Unable to get a result for %s due to ExecutionException.", str);
            A01.A00(str4, new Object[0]);
            throw new IOException(str4, e3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    public static String A03(Account account, Context context, String str) {
        TokenData tokenDataA00;
        Bundle bundleA0G = C18N.A0G();
        A04(account);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C44985LFz c44985LFz = new C44985LFz(context);
        try {
            C1ZW.A05("Calling this from your main thread can lead to deadlock");
            C1ZW.A06(str, "Scope cannot be empty or null.");
            A04(account);
            A05(context);
            Bundle bundle = new Bundle(bundleA0G);
            A06(context, bundle);
            LFu.A01(context);
            O32.A01.A00.DNX();
            if (AnonymousClass001.A1U(C48605NBx.A02.A02()) && A08(context)) {
                try {
                    Bundle bundle2 = (Bundle) A02(new M8D(context, InterfaceC33531cC.A00, M8D.A00, C33561cF.A02).A04(account, bundle, str), "token retrieval");
                    if (bundle2 == null) {
                        A01.A00("Service call returned null.", C18N.A1Z());
                        throw AnonymousClass001.A0H("Service unavailable.");
                    }
                    c44985LFz.A00(1709, 0, 0L, 0L);
                    tokenDataA00 = A00(context, bundle2);
                } catch (C682739i e) {
                    A01.A00("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", "token retrieval", Log.getStackTraceString(e));
                }
            } else {
                ComponentName componentName = A00;
                String str2 = "GoogleAuthUtil";
                ServiceConnectionC104824vd serviceConnectionC104824vd = new ServiceConnectionC104824vd();
                C33661cQ c33661cQA00 = C33661cQ.A00(context);
                try {
                    str2 = c33661cQA00.A01(serviceConnectionC104824vd, new C35131fN(componentName), "GoogleAuthUtil").A01;
                    try {
                        if (str2 != 0) {
                            throw AnonymousClass001.A0H("Could not bind to service.");
                        }
                        try {
                            C1ZW.A05("BlockingServiceConnection.getService() called on main thread");
                            if (serviceConnectionC104824vd.A00) {
                                throw AnonymousClass001.A0P("Cannot call get on this connection more than once");
                            }
                            serviceConnectionC104824vd.A00 = true;
                            zzd zzdVar = (zzd) A01((IBinder) serviceConnectionC104824vd.A01.take());
                            int iA03 = C0DX.A03(1500115526);
                            Parcel parcelA00 = zzdVar.A00();
                            NHV.A00(parcelA00, account);
                            parcelA00.writeString(str);
                            NHV.A00(parcelA00, bundle);
                            Parcel parcelA01 = zzdVar.A01(parcelA00, 5);
                            Bundle bundle3 = (Bundle) (parcelA01.readInt() == 0 ? null : (Parcelable) Bundle.CREATOR.createFromParcel(parcelA01));
                            parcelA01.recycle();
                            C0DX.A09(-1545798608, iA03);
                            if (bundle3 == null) {
                                throw AnonymousClass001.A0H("Service call returned null");
                            }
                            c44985LFz.A00(1709, 0, jElapsedRealtime, System.currentTimeMillis());
                            tokenDataA00 = A00(context, bundle3);
                            c33661cQA00.A02(componentName, serviceConnectionC104824vd);
                        } catch (RemoteException | InterruptedException | TimeoutException e2) {
                            throw new IOException("Error on service connection.", e2);
                        }
                    } catch (Throwable th) {
                        c33661cQA00.A02(componentName, serviceConnectionC104824vd);
                        throw th;
                    }
                } catch (SecurityException e3) {
                    Log.w(str2, String.format("SecurityException while bind to auth service: %s", e3.getMessage()));
                    throw new IOException("SecurityException while binding to Auth service.", e3);
                }
            }
            return tokenDataA00.A02;
        } catch (Exception e4) {
            c44985LFz.A00(1709, 13, jElapsedRealtime, System.currentTimeMillis());
            throw e4;
        }
    }

    public static void A04(Account account) {
        if (account == null) {
            throw AnonymousClass001.A0L("Account cannot be null");
        }
        if (TextUtils.isEmpty(account.name)) {
            throw AnonymousClass001.A0L("Account name cannot be empty!");
        }
        String[] strArr = A02;
        int i = 0;
        while (!strArr[i].equals(account.type)) {
            i++;
            if (i >= 3) {
                throw AnonymousClass001.A0L("Account type not supported");
            }
        }
    }

    public static void A05(Context context) throws MM4 {
        try {
            GooglePlayServicesUtil.A02(context.getApplicationContext(), 8400000);
        } catch (C46470M7i e) {
            int i = e.zza;
            throw new M7Z(new Intent(((AbstractC46693MLx) e).zza), e.getMessage(), i);
        } catch (MMB | GooglePlayServicesIncorrectManifestValueException e2) {
            throw new MM4(e2.getMessage(), e2);
        }
    }

    public static void A06(Context context, Bundle bundle) {
        String str = ((PackageItemInfo) context.getApplicationInfo()).packageName;
        bundle.putString("clientPackageName", str);
        if (TextUtils.isEmpty(bundle.getString("androidPackageName"))) {
            bundle.putString("androidPackageName", str);
        }
        bundle.putLong("service_connection_start_time_millis", SystemClock.elapsedRealtime());
    }

    public static void A07(Context context, String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C44985LFz c44985LFz = new C44985LFz(context);
        try {
            C1ZW.A05("Calling this from your main thread can lead to deadlock");
            A05(context);
            Bundle bundleA0G = C18N.A0G();
            A06(context, bundleA0G);
            LFu.A01(context);
            O32.A01.A00.DNX();
            if (AnonymousClass001.A1U(C48605NBx.A02.A02()) && A08(context)) {
                M8D m8d = new M8D(context, InterfaceC33531cC.A00, M8D.A00, C33561cF.A02);
                zzbv zzbvVar = new zzbv();
                zzbvVar.A01 = str;
                LGG lggA00 = LGF.A00();
                lggA00.A03 = new Feature[]{AbstractC47609MlE.A02};
                C49876O2d c49876O2d = new C49876O2d();
                c49876O2d.A00 = m8d;
                c49876O2d.A01 = zzbvVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lggA00.A01 = c49876O2d;
                try {
                    A02(LGG.A00(m8d, lggA00, 1513, 1), "clear token");
                    return;
                } catch (C682739i e) {
                    A01.A00("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", "clear token", Log.getStackTraceString(e));
                }
            }
            ComponentName componentName = A00;
            ServiceConnectionC104824vd serviceConnectionC104824vd = new ServiceConnectionC104824vd();
            C33661cQ c33661cQA00 = C33661cQ.A00(context);
            try {
                try {
                    if (c33661cQA00.A01(serviceConnectionC104824vd, new C35131fN(componentName), "GoogleAuthUtil").A01 != 0) {
                        throw AnonymousClass001.A0H("Could not bind to service.");
                    }
                    try {
                        C1ZW.A05("BlockingServiceConnection.getService() called on main thread");
                        if (serviceConnectionC104824vd.A00) {
                            throw AnonymousClass001.A0P("Cannot call get on this connection more than once");
                        }
                        serviceConnectionC104824vd.A00 = true;
                        zzd zzdVar = (zzd) A01((IBinder) serviceConnectionC104824vd.A01.take());
                        int iA03 = C0DX.A03(-563278640);
                        Parcel parcelA00 = zzdVar.A00();
                        parcelA00.writeString(str);
                        NHV.A00(parcelA00, bundleA0G);
                        Parcel parcelA01 = zzdVar.A01(parcelA00, 2);
                        Bundle bundle = (Bundle) (parcelA01.readInt() == 0 ? null : (Parcelable) Bundle.CREATOR.createFromParcel(parcelA01));
                        parcelA01.recycle();
                        C0DX.A09(-1304510792, iA03);
                        if (bundle == null) {
                            A01.A00("Service call returned null.", C18N.A1Z());
                            throw AnonymousClass001.A0H("Service unavailable.");
                        }
                        String string = bundle.getString("Error");
                        if (!bundle.getBoolean("booleanResult")) {
                            throw new MM4(string);
                        }
                        c33661cQA00.A02(componentName, serviceConnectionC104824vd);
                        c44985LFz.A00(1707, 0, jElapsedRealtime, System.currentTimeMillis());
                    } catch (RemoteException | InterruptedException | TimeoutException e2) {
                        throw new IOException("Error on service connection.", e2);
                    }
                } catch (Throwable th) {
                    c33661cQA00.A02(componentName, serviceConnectionC104824vd);
                    throw th;
                }
            } catch (SecurityException e3) {
                Log.w("GoogleAuthUtil", String.format("SecurityException while bind to auth service: %s", e3.getMessage()));
            }
        } catch (Exception e4) {
            c44985LFz.A00(1707, 13, jElapsedRealtime, System.currentTimeMillis());
            throw e4;
        }
    }

    public static boolean A08(Context context) {
        if (GoogleApiAvailability.A00.A05(context, 17895000) == 0) {
            O32.A01.A00.DNX();
            Ry7 ry7 = ((PMJ) C48605NBx.A00.A02()).zzd;
            String str = ((PackageItemInfo) context.getApplicationInfo()).packageName;
            Iterator it = ry7.iterator();
            while (it.hasNext()) {
                if (AnonymousClass001.A0h(it).equals(str)) {
                }
            }
            return true;
        }
        return false;
    }
}
