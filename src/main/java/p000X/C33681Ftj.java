package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ftj */
/* loaded from: classes7.dex */
public final class C33681Ftj {
    public final C32834Fd1 A00;

    public C33681Ftj(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, HRZ hrz, InterfaceC30127E9n interfaceC30127E9n, C33901cz c33901cz, String str) {
        if (!str.equals("SectionHeaders")) {
            throw C18P.A0h(str);
        }
        C32834Fd1 c32834Fd1 = new C32834Fd1();
        c32834Fd1.A02 = C1Y9.A02;
        c32834Fd1.A06 = C1YE.A01;
        c32834Fd1.A00 = context;
        c32834Fd1.A09 = interfaceC30127E9n;
        c32834Fd1.A08 = hrz;
        c32834Fd1.A04 = threadKey;
        c32834Fd1.A0A = c33901cz;
        c32834Fd1.A01 = fbUserSession;
        c32834Fd1.A05 = threadSummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32834Fd1;
    }
}
