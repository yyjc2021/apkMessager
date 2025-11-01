package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9OJ */
/* loaded from: classes5.dex */
public final class C9OJ extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final FbUserSession A03;
    public final C29X A04;
    public final InterfaceC44603KzN A05;
    public final C137236bs A06;
    public final List A07;

    public /* synthetic */ C9OJ(FbUserSession fbUserSession, C29X c29x, C137236bs c137236bs, List list, int i) {
        C2SW c2sw = new C2SW();
        c2sw.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A03, null, null, 2.0f, 0, 0, 0, false, false, false, false, false), null, null, false, false);
        c2sw.A01 = 0;
        c2sw.A08 = false;
        C51982Sb c51982SbACS = c2sw.ACS();
        C18P.A1I(fbUserSession, c137236bs);
        this.A03 = fbUserSession;
        this.A06 = c137236bs;
        this.A07 = list;
        this.A04 = c29x;
        this.A05 = c51982SbACS;
        this.A02 = i;
        this.A01 = C01882._name_removed__res_0x7f190009;
        this.A00 = C01882._name_removed__res_0x7f19007e;
    }

    public static final C2Q6 A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C9OJ c9oj, C70T c70t, int i, int i2, int i3) {
        C2Q5 c2q5 = new C2Q5();
        int i4 = c70t.A02;
        Drawable drawableA07 = i4 != 0 ? AbstractC480029j.A07(interfaceC881248q, i4) : null;
        int iA00 = c70t.A04.A00(AbstractC480329m.A00(interfaceC881248q));
        String strA08 = AbstractC480029j.A08(interfaceC881248q, c70t.A00);
        String strA082 = AbstractC480029j.A08(interfaceC881248q, c70t.A01);
        C29Y c29y = C29X.A02;
        C29X c29xA0T = AbstractC165637oT.A0T(C61682qx.A00(null, C0RG.A08, 0, AbstractC480029j.A03(interfaceC881248q)), C0RG.A1G, new C22428AlS(21, fbUserSession, c70t, interfaceC881248q, c9oj));
        C24750yX.A0G(fbUserSession, 1);
        C9MM c9mm = new C9MM();
        c9mm.A06 = fbUserSession;
        c9mm.A05 = drawableA07;
        c9mm.A02 = iA00;
        c9mm.A08 = strA08;
        c9mm.A00 = i;
        c9mm.A09 = strA082;
        c9mm.A03 = -1;
        c9mm.A04 = i2;
        c9mm.A01 = i3;
        c9mm.A07 = c29xA0T;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2q5.A00 = c9mm;
        return new C2Q6(c2q5);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C41681s6 c41681s6 = c479229a.A06;
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A2a(true);
        c2SdA05.A2Y(this.A05);
        c2SdA05.A0T();
        C2SV c2sv = c2SdA05.A01;
        C41731sB c41731sB = ((AbstractC88894Cm) c2SdA05).A02;
        c2sv.A02 = c41731sB.A05(2132344837);
        c2sv.A06 = c41731sB.A05(2132344837);
        c2SdA05.A0K();
        c2sv.A0W = false;
        C2Q1 c2q1A00 = C2Q0.A00(new C44101wk(c41681s6));
        c2q1A00.A06(this.A07);
        c2q1A00.A05(AbstractC165607oQ.A0b(new C22393Akt(1, c479229a, this)));
        c2SdA05.A2W(c2q1A00.A01());
        AbstractC49322Fi.A00(c2SdA05, this.A04);
        return new C2YA(c2SdA05.A2N(), null, c03rArrA1R);
    }
}
