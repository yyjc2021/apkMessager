package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8ia */
/* loaded from: classes5.dex */
public final class C182588ia {
    public final FbUserSession A00;
    public volatile long A01;
    public static final C182598ib A03 = new C182598ib(0);
    public static final C182598ib A02 = new C182598ib(1);
    public static final C182598ib A04 = new C182598ib(2);

    public C182588ia(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = -1L;
    }

    public static final long A00(C182588ia c182588ia) {
        if (c182588ia.A01 == -1) {
            synchronized (c182588ia) {
                if (c182588ia.A01 == -1) {
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    C1DO c1do = C1DO.A0A;
                    if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(c1do, 36312483903968472L)) {
                        c1do = C1DO.A09;
                    }
                    c182588ia.A01 = ((MobileConfigUnsafeContext) C1CO.A08()).AxU(c1do, 36593958880610204L);
                }
            }
        }
        return c182588ia.A01;
    }
}
