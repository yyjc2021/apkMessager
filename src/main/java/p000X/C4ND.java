package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.4ND */
/* loaded from: classes3.dex */
public final class C4ND implements MailboxCallback {

    /* renamed from: $t */
    public final int f360$t;
    public final Object A00;

    public C4ND(Object obj, int i) {
        this.f360$t = i;
        this.A00 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        switch (this.f360$t) {
            case 0:
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) obj;
                C83323tg c83323tg = (C83323tg) this.A00;
                if (abstractC89134Dp == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                synchronized (c83323tg) {
                    if (c83323tg.A0O.get()) {
                        c83323tg.A0R.set(abstractC89134Dp);
                    } else {
                        C24750yX.A0F(abstractC89134Dp.DGk());
                    }
                }
                return;
            case 1:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                ((InterfaceC09350Kg) this.A00).resumeWith(mailboxNullable.value);
                return;
            default:
                ((Mailbox) obj).addStoredProcedureChangedListener((InterfaceC76223ei) this.A00);
                return;
        }
    }
}
