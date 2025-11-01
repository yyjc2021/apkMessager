package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class HBN implements Runnable {
    public static final String __redex_internal_original_name = "SafetyDetectionDbHandler$removeAllOnDeviceInferencingEngineData$1";
    public final /* synthetic */ C27248CrM A00;

    public HBN(C27248CrM c27248CrM) {
        this.A00 = c27248CrM;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CB5 cb5 = this.A00.A01;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = cb5.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C56232Ryg(cb5, mailboxFutureImplA04, 30), false);
        mailboxFutureImplA04.addResultCallback(C35678Gyb.A00);
    }
}
