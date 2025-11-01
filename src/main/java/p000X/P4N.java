package p000X;

import com.facebook.rsys.transport.gen.SignalingTransportCallback;

/* loaded from: classes10.dex */
public final class P4N extends SignalingTransportCallback {
    @Override // com.facebook.rsys.transport.gen.SignalingTransportCallback
    public void sendFailureCallback() {
        C78343kV.A03.A07("MetaAiRsysDelegate", "Pregen join request send failure", C18N.A1Z());
    }

    @Override // com.facebook.rsys.transport.gen.SignalingTransportCallback
    public void sendSuccessCallback() {
        C78343kV.A03.A07("MetaAiRsysDelegate", "Pregen join request send success", C18N.A1Z());
    }
}
