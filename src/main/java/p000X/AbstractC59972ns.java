package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.os.Build;
import com.facebook.inject.FbInjector;
import com.facebook.voltron.p117ui.impl.AppModuleDownloadActivity2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.2ns */
/* loaded from: classes2.dex */
public abstract class AbstractC59972ns {
    public static final C60842pM A00() {
        Context contextA00 = FbInjector.A00();
        Context contextA002 = FbInjector.A00();
        C24750yX.A0C(contextA002);
        C59952nq c59952nq = (C59952nq) AbstractC272018e.A08(contextA002, null, 65915);
        C02I c02i = (C02I) C272118f.A01(65599);
        InterfaceC76383fE interfaceC76383fE = (InterfaceC76383fE) C272118f.A01(16886);
        Executor executor = (Executor) C272118f.A01(16422);
        C056302e c056302e = (C056302e) C272118f.A01(66309);
        C3IZ c3iz = (C3IZ) C272118f.A01(16992);
        C24750yX.A0F(contextA00);
        C24750yX.A0G(c59952nq, 1);
        C24750yX.A0G(c02i, 2);
        C24750yX.A0G(interfaceC76383fE, 3);
        C24750yX.A0G(executor, 4);
        C24750yX.A0G(c056302e, 5);
        C24750yX.A0G(contextA00, 6);
        C24750yX.A0G(c3iz, 7);
        C60842pM c60842pM = new C60842pM();
        c60842pM.A02 = c59952nq;
        c60842pM.A06 = c02i;
        c60842pM.A04 = interfaceC76383fE;
        c60842pM.A08 = executor;
        c60842pM.A00 = contextA00;
        c60842pM.A03 = c3iz;
        Object systemService = contextA00.getSystemService("connectivity");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        c60842pM.A01 = connectivityManager;
        c60842pM.A07 = new HashSet();
        if (connectivityManager == null) {
            C18960nH.A0G("AppModuleManager", "Failed to get ConnectivityManager");
        }
        C02A c02aA00 = C02A.A03.A00();
        C60872pQ c60872pQ = new InterfaceC09220Jm() { // from class: X.2pQ
            public final /* synthetic */ C60842pM A01;
            public final /* synthetic */ C02A A02;

            public C60872pQ(C60842pM c60842pM2, C02A c02aA002) {
                c02a = c02aA002;
                c60842pM = c60842pM2;
            }

            @Override // p000X.InterfaceC09220Jm
            public void C1j(String str, Integer num) {
                if (num == C0RG.A0C) {
                    InterfaceC056402f interfaceC056402fA00 = c056302e.A00("AppModules::InitialDownloadTime");
                    if (interfaceC056402fA00.contains(str)) {
                        return;
                    }
                    C06F c06fAQD = interfaceC056402fA00.AQD();
                    c06fAQD.A09(str, System.currentTimeMillis());
                    c06fAQD.A05();
                }
            }

            @Override // p000X.InterfaceC09220Jm
            public void CCy(String str) {
                Object[] array;
                C02A c02a = c02a;
                C60842pM c60842pM2 = c60842pM;
                if (c02a.A05(c60842pM2.A00, str)) {
                    C18960nH.A0P("AppModuleManager", "Loaded disabled module: %s", str);
                    return;
                }
                Set set = c60842pM2.A07;
                synchronized (set) {
                    array = set.toArray(new AnonymousClass518[0]);
                }
                for (AnonymousClass518 anonymousClass518 : (AnonymousClass518[]) array) {
                    AppModuleDownloadActivity2 appModuleDownloadActivity2 = (AppModuleDownloadActivity2) anonymousClass518;
                    Set set2 = appModuleDownloadActivity2.A0C;
                    set2.add(str);
                    String[] strArr = appModuleDownloadActivity2.A05;
                    List listA1H = strArr != null ? AbstractC16250gj.A1H(Arrays.copyOf(strArr, strArr.length)) : C17700kr.A00;
                    if (listA1H.contains(str) && set2.containsAll(listA1H)) {
                        AppModuleDownloadActivity2.A1A(appModuleDownloadActivity2, null, (short) 2);
                    }
                }
            }
        };
        c60842pM2.A05 = c60872pQ;
        c02aA002.A03(c60872pQ, executor);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c60842pM2;
    }

    public static final String A01() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        String packageName = contextA00.getPackageName();
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                return contextA00.getPackageManager().getInstallSourceInfo(packageName).getInstallingPackageName();
            }
            PackageManager packageManager = contextA00.getPackageManager();
            if (packageManager != null) {
                return packageManager.getInstallerPackageName(packageName);
            }
            throw new IllegalStateException("Required value was null.");
        } catch (PackageManager.NameNotFoundException e) {
            C18960nH.A0K("FbDownloaderModule", "Could not find installer package name for %s", e, packageName);
            return null;
        }
    }
}
