package p000X;

import android.content.Context;
import android.view.ViewConfiguration;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TIK {
    /* JADX WARN: Multi-variable type inference failed */
    public static final C4ZV A00(Context context, FbUserSession fbUserSession, EnumC39745IuE enumC39745IuE, TBH tbh, TGP tgp) {
        C59277TlM c59277TlM;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0J(1, context, enumC39745IuE, tbh, tgp);
        int iOrdinal = enumC39745IuE.ordinal();
        if (iOrdinal == 0) {
            C59277TlM c59277TlM2 = new C59277TlM();
            c59277TlM2.A02 = tgp;
            c59277TlM2.A01 = tbh;
            c59277TlM2.A00 = ViewConfiguration.get(context).getScaledTouchSlop();
            c59277TlM2.A03 = C18170lm.A00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c59277TlM = c59277TlM2;
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            C58915Tev c58915Tev = new C58915Tev();
            c58915Tev.A01 = fbUserSession;
            c58915Tev.A03 = tgp;
            c58915Tev.A02 = tbh;
            c58915Tev.A05 = AnonymousClass016.A00(C0RG.A0C, new HUP(5, context, c58915Tev));
            c58915Tev.A04 = C18170lm.A00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c59277TlM = c58915Tev;
        }
        return c59277TlM;
    }
}
