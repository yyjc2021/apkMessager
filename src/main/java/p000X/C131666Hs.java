package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.concurrent.Executor;

/* renamed from: X.6Hs */
/* loaded from: classes4.dex */
public final class C131666Hs {
    public final C273418w A00 = C273518x.A00(66115);

    public final void A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 3);
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0C(threadKey);
            C0M4 c0m4 = this.A00.A00;
            c0m4.get();
            if (ThreadKey.A0q(threadKey) || ThreadKey.A0o(threadKey) || (ThreadKey.A0m(threadKey) && threadSummary.A1B.size() <= 10)) {
                ((Executor) ((C125295v3) c0m4.get()).A06.A00.get()).execute(new Runnable() { // from class: X.8j4
                    public static final String __redex_internal_original_name = "ThreadPresenceTriggerUtil$postThreadPresenceIfNeeded$1";
                    public final /* synthetic */ Context A00;
                    public final /* synthetic */ FbUserSession A01;
                    public final /* synthetic */ ThreadKey A02;
                    public final /* synthetic */ C131666Hs A03;
                    public final /* synthetic */ boolean A04;

                    public RunnableC182868j4(Context context2, FbUserSession fbUserSession2, ThreadKey threadKey2, C131666Hs this, boolean z2) {
                        c131666Hs = this;
                        fbUserSession = fbUserSession2;
                        threadKey = threadKey2;
                        z = z2;
                        context = context2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C131666Hs c131666Hs = c131666Hs;
                        FbUserSession fbUserSession2 = fbUserSession;
                        ThreadKey threadKey2 = threadKey;
                        ((C125295v3) c131666Hs.A00.A00.get()).A03(fbUserSession2, threadKey2, String.valueOf(threadKey2.A0w()), z ? 1 : 0);
                    }
                });
            }
        }
    }
}
