package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Th2, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59030Th2 implements MailboxCallback {

    /* renamed from: $t */
    public final int f3386$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C59030Th2(Object obj, Object obj2, Object obj3, String str, int i, long j) {
        this.f3386$t = i;
        this.A03 = obj2;
        this.A00 = j;
        this.A02 = obj3;
        this.A04 = str;
        this.A01 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        C56229Ryd c56229RydA00;
        String str;
        String str2;
        int i2;
        switch (this.f3386$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c56229RydA00 = C56229Ryd.A00(this, 4);
                str = "MCAMailboxMagicalMessenger";
                str2 = "ScheduleEntityEnrichmentForClientMessages";
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c56229RydA00 = C56229Ryd.A00(this, 5);
                str = "MCAMailboxMagicalMessenger";
                str2 = "ScheduleEntityEnrichmentForMessages";
                break;
            case 2:
                C5RU c5ru = (C5RU) obj;
                C51034Ois c51034Ois = C51034Ois.A00;
                InterfaceC164947n1 interfaceC164947n1 = (InterfaceC164947n1) this.A03;
                long j = this.A00;
                MailboxFeature mailboxFeature = (MailboxFeature) this.A02;
                String str3 = this.A04;
                C22I c22i = (C22I) this.A01;
                int i3 = c5ru.A00;
                if (i3 == 0) {
                    if (interfaceC164947n1 != null) {
                        interfaceC164947n1.markerPoint((int) j, "receiver_fetch_over_dasm_end");
                    }
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImpl2, interfaceExecutorC879147rARm, new S0X(mailboxFeature, mailboxFutureImpl2, str3, 5), false);
                    mailboxFutureImpl2.addResultCallback(new C22463Am3(c22i, c51034Ois, 22));
                    return;
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("fetchReceiverFetchCDNUrl, dispatchMediaReceiverFetch taskCompletionState = ");
                sbA0k.append(i3);
                sbA0k.append(", errorTitle = ");
                sbA0k.append(c5ru.A02);
                sbA0k.append(", errorCode = ");
                String strA0b = AnonymousClass001.A0b(c5ru.A01, sbA0k);
                if (interfaceC164947n1 != null) {
                    int i4 = (int) j;
                    interfaceC164947n1.markerAnnotate(i4, "error", strA0b);
                    interfaceC164947n1.markerPoint(i4, "receiver_fetch_over_dasm_fail");
                }
                C18960nH.A0E(AbstractC50862Ofx.A00(3), strA0b);
                c22i.A03();
                return;
            case 3:
                Mailbox mailbox2 = (Mailbox) obj;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, (MailboxFutureImpl) this.A02, false, 0, 1, AbstractC56224RyX.A0Z(C56308S0a.A00, mailbox2, this.A03), null, "MCAMailboxMediaReceiverFetch", "DispatchMediaReceiverFetch", C56229Ryd.A00(this, 11));
                return;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c56229RydA00 = C56229Ryd.A00(this, 113);
                str = "MCAMailboxShim";
                str2 = "SHIMTransportHybridThreadSetCustomEmoji";
                i2 = 1;
                L7B l7b = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, c56229RydA00);
        }
        i2 = 1;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, c56229RydA00);
    }
}
