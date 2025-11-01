package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.AIk, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21354AIk implements InterfaceC22036AeY {
    public FbUserSession A00;
    public C62082rd A01;
    public ThreadKey A02;
    public InterfaceC164637mW A03;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C62082rd c62082rd;
        InterfaceC164637mW interfaceC164637mW;
        C24750yX.A0G(interfaceC1519178w, 1);
        if (!C9IB.A00(4, interfaceC1519178w) || (c62082rd = this.A01) == null || (interfaceC164637mW = this.A03) == null) {
            return;
        }
        interfaceC164637mW.BdU(c62082rd, this.A02, null, 1011, true);
    }
}
