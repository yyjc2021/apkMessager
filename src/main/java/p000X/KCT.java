package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.tigon.tigonhuc.HucClient;

/* loaded from: classes8.dex */
public final class KCT implements InterfaceC44442Kwk {
    @Override // p000X.InterfaceC44442Kwk
    public int Bj4(FbUserSession fbUserSession) {
        return HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
    }

    @Override // p000X.InterfaceC44442Kwk
    public int Bj5(FbUserSession fbUserSession, C6HV c6hv) {
        return -1;
    }
}
