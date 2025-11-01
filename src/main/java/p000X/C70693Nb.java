package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.3Nb */
/* loaded from: classes2.dex */
public final class C70693Nb implements InterfaceC161957hx {
    public C3By A00;

    public static void A00(InterfaceC056402f interfaceC056402f, C2L6 c2l6, String str, String str2) {
        if (interfaceC056402f.contains(str)) {
            c2l6.A0o(str2, interfaceC056402f.getLong(str, 0L));
        }
    }

    @Override // p000X.InterfaceC161957hx
    public void Cjw(C2R7 c2r7) {
        InterfaceC056402f interfaceC056402fA00;
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6 = new C2L6(c38941mF);
        C77173i9 c77173i9 = new C77173i9(c38941mF);
        C3By c3By = this.A00;
        C59952nq c59952nq = c3By.A01;
        InterfaceC76383fE interfaceC76383fE = c59952nq.A03;
        c2l6.A0r("downloader", interfaceC76383fE != null ? interfaceC76383fE.getName() : XplatRemoteAsset.UNKNOWN);
        int i = 0;
        do {
            C2L6 c2l62 = new C2L6(c38941mF);
            String moduleName = AbstractC066707j.getModuleName(i);
            C24750yX.A0G(moduleName, 1);
            c2l62.A0r("name", moduleName);
            Integer numA00 = C02A.A03.A00().A00(moduleName);
            String strA00 = C0Ei.A00(numA00);
            Integer num = C0RG.A0N;
            if (numA00 != num) {
                c2l62.A0r("downloadState", strA00);
            }
            String strA002 = C16A.A00(AbstractC066707j.A01(moduleName));
            if (AbstractC066707j.A01(moduleName) != num) {
                c2l62.A0r("packaging", strA002);
            }
            c59952nq.A00(moduleName);
            AbstractC066707j.A01(moduleName);
            C60802pI c60802pI = c3By.A02;
            String strA04 = c60802pI.A04(moduleName, "last_fg_time");
            if (strA04 != null) {
                c2l62.A0r("lastForegroundUse", strA04);
            }
            String strA042 = c60802pI.A04(moduleName, "last_entry_time");
            if (strA042 != null) {
                c2l62.A0r("lastEntryTime", strA042);
            }
            String strA043 = c60802pI.A04(moduleName, "first_entry_time");
            if (strA043 != null) {
                c2l62.A0r("firstEntryTime", strA043);
            }
            String strA044 = c60802pI.A04(moduleName, "first_request_was_prefetch");
            if (strA044 != null) {
                c2l62.A0r("firstRequestWasPrefetch", strA044);
            }
            C02I c02i = c3By.A03;
            if (C0DU.A01(c02i.A00, moduleName)) {
                c2l62.A0s("isSplitInstalled", true);
            }
            boolean zA02 = AnonymousClass027.A02(c02i.A01.A03(c02i.A00, moduleName));
            String strA003 = AbstractC56223RyW.A00(10);
            if (zA02) {
                c2l62.A0s(strA003, true);
            }
            C056302e c056302e = c59952nq.A01;
            boolean z = false;
            if (c056302e != null && (interfaceC056402fA00 = c056302e.A00("AppModules::PrevDownload")) != null && interfaceC056402fA00.getBoolean(moduleName, false)) {
                z = true;
            }
            if (z) {
                c2l62.A0s("downloadAttempted", true);
            }
            String strA045 = c3By.A02.A04(moduleName, "last_fg_ver");
            if (strA045 != null && strA045.equals(c3By.A04)) {
                c2l62.A0s("foregroundRequested", true);
            }
            C056302e c056302e2 = c3By.A00;
            A00(c056302e2.A00("AppModules::InitialInstallRequestTs-1"), c2l62, moduleName, "initialInstallRequestTimestamp");
            A00(c056302e2.A00("AppModules::InstallLatency-1"), c2l62, moduleName, "installLatency");
            A00(c056302e2.A00("AppModules::InitialLoadTimestamp"), c2l62, moduleName, "initialLoadTimestamp");
            A00(c056302e2.A00("AppModules::LastLoadTimestamp"), c2l62, moduleName, "lastLoadTimestamp");
            A00(c056302e2.A00("AppModules::UninstallInitialRequestTime"), c2l62, moduleName, "initialUninstallRequestTime");
            A00(c056302e2.A00("AppModules::UninstallLastFinishTime"), c2l62, moduleName, "lastUninstallCompleteTime");
            A00(c056302e2.A00("AppModules::InitialPrefetchTime"), c2l62, moduleName, "initialPrefetchTime");
            A00(c056302e2.A00("AppModules::LastPrefetchTime"), c2l62, moduleName, "lastPrefetchTime");
            A00(c056302e2.A00("AppModules::InitialDownloadTime"), c2l62, moduleName, "initialDownloadTime");
            String str = c3By.A05;
            if (str != null) {
                c2l62.A0r("saturation_experiment_status", str);
            }
            c77173i9.A0h(c2l62);
            i++;
        } while (i < 93);
        c2l6.A0i(c77173i9, "modules");
        c2r7.A09(c2l6, "moduleInfo");
    }
}
