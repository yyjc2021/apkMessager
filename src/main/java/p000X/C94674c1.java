package p000X;

import android.content.Context;
import android.content.res.AssetManager;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.MobileConfigDependenciesInFBApps;
import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import com.facebook.mobileconfig.MobileConfigManagerParamsHolder;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.mapbox.mapboxsdk.BuildConfig;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.4c1 */
/* loaded from: classes4.dex */
public final class C94674c1 implements C4H3 {
    public final C273418w A00 = C273518x.A00(99366);
    public final ConcurrentHashMap A01 = new ConcurrentHashMap(10, 0.75f, 4);

    public C94674c1() {
        ((C29561Jx) C272118f.A01(67657)).A00.add(this);
    }

    public final C1B0 A00(final String str) {
        C24750yX.A0G(str, 0);
        ConcurrentHashMap concurrentHashMap = this.A01;
        C1B0 c1b0 = (C1B0) concurrentHashMap.get(str);
        if (c1b0 != null) {
            return c1b0;
        }
        Object obj = concurrentHashMap.get(str);
        Object obj2 = obj;
        if (obj == null) {
            final C94684c2 c94684c2 = (C94684c2) this.A00.A00.get();
            final C273418w c273418wA00 = C273318u.A00(66224);
            final Context contextA00 = FbInjector.A00();
            C24750yX.A0C(contextA00);
            final C273418w c273418wA002 = C273318u.A00(65852);
            c94684c2.A02.A00.get();
            C17890lF c17890lFA00 = C17890lF.A00();
            C24750yX.A0C(c17890lFA00);
            final boolean z = !c17890lFA00.A05();
            final MobileConfigManagerParamsHolder mobileConfigManagerParamsHolder = new MobileConfigManagerParamsHolder();
            mobileConfigManagerParamsHolder.setConsistencyLoggingEnabled(true);
            mobileConfigManagerParamsHolder.setConsistencyLoggingEveryNSec(2592000L);
            mobileConfigManagerParamsHolder.setUniverseType(0);
            mobileConfigManagerParamsHolder.setQueryHashOptimization(false);
            C1B0 c1b02 = new C1B0(contextA00.getAssets(), new InterfaceC75853dk() { // from class: X.4c4
                @Override // p000X.InterfaceC75853dk
                public final String BMS() {
                    return str;
                }
            }, null, new InterfaceC88874Ck() { // from class: X.4c3
                @Override // p000X.InterfaceC88874Ck
                public final MobileConfigManagerHolderImpl AIz(File file, String str2) {
                    MobileConfigDependenciesInFBApps mobileConfigDependenciesInFBApps = MobileConfigDependenciesInFBApps.$redex_init_class;
                    c273418wA002.A00.get();
                    MobileConfigDependenciesInFBApps mobileConfigDependenciesInFBApps2 = new MobileConfigDependenciesInFBApps(null, (TigonServiceHolder) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 16851), true, ((InterfaceC873644t) c273418wA00.A00.get()).BP9());
                    C94684c2 c94684c22 = c94684c2;
                    c94684c22.A00.A00.get();
                    String strA03 = ((C30851Pw) c94684c22.A01.A00.get()).A03();
                    String str3 = str;
                    AssetManager assets = contextA00.getAssets();
                    boolean z2 = z;
                    MobileConfigManagerParamsHolder mobileConfigManagerParamsHolder2 = mobileConfigManagerParamsHolder;
                    C1D3 c1d3 = (C1D3) C272118f.A01(16469);
                    Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA002);
                    String str4 = (String) AbstractC272018e.A07(contextA002, 114745);
                    HashMap mapA03 = C05A.A03(new C03R("group_id", str3));
                    mapA03.putAll(AbstractC156267Um.A00(c1d3, null, str4));
                    return mobileConfigDependenciesInFBApps2.createManager(file, BuildConfig.VERSION_NAME, strA03, str3, 6, "", assets, z2, mobileConfigManagerParamsHolder2, mapA03, null, null);
                }
            }, new C27751Aw(), new C1Ao(), null, null, null, C14280dL.A00().getFilesDir(), "", new HashSet(), null, null, null, null, 6, false, false, false, false);
            c1b02.A0L();
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(str, c1b02);
            obj2 = c1b02;
            if (objPutIfAbsent != null) {
                obj2 = objPutIfAbsent;
            }
        }
        return (C1B0) obj2;
    }

    @Override // p000X.C4H3
    public synchronized void AG0() {
        this.A01.clear();
    }
}
