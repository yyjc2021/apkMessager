package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.AId, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21347AId implements InterfaceC22036AeY {
    public FbUserSession A00;
    public C62082rd A01;
    public ThreadKey A02;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C62082rd c62082rd;
        C24750yX.A0G(interfaceC1519178w, 1);
        if (!C9IB.A00(4, interfaceC1519178w) || (c62082rd = this.A01) == null) {
            return;
        }
        HTL htl = (HTL) AbstractC272018e.A05(634);
        c62082rd.getContext();
        htl.A12(this.A02).A01(this.A00, FND.A1h, "admin_msg");
    }
}
