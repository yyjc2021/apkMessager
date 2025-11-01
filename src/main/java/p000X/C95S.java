package p000X;

import com.facebook.msys.mca.MailboxCallback;

/* renamed from: X.95S */
/* loaded from: classes5.dex */
public final class C95S implements MailboxCallback {

    /* renamed from: $t */
    public final int f647$t;
    public final int A00;
    public final Object A01;

    public C95S(int i, int i2, Object obj) {
        this.f647$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        InterfaceC36410HRk interfaceC36410HRk;
        switch (this.f647$t) {
            case 0:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                C18960nH.A0E("MsysThreadViewQuerySubscriber", "MSYS failed to verifyThreadRowExists");
                C83323tg c83323tg = (C83323tg) this.A01;
                ((C94784cC) C273418w.A0D(c83323tg.A0E)).A04(c83323tg.A00, "triggerServerThreadLoad_failed", this.A00);
                C83323tg.A05(c83323tg, null, "verifyThreadRowExists error", false, false);
                return;
            case 1:
                interfaceC36410HRk = ((C148366vt) this.A01).A05;
                break;
            default:
                interfaceC36410HRk = ((C148456w2) this.A01).A09;
                break;
        }
        if (interfaceC36410HRk != null) {
            AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_END", this.A00);
        }
    }
}
