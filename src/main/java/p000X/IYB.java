package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class IYB extends JXV {
    public final C0M4 A00 = AbstractC36436HSr.A0Y();

    public void A03(FbUserSession fbUserSession, String str, long j) {
        C62112rg c62112rgA0A = C18O.A0A(A01(), C18M.A00(1035));
        if (c62112rgA0A.isSampled()) {
            AbstractC36436HSr.A1I(c62112rgA0A);
            C37689Hv2 c37689Hv2 = new C37689Hv2();
            c37689Hv2.A07("suggestion_source", str);
            AbstractC36439HSu.A1H(c37689Hv2, c62112rgA0A, fbUserSession);
            c62112rgA0A.A7f("consumer_id", Long.toString(j));
            c62112rgA0A.A5q(EnumC56828SXq.SUGGEST_AS_YOU_TYPE, "suggestion_type");
            c62112rgA0A.Beo();
        }
    }
}
