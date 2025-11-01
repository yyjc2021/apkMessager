package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bb8 */
/* loaded from: classes6.dex */
public final class C24149Bb8 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C24750yX.A0G(c479229a, 0);
        C271918d c271918dA00 = C271918d.A00(101283);
        D32 d32 = (D32) AbstractC272018e.A05(82405);
        NLB nlb = (NLB) C272118f.A01(115349);
        FbUserSession fbUserSession = this.A00;
        nlb.A02(fbUserSession, ML0.INIT, ML2.BUYER_EDUCATION, new McomThreadIds(null, "", "", 0, "", null, ""), null, "bae_open_buyer_value_prop_bottom_sheet");
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A01;
        DUD dud = new DUD(this, nlb, 1);
        DUD dud2 = new DUD(this, nlb, 2);
        C24750yX.A0G(migColorScheme, 1);
        Context context = c41681s6.A0C;
        Resources resources = context.getResources();
        String strA0k = AbstractC93744aC.A0k(resources, 2132023468);
        String strA0t = AbstractC165617oR.A0t(resources, strA0k, "02-008-8820", 2132035114);
        C24750yX.A0C(strA0t);
        int iA08 = AbstractC18130li.A08(strA0t, strA0k, 0, false);
        int iA082 = AbstractC18130li.A08(strA0t, "02-008-8820", 0, false);
        int iAjM = migColorScheme.AjM();
        SpannableString spannableString = new SpannableString(strA0t);
        C273418w.A0G(d32.A01);
        Uri uri = D32.A02;
        if (uri == null) {
            throw C18N.A0j();
        }
        CE3 ce3 = new CE3(dud, iAjM, false);
        ce3.A00 = context;
        ce3.A02 = C273318u.A00(101283);
        ce3.A01 = uri;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        spannableString.setSpan(ce3, iA08, strA0k.length() + iA08, 33);
        AbstractC272018e.A0F((C4MP) C273418w.A0D(d32.A00));
        try {
            CE2 ce2 = new CE2(dud2, iAjM, false);
            ce2.A00 = "+66-02-008-8820";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            spannableString.setSpan(ce2, iA082, "02-008-8820".length() + iA082, 33);
            C03R[] c03rArrA1b = AbstractC93754aD.A1b(C2Y9.A00(C53582a8.class), new C53582a8(ConstantsKt.CAMERA_ID_FRONT));
            BYP bypA05 = C25469Bx7.A05(c41681s6);
            C29Y c29y = C29X.A02;
            EnumC45451zD enumC45451zD = EnumC45451zD.A03;
            C29X c29xA0K = AbstractC22363AkO.A0K(null, enumC45451zD, 0);
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C29X c29xA0J = AbstractC22363AkO.A0J(null, enumC45451zD, 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            BYQ byqA05 = C25418BwI.A05(c41681s63);
            C25418BwI c25418BwI = byqA05.A01;
            c25418BwI.A00 = fbUserSession;
            BitSet bitSet = byqA05.A02;
            bitSet.set(1);
            c25418BwI.A02 = migColorScheme;
            bitSet.set(0);
            C41731sB c41731sB = ((AbstractC88894Cm) byqA05).A02;
            c25418BwI.A04 = c41731sB.A0C(2132035111);
            byqA05.A01.A03 = c41731sB.A0C(2132035110);
            C25418BwI c25418BwI2 = byqA05.A01;
            c25418BwI2.A05 = true;
            c25418BwI2.A01 = EnumC34131dQ.A52;
            c25418BwI2.A06 = true;
            AbstractC88894Cm.A05(byqA05.A02, byqA05.A03, 2);
            byqA05.A0D();
            c2h4A0V2.A00(byqA05.A01);
            BYQ byqA052 = C25418BwI.A05(c41681s63);
            C25418BwI c25418BwI3 = byqA052.A01;
            c25418BwI3.A00 = fbUserSession;
            BitSet bitSet2 = byqA052.A02;
            bitSet2.set(1);
            c25418BwI3.A02 = migColorScheme;
            bitSet2.set(0);
            C41731sB c41731sB2 = ((AbstractC88894Cm) byqA052).A02;
            c25418BwI3.A04 = c41731sB2.A0C(2132035113);
            byqA052.A01.A03 = c41731sB2.A0C(2132035112);
            C25418BwI c25418BwI4 = byqA052.A01;
            c25418BwI4.A05 = true;
            c25418BwI4.A01 = EnumC34131dQ.A2S;
            c25418BwI4.A06 = true;
            AbstractC88894Cm.A05(byqA052.A02, byqA052.A03, 2);
            byqA052.A0D();
            c2h4A0V2.A00(byqA052.A01);
            BYQ byqA053 = C25418BwI.A05(c41681s63);
            C25418BwI c25418BwI5 = byqA053.A01;
            c25418BwI5.A00 = fbUserSession;
            BitSet bitSet3 = byqA053.A02;
            bitSet3.set(1);
            c25418BwI5.A02 = migColorScheme;
            bitSet3.set(0);
            c25418BwI5.A04 = AbstractC22352AkD.A0p(byqA053, 2132035115);
            C25418BwI c25418BwI6 = byqA053.A01;
            c25418BwI6.A03 = spannableString;
            c25418BwI6.A05 = true;
            c25418BwI6.A01 = EnumC34131dQ.A5X;
            c25418BwI6.A06 = true;
            AbstractC88894Cm.A05(byqA053.A02, byqA053.A03, 2);
            byqA053.A0D();
            AbstractC165627oS.A1I(byqA053.A01, c41681s62, c2h4A0V2, c2h4A0V, c29xA0J);
            Object obj = c271918dA00.get();
            C22935Au7 c22935Au7A05 = C22936Au8.A05(c41681s62);
            c22935Au7A05.A2P(2132024630);
            c22935Au7A05.A2L("");
            c22935Au7A05.A2Q(migColorScheme);
            c22935Au7A05.A01.A01 = new DSB(3, nlb, fbUserSession, obj, c2h4A0V);
            C26T c26tA0Y = AbstractC165607oQ.A0Y(c22935Au7A05.A2N(), c41681s6, c2h4A0V, c29xA0K);
            bypA05.A01.A00 = c26tA0Y.makeShallowCopy();
            BitSet bitSet4 = bypA05.A02;
            bitSet4.set(0);
            bypA05.A01.A01 = migColorScheme;
            bitSet4.set(1);
            AbstractC88894Cm.A05(bitSet4, bypA05.A03, 2);
            bypA05.A0D();
            C25469Bx7 c25469Bx7 = bypA05.A01;
            C24750yX.A0C(c25469Bx7);
            return AbstractC22352AkD.A0V(c25469Bx7, null, c03rArrA1b);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
