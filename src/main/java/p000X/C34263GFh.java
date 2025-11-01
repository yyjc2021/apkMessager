package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.GFh */
/* loaded from: classes7.dex */
public final class C34263GFh {
    public static F3U A00(Context context, FbUserSession fbUserSession, C2B8 c2b8) {
        F3U f3u = new F3U(context, fbUserSession, c2b8);
        f3u.A06 = new C30239EEm();
        f3u.A02 = C271818c.A00(99218);
        f3u.A01 = C271918d.A00(99197);
        f3u.A03 = C271818c.A00(66086);
        f3u.A05 = c2b8;
        f3u.A00 = fbUserSession;
        f3u.A04 = AbstractC93734aB.A0L(fbUserSession, 99219);
        if (c2b8 == C2B8.A0S || c2b8 == C2B8.A0W) {
            f3u.A0C = ((C5TV) C1C7.A02(context, fbUserSession, 49281)).A0G.A02;
        }
        AbstractC272018e.A07(context, 164178);
        C35377Gqy c35377Gqy = new C35377Gqy();
        c35377Gqy.A01 = fbUserSession;
        c35377Gqy.A04 = C18N.A0c();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        f3u.A09 = c35377Gqy;
        c35377Gqy.A00 = context;
        AbstractC272018e.A05(164175);
        GKT gkt = new GKT(c35377Gqy.A01, context);
        c35377Gqy.A03 = gkt;
        gkt.A00 = c35377Gqy;
        c35377Gqy.A02 = f3u;
        AbstractC272018e.A07(context, 164177);
        C35376Gqx c35376Gqx = new C35376Gqx();
        c35376Gqx.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        f3u.A08 = c35376Gqx;
        c35376Gqx.A00 = context;
        AbstractC272018e.A05(164175);
        GKT gkt2 = new GKT(c35376Gqx.A01, context);
        c35376Gqx.A03 = gkt2;
        gkt2.A00 = c35376Gqx;
        c35376Gqx.A02 = f3u;
        AbstractC272018e.A07(context, 164176);
        C35375Gqw c35375Gqw = new C35375Gqw();
        c35375Gqw.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        f3u.A07 = c35375Gqw;
        c35375Gqw.A00 = context;
        AbstractC272018e.A05(164175);
        GKT gkt3 = new GKT(c35375Gqw.A01, context);
        c35375Gqw.A03 = gkt3;
        gkt3.A00 = c35375Gqw;
        c35375Gqw.A02 = f3u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return f3u;
    }
}
