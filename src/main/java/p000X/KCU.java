package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.tigon.tigonhuc.HucClient;

/* loaded from: classes8.dex */
public final class KCU implements InterfaceC44442Kwk {
    public final C273418w A00 = AbstractC36436HSr.A0e();

    @Override // p000X.InterfaceC44442Kwk
    public int Bj4(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (C18N.A1X(AbstractC165617oR.A0Q(this.A00), 72341328167967507L)) {
            return 60000;
        }
        return HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
    }

    @Override // p000X.InterfaceC44442Kwk
    public int Bj5(FbUserSession fbUserSession, C6HV c6hv) {
        C24750yX.A0G(fbUserSession, 0);
        if (c6hv == C6HV.A05 || !C18N.A1X(AbstractC165617oR.A0Q(this.A00), 72341328167967507L)) {
            return HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
        }
        return 60000;
    }
}
