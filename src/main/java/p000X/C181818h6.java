package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.threadview.communitychatthreadviewscrolllistener.CommunityChatThreadViewScrollListenerImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8h6 */
/* loaded from: classes5.dex */
public final class C181818h6 {
    public CommunityChatThreadViewScrollListenerImplementation A00;
    public Object A01;
    public final Context A02;
    public final AbstractC90674Kz A04;
    public final ThreadKey A05;
    public final FbUserSession A07;
    public final C4H2 A03 = C1Y9.A02;
    public final C1YE A06 = C1YE.A01;

    public C181818h6(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey) {
        this.A07 = fbUserSession;
        this.A02 = context;
        this.A05 = threadKey;
        this.A04 = abstractC90674Kz;
    }
}
