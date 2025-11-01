package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GFW {
    public static F32 A00(Context context, FbUserSession fbUserSession, String str) {
        C18P.A1J(fbUserSession, context);
        F32 f32 = new F32(str);
        ((F3F) f32).A00 = new C33874FxO(f32);
        ((F3F) f32).A02 = new C9RM(f32, 0);
        ((F3F) f32).A01 = new C9RG(f32, 0);
        ((F3F) f32).A03 = new C1917191o(f32, 2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        f32.A01 = fbUserSession;
        f32.A00 = context;
        f32.A0Q = C273318u.A01(context, 68627);
        f32.A0O = C273318u.A01(context, 68628);
        f32.A0a = EGH.A00(C0RG.A01, f32, 35);
        f32.A0I = C273318u.A01(context, 98831);
        f32.A09 = C273318u.A01(context, 66204);
        f32.A06 = C273318u.A01(context, 67836);
        C273318u.A01(context, 147919);
        f32.A03 = C273318u.A01(context, 66769);
        f32.A0A = C273318u.A01(context, 68171);
        f32.A0G = C273318u.A01(context, 67456);
        f32.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        f32.A0L = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        f32.A0P = AbstractC29061Hl.A00(context, fbUserSession, 66479);
        f32.A0N = AbstractC29061Hl.A00(context, fbUserSession, 68125);
        f32.A0R = AbstractC29061Hl.A00(context, fbUserSession, 68187);
        f32.A0K = AbstractC29061Hl.A00(context, fbUserSession, 65714);
        f32.A05 = AbstractC29061Hl.A00(context, fbUserSession, 66475);
        f32.A02 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        f32.A04 = AbstractC29061Hl.A00(context, fbUserSession, 68155);
        f32.A0C = AbstractC29061Hl.A00(context, fbUserSession, 81992);
        f32.A0H = AbstractC29061Hl.A00(context, fbUserSession, 66503);
        f32.A0M = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        f32.A0J = C273318u.A01(context, 98679);
        f32.A0B = C273318u.A01(context, 65696);
        f32.A0E = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        f32.A0F = AbstractC29061Hl.A00(context, fbUserSession, 69439);
        Integer num = C0RG.A0C;
        f32.A0Y = AnonymousClass016.A00(num, new C22410AlA(str, f32, 30));
        C273318u.A05(context, 69340);
        C32785Fbj c32785Fbj = new C32785Fbj();
        c32785Fbj.A00 = AbstractC29061Hl.A00(context, fbUserSession, 69339);
        c32785Fbj.A01 = AbstractC29061Hl.A00(context, fbUserSession, 68177);
        c32785Fbj.A03 = new G8Q(c32785Fbj);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        f32.A0V = c32785Fbj;
        f32.A0D = C273518x.A00(66143);
        f32.A0Z = EGH.A00(num, f32, 34);
        f32.A08 = AbstractC29061Hl.A00(context, fbUserSession, 100573);
        f32.A0U = new C9RB(f32, 1);
        f32.A0X = new FDJ(f32, 0);
        f32.A0W = new C35276GpJ(f32, 1);
        f32.A0S = new C26997Cmz(f32);
        f32.A0T = new C33873FxN(f32);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return f32;
    }
}
