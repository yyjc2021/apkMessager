package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* renamed from: X.DhK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28821DhK implements Runnable {
    public static final String __redex_internal_original_name = "RecommendedPublicChannelsSeeMoreFragment$onCreateView$1$onPublicChannelJoinClicked$1$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C23374B5v A01;
    public final /* synthetic */ ThreadViewParams A02;

    public RunnableC28821DhK(Context context, C23374B5v c23374B5v, ThreadViewParams threadViewParams) {
        this.A01 = c23374B5v;
        this.A02 = threadViewParams;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C23374B5v c23374B5v = this.A01;
        C25U c25u = (C25U) C273418w.A0D(c23374B5v.A0A);
        FbUserSession fbUserSession = c23374B5v.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ThreadViewParams threadViewParams = this.A02;
        c25u.A00(fbUserSession, threadViewParams.A08, AnonymousClass001.A0K(), C18N.A0g());
        C23374B5v.A03(this.A00, threadViewParams);
    }
}
