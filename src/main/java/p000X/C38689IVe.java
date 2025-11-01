package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IVe */
/* loaded from: classes8.dex */
public final class C38689IVe extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ThreadKey A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C41185JdZ A02;

    public C38689IVe() {
        super("AirbenderStickerKeyboardTabNuxComponent");
    }

    public static C38353IIc A05(C41681s6 c41681s6) {
        C38689IVe c38689IVe = new C38689IVe();
        C38353IIc c38353IIc = new C38353IIc(c38689IVe, c41681s6, 0, 0);
        c38353IIc.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c38353IIc.A02 = bitSetA1D;
        c38353IIc.A01 = c38689IVe;
        c38353IIc.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38353IIc;
    }

    public static final void A06(C41681s6 c41681s6, @Prop FbUserSession fbUserSession, @Prop(optional = true) ThreadKey threadKey) {
        C24750yX.A0I(c41681s6, fbUserSession);
        C41961JsW c41961JsW = (C41961JsW) AbstractC272018e.A05(132830);
        Context contextA00 = C41681s6.A00(c41681s6);
        C42028Ju8 c42028Ju8 = (C42028Ju8) C28231Dh.A01(contextA00, 115562);
        ((C476427v) C272118f.A01(67668)).A03(new K5S());
        contextA00.getApplicationContext().getPackageName();
        String strA00 = AbstractC76793hO.A00(65);
        c42028Ju8.A02.A00 = C18O.A0e();
        c41961JsW.A03(contextA00, new JYF(C42028Ju8.A02(contextA00, c42028Ju8, threadKey, "messenger_sticker_nux", strA00)));
    }

    public static final void A07(C41681s6 c41681s6, String str, boolean z) {
        String str2;
        Context contextA00 = C41681s6.A00(c41681s6);
        C42028Ju8 c42028Ju8 = (C42028Ju8) C28231Dh.A01(contextA00, 115562);
        contextA00.getApplicationContext().getPackageName();
        String strA00 = AbstractC22351AkC.A00(169);
        C37683Huw c37683Huw = new C37683Huw();
        c37683Huw.A07(AbstractC22351AkC.A00(702), strA00);
        c37683Huw.A07("use_case", str);
        c37683Huw.A03("has_previous_avatar", false);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c42028Ju8.A05), "avatars_core_experience_instant_avatars_entry_point_submit");
        if (z) {
            C41600JkG c41600JkG = c42028Ju8.A02;
            str2 = c41600JkG.A00;
            if (str2 == null) {
                str2 = c41600JkG.A01;
            }
        } else {
            str2 = null;
        }
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7h(c37683Huw, "event_data");
            c62112rgA0A.A7f("avatar_session_id", str2);
            c62112rgA0A.A7f("product", "editor");
            c62112rgA0A.A5g("client_timestamp_ms", Double.valueOf(C273418w.A00(c42028Ju8.A04)));
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 946709759111584L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1932591986:
                LZK lzk = ((C38712IWb) AbstractC165617oR.A0K(c89744Gn.A00.A00)).A00;
                C24750yX.A0G(lzk, 1);
                ((AbstractC36448HTg) C272118f.A01(67689)).A08(lzk);
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case -750597020:
                C1GF c1gf = c89744Gn.A00;
                C38689IVe c38689IVe = (C38689IVe) c1gf.A01;
                A06(c1gf.A00, c38689IVe.A00, c38689IVe.A01);
                break;
            case 1803022739:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                LZK lzk2 = ((C38712IWb) AbstractC165617oR.A0K(c41681s6)).A00;
                C24750yX.A0G(lzk2, 1);
                AbstractC272018e.A05(132830);
                Context contextA00 = C41681s6.A00(c41681s6);
                contextA00.getApplicationContext().getPackageName();
                C41961JsW.A01(contextA00);
                ((AbstractC36448HTg) C272118f.A01(67689)).A09(lzk2);
                break;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IK3 ik3;
        C38712IWb c38712IWb = (C38712IWb) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        J47 j47 = c38712IWb.A01;
        C18P.A1I(fbUserSession, j47);
        float f = C18N.A1X(C1CO.A08(), 36320068816420834L) ? 0.0f : 12.0f;
        float f2 = C1CO.A0C(36320068816420834L) ? 0.0f : 14.0f;
        Integer num = C18N.A1X(C1CO.A08(), 36320068816945129L) ? C0RG.A00 : C1CO.A0C(36320068816420834L) ? C0RG.A01 : null;
        C26u c26uA0g = AbstractC36436HSr.A0g(c41681s6, 0);
        c26uA0g.A1l(c41681s6.A0C(C38689IVe.class, "AirbenderStickerKeyboardTabNuxComponent"));
        c26uA0g.A1f(c41681s6.A09(C38689IVe.class, "AirbenderStickerKeyboardTabNuxComponent"));
        c26uA0g.A15(C273418w.A0D(j47.A02) == C02P.A0Q ? AbstractC165627oS.A0o(j47.A01).BHB() : AbstractC36435HSq.A0H(j47.A00));
        c26uA0g.A2V();
        c26uA0g.A10(f);
        c26uA0g.A11(f2);
        c26uA0g.A0K();
        if (num != null) {
            C22688Apo c22688Apo = new C22688Apo(27, c41681s6, fbUserSession);
            C22688Apo c22688Apo2 = new C22688Apo(30, c41681s6, fbUserSession);
            C22688Apo c22688Apo3 = new C22688Apo(31, c41681s6, fbUserSession);
            C22688Apo c22688Apo4 = new C22688Apo(32, c41681s6, fbUserSession);
            Integer num2 = C0RG.A00;
            C24750yX.A0G(num2, 6);
            IQ0 iq0 = new IQ0();
            iq0.A00 = fbUserSession;
            iq0.A03 = c22688Apo;
            iq0.A06 = c22688Apo2;
            iq0.A05 = c22688Apo3;
            iq0.A04 = c22688Apo4;
            iq0.A02 = num2;
            iq0.A01 = num;
            ik3 = iq0;
        } else if (C18N.A1X(C1CO.A03(), 72339099080982592L)) {
            CallerContext callerContext = IPK.A04;
            C22688Apo c22688Apo5 = new C22688Apo(33, c41681s6, fbUserSession);
            C43473Kg2 c43473Kg2 = C43473Kg2.A00;
            c41681s6.A0C.getApplicationContext().getPackageName();
            C24750yX.A0G(c43473Kg2, 3);
            IPK ipk = new IPK();
            ipk.A00 = fbUserSession;
            ipk.A02 = c22688Apo5;
            ipk.A03 = c43473Kg2;
            ipk.A01 = "messenger_sticker_nux";
            ik3 = ipk;
        } else {
            C22688Apo c22688Apo6 = new C22688Apo(34, c41681s6, fbUserSession);
            IK3 ik32 = new IK3();
            ik32.A00 = c22688Apo6;
            ik3 = ik32;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0X(c26uA0g, ik3);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38712IWb();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38712IWb c38712IWb = (C38712IWb) abstractC64162vT;
        C41185JdZ c41185JdZ = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C271918d c271918dA00 = C271918d.A00(132834);
        C45208LZs c45208LZs = new C45208LZs(c41185JdZ, 3);
        c271918dA00.get();
        Context context = c41681s6.A0C;
        C24750yX.A0G(context, 1);
        J47 j47 = new J47();
        j47.A02 = AbstractC93734aB.A0c();
        j47.A01 = AbstractC22354AkF.A0U(context);
        j47.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38712IWb.A00 = c45208LZs;
        c38712IWb.A01 = j47;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
