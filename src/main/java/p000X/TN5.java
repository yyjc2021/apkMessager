package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.RemoteException;
import com.facebook.neko.directinstall.installer.SamsungDirectInstallAgentManager$iGalaxyStoreDownloadCallback$1;
import com.facebook.neko.directinstall.installer.XiaomiDirectInstallAgentManager$2;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.ImmutableList;
import com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService;
import com.xiaomi.market.IMarketDownloadService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TN5 {
    public static final HashBiMap A07;
    public static final HashBiMap A08;
    public BTD A00;
    public AbstractC58451TGp A01;
    public SHV A02;
    public Object A03;
    public String A04;
    public HashMap A05;
    public int A06;

    static {
        HashBiMap hashBiMapA00 = HashBiMap.A00();
        A08 = hashBiMapA00;
        HashBiMap hashBiMapA002 = HashBiMap.A00();
        A07 = hashBiMapA002;
        hashBiMapA00.putAll(C05A.A0D(C18O.A0y(SUS.A08, 20), C18O.A0y(SUS.A0D, 21), C18O.A0y(SUS.A07, 22), C18O.A0y(SUS.A03, 23), C18O.A0y(SUS.A0B, 24), C18O.A0y(SUS.A04, 25), C18O.A0y(SUS.A0A, 30), C18O.A0y(SUS.A06, 31), C18O.A0y(SUS.A0C, 32), C18O.A0y(SUS.A0E, 26)));
        hashBiMapA002.putAll(C05A.A0D(C18O.A0y(SUG.A04, 1), C18O.A0y(SUG.A02, 2), C18O.A0y(SUG.A03, 3)));
    }

    public static final void A00(TN5 tn5, double d, int i, int i2) {
        ImmutableList immutableListCopyOf;
        synchronized (tn5.A03) {
            SHV shv = tn5.A02;
            int i3 = shv.A02;
            if ((i3 == 12 || i3 == 32) && AbstractC061004r.A0J(new int[]{20, 21, 22, 23, 24, 25, 30, 31, 32}, i)) {
                C18960nH.A0F(AnonymousClass001.A0X(tn5), AbstractC10760Rg.A0C(shv.A02, i, "Skipping invalid state transition. Current state: ", ". New state: "));
            } else if (i != shv.A02 || d != shv.A00) {
                SHV shv2 = new SHV();
                shv2.A02 = i;
                shv2.A00 = d;
                shv2.A01 = i2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                tn5.A02 = shv2;
                HashMap map = tn5.A05;
                synchronized (map) {
                    immutableListCopyOf = ImmutableList.copyOf(map.values());
                }
                C4GG c4ggA0e = C18N.A0e(immutableListCopyOf);
                while (c4ggA0e.hasNext()) {
                    ((U8D) c4ggA0e.next()).CcK(i, i2, tn5.A04, d);
                }
                if (i == 32) {
                    A00(tn5, d, 12, i2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0126 A[Catch: all -> 0x01eb, TryCatch #1 {, blocks: (B:132:0x0016, B:135:0x001c, B:156:0x0170, B:158:0x017c, B:159:0x01c2, B:161:0x01ca, B:152:0x0126, B:154:0x0133, B:155:0x0138, B:162:0x01d2, B:142:0x0035, B:144:0x0041, B:145:0x0064, B:147:0x006c, B:149:0x0076, B:150:0x007b, B:151:0x011f), top: B:187:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0133 A[Catch: all -> 0x01eb, TryCatch #1 {, blocks: (B:132:0x0016, B:135:0x001c, B:156:0x0170, B:158:0x017c, B:159:0x01c2, B:161:0x01ca, B:152:0x0126, B:154:0x0133, B:155:0x0138, B:162:0x01d2, B:142:0x0035, B:144:0x0041, B:145:0x0064, B:147:0x006c, B:149:0x0076, B:150:0x007b, B:151:0x011f), top: B:187:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ca A[Catch: all -> 0x01eb, TryCatch #1 {, blocks: (B:132:0x0016, B:135:0x001c, B:156:0x0170, B:158:0x017c, B:159:0x01c2, B:161:0x01ca, B:152:0x0126, B:154:0x0133, B:155:0x0138, B:162:0x01d2, B:142:0x0035, B:144:0x0041, B:145:0x0064, B:147:0x006c, B:149:0x0076, B:150:0x007b, B:151:0x011f), top: B:187:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d2 A[Catch: all -> 0x01eb, TRY_LEAVE, TryCatch #1 {, blocks: (B:132:0x0016, B:135:0x001c, B:156:0x0170, B:158:0x017c, B:159:0x01c2, B:161:0x01ca, B:152:0x0126, B:154:0x0133, B:155:0x0138, B:162:0x01d2, B:142:0x0035, B:144:0x0041, B:145:0x0064, B:147:0x006c, B:149:0x0076, B:150:0x007b, B:151:0x011f), top: B:187:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A01(U8D u8d) {
        int i;
        SHV shv;
        AbstractC58451TGp abstractC58451TGp;
        BTD btd = this.A00;
        if (btd != null) {
            Context context = (Context) btd.A00;
            String str = btd.A02;
            C57203Sil c57203Sil = (C57203Sil) btd.A01;
            boolean z = btd.A03;
            NNP nnp = c57203Sil.A04;
            synchronized (this.A03) {
                if (this.A01 == null) {
                    boolean zA0Q = C24750yX.A0Q(0, context, str);
                    int iHashCode = str.hashCode();
                    if (iHashCode == -759499589) {
                        if (str.equals("xiaomi")) {
                            Context applicationContext = context.getApplicationContext();
                            UAI p2f = NKQ.A01() ? new P2F() : new P2B();
                            NKE nke = NKE.A00;
                            SKJ skj = new SKJ(applicationContext, c57203Sil, "xiaomi");
                            skj.A08 = AnonymousClass001.A0w();
                            skj.A06 = null;
                            skj.A09 = false;
                            skj.A07 = null;
                            skj.A0A = false;
                            skj.A00 = 0;
                            skj.A01 = new TWZ(skj, zA0Q ? 1 : 0);
                            skj.A04 = new XiaomiDirectInstallAgentManager$2(skj);
                            Map map = skj.A08;
                            map.put(-1, "STATUS_NONE");
                            map.put(0, "STATUS_WAITING");
                            map.put(Integer.valueOf(zA0Q ? 1 : 0), "STATUS_CONNECTING");
                            map.put(2, "STATUS_PENDING");
                            map.put(3, "STATUS_DOWNLOADING");
                            map.put(4, "STATUS_PAUSED");
                            map.put(5, "STATUS_VERIFYING");
                            map.put(6, "STATUS_INSTALLING");
                            map.put(7, "STATUS_WAITING_INSTALL");
                            map.put(8, "STATUS_FAILED");
                            map.put(9, "STATUS_SUCCESS");
                            skj.A02 = p2f;
                            ((AbstractC58451TGp) skj).A00 = 1006;
                            skj.A05 = nke;
                            skj.A03 = c57203Sil.A03;
                            abstractC58451TGp = skj;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A01 = abstractC58451TGp;
                        if (abstractC58451TGp instanceof SKI) {
                        }
                        A00(this, 0.0d, z ? 12 : 11, 0);
                        NNP.A01(nnp, "DSO_INSTALLER_INITIALISE_SUCCESS");
                    } else if (iHashCode != 1563111528) {
                        if (iHashCode == 1869885578) {
                            String strA00 = AbstractC44809L6o.A00(391);
                            if (str.equals(strA00)) {
                                Context applicationContext2 = context.getApplicationContext();
                                C24750yX.A0C(applicationContext2);
                                String packageName = applicationContext2.getPackageName();
                                C24750yX.A0C(packageName);
                                U8E u8e = c57203Sil.A03;
                                C58503TJw c58503TJw = C58503TJw.A00;
                                C24750yX.A0J(u8e, c58503TJw);
                                SKF skf = new SKF();
                                skf.A02 = packageName;
                                skf.A01 = u8e;
                                skf.A00 = c58503TJw;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                SKH skh = new SKH(applicationContext2, c57203Sil, strA00);
                                skh.A00 = applicationContext2;
                                skh.A04 = c57203Sil;
                                skh.A05 = skf;
                                skh.A02 = c58503TJw;
                                ((AbstractC58451TGp) skh).A00 = 0;
                                skh.A03 = new TB6(skh);
                                skh.A06 = new AtomicReference();
                                skh.A01 = new TWZ(skh, 0);
                                abstractC58451TGp = skh;
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A01 = abstractC58451TGp;
                            if (abstractC58451TGp instanceof SKI) {
                                SKI ski = (SKI) abstractC58451TGp;
                                SKI.A01(ski.A01, ski);
                            }
                            A00(this, 0.0d, z ? 12 : 11, 0);
                            NNP.A01(nnp, "DSO_INSTALLER_INITIALISE_SUCCESS");
                        }
                        Context applicationContext3 = context.getApplicationContext();
                        C24750yX.A0C(applicationContext3);
                        UAI p2e = !NKQ.A01() ? new P2E() : new P2A();
                        SKI ski2 = new SKI(applicationContext3, c57203Sil, "galaxy_store");
                        ski2.A03 = p2e;
                        ski2.A02 = AnonymousClass001.A09();
                        AtomicReference atomicReference = new AtomicReference();
                        ski2.A06 = atomicReference;
                        AtomicReference atomicReference2 = new AtomicReference();
                        ski2.A05 = atomicReference2;
                        ski2.A00 = new TWX(ski2, atomicReference, zA0Q);
                        ski2.A01 = new TWX(ski2, atomicReference2, false);
                        ski2.A04 = new SamsungDirectInstallAgentManager$iGalaxyStoreDownloadCallback$1(ski2);
                        ((AbstractC58451TGp) ski2).A00 = -1;
                        abstractC58451TGp = ski2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A01 = abstractC58451TGp;
                        if (abstractC58451TGp instanceof SKI) {
                        }
                        A00(this, 0.0d, z ? 12 : 11, 0);
                        NNP.A01(nnp, "DSO_INSTALLER_INITIALISE_SUCCESS");
                    } else {
                        String strA002 = AbstractC44809L6o.A00(476);
                        if (str.equals(strA002)) {
                            Context applicationContext4 = context.getApplicationContext();
                            C24750yX.A0C(applicationContext4);
                            SKG skg = new SKG(applicationContext4, c57203Sil, strA002);
                            skg.A00 = AnonymousClass001.A09();
                            skg.A02 = c57203Sil.A01.B46();
                            skg.A01 = new TB7(skg);
                            abstractC58451TGp = skg;
                        } else {
                            Context applicationContext32 = context.getApplicationContext();
                            C24750yX.A0C(applicationContext32);
                            if (!NKQ.A01()) {
                            }
                            SKI ski22 = new SKI(applicationContext32, c57203Sil, "galaxy_store");
                            ski22.A03 = p2e;
                            ski22.A02 = AnonymousClass001.A09();
                            AtomicReference atomicReference3 = new AtomicReference();
                            ski22.A06 = atomicReference3;
                            AtomicReference atomicReference22 = new AtomicReference();
                            ski22.A05 = atomicReference22;
                            ski22.A00 = new TWX(ski22, atomicReference3, zA0Q);
                            ski22.A01 = new TWX(ski22, atomicReference22, false);
                            ski22.A04 = new SamsungDirectInstallAgentManager$iGalaxyStoreDownloadCallback$1(ski22);
                            ((AbstractC58451TGp) ski22).A00 = -1;
                            abstractC58451TGp = ski22;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A01 = abstractC58451TGp;
                        if (abstractC58451TGp instanceof SKI) {
                        }
                        A00(this, 0.0d, z ? 12 : 11, 0);
                        NNP.A01(nnp, "DSO_INSTALLER_INITIALISE_SUCCESS");
                    }
                }
            }
        }
        HashMap map2 = this.A05;
        synchronized (map2) {
            AbstractC56224RyX.A1K(u8d, map2, this.A06);
            i = this.A06;
            this.A06 = i + 1;
        }
        synchronized (this.A03) {
            shv = this.A02;
        }
        u8d.CcK(shv.A02, shv.A01, this.A04, shv.A00);
        return i;
    }

    public final void A02(Context context, UAH uah, InterfaceC60123U9b interfaceC60123U9b, U8E u8e, NNP nnp, String str, String str2, String str3, String str4, String str5, String str6) {
        AbstractC22363AkO.A1U(str, str2, str3, str4);
        C24750yX.A0G(str5, 5);
        C24750yX.A0G(str6, 6);
        C24750yX.A0G(interfaceC60123U9b, 12);
        synchronized (this.A03) {
            int i = this.A02.A02;
            boolean z = true;
            if (i != 12) {
                z = false;
                if (i != 10) {
                    return;
                }
            }
            PackageManager packageManager = context.getPackageManager();
            boolean z2 = false;
            if (packageManager != null && packageManager.getLaunchIntentForPackage(str) != null) {
                z2 = true;
            }
            if (z && z2) {
                return;
            }
            new C23951BSo(str3, str2, str4, AbstractC47253Mf0.A00(context), 6);
            TMY tmy = new TMY(this);
            C57203Sil c57203Sil = new C57203Sil();
            c57203Sil.A06 = str;
            c57203Sil.A05 = "Application is now installed";
            c57203Sil.A02 = tmy;
            c57203Sil.A08 = str5;
            c57203Sil.A04 = nnp;
            c57203Sil.A00 = uah;
            c57203Sil.A07 = "msg_direct";
            c57203Sil.A03 = u8e;
            c57203Sil.A01 = interfaceC60123U9b;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Context applicationContext = context.getApplicationContext();
            C24750yX.A0C(applicationContext);
            this.A00 = new BTD(applicationContext, c57203Sil, str6, z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:244:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x018b A[Catch: SecurityException -> 0x019b, TRY_LEAVE, TryCatch #4 {SecurityException -> 0x019b, blocks: (B:249:0x0149, B:251:0x016b, B:253:0x0173, B:255:0x0177, B:257:0x017b, B:259:0x018b), top: B:275:0x0149 }] */
    /* JADX WARN: Removed duplicated region for block: B:289:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A03(int i) {
        AbstractC58451TGp abstractC58451TGp;
        int i2;
        ResolveInfo resolveInfo;
        ServiceInfo serviceInfo;
        String str;
        SKH skh;
        NNP nnp;
        synchronized (this.A03) {
            abstractC58451TGp = this.A01;
            i2 = this.A02.A02;
        }
        if (i2 == 10 || abstractC58451TGp == null) {
            return false;
        }
        switch (i) {
            case 10:
                if (abstractC58451TGp instanceof SKJ) {
                    SKJ skj = (SKJ) abstractC58451TGp;
                    try {
                        if (!SKJ.A01(skj)) {
                            ((AbstractC58451TGp) skj).A05.A02(EnumC46654MKg.ERROR_SERVICE_UNAVAILABLE);
                            ((AbstractC58451TGp) skj).A04.A01(SUS.A06);
                            skj.A02();
                        }
                    } catch (SecurityException e) {
                        NNP.A00(null, ((AbstractC58451TGp) skj).A05, null, "FAILED_SERVICE_CONNECTION", e.getMessage(), null);
                        skh = skj;
                        skh.A02();
                        if (!C24750yX.areEqual(abstractC58451TGp.A09, "xiaomi")) {
                        }
                    }
                } else if (abstractC58451TGp instanceof SKI) {
                    SKI ski = (SKI) abstractC58451TGp;
                    SKI.A01(ski.A00, ski);
                } else if (abstractC58451TGp instanceof SKG) {
                    NNP.A01(abstractC58451TGp.A05, "IPC_SERVICE_BIND_REQUESTED");
                    abstractC58451TGp.A03();
                } else {
                    SKH skh2 = (SKH) abstractC58451TGp;
                    NNP nnp2 = ((AbstractC58451TGp) skh2).A05;
                    NNP.A01(nnp2, "IPC_SERVICE_BIND_REQUESTED");
                    try {
                        ServiceConnection serviceConnection = skh2.A01;
                        Context context = skh2.A00;
                        C24750yX.A0G(context, 0);
                        String strA00 = AbstractC44809L6o.A00(363);
                        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(AnonymousClass001.A08(strA00), 0);
                        C24750yX.A0C(listQueryIntentServices);
                        if (listQueryIntentServices.isEmpty() || (resolveInfo = (ResolveInfo) AbstractC12100Xa.A0V(listQueryIntentServices)) == null || (serviceInfo = resolveInfo.serviceInfo) == null || (str = ((PackageItemInfo) serviceInfo).packageName) == null) {
                            nnp2.A02(EnumC46654MKg.ERROR_SERVICE_UNAVAILABLE);
                            ((AbstractC58451TGp) skh2).A04.A01(SUS.A04);
                            skh2.A02();
                        } else {
                            Intent intent = new Intent();
                            intent.setClassName(str, strA00);
                            if (!skh2.A05.ABv(context, intent, serviceConnection)) {
                            }
                        }
                    } catch (SecurityException e2) {
                        NNP.A00(null, nnp2, null, "FAILED_SERVICE_CONNECTION", e2.getMessage(), null);
                        ((AbstractC58451TGp) skh2).A04.A01(SUS.A04);
                        skh = skh2;
                        skh.A02();
                        if (!C24750yX.areEqual(abstractC58451TGp.A09, "xiaomi")) {
                        }
                    }
                }
                if (!C24750yX.areEqual(abstractC58451TGp.A09, "xiaomi")) {
                    return true;
                }
                abstractC58451TGp.A03();
                return true;
            case 11:
                if (abstractC58451TGp instanceof SKJ) {
                    SKJ skj2 = (SKJ) abstractC58451TGp;
                    nnp = ((AbstractC58451TGp) skj2).A05;
                    NNP.A01(nnp, "IPC_SERVICE_CANCEL_REQUESTED");
                    IMarketDownloadService iMarketDownloadService = skj2.A06;
                    if (iMarketDownloadService != null) {
                        try {
                            if (!iMarketDownloadService.ADw(((AbstractC58451TGp) skj2).A06)) {
                                return true;
                            }
                            C18960nH.A0E("DirectInstallAgentManagerXiaomi", "Download is cancelled.");
                            ((AbstractC58451TGp) skj2).A04.A01(SUS.A03);
                            NNP.A00(null, nnp, null, "CANCEL_DOWNLOAD", null, null);
                            skj2.A02();
                            return true;
                        } catch (RemoteException e3) {
                            C18960nH.A0N("DirectInstallAgentManagerXiaomi", "Xiaomi Silent Install Error: %s", e3.getMessage(), e3);
                            return true;
                        }
                    }
                } else {
                    if (!(abstractC58451TGp instanceof SKI)) {
                        if (!(abstractC58451TGp instanceof SKG)) {
                            NNP nnp3 = abstractC58451TGp.A05;
                            NNP.A01(nnp3, "IPC_SERVICE_CANCEL_REQUESTED");
                            NNP.A01(nnp3, "IPC_SERVICE_CANCEL_REQUEST_SKIPPED");
                            return true;
                        }
                        SKG skg = (SKG) abstractC58451TGp;
                        NNP.A01(skg.A05, "IPC_SERVICE_CANCEL_REQUESTED");
                        try {
                            MSZ msz = skg.A02;
                            String str2 = skg.A06;
                            C24750yX.A0B(str2);
                            msz.A01.get(str2);
                            return true;
                        } catch (Exception e4) {
                            C18960nH.A0B(SKG.class, "Cancel Download Error: %s", e4.getMessage(), e4);
                            return true;
                        }
                    }
                    SKI ski2 = (SKI) abstractC58451TGp;
                    nnp = ((AbstractC58451TGp) ski2).A05;
                    NNP.A01(nnp, "IPC_SERVICE_CANCEL_REQUESTED");
                    IGalaxyStoreDownloadService iGalaxyStoreDownloadService = (IGalaxyStoreDownloadService) ski2.A06.get();
                    if (iGalaxyStoreDownloadService != null) {
                        try {
                            iGalaxyStoreDownloadService.AE3(((AbstractC58451TGp) ski2).A06);
                            ((AbstractC58451TGp) ski2).A04.A01(SUS.A03);
                            NNP.A00(null, nnp, null, "CANCEL_DOWNLOAD", null, null);
                            ski2.A02();
                            return true;
                        } catch (RemoteException e5) {
                            C18960nH.A0N("DirectInstallAgentManagerSamsung", "Samsung Cancel Download Error: %s", e5.getMessage(), e5);
                            return true;
                        }
                    }
                }
                NNP.A01(nnp, "IPC_SERVICE_CANCEL_REQUEST_SKIPPED");
                return true;
            case 12:
                abstractC58451TGp.A03.CfL(abstractC58451TGp.A01);
                return true;
            default:
                return true;
        }
    }
}
