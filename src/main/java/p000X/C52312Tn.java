package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.2Tn */
/* loaded from: classes2.dex */
public final class C52312Tn extends MailboxFeature {
    public static L7B A00 = new C62422sC(6);

    public void A00(long j, String str, long j2, String str2, String str3, String str4) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C59064Thd(this, mailboxFutureImplA04, str, str2, str3, str4, j, j2))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
