package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gvj */
/* loaded from: classes7.dex */
public final class C35608Gvj implements HOA {
    public final /* synthetic */ FOX A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ C32762Fb8 A03;

    public C35608Gvj(FOX fox, FbUserSession fbUserSession, ThreadSummary threadSummary, C32762Fb8 c32762Fb8) {
        this.A03 = c32762Fb8;
        this.A01 = fbUserSession;
        this.A02 = threadSummary;
        this.A00 = fox;
    }

    @Override // p000X.HOA
    public void onCancel() {
        ReqContext reqContextA04 = C03H.A04("GroupThreadRestrictWarningCardModelGenerator", 0);
        C32762Fb8 c32762Fb8 = this.A03;
        FbUserSession fbUserSession = this.A01;
        ThreadSummary threadSummary = this.A02;
        FOX fox = this.A00;
        try {
            GSk.A04(fox, fbUserSession, AbstractC22352AkD.A0b(threadSummary), (GSk) C273418w.A0D(c32762Fb8.A01));
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }
}
