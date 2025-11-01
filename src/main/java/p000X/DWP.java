package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class DWP implements InterfaceC22036AeY {
    public C0X0 A00;
    public FbUserSession A01;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        Long l;
        C24750yX.A0G(interfaceC1519178w, 1);
        if (this.A00 == null || interfaceC1519178w.AX7() != C6FS.A1p || !(interfaceC1519178w instanceof BWE) || (l = ((BWE) interfaceC1519178w).A01) == null) {
            return;
        }
        ThreadKey.A0O(l.longValue(), AbstractC22355AkG.A06(this.A01));
        AbstractC272018e.A05(147552);
    }
}
