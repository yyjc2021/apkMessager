package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ODe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50118ODe implements Runnable {
    public static final String __redex_internal_original_name = "ChatEntityLogger$logThreadViewMessageImpression$1";
    public final /* synthetic */ C6XU A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    @NeverInline
    public RunnableC50118ODe(C6XU c6xu, String str, String str2) {
        this.A00 = c6xu;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6XU c6xu = this.A00;
        String str = this.A01;
        SettableFuture settableFutureA0f = C18N.A0f();
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(c6xu.A00, 65707);
        L8H l8h = new L8H(settableFutureA0f, 19);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, l8h);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C28286DTg(mailboxFeature, mailboxFutureImplA06, str, 6), false);
        C273418w.A0J(c6xu.A01, new C49921O4g(this.A02, c6xu, 6), settableFutureA0f);
    }
}
