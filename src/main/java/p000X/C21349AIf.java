package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.AIf, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21349AIf implements InterfaceC22036AeY {
    public View A00;
    public FbUserSession A01;
    public ThreadKey A02;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        ThreadKey threadKey;
        View view;
        C24750yX.A0G(interfaceC1519178w, 1);
        if (!C9ID.A00(7, interfaceC1519178w) || (threadKey = this.A02) == null || (view = this.A00) == null) {
            return;
        }
        AbstractC272018e.A05(147794);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        if (interfaceC875145mA00.Baj()) {
            AbstractC26433CdO.A00(interfaceC875145mA00, threadKey, "thread details");
        }
    }
}
