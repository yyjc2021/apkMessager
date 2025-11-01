package p000X;

import com.facebook.msys.mca.MailboxCallback;

/* renamed from: X.4GJ */
/* loaded from: classes3.dex */
public abstract class C4GJ implements C4KV {
    public final InterfaceExecutorC879147r A00 = new ExecutorC22365AkR(this, 0);
    public final InterfaceExecutorC879147r A02 = new ExecutorC22365AkR(this, 1);
    public final InterfaceExecutorC879147r A01 = new ExecutorC22365AkR(this, 2);

    public String A04() {
        return null;
    }

    public abstract boolean A05();

    public boolean A06(MailboxCallback mailboxCallback) {
        return A08(new EDD(this, mailboxCallback, 4));
    }

    public boolean A07(MailboxCallback mailboxCallback) {
        return A09(new EDD(this, mailboxCallback, 3));
    }

    public abstract boolean A08(MailboxCallback mailboxCallback);

    public abstract boolean A09(MailboxCallback mailboxCallback);

    @Override // p000X.C4KV
    public final InterfaceExecutorC879147r ARm(int i) {
        return i == 0 ? this.A00 : i == 1 ? this.A02 : this.A01;
    }
}
