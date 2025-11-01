package p000X;

import com.facebook.msys.mci.AccountSession;

/* renamed from: X.2dp */
/* loaded from: classes2.dex */
public final class C55442dp implements C4KV {
    public final AccountSession A00;
    public final InterfaceExecutorC879147r A01 = new C55452dq(this);

    public C55442dp(AccountSession accountSession) {
        this.A00 = accountSession;
    }

    @Override // p000X.C4KV
    public final InterfaceExecutorC879147r ARm(int i) {
        if (i == 2) {
            return this.A01;
        }
        throw AbstractC10760Rg.A05("MailboxApiHandleProviderType with type ", " is not supported by AccountSessionMailboxApiHandleMetaProvider.", i);
    }
}
