package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.77z, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C77z implements InterfaceC30531Og {
    public final Handler A00;
    public final C273418w A01;
    public final AnonymousClass781 A02;
    public final Context A03;
    public final FbUserSession A04;
    public final ThreadKey A05;

    /* JADX WARN: Type inference failed for: r0v8, types: [X.781] */
    public C77z(Context context, final FbUserSession fbUserSession, final ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A03 = context;
        this.A05 = threadKey;
        this.A04 = fbUserSession;
        this.A01 = C273318u.A01(context, 67139);
        this.A00 = new Handler(Looper.getMainLooper());
        final AnonymousClass780 anonymousClass780 = (AnonymousClass780) this.A01.A00.get();
        this.A02 = new Runnable(fbUserSession, threadKey, anonymousClass780) { // from class: X.781
            public static final String __redex_internal_original_name = "ClearThreadNotificationHandler$ClearNotificationRunnable";
            public final FbUserSession A00;
            public final ThreadKey A01;
            public final AnonymousClass780 A02;

            {
                C24750yX.A0G(anonymousClass780, 3);
                this.A01 = threadKey;
                this.A00 = fbUserSession;
                this.A02 = anonymousClass780;
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass780 anonymousClass7802 = this.A02;
                ((C45E) anonymousClass7802.A00.A00.get()).AFz(this.A01, "ThreadViewFragmentOnResume");
            }
        };
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
            this.A01.A00.get();
            this.A00.postDelayed(this.A02, 1000L);
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
                throw C18P.A0c(str);
            }
            this.A01.A00.get();
            this.A00.removeCallbacks(this.A02);
        }
    }
}
