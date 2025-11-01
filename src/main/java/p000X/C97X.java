package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.97X */
/* loaded from: classes5.dex */
public final class C97X extends AbstractC1926596o {
    public Set A00;
    public final C273418w A01;

    public C97X(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 98675);
        this.A00 = C18170lm.A00;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.97X) */
    public static final synchronized void A02(C97X c97x, String str, boolean z) {
        synchronized (c97x) {
            Set setA0w = AbstractC12100Xa.A0w(c97x.A00);
            if (z) {
                setA0w.add(str);
            } else {
                setA0w.remove(str);
            }
            c97x.A00 = setA0w;
            C197489Rw c197489Rw = new C197489Rw();
            c197489Rw.A00 = setA0w;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c97x.A06(c197489Rw);
            c97x.A03();
        }
    }

    @Override // p000X.AbstractC1926596o
    public void A07() {
        this.A00 = C18170lm.A00;
        super.A07();
    }
}
