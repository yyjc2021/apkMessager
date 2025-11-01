package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;

/* renamed from: X.Fea */
/* loaded from: classes7.dex */
public final class C32908Fea {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public final String A00() {
        ThreadKey threadKeyA0N = AbstractC165637oT.A0m(this.A02).A05;
        if (threadKeyA0N == null && !C8R2.A0L(AbstractC186988qx.A00(this.A01.A00)) && AbstractC165637oT.A0m(this.A02).A03 != 0) {
            threadKeyA0N = ThreadKey.A0N(AbstractC165637oT.A0m(this.A02).A03, AbstractC93734aB.A09(((UserKey) C273418w.A0D(this.A03)).f3830id));
        }
        if (threadKeyA0N != null) {
            return C18O.A0g(threadKeyA0N);
        }
        return null;
    }
}
