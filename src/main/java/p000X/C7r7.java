package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.Executor;

/* renamed from: X.7r7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7r7 implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final ThreadKey A05;
    public final Context A06;

    public C7r7(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A05 = threadKey;
        this.A06 = context;
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 65700);
        this.A03 = C273518x.A00(65894);
        this.A04 = C273518x.A00(16421);
        this.A02 = C273318u.A00(67786);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            throw C18P.A0c(str);
        }
        ((Executor) this.A04.A00.get()).execute(new Runnable() { // from class: X.7r8
            public static final String __redex_internal_original_name = "ThreadViewSecretConversationDeprecationBannerEventHandler$onThreadOpened$1";

            @Override // java.lang.Runnable
            public final void run() {
                C7r7 c7r7 = this.A00;
                LiveData liveDataAU8 = ((E9N) c7r7.A03.A00.get()).AU8(c7r7.A00, c7r7.A05);
                liveDataAU8.observeForever(new C188818v8(liveDataAU8, c7r7, 1));
            }
        });
    }
}
