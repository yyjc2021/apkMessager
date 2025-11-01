package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.webrtc.config.WebrtcConfigInterface;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Ak2 */
/* loaded from: classes5.dex */
public interface InterfaceC22341Ak2 extends InterfaceC22240AiK {
    C8LD Afh(String str, String str2, boolean z);

    ListenableFuture AmL();

    ListenableFuture AmM();

    @Override // p000X.InterfaceC22240AiK
    Integer AmN();

    void BTb(FbUserSession fbUserSession, C8BY c8by, WebrtcConfigInterface webrtcConfigInterface);

    ListenableFuture BTc(FbUserSession fbUserSession, WebrtcConfigInterface webrtcConfigInterface, Supplier supplier, boolean z);

    void CDJ();

    void CGM(EnumC125695vq enumC125695vq, Long l, byte[] bArr, long j, boolean z, boolean z2);
}
