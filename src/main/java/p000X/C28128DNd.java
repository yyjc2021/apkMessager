package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.DNd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28128DNd implements InterfaceC30070E7h {
    public final /* synthetic */ B6A A00;

    public C28128DNd(B6A b6a) {
        this.A00 = b6a;
    }

    @Override // p000X.InterfaceC30070E7h
    public void CZ9(int i) {
        B6A b6a = this.A00;
        b6a.A00 = i;
        if (C2TH.A08(b6a.A08)) {
            C272118f.A01(100340);
            C113355Tl c113355Tl = (C113355Tl) AbstractC272018e.A05(100163);
            int i2 = b6a.A00;
            FbUserSession fbUserSession = b6a.A02;
            if (i2 == 0) {
                if (fbUserSession != null) {
                    ThreadSummary threadSummary = b6a.A08;
                    if (threadSummary == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C30185ECc.A0C(fbUserSession, AbstractC165617oR.A0j(threadSummary.A0i), C18O.A0x("is_admin", String.valueOf(c113355Tl.A09(threadSummary))), 66, 38, 9);
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
            if (fbUserSession != null) {
                ThreadSummary threadSummary2 = b6a.A08;
                if (threadSummary2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C30185ECc.A0C(fbUserSession, AbstractC165617oR.A0j(threadSummary2.A0i), C18O.A0x("is_admin", String.valueOf(c113355Tl.A09(threadSummary2))), 66, 1, 9);
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        B6A.A04(b6a);
    }
}
