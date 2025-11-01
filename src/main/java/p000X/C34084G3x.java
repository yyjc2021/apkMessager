package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Set;

/* renamed from: X.G3x */
/* loaded from: classes7.dex */
public final class C34084G3x {
    public FbUserSession A00;
    public C1Ae A01;
    public C273418w A02;
    public EGW A03;
    public Set A04;

    public static final G5r A00(C34084G3x c34084G3x, ThreadKey threadKey) {
        G5r g5r = new G5r();
        g5r.A04 = threadKey;
        g5r.A05 = FKI.THREAD_VIEW;
        C273418w.A0G(c34084G3x.A02);
        g5r.A00 = C18N.A08(C1CO.A0A(c34084G3x.A00), 36594847939955201L);
        g5r.A03 = CallerContext.A0B("SelectMessagesMessagesLoader");
        return g5r;
    }
}
