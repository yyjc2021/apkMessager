package p000X;

import com.facebook.advancedcryptotransport.model.PeerDevice;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DOJ implements InterfaceC30076E7n {
    public final /* synthetic */ C26930Clt A00;

    public DOJ(C26930Clt c26930Clt) {
        this.A00 = c26930Clt;
    }

    @Override // p000X.InterfaceC30076E7n
    public void CP6(PeerDevice peerDevice) {
        C25712C6j c25712C6j = this.A00.A00;
        C1XN c1xn = c25712C6j.A02;
        if (c1xn != null) {
            c1xn.A02(AbstractC93744aC.A0O(c1xn.A00), "active_session_fragment");
        }
        C26137CTk c26137CTk = c25712C6j.A01;
        if (c26137CTk != null) {
            C119785km c119785km = (C119785km) C273418w.A0D(c26137CTk.A03);
            FbUserSession fbUserSession = c26137CTk.A02;
            C24750yX.A0G(fbUserSession, 0);
            C1XT c1xt = (C1XT) C1C7.A05(fbUserSession, 65548);
            if (peerDevice.A0E) {
                C18960nH.A0E("AdvancedCryptoSessionRepository", "remove peer device failed, cannot remove self");
                return;
            }
            C2AC c2acA02 = c1xt.A02(peerDevice);
            C273418w.A0J(c119785km.A03, C28534DcO.A00(c119785km, 4), c2acA02);
        }
    }
}
