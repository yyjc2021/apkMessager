package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.ACi */
/* loaded from: classes5.dex */
public final class C21204ACi implements InterfaceC21956AdF {
    public final /* synthetic */ AnonymousClass844 A00;
    public final /* synthetic */ C113955Wf A01;
    public final /* synthetic */ String A02;

    public C21204ACi(AnonymousClass844 anonymousClass844, C113955Wf c113955Wf, String str) {
        this.A00 = anonymousClass844;
        this.A01 = c113955Wf;
        this.A02 = str;
    }

    @Override // p000X.InterfaceC21956AdF
    public final void BQP(Uri uri) {
        C24750yX.A0G(uri, 0);
        AnonymousClass844 anonymousClass844 = this.A00;
        C187228rQ c187228rQ = (C187228rQ) C273418w.A0D(anonymousClass844.A04);
        FbUserSession fbUserSession = anonymousClass844.A01;
        c187228rQ.A03(anonymousClass844.A00, uri, fbUserSession, anonymousClass844.A06, anonymousClass844.A07, this.A01, this.A02);
    }
}
