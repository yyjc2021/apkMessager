package p000X;

import com.facebook.advancedcryptotransport.model.PeerDevice;

/* loaded from: classes6.dex */
public final class DOK implements InterfaceC30076E7n {
    public final /* synthetic */ C26931Clu A00;

    public DOK(C26931Clu c26931Clu) {
        this.A00 = c26931Clu;
    }

    @Override // p000X.InterfaceC30076E7n
    public void CP6(PeerDevice peerDevice) {
        C23150Ay2 c23150Ay2 = this.A00.A00.A04;
        if (c23150Ay2 == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        C1XT c1xt = (C1XT) C273418w.A0D(c23150Ay2.A05);
        if (peerDevice.A0E) {
            C18960nH.A0E("SecurityAlertsViewModel", "Remove peer device failed, cannot remove self");
            return;
        }
        C2AC c2acA02 = c1xt.A02(peerDevice);
        C273418w.A0J(c23150Ay2.A04, new C28533DcN(peerDevice, c23150Ay2, 20), c2acA02);
    }
}
