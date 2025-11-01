package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.97t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1928097t {
    public C98I A00;
    public String A01;
    public boolean A02;
    public final C273418w A03;
    public final AbstractC1929398j A04;
    public final Context A05;
    public final FbUserSession A06;

    @NeverInline
    public C1928097t(FbUserSession fbUserSession, Context context) {
        int iA04 = AbstractC93754aD.A04(fbUserSession, context, 1);
        this.A06 = fbUserSession;
        this.A05 = context;
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66503);
        this.A04 = new C9RM(this, iA04);
    }

    public static final boolean A00(C1928097t c1928097t) {
        List list = ((C190238xc) C273418w.A0D(c1928097t.A03)).A01;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (C24750yX.areEqual(((C46114Lqg) it.next()).A01, c1928097t.A01)) {
                    return true;
                }
            }
        }
        return false;
    }
}
