package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.HBp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36021HBp implements Runnable {
    public static final String __redex_internal_original_name = "ChatHeadsOpenHelper$openMontageChatHead$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48192Aj A01;

    public RunnableC36021HBp(FbUserSession fbUserSession, C48192Aj c48192Aj) {
        this.A01 = c48192Aj;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48192Aj.A01(this.A00, this.A01);
    }
}
