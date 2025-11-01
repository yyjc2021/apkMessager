package p000X;

import com.facebook.msys.mca.MailboxCallback;

/* renamed from: X.2Qt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class RunnableC51702Qt implements Runnable {
    public static final String __redex_internal_original_name = "MailboxCallbacks$$ExternalSyntheticLambda0";
    public final /* synthetic */ MailboxCallback A00;
    public final /* synthetic */ InterfaceC89234Ec A01;
    public final /* synthetic */ Object A02;

    public /* synthetic */ RunnableC51702Qt(MailboxCallback mailboxCallback, InterfaceC89234Ec interfaceC89234Ec, Object obj) {
        this.A01 = interfaceC89234Ec;
        this.A00 = mailboxCallback;
        this.A02 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC89234Ec interfaceC89234Ec = this.A01;
        MailboxCallback mailboxCallback = this.A00;
        Object obj = this.A02;
        if (interfaceC89234Ec.DEo()) {
            return;
        }
        mailboxCallback.onCompletion(obj);
    }
}
