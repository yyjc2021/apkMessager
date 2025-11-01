package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.play.core.appupdate.internal.zzd;
import com.google.android.play.core.appupdate.internal.zzf;
import com.google.android.play.core.appupdate.zzq;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class O9K implements Runnable {
    public static final String __redex_internal_original_name = "zzn";
    public AnonymousClass415 A00 = null;

    public O9K() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:277:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws RemoteException {
        AnonymousClass415 anonymousClass415;
        IInterface iInterface;
        Map map;
        try {
            if (this instanceof C46519MDa) {
                C46519MDa c46519MDa = (C46519MDa) this;
                try {
                    C48126MuE c48126MuE = c46519MDa.A01;
                    IInterface iInterface2 = c48126MuE.A01.A04;
                    String str = c48126MuE.A03;
                    Bundle bundleA0G = C18N.A0G();
                    Bundle bundleA0G2 = C18N.A0G();
                    Bundle bundleA0G3 = C18N.A0G();
                    synchronized (AbstractC47613MlI.class) {
                        Map map2 = AbstractC47613MlI.A00;
                        if (!map2.containsKey("app_update")) {
                            HashMap mapA0w = AnonymousClass001.A0w();
                            AnonymousClass001.A1E("java", mapA0w, 11004);
                            map2.put("app_update", mapA0w);
                        }
                        map = (Map) map2.get("app_update");
                    }
                    bundleA0G3.putInt(AbstractC56223RyW.A00(40), AnonymousClass001.A01(map.get("java")));
                    if (map.containsKey("native")) {
                        bundleA0G3.putInt("playcore_native_version", AnonymousClass001.A01(map.get("native")));
                    }
                    if (map.containsKey("unity")) {
                        bundleA0G3.putInt("playcore_unity_version", AnonymousClass001.A01(map.get("unity")));
                    }
                    bundleA0G2.putAll(bundleA0G3);
                    bundleA0G2.putInt("playcore.version.code", 11004);
                    bundleA0G.putAll(bundleA0G2);
                    bundleA0G.putString("package.name", "com.facebook.orca");
                    try {
                        Context context = c48126MuE.A00;
                        int i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                        if (Integer.valueOf(i) != null) {
                            bundleA0G.putInt("app.version.code", i);
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        C48644NEd c48644NEd = C48126MuE.A05;
                        if (Log.isLoggable("PlayCore", 6)) {
                            Log.e("PlayCore", AbstractC10760Rg.A0k(c48644NEd.A00, " : ", "The current version of the app could not be retrieved"));
                        }
                    }
                    zzq zzqVar = new zzq(c46519MDa.A00, c48126MuE);
                    zzd zzdVar = (zzd) iInterface2;
                    int iA03 = C0DX.A03(852753923);
                    int iA032 = C0DX.A03(210891642);
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
                    C0DX.A09(1800076646, iA032);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(1);
                    bundleA0G.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeStrongBinder(zzqVar);
                    int iA033 = C0DX.A03(1987903980);
                    try {
                        zzdVar.A00.transact(2, parcelObtain, null, 1);
                        parcelObtain.recycle();
                        C0DX.A09(1965606085, iA033);
                        C0DX.A09(-1572013468, iA03);
                        return;
                    } catch (Throwable th) {
                        parcelObtain.recycle();
                        C0DX.A09(-816573080, iA033);
                        throw th;
                    }
                } catch (RemoteException e) {
                    C48644NEd c48644NEd2 = C48126MuE.A05;
                    Object[] objArr = {"com.facebook.orca"};
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", C48644NEd.A00(c48644NEd2.A00, "requestUpdateInfo(%s)", objArr), e);
                    }
                    c46519MDa.A00.A04(AnonymousClass001.A0U(e));
                    return;
                }
            }
            if (this instanceof MDZ) {
                MDZ mdz = (MDZ) this;
                NG8 ng8 = mdz.A01.A00;
                IBinder iBinder = mdz.A00;
                if (iBinder == null) {
                    iInterface = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
                    boolean z = iInterfaceQueryLocalInterface instanceof zzf;
                    iInterface = iInterfaceQueryLocalInterface;
                    if (!z) {
                        zzd zzdVar2 = new zzd();
                        int iA034 = C0DX.A03(1430596190);
                        zzdVar2.A00 = iBinder;
                        C0DX.A09(1715110340, iA034);
                        C0DX.A09(-1709822946, C0DX.A03(488690934));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        iInterface = zzdVar2;
                    }
                }
                ng8.A04 = iInterface;
                C48644NEd c48644NEd3 = ng8.A05;
                c48644NEd3.A01("linkToDeath", new Object[0]);
                try {
                    ng8.A04.asBinder().linkToDeath(ng8.A03, 0);
                } catch (RemoteException e2) {
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", AbstractC10760Rg.A0k(c48644NEd3.A00, " : ", "linkToDeath failed"), e2);
                    }
                }
                ng8.A0C = false;
                List list = ng8.A09;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC44810L6p.A0g(it).run();
                }
                list.clear();
                return;
            }
            if (this instanceof MDX) {
                NG8 ng82 = ((MDX) this).A00;
                synchronized (ng82.A07) {
                    try {
                        AtomicInteger atomicInteger = ng82.A0B;
                        if (atomicInteger.get() <= 0 || atomicInteger.decrementAndGet() <= 0) {
                            if (ng82.A04 != null) {
                                ng82.A05.A01("Unbind from service.", new Object[0]);
                                ng82.A00.unbindService(ng82.A02);
                                ng82.A0C = false;
                                ng82.A04 = null;
                                ng82.A02 = null;
                            }
                            NG8.A00(ng82);
                        } else {
                            ng82.A05.A01("Leaving the connection open for other ongoing calls.", new Object[0]);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            }
            if (!(this instanceof C46520MDb)) {
                NG8 ng83 = ((MDY) this).A00.A00;
                ng83.A05.A01("unlinkToDeath", new Object[0]);
                ng83.A04.asBinder().unlinkToDeath(ng83.A03, 0);
                ng83.A04 = null;
                ng83.A0C = false;
                return;
            }
            C46520MDb c46520MDb = (C46520MDb) this;
            NG8 ng84 = c46520MDb.A02;
            synchronized (ng84.A07) {
                try {
                    AnonymousClass415 anonymousClass4152 = c46520MDb.A00;
                    ng84.A0A.add(anonymousClass4152);
                    AnonymousClass416 anonymousClass416 = anonymousClass4152.A00;
                    O3P o3p = new O3P();
                    o3p.A01 = ng84;
                    o3p.A00 = anonymousClass4152;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    anonymousClass416.A08(o3p);
                    if (ng84.A0B.getAndIncrement() > 0) {
                        ng84.A05.A01("Already connected to the service.", C18N.A1Z());
                    }
                    O9K o9k = c46520MDb.A01;
                    if (ng84.A04 == null && !ng84.A0C) {
                        C48644NEd c48644NEd4 = ng84.A05;
                        c48644NEd4.A01("Initiate binding to the service.", new Object[0]);
                        List<O9K> list2 = ng84.A09;
                        list2.add(o9k);
                        NR2 nr2 = new NR2(ng84);
                        ng84.A02 = nr2;
                        ng84.A0C = true;
                        if (!ng84.A00.bindService(ng84.A01, nr2, 1)) {
                            c48644NEd4.A01("Failed to bind to the service.", new Object[0]);
                            ng84.A0C = false;
                            for (O9K o9k2 : list2) {
                                OKI oki = new OKI();
                                AnonymousClass415 anonymousClass4153 = o9k2.A00;
                                if (anonymousClass4153 != null) {
                                    anonymousClass4153.A04(oki);
                                }
                            }
                            list2.clear();
                        }
                    } else if (ng84.A0C) {
                        ng84.A05.A01("Waiting to bind to the service.", new Object[0]);
                        ng84.A09.add(o9k);
                    } else {
                        o9k.run();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return;
        } catch (Exception e3) {
            anonymousClass415 = this.A00;
            if (anonymousClass415 == null) {
            }
        }
        anonymousClass415 = this.A00;
        if (anonymousClass415 == null) {
            anonymousClass415.A04(e3);
        }
    }
}
