package p000X;

import android.os.Handler;
import java.io.File;

/* renamed from: X.OhO */
/* loaded from: classes10.dex */
public final class C50942OhO implements InterfaceC55596RlJ {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public boolean A05;
    public boolean A06;
    public final C53223Q7w A07;
    public final C53711QYs A08;
    public final boolean A09;

    public C50942OhO(C53223Q7w c53223Q7w, C53711QYs c53711QYs, boolean z) {
        this.A08 = c53711QYs;
        this.A09 = z;
        this.A07 = c53223Q7w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55596RlJ
    public InterfaceC56106Rw6 AJw() {
        C115635cD c115635cDA02;
        C116325dU c116325dU;
        C53711QYs c53711QYs = this.A08;
        C50945OhR c50945OhR = new C50945OhR(this.A07, c53711QYs, this.A02, this.A01, this.A03, this.A04, this.A00);
        if (this.A09 && (c115635cDA02 = C115635cD.A02()) != null) {
            String strA0x = AbstractC10760Rg.A0x(c53711QYs.A03.getCanonicalPath(), "/media_bank/AdvancedCrypto/", c53711QYs.A04, "/persistent");
            boolean z = this.A06;
            boolean z2 = this.A05;
            C116265dO c116265dO = c115635cDA02.A06;
            if (c116265dO != null) {
                C50946OhS c50946OhS = new C50946OhS();
                synchronized (c116265dO) {
                    if (c116265dO.A06 == null) {
                        C02M.A05("CacheManager.initE2EECache", 1003471820);
                        try {
                            File fileA0G = AnonymousClass001.A0G(strA0x);
                            C51023Oih c51023Oih = new C51023Oih();
                            Handler handler = c116265dO.A0D;
                            C115245bV c115245bV = c116265dO.A0H.cache;
                            c116265dO.A06 = new C116325dU(handler, null, c51023Oih, fileA0G, AnonymousClass001.A0t(), c115245bV.numSubDirectory, c115245bV.skipDeadSpanLockThresholdMs, c115245bV.skipCacheBeforeInited, c115245bV.fixReadWriteBlock, c115245bV.enableShardCachedFiles, c115245bV.disableSyncReadWrite, c115245bV.useSimpleLocks, true, true, true, c115245bV.enableDynamicCacheFileSizeInV2, false);
                            C02M.A00(1915689997);
                        } catch (Throwable th) {
                            C02M.A00(12731241);
                            throw th;
                        }
                    }
                    c116325dU = c116265dO.A06;
                    if (c116325dU == null) {
                        throw AnonymousClass001.A0O();
                    }
                }
                c50946OhS.A03 = c116325dU;
                c50946OhS.A02 = c50945OhR;
                c50946OhS.A04 = new RDW();
                c50946OhS.A00 = 2;
                c50946OhS.A06 = z;
                c50946OhS.A05 = z2;
                c50945OhR = c50946OhS;
            }
        }
        InterfaceC56106Rw6 interfaceC56106Rw6AJw = c50945OhR.AJw();
        C24750yX.A0C(interfaceC56106Rw6AJw);
        return interfaceC56106Rw6AJw;
    }
}
