package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.2Zd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53272Zd extends C1H4 {
    public final FbUserSession A00;
    public final C1GB A01;

    public C53272Zd(FbUserSession fbUserSession, C1GB c1gb) {
        this.A01 = c1gb;
        this.A00 = fbUserSession;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        String str2;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        ThreadSummary threadSummary = (ThreadSummary) c41681s6.A0M(ThreadSummary.class);
        if (threadSummary == null || (((str = threadSummary.A1q) == null || str.length() == 0) && ((str2 = threadSummary.A1f) == null || str2.length() == 0))) {
            return this.A01;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA02 = C1GB.A02(new C29X(null, new C61672qw(C0RG.A01, 1.0f, 1)), C0RG.A00, new ED7(5, threadSummary, this));
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        c2h4A00.A00(this.A01);
        return C2H5.A0Y(c41681s6, c2h4A00, c29xA02);
    }
}
