package p000X;

/* loaded from: classes9.dex */
public final /* synthetic */ class O3Q implements OVT {
    public /* synthetic */ AnonymousClass415 A00;
    public /* synthetic */ NFT A01;

    @Override // p000X.OVT
    public final void BwU(AnonymousClass416 anonymousClass416) {
        NFT nft = this.A01;
        AnonymousClass415 anonymousClass415 = this.A00;
        synchronized (nft.A07) {
            nft.A0A.remove(anonymousClass415);
        }
    }
}
