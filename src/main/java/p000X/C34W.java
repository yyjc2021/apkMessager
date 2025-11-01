package p000X;

import com.facebook.msys.mca.Mailbox;

/* renamed from: X.34W */
/* loaded from: classes2.dex */
public final class C34W extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "LazyMailbox$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C31381Sn A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C34W(C31381Sn c31381Sn, int i) {
        super("cleanUp-mailbox");
        this.A01 = c31381Sn;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C4AO c4aoLogoutAndDelete;
        Mailbox mailbox = this.A01.A01;
        if (mailbox != null) {
            int i = this.A00;
            if (i == 0) {
                c4aoLogoutAndDelete = mailbox.logoutAndDelete();
            } else if (i == 1) {
                c4aoLogoutAndDelete = mailbox.logoutAndEncrypt();
            } else if (i == 2) {
                c4aoLogoutAndDelete = mailbox.shutdown();
            } else if (i == 3) {
                c4aoLogoutAndDelete = mailbox.shutdownAndDelete();
            } else {
                if (i != 4) {
                    throw AnonymousClass001.A0q("The requested Mailbox shutdown operation is not currently supported");
                }
                c4aoLogoutAndDelete = mailbox.shutdownAndEncrypt();
            }
            c4aoLogoutAndDelete.D4A(new C56244Ryt(this, 21));
        }
    }
}
