package p000X;

import com.facebook.msys.mca.MailboxNullable;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes11.dex */
public final class Tw0 implements Runnable {
    public static final String __redex_internal_original_name = "TamDeleteMessageController$localDeleteMessage$1$1";
    public final /* synthetic */ MailboxNullable A00;
    public final /* synthetic */ InterfaceC60126U9q A01;
    public final /* synthetic */ C59271TlF A02;

    @NeverInline
    public Tw0(MailboxNullable mailboxNullable, InterfaceC60126U9q interfaceC60126U9q, C59271TlF c59271TlF) {
        this.A00 = mailboxNullable;
        this.A01 = interfaceC60126U9q;
        this.A02 = c59271TlF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.A00.value;
        InterfaceC60126U9q interfaceC60126U9q = this.A01;
        if (obj != null) {
            interfaceC60126U9q.Bzt();
        } else {
            interfaceC60126U9q.Bzs(new Exception("Deletion via mailbox was not successful"));
        }
    }
}
