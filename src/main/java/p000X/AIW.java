package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes5.dex */
public final class AIW implements InterfaceC22036AeY {
    public FbUserSession A00;
    public ThreadKey A01;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C24750yX.A0I(context, interfaceC1519178w);
        if (C9IA.A00(2, interfaceC1519178w)) {
            C271918d c271918dA00 = C271918d.A00(66261);
            try {
                Uri uriA04 = C0C4.A04(((C9IA) interfaceC1519178w).A02);
                if (uriA04 != null) {
                    ((C187228rQ) c271918dA00.get()).A04(context, uriA04, this.A00, C6BL.A00(this.A01));
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
    }
}
