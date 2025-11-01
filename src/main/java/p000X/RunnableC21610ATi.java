package p000X;

import com.facebook.messaging.privacyframework.cmcd.messenger.plugins.cmcddbsource.cmcdperiodicdataloading.CMCDPeriodicDataUpdateImplementation;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;

/* renamed from: X.ATi, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21610ATi implements Runnable {
    public static final String __redex_internal_original_name = "CMCDPeriodicDataUpdateImplementation$loadMessageRunnable$1";
    public final /* synthetic */ CMCDPeriodicDataUpdateImplementation A02;
    public final MailboxCallback A01 = C49658Nss.A00;
    public final MailboxCallback A00 = C49657Nsr.A00;

    public RunnableC21610ATi(CMCDPeriodicDataUpdateImplementation cMCDPeriodicDataUpdateImplementation) {
        this.A02 = cMCDPeriodicDataUpdateImplementation;
    }

    @Override // java.lang.Runnable
    public void run() {
        CMCDPeriodicDataUpdateImplementation cMCDPeriodicDataUpdateImplementation = this.A02;
        C0M4 c0m4 = cMCDPeriodicDataUpdateImplementation.A02.A00;
        if (((C1LO) c0m4.get()).A06) {
            MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(cMCDPeriodicDataUpdateImplementation.A01);
            MailboxCallback mailboxCallback = this.A00;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
            int iA00 = AbstractC62092re.A00(mailboxCallback, c1070751e, "loadOrcaClientMessagesTextPayLoad");
            C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, new C58997TgU(iA00, 2, mailboxFeature, c1070751e), false), iA00);
        }
        if (((C1LO) c0m4.get()).A05) {
            MailboxFeature mailboxFeature2 = (MailboxFeature) C273418w.A0D(cMCDPeriodicDataUpdateImplementation.A01);
            MailboxCallback mailboxCallback2 = this.A01;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeature2.mMailboxApiHandleMetaProvider.ARm(0);
            C1070751e c1070751e2 = new C1070751e(interfaceExecutorC879147rARm2);
            int iA002 = AbstractC62092re.A00(mailboxCallback2, c1070751e2, "loadOrcaMessageTextPayloadv2");
            C18N.A1U(C18P.A1V(c1070751e2, interfaceExecutorC879147rARm2, new C58997TgU(iA002, 1, mailboxFeature2, c1070751e2), false), iA002);
        }
        cMCDPeriodicDataUpdateImplementation.A00.postDelayed(this, 300000L);
    }
}
