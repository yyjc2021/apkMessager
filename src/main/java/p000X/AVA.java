package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes5.dex */
public final class AVA implements Runnable {
    public static final String __redex_internal_original_name = "UserControlMessageMustacheTextComponent$asyncAcknowledgeUserControl$1";
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C9KO A03;
    public final /* synthetic */ String A04;

    public AVA(C273418w c273418w, C273418w c273418w2, C273418w c273418w3, C9KO c9ko, String str) {
        this.A03 = c9ko;
        this.A04 = str;
        this.A00 = c273418w;
        this.A01 = c273418w2;
        this.A02 = c273418w3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C273418w.A07(this.A00).A00();
        MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(this.A01);
        C9KO c9ko = this.A03;
        String str = c9ko.A02.A07;
        String str2 = this.A04;
        C187678sK c187678sK = new C187678sK(this.A02, c9ko, 16);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c187678sK);
        if (interfaceExecutorC879147rARm.CtE(new C59114TiR(mailboxFeature, mailboxFutureImplA06, str2, str, 6))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
