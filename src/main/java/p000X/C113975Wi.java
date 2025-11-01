package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Calendar;

/* renamed from: X.5Wi */
/* loaded from: classes4.dex */
public final class C113975Wi {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public C113975Wi(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A00 = C273318u.A00(67760);
        this.A01 = C273518x.A00(65663);
    }

    public static final boolean A00(C113975Wi c113975Wi, C9ZC c9zc, ThreadKey threadKey) {
        return C18N.A0B(C1CO.A08(), 36598588855816790L) == 0 || c9zc.A01(threadKey, C273418w.A0B(c113975Wi.A01)) + C18N.A0B(C1CO.A08(), 36598588855816790L) < Calendar.getInstance().getTimeInMillis();
    }

    public final boolean A01() {
        this.A00.A00.get();
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317113878589474L);
    }
}
