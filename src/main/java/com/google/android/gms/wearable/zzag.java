package com.google.android.gms.wearable;

import android.app.AppOpsManager;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.IInterface;
import android.util.Log;
import com.facebook.wearlistener.DataLayerListenerService;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.internal.wearable.zzb;
import p000X.AbstractC10760Rg;
import p000X.AbstractC47421Mhr;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C1ZW;
import p000X.C32851as;
import p000X.C48614NCi;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class zzag extends zzb implements IInterface {
    public volatile int A00;
    public final /* synthetic */ DataLayerListenerService A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zzag(DataLayerListenerService dataLayerListenerService) {
        this();
        this.A01 = dataLayerListenerService;
        int iA03 = C0DX.A03(768747878);
        this.A00 = -1;
        C0DX.A09(-1973270492, iA03);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(zzag zzagVar, Runnable runnable) {
        DataLayerListenerService dataLayerListenerService;
        int i;
        PackageInfo packageInfo;
        AppOpsManager appOpsManager;
        int iA03 = C0DX.A03(-830452894);
        if (Log.isLoggable("WearableLS", 3)) {
            zzagVar.A01.A00.toString();
        }
        int callingUid = Binder.getCallingUid();
        if (callingUid != zzagVar.A00) {
            DataLayerListenerService dataLayerListenerService2 = zzagVar.A01;
            byte[] bArr = C48614NCi.A02;
            C1ZW.A02(dataLayerListenerService2);
            synchronized (C48614NCi.class) {
                if (C48614NCi.A01 == null) {
                    C48614NCi c48614NCi = new C48614NCi();
                    c48614NCi.A00 = dataLayerListenerService2.getApplicationContext();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C48614NCi.A01 = c48614NCi;
                }
            }
            C48614NCi c48614NCi2 = C48614NCi.A01;
            try {
                packageInfo = C32851as.A00(c48614NCi2.A00).A00.getPackageManager().getPackageInfo("com.google.android.wearable.app.cn", 64);
            } catch (PackageManager.NameNotFoundException | SecurityException unused) {
            }
            if (packageInfo == null) {
                if (!AbstractC47421Mhr.A00(dataLayerListenerService2, callingUid)) {
                    Log.e("WearableLS", AbstractC10760Rg.A0V("Caller is not GooglePlayServices; caller UID: ", callingUid));
                    i = 272861699;
                }
                zzagVar.A00 = callingUid;
                dataLayerListenerService = zzagVar.A01;
                synchronized (dataLayerListenerService.A0A) {
                    try {
                        if (!dataLayerListenerService.A07) {
                            dataLayerListenerService.A03.post(runnable);
                            C0DX.A09(597416189, iA03);
                            return true;
                        }
                        i = -405847468;
                    } catch (Throwable th) {
                        C0DX.A09(1111103866, iA03);
                        throw th;
                    }
                }
            } else {
                if (GooglePlayServicesUtil.A03(c48614NCi2.A00)) {
                    if (C48614NCi.A00(packageInfo, true)) {
                        appOpsManager = (AppOpsManager) C32851as.A00(dataLayerListenerService2).A00.getSystemService("appops");
                        if (appOpsManager != null) {
                            throw AnonymousClass001.A0R("context.getSystemService(Context.APP_OPS_SERVICE) is null");
                        }
                        appOpsManager.checkPackage(callingUid, "com.google.android.wearable.app.cn");
                    }
                    zzagVar.A00 = callingUid;
                } else {
                    if (!C48614NCi.A00(packageInfo, false)) {
                        if (C48614NCi.A00(packageInfo, true)) {
                            Log.w("WearSignatureVerifier", "Test-keys aren't accepted on this build.");
                        }
                        if (!AbstractC47421Mhr.A00(dataLayerListenerService2, callingUid)) {
                        }
                        zzagVar.A00 = callingUid;
                    }
                    appOpsManager = (AppOpsManager) C32851as.A00(dataLayerListenerService2).A00.getSystemService("appops");
                    if (appOpsManager != null) {
                    }
                }
                dataLayerListenerService = zzagVar.A01;
                synchronized (dataLayerListenerService.A0A) {
                }
            }
        } else {
            dataLayerListenerService = zzagVar.A01;
            synchronized (dataLayerListenerService.A0A) {
            }
        }
        C0DX.A09(i, iA03);
        return false;
    }

    public zzag() {
        int iA03 = C0DX.A03(-665452977);
        attachInterface(this, "com.google.android.gms.wearable.internal.IWearableListener");
        C0DX.A09(-1155489951, iA03);
        C0DX.A09(-1568303735, C0DX.A03(1928322579));
    }
}
