package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hbs */
/* loaded from: classes8.dex */
public final class C36705Hbs {
    public static final AtomicInteger A01 = new AtomicInteger();
    public final Context A00;

    public C36705Hbs(Context context) {
        this.A00 = context;
    }

    public C40266J7h A00(FbUserSession fbUserSession, C104284ub c104284ub, String str) {
        int andIncrement = A01.getAndIncrement();
        c104284ub.ASO(110, andIncrement);
        c104284ub.ASH(110, andIncrement, "instance", andIncrement);
        Context context = this.A00;
        C36600HaB c36600HaB = (C36600HaB) AbstractC272018e.A07(context, 114765);
        C38916IcM c38916IcM = ((JO4) C1C7.A04(fbUserSession, 115285)).A00;
        C40266J7h c40266J7h = new C40266J7h();
        c40266J7h.A07 = str;
        c40266J7h.A01 = context;
        c40266J7h.A02 = fbUserSession;
        c40266J7h.A03 = null;
        c40266J7h.A08 = true;
        c40266J7h.A05 = c36600HaB;
        c40266J7h.A04 = c38916IcM;
        c40266J7h.A06 = c104284ub;
        c40266J7h.A00 = andIncrement;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40266J7h;
    }

    @Deprecated
    public C40266J7h A01(FbUserSession fbUserSession, String str) {
        C104284ub c104284ub = (C104284ub) AbstractC272018e.A05(49419);
        c104284ub.A00 = str;
        return A00(fbUserSession, c104284ub, str);
    }
}
