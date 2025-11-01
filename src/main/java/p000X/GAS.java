package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Function;

/* loaded from: classes7.dex */
public final class GAS {
    public Function A00;
    public final C4LW A02 = new H8D(this, 13);
    public final Context A01 = AbstractC272018e.A00();

    public void A00(FbUserSession fbUserSession, Function function) {
        AbstractC272018e.A07(this.A01, 66026);
        this.A00 = function;
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C31557Eoi.class, null, "FetchHasUserOptedOutEpdConsentQuery", null, "fbandroid", null, 2125672702, 0, 4032955749L, 4032955749L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        AbstractC93734aB.A1N(c84793wtA0F, 881081412356415L);
        C1E6.A0D(this.A02, AbstractC93744aC.A0T(fbUserSession, c84793wtA0F));
    }
}
