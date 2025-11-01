package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.NBc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48587NBc {
    public static final C273418w A00 = C273518x.A00(131089);
    public static final C273418w A01 = AbstractC22354AkF.A09();

    public static final boolean A00() {
        String strA0v;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(FbInjector.A00());
        AbstractC93764aE.A0h();
        String strA0v2 = C18N.A0v(C1CO.A08(), 36883379547080127L);
        return (strA0v2 == null || strA0v2.length() == 0 || (strA0v = C18N.A0v(C1CO.A0A(fbUserSessionA0G), 36874038040854814L)) == null || strA0v.length() == 0 || !C18N.A1X(C1CO.A08(), 36311088087370421L)) ? false : true;
    }
}
