package p000X;

import java.util.BitSet;

/* renamed from: X.7wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169607wF extends AbstractC88894Cm {
    public C41681s6 A00;
    public C169597wE A01;
    public final BitSet A02;
    public final String[] A03;

    public C169607wF(C41681s6 c41681s6, C169597wE c169597wE) {
        super(c169597wE, c41681s6, 0, 0);
        this.A03 = new String[]{"actionDrawerCreator", "colorStrategy", "containerId", "delegate", "favoriteStickerFetcher", "favoriteStickerGating", "hasFragmentManager", "isHostedInBottomSheet", "loggingHelper", "preferredDisplayTypeProvider", "reactionsListFactory", "reactionsSender", "recyclerLayoutFreezer", "renderableMessage", "shouldLockRotation", "softInputStateProvider", "threadKey", "vaultContext"};
        BitSet bitSet = new BitSet(18);
        this.A02 = bitSet;
        this.A01 = c169597wE;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 18);
        return this.A01;
    }
}
