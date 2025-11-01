package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.transport.gen.SignalingTransportProxy;
import com.facebook.rsys.transport.gen.StatusUpdate;

/* renamed from: X.A8y, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21116A8y implements C4H3 {
    public FbUserSession A00;
    public SignalingTransportProxy A01;

    @Override // p000X.C4H3
    public void AG0() {
        C78343kV.A03.A07("DgwSignalingTransportProxyWrapper", "ClearingUserData Invoked for the DgwSignalingTransportProxyWrapper; tearing down connection", C18N.A1Z());
        this.A01.onStatusUpdate(new StatusUpdate(-1));
    }
}
