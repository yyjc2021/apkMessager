package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Tvx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59711Tvx implements Runnable {
    public static final String __redex_internal_original_name = "MailboxSDKDeleteMessageController$onDeleteCompletion$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC60126U9q A01;
    public final /* synthetic */ boolean A02;

    public RunnableC59711Tvx(FbUserSession fbUserSession, InterfaceC60126U9q interfaceC60126U9q, boolean z) {
        this.A02 = z;
        this.A01 = interfaceC60126U9q;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.A02;
        InterfaceC60126U9q interfaceC60126U9q = this.A01;
        if (z) {
            interfaceC60126U9q.Bzt();
        } else {
            interfaceC60126U9q.Bzs(new Exception("Unsend with thread identifier via mailbox sdk was not successful."));
        }
    }
}
