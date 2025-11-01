package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class NvX implements InterfaceC50841OfB, OUF {
    public NvW A00;

    @Override // p000X.OUF
    public void Byg(P2pPaymentConfig p2pPaymentConfig, C48209Mvy c48209Mvy) {
        ThreadKey threadKey = p2pPaymentConfig.A02;
        Preconditions.checkNotNull(threadKey);
        c48209Mvy.A0A = (threadKey.A1L() || threadKey.A1P()) ? Long.toString(threadKey.A04) : null;
        c48209Mvy.A0H = p2pPaymentConfig.A0L;
    }

    @Override // p000X.InterfaceC50841OfB
    public ListenableFuture C6K(Context context, FbUserSession fbUserSession, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) {
        return this.A00.C6K(context, fbUserSession, p2pPaymentConfig, p2pPaymentData);
    }

    @Override // p000X.InterfaceC50841OfB
    public ListenableFuture C6L(Context context, FbUserSession fbUserSession, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) {
        return this.A00.C6L(context, fbUserSession, p2pPaymentConfig, p2pPaymentData);
    }

    @Override // p000X.OUG
    public void D12(N2Z n2z) {
        this.A00.A0A = n2z;
    }
}
