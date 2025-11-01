package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8Rj */
/* loaded from: classes5.dex */
public final class C177188Rj {
    public final C1Ae A00;
    public final C273418w A01;
    public final C273418w A02 = C273518x.A00(100108);

    public C177188Rj(C1Ae c1Ae) {
        this.A00 = c1Ae;
        this.A01 = C273318u.A03(c1Ae.A00.A00, 68186);
    }

    public final boolean A00() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(this.A00.A00.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313149624032059L);
    }

    public final boolean A01(FbUserSession fbUserSession) {
        ThreadSummary threadSummary = ((C40531pn) ((C49W) C1C7.A03(this.A00.A00.A00, fbUserSession, 65713))).A06;
        if (threadSummary == null) {
            return false;
        }
        this.A02.A00.get();
        return C5T5.A03(threadSummary);
    }

    public final boolean A02(FbUserSession fbUserSession) {
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        C49W c49w = (C49W) C1C7.A03(interfaceC76673fl, fbUserSession, 65713);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(interfaceC76673fl, 65552);
        FbUserSession fbUserSession2 = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313149623835449L)) {
            return false;
        }
        if (((C40531pn) c49w).A0Q) {
            if (((C8ID) C273418w.A0D(this.A01)).A00(fbUserSession)) {
                return false;
            }
        } else if (A01(fbUserSession) || ((C8ID) this.A01.A00.get()).A00(fbUserSession) || !A00()) {
            return false;
        }
        return true;
    }
}
