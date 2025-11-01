package com.facebook.battery.samsunglegacy;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.health.SystemHealthManager;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.inject.FbInjector;
import com.facebook.location.platform.api.Location;
import com.google.common.base.Preconditions;
import org.json.JSONException;
import p000X.AbstractC18840mw;
import p000X.AbstractC62122ri;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0D8;
import p000X.C0NH;
import p000X.C0NL;
import p000X.C158047b8;
import p000X.C187298rX;
import p000X.C18M;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C35291fi;
import p000X.C7CX;
import p000X.InterfaceC09450Kv;
import p000X.InterfaceC12750aj;
import p000X.NN1;

/* loaded from: classes4.dex */
public final class SamsungWarningNotificationLogger implements InterfaceC09450Kv {
    public final C273418w A04 = C273518x.A00(65723);
    public final C273418w A02 = C273318u.A00(132424);
    public final C273418w A00 = C273518x.A00(16709);
    public final C273418w A03 = C273518x.A00(65727);
    public final C273418w A01 = C273518x.A00(65617);
    public final Object A05 = new Object();
    public final InterfaceC12750aj A06 = new C187298rX(FbInjector.A00(), 0);

    /* JADX WARN: Removed duplicated region for block: B:101:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c7 A[Catch: JSONException -> 0x00e6, TRY_LEAVE, TryCatch #1 {JSONException -> 0x00e6, blocks: (B:92:0x00b8, B:94:0x00c7), top: B:106:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0105  */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CO9(Context context, Intent intent, C0NL c0nl) throws PackageManager.NameNotFoundException {
        int i;
        C0NH c0nhA06;
        String str;
        int iA00 = C0D8.A00(816148516);
        C24750yX.A0G(context, 0);
        C24750yX.A0G(intent, 1);
        C35291fi c35291fi = (C35291fi) C273418w.A0D(this.A04);
        if (C7CX.A00 == null) {
            synchronized (C7CX.class) {
                if (C7CX.A00 == null) {
                    C7CX.A00 = new C7CX(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA3q = C7CX.A00.A00.A3q(C18M.A00(2096));
        if (abstractC62122riA3q.A0C()) {
            abstractC62122riA3q.A09("intent", intent.toString());
            if (intent.getDataString() != null) {
                abstractC62122riA3q.A09("data", intent.getDataString());
            }
            if (intent.getPackage() != null) {
                abstractC62122riA3q.A09("package", intent.getPackage());
            }
            if (intent.getExtras() != null) {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0D8.A01(-1898253896, iA00);
                    throw illegalStateExceptionA0O;
                }
                extras.keySet();
                try {
                    abstractC62122riA3q.A09(Location.EXTRAS, String.valueOf(intent.getExtras()));
                    abstractC62122riA3q.A05(C158047b8.A01(extras, C158047b8.A00), "extras_json");
                } catch (BadParcelableException e) {
                    e = e;
                    c0nhA06 = C273418w.A06(this.A03);
                    str = "SamsungWarningNotificationLogger-BadParcelableWarningNotification";
                    c0nhA06.softReport(str, "Unable to serialize extras", e);
                    AbstractC93754aD.A13(context);
                    if (C18N.A1X(C1CO.A08(), 36314313560039788L)) {
                    }
                    PackageInfo packageInfoA02 = ((AbstractC18840mw) C273418w.A0D(this.A00)).A02("com.samsung.android.lool", 0);
                    abstractC62122riA3q.A05(packageInfoA02 != null ? Integer.valueOf(packageInfoA02.versionCode) : XplatRemoteAsset.UNKNOWN, "smart_manager_version");
                    abstractC62122riA3q.A03();
                    i = -523501969;
                    C0D8.A01(i, iA00);
                } catch (JSONException e2) {
                    e = e2;
                    c0nhA06 = C273418w.A06(this.A03);
                    str = "SamsungWarningNotificationLogger-JSONExceptionWarningNotification";
                    c0nhA06.softReport(str, "Unable to serialize extras", e);
                    AbstractC93754aD.A13(context);
                    if (C18N.A1X(C1CO.A08(), 36314313560039788L)) {
                    }
                    PackageInfo packageInfoA022 = ((AbstractC18840mw) C273418w.A0D(this.A00)).A02("com.samsung.android.lool", 0);
                    abstractC62122riA3q.A05(packageInfoA022 != null ? Integer.valueOf(packageInfoA022.versionCode) : XplatRemoteAsset.UNKNOWN, "smart_manager_version");
                    abstractC62122riA3q.A03();
                    i = -523501969;
                    C0D8.A01(i, iA00);
                }
            }
            AbstractC93754aD.A13(context);
            try {
                if (C18N.A1X(C1CO.A08(), 36314313560039788L)) {
                    String strA00 = AnonymousClass000.A00(236);
                    NN1 nn1 = (NN1) C273418w.A0D(this.A02);
                    SystemHealthManager systemHealthManager = nn1.A01;
                    Preconditions.checkNotNull(systemHealthManager);
                    abstractC62122riA3q.A05(NN1.A01(systemHealthManager.takeMyUidSnapshot(), nn1), strA00);
                }
            } catch (JSONException e3) {
                C273418w.A06(this.A03).softReport("SamsungWarningNotification-HealthStats", "Unable to add a healthstats snapshot", e3);
            }
            PackageInfo packageInfoA0222 = ((AbstractC18840mw) C273418w.A0D(this.A00)).A02("com.samsung.android.lool", 0);
            abstractC62122riA3q.A05(packageInfoA0222 != null ? Integer.valueOf(packageInfoA0222.versionCode) : XplatRemoteAsset.UNKNOWN, "smart_manager_version");
            abstractC62122riA3q.A03();
            i = -523501969;
        } else {
            i = 2146402317;
        }
        C0D8.A01(i, iA00);
    }
}
