package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.AIg, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21350AIg implements InterfaceC22036AeY {
    public C0X0 A00;
    public FbUserSession A01;
    public ThreadKey A02;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C24750yX.A0G(interfaceC1519178w, 1);
        if (interfaceC1519178w.AX7() == C6FS.A1c && (interfaceC1519178w instanceof BWE) && this.A00 != null) {
            AbstractC272018e.A05(147552);
            C24750yX.areEqual(((BWE) interfaceC1519178w).A02, "admin_msg_phone_number");
        }
    }
}
