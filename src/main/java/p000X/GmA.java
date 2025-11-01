package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GmA implements InterfaceC36295HMw {

    /* renamed from: $t */
    public final int f1869$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public GmA(FbUserSession fbUserSession, C41681s6 c41681s6, AnonymousClass463 anonymousClass463, String str, String str2, int i) {
        this.f1869$t = i;
        this.A00 = fbUserSession;
        this.A01 = c41681s6;
        this.A03 = str;
        this.A04 = str2;
        this.A02 = anonymousClass463;
    }

    @Override // p000X.InterfaceC36295HMw
    public final void CZh(ThreadKey threadKey) {
        boolean z;
        int i = this.f1869$t;
        FbUserSession fbUserSession = (FbUserSession) this.A00;
        C41681s6 c41681s6 = (C41681s6) this.A01;
        String str = this.A03;
        String str2 = this.A04;
        AnonymousClass463 anonymousClass463 = (AnonymousClass463) this.A02;
        if (i != 0) {
            if (threadKey != null) {
                z = false;
                C32061EyL.A08(c41681s6.A0C, fbUserSession, threadKey, anonymousClass463, str, str2, z);
                return;
            }
            AbstractC272018e.A05(68463);
            C201419hA c201419hAA01 = C210099zF.A00().A01(AbstractC165597oP.A00(56));
            c201419hAA01.A01("location", "ProfileActionBarComponentSpec");
            c201419hAA01.A01(AbstractC165597oP.A00(433), AbstractC165597oP.A00(744));
            c201419hAA01.A00();
        }
        if (threadKey != null) {
            z = true;
            C32061EyL.A08(c41681s6.A0C, fbUserSession, threadKey, anonymousClass463, str, str2, z);
            return;
        }
        AbstractC272018e.A05(68463);
        C201419hA c201419hAA012 = C210099zF.A00().A01(AbstractC165597oP.A00(56));
        c201419hAA012.A01("location", "ProfileActionBarComponentSpec");
        c201419hAA012.A01(AbstractC165597oP.A00(433), AbstractC165597oP.A00(744));
        c201419hAA012.A00();
    }
}
