package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class DWQ implements InterfaceC22036AeY {
    public final FbUserSession A00;
    public final C62082rd A01;
    public final ThreadKey A02;

    public DWQ(FbUserSession fbUserSession, C62082rd c62082rd, ThreadKey threadKey) {
        this.A02 = threadKey;
        this.A00 = fbUserSession;
        this.A01 = c62082rd;
    }

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C154397Ja c154397Ja;
        Long l;
        C24750yX.A0G(interfaceC1519178w, 1);
        if (!(interfaceC1519178w instanceof C154397Ja) || (l = (c154397Ja = (C154397Ja) interfaceC1519178w).A02) == null) {
            return;
        }
        long jLongValue = l.longValue();
        Long l2 = c154397Ja.A01;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            C27834D8r.A01(EnumC26019CNt.ADMIN_MESSAGE, this.A02, (C27834D8r) C272118f.A01(69309), l, Long.valueOf(jLongValue2));
        }
        Context contextRequireContext = this.A01.requireContext();
        D8g.A00(contextRequireContext, this.A02, new C29714Dx7(4, jLongValue, contextRequireContext, this));
    }
}
