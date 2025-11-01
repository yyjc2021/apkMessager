package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.android.gms.internal.ads_identifier.zzd;
import com.google.android.gms.internal.ads_identifier.zzf;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p000X.AbstractC44809L6o;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18O;
import p000X.C1ZW;
import p000X.C35021fC;
import p000X.L7F;
import p000X.MMB;
import p000X.OKW;
import p000X.ServiceConnectionC104824vd;

/* loaded from: classes4.dex */
public final class AdvertisingIdClient {
    public ServiceConnectionC104824vd A00;
    public zzf A01;
    public boolean A02;
    public final Context A03;
    public final Object A04 = new Object();

    public final class Info {
        public final String A00;
        public final boolean A01;

        public Info(String str, boolean z) {
            this.A00 = str;
            this.A01 = z;
        }

        public String toString() {
            String str = this.A00;
            boolean z = this.A01;
            StringBuilder sbA0l = AnonymousClass001.A0l(C18O.A04(str) + 7);
            sbA0l.append("{");
            sbA0l.append(str);
            sbA0l.append("}");
            sbA0l.append(z);
            return sbA0l.toString();
        }
    }

    public AdvertisingIdClient(Context context) {
        if (context == null) {
            C1ZW.A02(context);
            throw C0RU.createAndThrow();
        }
        Context applicationContext = context.getApplicationContext();
        this.A03 = applicationContext != null ? applicationContext : context;
        this.A02 = false;
    }

    public static Info A00(Context context) throws MMB, IOException {
        Info info;
        AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(context);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C1ZW.A05("Calling this from your main thread can lead to deadlock");
            synchronized (advertisingIdClient) {
                try {
                    if (advertisingIdClient.A02) {
                    }
                    Context context2 = advertisingIdClient.A03;
                    try {
                        context2.getPackageManager().getPackageInfo("com.android.vending", 0);
                        int iA05 = L7F.A00.A05(context2, 12451000);
                        if (iA05 != 0 && iA05 != 2) {
                            throw AnonymousClass001.A0H("Google Play services not available");
                        }
                        ServiceConnectionC104824vd serviceConnectionC104824vd = new ServiceConnectionC104824vd();
                        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                        intent.setPackage(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE);
                        try {
                            if (!C35021fC.A00().A03(context2, intent, serviceConnectionC104824vd, 1)) {
                                throw AnonymousClass001.A0H("Connection failure");
                            }
                            advertisingIdClient.A00 = serviceConnectionC104824vd;
                            try {
                                try {
                                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                    C1ZW.A05("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
                                    if (serviceConnectionC104824vd.A00) {
                                        throw AnonymousClass001.A0P(AbstractC44809L6o.A00(210));
                                    }
                                    serviceConnectionC104824vd.A00 = true;
                                    IBinder iBinder = (IBinder) serviceConnectionC104824vd.A01.poll(10000L, timeUnit);
                                    if (iBinder == null) {
                                        throw new TimeoutException("Timed out waiting for the service connection");
                                    }
                                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                                    advertisingIdClient.A01 = iInterfaceQueryLocalInterface instanceof zzf ? (zzf) iInterfaceQueryLocalInterface : new zzd(iBinder);
                                    advertisingIdClient.A02 = true;
                                } catch (Throwable th) {
                                    throw new IOException(th);
                                }
                            } catch (InterruptedException unused) {
                                throw AnonymousClass001.A0H("Interrupted exception");
                            }
                        } catch (Throwable th2) {
                            throw new IOException(th2);
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                        throw new MMB(9);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            C1ZW.A05("Calling this from your main thread can lead to deadlock");
            synchronized (advertisingIdClient) {
                try {
                    if (!advertisingIdClient.A02) {
                        synchronized (advertisingIdClient.A04) {
                            try {
                                throw AnonymousClass001.A0H("AdvertisingIdClient is not connected.");
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                    C1ZW.A02(advertisingIdClient.A00);
                    zzf zzfVar = advertisingIdClient.A01;
                    C1ZW.A02(zzfVar);
                    try {
                        int iA03 = C0DX.A03(-777454124);
                        int iA032 = C0DX.A03(299271725);
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        C0DX.A09(-1720587162, iA032);
                        Parcel parcelA00 = ((zzd) zzfVar).A00(parcelObtain, 1);
                        String string = parcelA00.readString();
                        parcelA00.recycle();
                        C0DX.A09(1975797211, iA03);
                        zzd zzdVar = (zzd) advertisingIdClient.A01;
                        int iA033 = C0DX.A03(-328230129);
                        int iA034 = C0DX.A03(299271725);
                        Parcel parcelObtain2 = Parcel.obtain();
                        parcelObtain2.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        C0DX.A09(-1720587162, iA034);
                        parcelObtain2.writeInt(1);
                        Parcel parcelA002 = zzdVar.A00(parcelObtain2, 2);
                        boolean z = parcelA002.readInt() != 0;
                        parcelA002.recycle();
                        C0DX.A09(531386700, iA033);
                        info = new Info(string, z);
                    } catch (RemoteException unused3) {
                        throw AnonymousClass001.A0H("Remote exception");
                    }
                } finally {
                }
            }
            synchronized (advertisingIdClient.A04) {
                try {
                } finally {
                }
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if (Math.random() <= 0.0d) {
                HashMap mapA0w = AnonymousClass001.A0w();
                String str = ConstantsKt.CAMERA_ID_BACK;
                mapA0w.put("app_context", ConstantsKt.CAMERA_ID_BACK);
                if (true != info.A01) {
                    str = ConstantsKt.CAMERA_ID_FRONT;
                }
                mapA0w.put("limit_ad_tracking", str);
                String str2 = info.A00;
                if (str2 != null) {
                    mapA0w.put("ad_id_size", Integer.toString(str2.length()));
                }
                mapA0w.put(FalcoACSProvider.TAG, "AdvertisingIdClient");
                mapA0w.put("time_spent", Long.toString(jElapsedRealtime2));
                new OKW(mapA0w).start();
            }
            return info;
        } catch (Throwable th5) {
            try {
                if (Math.random() <= 0.0d) {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    mapA0w2.put("app_context", ConstantsKt.CAMERA_ID_BACK);
                    mapA0w2.put("error", AnonymousClass001.A0Y(th5));
                    mapA0w2.put(FalcoACSProvider.TAG, "AdvertisingIdClient");
                    mapA0w2.put("time_spent", Long.toString(-1L));
                    new OKW(mapA0w2).start();
                }
                throw th5;
            } finally {
                advertisingIdClient.A01();
            }
        }
    }

    private final void A01() {
        C1ZW.A05("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            Context context = this.A03;
            if (this.A00 != null) {
                try {
                    if (this.A02) {
                        C35021fC.A00().A02(context, this.A00);
                    }
                } catch (Throwable unused) {
                }
                this.A02 = false;
                this.A01 = null;
                this.A00 = null;
            }
        }
    }

    public final void finalize() {
        int iA03 = C0DX.A03(1726643325);
        A01();
        C0DX.A09(-1073748211, iA03);
    }
}
