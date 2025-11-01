package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.9yv */
/* loaded from: classes5.dex */
public final class C210009yv {
    /* JADX WARN: Finally extract failed */
    public static C8KZ A00(Context context, FbUserSession fbUserSession, String str) {
        int iA0A = AbstractC165627oS.A0A(fbUserSession, context, 2);
        C8KZ c8kz = new C8KZ(str);
        c8kz.A02 = fbUserSession;
        c8kz.A01 = context;
        c8kz.A0C = C273318u.A01(context, 737);
        c8kz.A0B = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        c8kz.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        c8kz.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        c8kz.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66477);
        c8kz.A09 = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        c8kz.A05 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        c8kz.A06 = C273318u.A01(context, 66848);
        c8kz.A0A = AbstractC165607oQ.A0R(context, fbUserSession);
        c8kz.A08 = AbstractC29061Hl.A00(context, fbUserSession, 67457);
        c8kz.A0D = new C9RE(c8kz, 4);
        c8kz.A0E = new C9RL(c8kz, iA0A);
        c8kz.A0I = new C1920493h(c8kz, iA0A);
        c8kz.A0F = new C190518y8(c8kz, 7);
        c8kz.A0G = new ADI(c8kz);
        C4MP c4mp = (C4MP) C273418w.A0D(c8kz.A0C);
        C208759vx c208759vx = new C208759vx(c8kz);
        C200039d5 c200039d5 = new C200039d5();
        c200039d5.A00 = 1000L;
        c200039d5.A01 = 500L;
        AbstractC272018e.A0F(c4mp);
        try {
            C207939tu c207939tu = new C207939tu();
            c207939tu.A03 = (ScheduledExecutorService) C272118f.A01(16426);
            c207939tu.A00 = c208759vx;
            c207939tu.A01 = c200039d5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c8kz.A0H = c207939tu;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c8kz;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
