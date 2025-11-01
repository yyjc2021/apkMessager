package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;

/* renamed from: X.6Fj */
/* loaded from: classes4.dex */
public final class C131226Fj {
    public InterfaceC76673fl A00;
    public MailboxCallback A01;
    public C23K A02;
    public final C0M4 A03 = new C271918d((InterfaceC76673fl) null, 65603);
    public final C0M4 A07 = new C271818c(65648);
    public final C0M4 A04 = new C271918d((InterfaceC76673fl) null, 100820);
    public final C2KX A05 = (C2KX) C272118f.A01(68376);
    public final InterfaceC76223ei A06 = new C187388rh(this, 4);

    public C131226Fj(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    public void A00() {
        User userAwz = ((C4BJ) this.A07.get()).Awz();
        if (userAwz == null || this.A01 == null) {
            return;
        }
        MailboxFeature mailboxFeature = (MailboxFeature) (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323887042417475L) ? AbstractC272018e.A09(this.A00, 65603) : this.A03.get());
        long j = Long.parseLong(userAwz.A17);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new EGZ(2, j, mailboxFutureImpl, mailboxFeature))) {
            mailboxFutureImpl.cancel(false);
        }
        mailboxFutureImpl.addResultCallback(this.A01);
    }

    public void A01(HN4 hn4) {
        User userAwz = ((C4BJ) this.A07.get()).Awz();
        if (userAwz != null) {
            MailboxFeature mailboxFeature = (MailboxFeature) (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323887042417475L) ? AbstractC272018e.A09(this.A00, 65603) : this.A03.get());
            long j = Long.parseLong(userAwz.A17);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
            if (!interfaceExecutorC879147rARm.CtE(new EGZ(2, j, mailboxFutureImpl, mailboxFeature))) {
                mailboxFutureImpl.cancel(false);
            }
            mailboxFutureImpl.addResultCallback(new C30190ECh(this, hn4, 5));
        }
    }
}
