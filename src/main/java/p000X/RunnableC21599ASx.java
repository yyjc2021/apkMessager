package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.ASx, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21599ASx implements Runnable {
    public static final String __redex_internal_original_name = "MsysUserPrefsIntRepository$writeLongPref$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C52642Wd A01;

    public RunnableC21599ASx(C52642Wd c52642Wd, long j) {
        this.A01 = c52642Wd;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(this.A01.A01);
        long j = this.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new AF0(6, j, mailboxFeature, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
