package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bki */
/* loaded from: classes6.dex */
public final class C24743Bki extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public NotePrompt A02;
    public C81433qH A03;
    public BS3 A04;
    public EB2 A05;
    public List A06;
    public Function0 A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C4CK c4ck = (C4CK) C2J4.A00(c479229a, C29536DuF.A00, AbstractC22352AkD.A1b(c479229a));
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C22446Alm(this, 41));
        Drawable drawable = (Drawable) C2J4.A00(c479229a, C29685Dwe.A01(this, 26), new Object[0]);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C26T c26tA0Y = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        MigColorScheme migColorScheme = this.A01;
        int iBHB = migColorScheme.BHB();
        Integer num2 = C0RG.A00;
        C29X c29xA0R = AbstractC165637oT.A0R(C61692qy.A01(c29xA0d, num2, AbstractC165607oQ.A0f(iBHB), 2), num, 2, true);
        EnumC49692Gu enumC49692Gu = EnumC49692Gu.A04;
        Integer num3 = C0RG.A0j;
        C29X c29xA0b = AbstractC22362AkN.A0b(c29xA0R, enumC49692Gu, num3, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        NotePrompt notePrompt = this.A02;
        Long lA0n = AbstractC22360AkL.A0n(notePrompt.A01);
        BS3 bs3 = this.A04;
        EB2 eb2 = this.A05;
        AbstractC22361AkM.A0y(1, fbUserSession, bs3, eb2);
        C24559Bhk c24559Bhk = new C24559Bhk();
        c24559Bhk.A00 = fbUserSession;
        c24559Bhk.A01 = migColorScheme;
        c24559Bhk.A04 = lA0n;
        c24559Bhk.A02 = bs3;
        c24559Bhk.A03 = eb2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24559Bhk);
        c2h4A0V.A00(new C25160BrR(fbUserSession, migColorScheme, notePrompt, AbstractC22356AkH.A1Y(fbUserSession, notePrompt.A06.A17)));
        List list = this.A06;
        if (list != null) {
            C29X c29xA0Q = AbstractC22362AkN.A0Q(null, 25.0d, 0);
            C27096Con c27096Con = new C27096Con(C29685Dwe.A01(this, 25), 0);
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            C120895ms c120895ms = new C120895ms(c41681s6);
            C120895ms.A04(c120895ms, list, C29924E1r.A00, new C22608AoS(29, list, this, function2A02));
            c2h4A0V.A00(new C120995n2(c4fk, c4ck, null, null, null, c29xA0Q, null, AnonymousClass657.A01(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), c120895ms.A01, null, c27096Con, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false));
        }
        if (notePrompt.A05 == null) {
            C29X c29xA0M = AbstractC22361AkM.A0M(AbstractC22361AkM.A0L(null, 1), AbstractC165607oQ.A0s(num3, 1, AbstractC165617oR.A04()), num2, 100.0f, 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V2, 0);
            c49312FhA0V.A0a(70.0f);
            c49312FhA0V.A2S(drawable);
            AbstractC165607oQ.A1Q(c2h4A0V2, c49312FhA0V);
            MigColorScheme migColorScheme2 = this.A01;
            C29X c29xA0f = AbstractC22362AkN.A0f(null, num2, migColorScheme2.BHB());
            String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132029227);
            String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132029227);
            c26tA0Y = AbstractC165607oQ.A0Y(new C25098BqR(c29xA0f, C29V.A0B, new DS1(this, 3), EnumC94054aj.A02, migColorScheme2, strA08, strA082, null, null, true), c41681s62, c2h4A0V2, c29xA0M);
        }
        return AbstractC165607oQ.A0Y(c26tA0Y, c41681s6, c2h4A0V, c29xA0b);
    }
}
