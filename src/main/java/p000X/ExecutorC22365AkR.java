package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import java.util.concurrent.Executor;

/* renamed from: X.AkR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ExecutorC22365AkR implements InterfaceExecutorC879147r, Executor {

    /* renamed from: $t */
    public final int f851$t;
    public final Object A00;

    public ExecutorC22365AkR(C4GJ c4gj, int i) {
        this.f851$t = i;
        this.A00 = c4gj;
    }

    @Override // p000X.InterfaceExecutorC879147r
    public void AEB(NotificationScope notificationScope, String str) {
        int i;
        MailboxCallback s0x;
        int i2 = this.f851$t;
        C4GJ c4gj = (C4GJ) this.A00;
        switch (i2) {
            case 0:
                i = 10;
                s0x = new S0X(this, notificationScope, str, i);
                break;
            case 1:
                i = 11;
                s0x = new S0X(this, notificationScope, str, i);
                break;
            default:
                s0x = new C21270AEz(str, notificationScope, 3);
                break;
        }
        c4gj.A07(s0x);
    }

    @Override // p000X.InterfaceExecutorC879147r
    public boolean CtE(MailboxCallback mailboxCallback) {
        int i = this.f851$t;
        C4GJ c4gj = (C4GJ) this.A00;
        switch (i) {
            case 0:
                return c4gj.A08(mailboxCallback);
            case 1:
                return c4gj.A06(mailboxCallback);
            default:
                return c4gj.A08(new C187208rO(mailboxCallback, 35));
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        int i;
        MailboxCallback c56232Ryg;
        int i2 = this.f851$t;
        C4GJ c4gj = (C4GJ) this.A00;
        switch (i2) {
            case 0:
                i = 28;
                c56232Ryg = new C56232Ryg(this, runnable, i);
                break;
            case 1:
                i = 29;
                c56232Ryg = new C56232Ryg(this, runnable, i);
                break;
            default:
                c56232Ryg = new C56244Ryt(runnable, 22);
                break;
        }
        c4gj.A06(c56232Ryg);
    }
}
