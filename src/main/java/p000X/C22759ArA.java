package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.threadview.events.OnNewLoaderResult;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ArA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22759ArA implements InterfaceC30531Og {
    public ThreadKey A00;
    public ThreadSummary A01;
    public final C273418w A02;
    public final Context A03;

    @NeverInline
    public C22759ArA(Context context) {
        this.A03 = context;
        this.A02 = C273318u.A01(context, 68195);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        ThreadKey threadKey;
        C24750yX.A0I(interfaceC872644c, str);
        switch (str.hashCode()) {
            case -1991585123:
                if (AbstractC22353AkE.A1b(str)) {
                    OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
                    C24750yX.A0G(onThreadOpened, 0);
                    threadKey = onThreadOpened.A01;
                    break;
                }
                throw C18P.A0c(str);
            case -1976370007:
                if (str.equals("com.facebook.orca.threadview.events.OnNewLoaderResult")) {
                    OnNewLoaderResult onNewLoaderResult = (OnNewLoaderResult) interfaceC872644c;
                    C24750yX.A0G(onNewLoaderResult, 0);
                    this.A01 = onNewLoaderResult.A00.A03;
                    return;
                }
                throw C18P.A0c(str);
            case 1956440992:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    threadKey = null;
                    this.A01 = null;
                    break;
                }
                throw C18P.A0c(str);
            case 1964135485:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListDataRendered")) {
                    ThreadKey threadKey2 = this.A00;
                    if (threadKey2 != null) {
                        FbUserSession fbUserSessionA02 = C1BN.A02();
                        C183858kx c183858kx = (C183858kx) C273418w.A0D(this.A02);
                        ThreadSummary threadSummary = this.A01;
                        C24750yX.A0G(fbUserSessionA02, 2);
                        c183858kx.A00(fbUserSessionA02, threadKey2, threadSummary);
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
        this.A00 = threadKey;
    }
}
