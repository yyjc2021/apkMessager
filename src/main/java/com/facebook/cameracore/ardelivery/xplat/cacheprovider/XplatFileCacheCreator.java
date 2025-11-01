package com.facebook.cameracore.ardelivery.xplat.cacheprovider;

import com.facebook.cameracore.ardelivery.model.XplatAssetType;
import com.facebook.cameracore.ardelivery.xplatcache.ARDFileCache;
import com.facebook.cameracore.ardelivery.xplatcache.stash.StashARDFileCache;
import com.facebook.inject.FbInjector;
import com.facebook.stash.core.FileStash;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C18M;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C47114Mca;
import p000X.C50226OHm;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC50587Ob3;
import p000X.InterfaceC90164Io;
import p000X.LVw;
import p000X.MMW;
import p000X.MTS;
import p000X.MYQ;
import p000X.McQ;
import p000X.NiX;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class XplatFileCacheCreator {
    public final MYQ arDeliveryExperimentUtil;
    public final MMW assetStorage;
    public final InterfaceC50587Ob3 assetsDiskCacheProviderFactory;

    public XplatFileCacheCreator(InterfaceC50587Ob3 interfaceC50587Ob3, MMW mmw, MYQ myq) {
        C24750yX.A0G(myq, 3);
        this.assetsDiskCacheProviderFactory = interfaceC50587Ob3;
        this.assetStorage = mmw;
        this.arDeliveryExperimentUtil = myq;
        if (interfaceC50587Ob3 == null && mmw == null) {
            throw AnonymousClass001.A0L("No Cache Provider for Xplat File Cache Creator");
        }
    }

    public final ARDFileCache getJavaDiskCache(int i) throws CloneNotSupportedException {
        InterfaceC12750aj c50226OHm;
        long jA0B;
        InterfaceC90164Io interfaceC90164IoA0K;
        long j;
        long jA0B2;
        StashARDFileCache stashARDFileCache;
        if (this.assetsDiskCacheProviderFactory == null) {
            throw AnonymousClass001.A0L("Asset Provider is empty");
        }
        XplatAssetType xplatAssetTypeOfCppValue = XplatAssetType.ofCppValue(i);
        int iOrdinal = xplatAssetTypeOfCppValue != null ? xplatAssetTypeOfCppValue.ordinal() : -1;
        InterfaceC50587Ob3 interfaceC50587Ob3 = this.assetsDiskCacheProviderFactory;
        MYQ myq = this.arDeliveryExperimentUtil;
        switch (iOrdinal) {
            case 1:
                long jA00 = myq.A00();
                NiX niX = (NiX) interfaceC50587Ob3;
                c50226OHm = new C50226OHm(niX.A00, niX.A01, C18M.A00(1882), "effects", new AtomicReference(), 851163004, jA00 << 20, this.arDeliveryExperimentUtil.A01());
                break;
            case 2:
                AbstractC93744aC.A17(FbInjector.A00());
                jA0B = C18N.A0B(C1CO.A08(), 36592060506308982L);
                if (!Arrays.asList(C02P.A0D, C02P.A0Q).contains(((LVw) this.arDeliveryExperimentUtil).A00.A02) || !McQ.A00()) {
                    interfaceC90164IoA0K = AbstractC93764aE.A0K();
                    j = 36592060506374519L;
                    jA0B2 = C18N.A0B(interfaceC90164IoA0K, j);
                    c50226OHm = ((NiX) interfaceC50587Ob3).A01.A00("msqrd_remote_asset_disk_cache", "remote_asset", 1093829969, jA0B << 20, jA0B2);
                    break;
                }
                jA0B2 = 14;
                c50226OHm = ((NiX) interfaceC50587Ob3).A01.A00("msqrd_remote_asset_disk_cache", "remote_asset", 1093829969, jA0B << 20, jA0B2);
                break;
            case 3:
            case 4:
            case 5:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            default:
                AbstractC93764aE.A0g();
                c50226OHm = interfaceC50587Ob3.BN2(C18N.A0B(C1CO.A08(), 36592412693168977L));
                break;
            case 6:
                AbstractC93744aC.A17(FbInjector.A00());
                jA0B = C18N.A0B(C1CO.A08(), 36592060506571130L);
                if (!Arrays.asList(C02P.A0D, C02P.A0Q).contains(((LVw) this.arDeliveryExperimentUtil).A00.A02) || !McQ.A00()) {
                    interfaceC90164IoA0K = AbstractC93764aE.A0K();
                    j = 36592060506636667L;
                    jA0B2 = C18N.A0B(interfaceC90164IoA0K, j);
                    c50226OHm = ((NiX) interfaceC50587Ob3).A01.A00("msqrd_remote_asset_disk_cache", "remote_asset", 1093829969, jA0B << 20, jA0B2);
                    break;
                }
                jA0B2 = 14;
                c50226OHm = ((NiX) interfaceC50587Ob3).A01.A00("msqrd_remote_asset_disk_cache", "remote_asset", 1093829969, jA0B << 20, jA0B2);
                break;
            case 7:
                AbstractC93764aE.A0g();
                c50226OHm = interfaceC50587Ob3.Ano(C18N.A0B(C1CO.A08(), 36592412692448073L));
                break;
            case 8:
                AbstractC93764aE.A0g();
                c50226OHm = interfaceC50587Ob3.Aqo(C18N.A0B(C1CO.A08(), 36592412692906830L));
                break;
            case 9:
                AbstractC93764aE.A0g();
                c50226OHm = interfaceC50587Ob3.BCh(C18N.A0B(C1CO.A08(), 36592412692513610L));
                break;
            case 12:
                AbstractC93764aE.A0g();
                c50226OHm = interfaceC50587Ob3.Axc(C18N.A0B(C1CO.A08(), 36592610260943885L));
                break;
            case 17:
                AbstractC93764aE.A0g();
                c50226OHm = ((NiX) interfaceC50587Ob3).A01.A00("msqrd_scripting_package_disk_cache", "scriptingPackage", 1753572936, C18N.A0B(C1CO.A08(), 36592412693300051L) << 20, this.arDeliveryExperimentUtil.A01());
                break;
        }
        MTS mts = (MTS) c50226OHm.get();
        synchronized (mts) {
            stashARDFileCache = mts.A01;
            if (stashARDFileCache == null) {
                C47114Mca c47114Mca = StashARDFileCache.Companion;
                long j2 = mts.A00;
                FileStash fileStash = mts.A02;
                C24750yX.A0G(fileStash, 2);
                stashARDFileCache = new StashARDFileCache();
                stashARDFileCache.stash = fileStash;
                stashARDFileCache.mHybridData = StashARDFileCache.initHybrid(j2, fileStash);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mts.A01 = stashARDFileCache;
            }
        }
        return stashARDFileCache;
    }
}
