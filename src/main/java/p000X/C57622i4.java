package p000X;

import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DexErrorRecoveryInfo;
import com.facebook.common.dextricks.DexErrorRecoveryInfoAsync;
import com.facebook.common.dextricks.DexLibLoader;
import com.facebook.common.dextricks.DexStore;
import com.facebook.common.dextricks.MultiDexClassLoader;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.common.dextricks.halfnosis.Halfnosis;
import com.facebook.common.dextricks.verifier.Verifier;

/* renamed from: X.2i4 */
/* loaded from: classes2.dex */
public final class C57622i4 implements InterfaceC76333f4 {
    @Override // p000X.InterfaceC76333f4
    public String ANL() {
        return "dex_info";
    }

    @Override // p000X.InterfaceC76333f4
    public long BkF() {
        return OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED;
    }

    @Override // p000X.InterfaceC76333f4
    public void CLx(InterfaceC09780Mr interfaceC09780Mr) {
        C02A c02aA00;
        boolean z;
        boolean z2;
        C0EF c0efB04 = interfaceC09780Mr.B04();
        C1BN.A0B();
        if (DexErrorRecoveryInfo.sDeoptTaint) {
            c0efB04.A06("dex_unopt", AnonymousClass001.A0K());
        }
        DexErrorRecoveryInfo mainDexStoreLoadInformation = DexErrorRecoveryInfo.getMainDexStoreLoadInformation();
        c0efB04.A07("odex_scheme_name", mainDexStoreLoadInformation.odexSchemeName);
        int i = mainDexStoreLoadInformation.loadResult;
        if ((i & 512) != 0) {
            c0efB04.A06("dex2oat_quick", AnonymousClass001.A0K());
        }
        if ((i & Constants.LOAD_RESULT_PGO) != 0) {
            c0efB04.A06("pgo", AnonymousClass001.A0K());
        }
        if (mainDexStoreLoadInformation.dexoptDuringColdStart) {
            c0efB04.A06("dexopt_during_cold_start", AnonymousClass001.A0K());
        }
        long j = mainDexStoreLoadInformation.odexSize;
        c0efB04.A03("odex_size", j);
        if (j != 0) {
            long j2 = mainDexStoreLoadInformation.odexLastModified;
            c0efB04.A03("odex_last_modified", j2);
            c0efB04.A03("time_since_odex_last_modified", System.currentTimeMillis() - j2);
        }
        long j3 = mainDexStoreLoadInformation.vdexSize;
        c0efB04.A03("vdex_size", j3);
        if (j3 != 0) {
            c0efB04.A03("vdex_last_modified", mainDexStoreLoadInformation.vdexLastModified);
        }
        int i2 = mainDexStoreLoadInformation.hacksDesired;
        if (i2 != 0) {
            c0efB04.A02("hacks_desired", i2);
            c0efB04.A02("hacks_installed", mainDexStoreLoadInformation.hacksInstalled);
        }
        DexStore mainDexStore = DexLibLoader.getMainDexStore();
        if (mainDexStore != null) {
            c0efB04.A03("apk_last_modified", mainDexStore.mApk.lastModified());
        } else {
            c0efB04.A02("apk_last_modified", 0);
        }
        synchronized (C02A.class) {
            c02aA00 = C02A.A03.A00();
        }
        c0efB04.A06("longtail_installed", Boolean.valueOf(c02aA00.A07(Halfnosis.A00())));
        c0efB04.A02("storage_kind", mainDexStoreLoadInformation.storageKind);
        synchronized (Verifier.class) {
            z = Verifier.sTriedDisableRuntimeVerification;
        }
        if (z) {
            synchronized (Verifier.class) {
                z2 = Verifier.sDisabledRuntimeVerification;
            }
            c0efB04.A06(z2 ? "disabled_rt_verifier" : "failed_disable_rt_verifier", AnonymousClass001.A0K());
        }
        ClassLoader classLoader = MultiDexClassLoader.sInstalledClassLoader;
        String strA0X = classLoader != null ? AnonymousClass001.A0X(classLoader) : "mdcl_none";
        if (strA0X.isEmpty()) {
            strA0X = "mdcl_anonymous";
        }
        c0efB04.A06(AbstractC93724aA.A00(32), strA0X);
        DexErrorRecoveryInfoAsync mainDexStoreLoadInformation2 = DexErrorRecoveryInfoAsync.getMainDexStoreLoadInformation();
        if (mainDexStoreLoadInformation2 == null) {
            c0efB04.A06("no_async_info", AnonymousClass001.A0K());
            return;
        }
        Boolean bool = mainDexStoreLoadInformation2.usingBaseAppImage;
        if (bool != null) {
            c0efB04.A04("using_base_app_image", bool);
        }
        Long l = mainDexStoreLoadInformation2.baseAppImageSize;
        if (l != null) {
            c0efB04.A05("base_app_image_size", l);
        }
        Boolean bool2 = mainDexStoreLoadInformation2.usingBaseOdex;
        if (bool2 != null) {
            c0efB04.A04("using_base_odex", bool2);
        }
        Long l2 = mainDexStoreLoadInformation2.baseOdexSize;
        if (l2 != null) {
            c0efB04.A05("base_odex_size", l2);
        }
        Boolean bool3 = mainDexStoreLoadInformation2.usingBaseVdex;
        if (bool3 != null) {
            c0efB04.A04("using_base_vdex", bool3);
        }
        Long l3 = mainDexStoreLoadInformation2.baseVdexSize;
        if (l3 != null) {
            c0efB04.A05("base_vdex_size", l3);
        }
        Long l4 = mainDexStoreLoadInformation2.vdexFileInDMSize;
        if (l4 != null) {
            c0efB04.A05("dm_vdex_size", l4);
        }
    }
}
