package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TAD {
    public final C57210Sis A00;

    public TAD(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C60U c60u, User user, String str) {
        if (!str.equals(AbstractC93724aA.A00(623))) {
            throw C18P.A0h(str);
        }
        C57210Sis c57210Sis = new C57210Sis();
        c57210Sis.A03 = C1Y9.A02;
        c57210Sis.A05 = C1YE.A01;
        c57210Sis.A02 = fbUserSession;
        c57210Sis.A00 = context;
        c57210Sis.A07 = c60u;
        c57210Sis.A08 = user;
        c57210Sis.A01 = c0x0;
        c57210Sis.A04 = interfaceC875145m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c57210Sis;
    }
}
