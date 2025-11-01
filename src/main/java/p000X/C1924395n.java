package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.95n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1924395n implements InterfaceC30531Og {
    public User A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;

    @NeverInline
    public C1924395n(FbUserSession fbUserSession, Context context) {
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 82269);
        this.A04 = C273318u.A01(context, 66826);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
            C24750yX.A0G(onThreadOpened, 0);
            UserKey userKeyA0R = ThreadKey.A0R(onThreadOpened.A01);
            if (userKeyA0R != null) {
                AbstractC165617oR.A0L(this.A04).A00(this.A01, this.A02, userKeyA0R).A02(new AnonymousClass969(this, onThreadOpened, 0));
                return;
            }
            return;
        }
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
            throw C18P.A0c(str);
        }
        OnThreadClosed onThreadClosed = (OnThreadClosed) interfaceC872644c;
        C24750yX.A0G(onThreadClosed, 0);
        User user = this.A00;
        if (user == null || user.A0D() != zA0Q) {
            return;
        }
        C866941r c866941r = (C866941r) C273418w.A0D(this.A03);
        String strA0g = C18O.A0g(onThreadClosed.A01);
        if (C18N.A1X(C273418w.A09(c866941r.A02), 36321052367209558L)) {
            c866941r.A03.remove(strA0g);
        }
    }
}
