package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.GFg */
/* loaded from: classes7.dex */
public final class C34262GFg {
    public static C35362Gqj A00(Context context, FbUserSession fbUserSession, C2B8 c2b8) {
        Long l;
        C35362Gqj c35362Gqj = new C35362Gqj();
        c35362Gqj.A08 = new C056602h(EGU.A00(c35362Gqj, 14));
        c35362Gqj.A02 = C271818c.A00(67424);
        c35362Gqj.A05 = c2b8;
        c35362Gqj.A00 = context;
        c35362Gqj.A01 = fbUserSession;
        c35362Gqj.A04 = (AnonymousClass649) AbstractC272018e.A05(49319);
        c35362Gqj.A06 = (C33309FnP) AbstractC272018e.A05(98554);
        c35362Gqj.A03 = C271918d.A00(99197);
        if ((c2b8 == C2B8.A0S || c2b8 == C2B8.A0W) && (l = ((C5TV) C1C7.A02(context, fbUserSession, 49281)).A0G.A02) != null) {
            c35362Gqj.A07 = l.toString();
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c35362Gqj;
    }
}
