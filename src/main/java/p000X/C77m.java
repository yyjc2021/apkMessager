package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.events.events.OpenGroupThread;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;

/* renamed from: X.77m, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C77m implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;

    public C77m(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        long jA0w;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            throw C18P.A0c(str);
        }
        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
        C24750yX.A0G(onThreadOpened, 0);
        ThreadKey threadKey = onThreadOpened.A01;
        if ((threadKey.A1L() || threadKey.A11()) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323990121501788L)) {
            FbUserSession fbUserSession = this.A01;
            boolean zA1X = C18N.A1X(C1CO.A08(), 36323990121698398L);
            Context context = this.A00;
            if (!zA1X) {
                C25W.A01(null, new OpenGroupThread(threadKey, GRJ.A00(context, fbUserSession, threadKey).A00));
                return;
            }
            C29960E3b c29960E3b = new C29960E3b(threadKey, 36);
            if (!C18N.A1X(C1CO.A08(), 36323990121567325L)) {
                jA0w = threadKey.A04;
            } else if (threadKey.A15()) {
                if (threadKey.A04 == -1) {
                    C112715Pz c112715Pz = (C112715Pz) C1C7.A05(fbUserSession, 66406);
                    C273418w.A0G(GRJ.A00);
                    C24750yX.A0F(c112715Pz.A01(new C30190ECh(c29960E3b, threadKey, 3), threadKey.A01));
                    return;
                }
                jA0w = threadKey.A04;
            } else {
                jA0w = threadKey.A0w();
            }
            c29960E3b.invoke(new G00(threadKey, jA0w));
        }
    }
}
