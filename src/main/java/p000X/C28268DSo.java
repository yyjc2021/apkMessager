package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import java.util.Set;

/* renamed from: X.DSo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28268DSo implements InterfaceC76223ei {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C27642CzD A01;
    public final /* synthetic */ C26928Clr A02;

    public C28268DSo(FbUserSession fbUserSession, C27642CzD c27642CzD, C26928Clr c26928Clr) {
        this.A00 = fbUserSession;
        this.A01 = c27642CzD;
        this.A02 = c26928Clr;
    }

    @Override // p000X.InterfaceC76223ei
    public final void CXC(Set set) {
        if (set.contains(C18M.A00(222))) {
            FbUserSession fbUserSession = this.A00;
            boolean zA1X = C18N.A1X(C1CO.A08(), 36326464022404210L);
            C27642CzD c27642CzD = this.A01;
            if (zA1X) {
                c27642CzD.A01(fbUserSession, C22383Akj.A0B(this.A02, c27642CzD, 48));
            } else {
                C273418w.A0E(c27642CzD.A04).execute(new RunnableC28813DhC(fbUserSession, c27642CzD, this.A02));
            }
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
