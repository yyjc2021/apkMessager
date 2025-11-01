package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$drawable.C01925;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3hb */
/* loaded from: classes3.dex */
public final class C76883hb extends C1H4 {
    public final FbUserSession A00;
    public final Float A01;
    public final Function0 A02;

    public C76883hb(FbUserSession fbUserSession, Float f, Function0 function0) {
        this.A00 = fbUserSession;
        this.A01 = f;
        this.A02 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C271818c c271818c = new C271818c(67762);
        Object objA00 = C2J4.A00(c479229a, C76903he.A00, new Object[0]);
        Object objA002 = C2J4.A00(c479229a, C76913hf.A00, new Object[0]);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C4MD(1, this, objA002));
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, new C4MD(2, this, objA002));
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C4ME(3, objA00, this), new Object[0]);
        FbUserSession fbUserSession = this.A00;
        if (!((C33151bO) AbstractC29061Hl.A06(fbUserSession, 68393)).A00()) {
            c271818c.get();
            C24750yX.A0G(fbUserSession, 0);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341332462410543L)) {
                C34781ei c34781ei = (C34781ei) c271818c.get();
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4 = new C2H4(c41681s6, AnonymousClass001.A0t());
                C24070BZr c24070BZrA05 = C22537AnH.A05(c2h4.A00);
                c24070BZrA05.A2O(C01925.f3788x32b64375);
                C29Y c29y = C29X.A02;
                AbstractC49322Fi.A00(c24070BZrA05, new C29X(new C29X(null, new C61692qy(C0RG.A1G, function1A01, 2)), new C50192Ix(C0RG.A00, function1A012)));
                c24070BZrA05.A0p(24.0f);
                c24070BZrA05.A0a(24.0f);
                c24070BZrA05.A0v(4.0f);
                c24070BZrA05.A0w(6.0f);
                c24070BZrA05.A0t(8.0f);
                c24070BZrA05.A0G();
                c24070BZrA05.A28("android.widget.Button");
                c24070BZrA05.A2P(new C23879BPg(fbUserSession, c34781ei));
                c24070BZrA05.A0D();
                c2h4.A00(c24070BZrA05.A00);
                return C2H5.A0T(c41681s6, c2h4);
            }
        }
        if (drawable == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        C2GG c2ggA05 = C2GF.A05(c479229a.A06);
        C29Y c29y2 = C29X.A02;
        AbstractC49322Fi.A00(c2ggA05, new C29X(new C29X(null, new C61692qy(C0RG.A1G, function1A01, 2)), new C50192Ix(C0RG.A00, function1A012)));
        c2ggA05.A2P(-7829368);
        c2ggA05.A2T(drawable);
        c2ggA05.A28("android.widget.Button");
        c2ggA05.A2L(AbstractC480029j.A08(c479229a, 2132034492));
        Float f = this.A01;
        if (f != null) {
            float fFloatValue = f.floatValue();
            c2ggA05.A0p(fFloatValue);
            c2ggA05.A0a(fFloatValue);
        }
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c2ggA05.A0D();
        }
        C2GF c2gf = c2ggA05.A00;
        C24750yX.A0C(c2gf);
        return c2gf;
    }
}
