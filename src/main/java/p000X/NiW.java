package p000X;

import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NiW implements OYM {
    public MYQ A00;
    public MOW A01;
    public NCZ A02;
    public InterfaceC12750aj A03;

    public NiW() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public C50226OHm A00(String str, String str2, int i, long j, long j2) {
        return new C50226OHm(null, this, str, str2, new AtomicReference(), i, j, j2);
    }

    @Override // p000X.OYM
    public InterfaceC12750aj Ano(long j) {
        return A00("msqrd_model_asset_disk_cache", "facetracker", 1979850403, j << 20, 28L);
    }

    @Override // p000X.OYM
    public InterfaceC12750aj Aqo(long j) {
        return A00("msqrd_hair_segmentation_asset_disk_cache", "hairSegmentation", 1718176455, j << 20, 28L);
    }

    @Override // p000X.OYM
    public InterfaceC12750aj Axc(long j) {
        return A00("msqrd_m_suggestions_asset_disk_cache", "m_suggestions_core", 609470285, j << 20, 28L);
    }

    @Override // p000X.OYM
    public InterfaceC12750aj BCh(long j) {
        return A00("msqrd_segmentation_asset_disk_cache", "segmentation", 884642008, j << 20, 28L);
    }

    @Override // p000X.OYM
    public InterfaceC12750aj BN2(long j) {
        return A00("msqrd_multi_model_asset_disk_cache", "multi_model", 1067296210, j << 20, 28L);
    }
}
