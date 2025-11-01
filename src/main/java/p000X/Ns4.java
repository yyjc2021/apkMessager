package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.secureauthplatformpake.mca.MailboxSecureAuthPlatformPakeJNI;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes9.dex */
public final class Ns4 implements MailboxCallback {

    /* renamed from: $t */
    public final int f2914$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public Ns4(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f2914$t = i;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A00 = obj;
        this.A03 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC62992t9 abstractC62992t9;
        C27201CqW c27201CqWA04;
        switch (this.f2914$t) {
            case 0:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, AbstractC165617oR.A0R(), 0, 1, "MCAMailboxGIF", "SerializeQueryToToken", L7S.A00(this, 15));
                return;
            case 1:
                if (!AnonymousClass001.A1U(obj)) {
                    abstractC62992t9 = (AbstractC62992t9) this.A01;
                    c27201CqWA04 = ((C71Q) this.A02).A04(null);
                    break;
                } else {
                    C71Q c71q = (C71Q) this.A02;
                    C71Q.A01((FbUserSession) this.A00, c71q, (SettableFuture) this.A01, this.A03);
                    return;
                }
            case 2:
                MailboxSecureAuthPlatformPakeJNI.dispatchVIOOO(7, 0, obj, this.A01, this.A03);
                ((MailboxObservableImpl) this.A02).setResult(null);
                return;
            default:
                if (!AnonymousClass001.A1U(obj)) {
                    abstractC62992t9 = (AbstractC62992t9) this.A01;
                    c27201CqWA04 = C71L.A02(((C71L) this.A02).A05);
                    break;
                } else {
                    C71L c71l = (C71L) this.A02;
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    C71L.A04(fbUserSession, c71l);
                    Lv4 lv4 = new Lv4(fbUserSession, c71l, (SettableFuture) this.A01, this.A03);
                    c71l.A00 = lv4;
                    AbstractC45281yp.A00(lv4, AbstractC22357AkI.A0a(fbUserSession));
                    return;
                }
        }
        abstractC62992t9.set(c27201CqWA04);
    }
}
