package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.AIc, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21346AIc implements InterfaceC22036AeY {
    public C0X0 A00;
    public FbUserSession A01;
    public ThreadKey A02;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C24750yX.A0I(context, interfaceC1519178w);
        if (interfaceC1519178w.AX7() != C6FS.A0B || this.A00 == null) {
            return;
        }
        ThreadKey threadKey = this.A02;
        if (ThreadKey.A0q(threadKey)) {
            ((C2BR) AbstractC272018e.A07(context, 66826)).A00(context, this.A01, AbstractC93744aC.A0P(threadKey.A0w())).A01(new C21190ABu(context, this, 0));
        }
    }
}
