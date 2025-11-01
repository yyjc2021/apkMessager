package p000X;

import android.content.res.TypedArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;

/* loaded from: classes8.dex */
public final class IUR extends AbstractC63432tz {
    public static final int A08 = EnumC41571rt.A1X.attr;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A04;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JS4 A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    public IUR() {
        super("SurveyCheckboxComponent");
        this.A00 = A08;
        this.A01 = C01882._name_removed__res_0x7f190017;
        this.A02 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C26T c26t;
        JS4 js4 = this.A06;
        boolean z = this.A07;
        C89744Gn c89744Gn = this.A05;
        C89744Gn c89744Gn2 = this.A04;
        int i = this.A01;
        int i2 = this.A00;
        int i3 = this.A02;
        boolean z2 = js4 instanceof C39073Ifj;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C94094an c94094anA05 = C94084am.A05(c41681s6);
        c94094anA05.A00.A09 = c94094anA05.A02.A00.getDrawable(C01892.abc_btn_check_to_on_mtrl_000);
        c94094anA05.A2P(EnumC41571rt.A1X.attr);
        c94094anA05.A0p(40.0f);
        c94094anA05.A0V(1.0f);
        c94094anA05.A0D();
        AnonymousClass271 anonymousClass271A0S = AbstractC22352AkD.A0S(c94094anA05.A00, anonymousClass273A01);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        C94094an c94094anA052 = C94084am.A05(c41681s6);
        c94094anA052.A00.A09 = c94094anA052.A02.A00.getDrawable(C01892.abc_btn_check_to_on_mtrl_015);
        c94094anA052.A2P(EnumC41571rt.A01.attr);
        c94094anA052.A0p(40.0f);
        c94094anA052.A0V(1.0f);
        c94094anA052.A0D();
        AnonymousClass271 anonymousClass271A0S2 = AbstractC22352AkD.A0S(c94094anA052.A00, anonymousClass273A012);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A013.A0L();
        anonymousClass273A013.A2S(EnumC49622Gn.SPACE_BETWEEN);
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A34(js4.A01);
        c2imA05.A2t(i);
        c2imA05.A2p(i2);
        c2imA05.A2u(i3);
        c2imA05.A1r(AnonymousClass277.LEFT);
        int i4 = C01882._name_removed__res_0x7f19002c;
        c2imA05.A1N(C01882._name_removed__res_0x7f19002c);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        if (!z2) {
            i4 = 0;
        }
        c2imA05.A21(anonymousClass277, i4);
        AbstractC36436HSr.A1Q(anonymousClass273A013, c2imA05);
        BZT bztA05 = C25405Bw5.A05(c41681s6);
        bztA05.A0L();
        bztA05.A00.A02 = z;
        bztA05.A2R(anonymousClass271A0S);
        bztA05.A2S(anonymousClass271A0S2);
        bztA05.A0G();
        anonymousClass273A013.A2P(bztA05.A2N());
        anonymousClass273A013.A1a(c89744Gn);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A013);
        if (z2) {
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            C37919I0p c37919I0pA00 = AbstractC40399JCq.A00(c41681s6);
            c37919I0pA00.A0V(1.0f);
            c37919I0pA00.A00 = EnumC40084Izy.A02;
            c37919I0pA00.A03 = c89744Gn2;
            c37919I0pA00.A02 = new C41627Jki(null, null, AnonymousClass001.A0t(), 1, Integer.MAX_VALUE, 1, false);
            AbstractC42040JuP.A0B(CallerContext.A08, c37919I0pA00, c26uA012);
            c26t = c26uA012.A00;
        } else {
            c26t = null;
        }
        return AbstractC165607oQ.A0X(c26uA01, c26t);
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        Integer numA0a = null;
        Integer numA0a2 = null;
        Integer numA0c = null;
        TypedArray typedArrayA03 = c41681s6.A03(0, AbstractC43441vY.A21);
        for (int i = 0; i < typedArrayA03.getIndexCount(); i++) {
            int index = typedArrayA03.getIndex(i);
            if (index == 16) {
                numA0a = AbstractC36440HSv.A0a(typedArrayA03, index, C01882._name_removed__res_0x7f190017);
            } else if (index == 15) {
                numA0a2 = AbstractC36440HSv.A0a(typedArrayA03, index, A08);
            } else if (index == 17) {
                numA0c = AbstractC36440HSv.A0c(typedArrayA03, index, 0);
            }
        }
        typedArrayA03.recycle();
        if (numA0a != null) {
            this.A01 = numA0a.intValue();
        }
        if (numA0a2 != null) {
            this.A00 = numA0a2.intValue();
        }
        if (numA0c != null) {
            this.A02 = numA0c.intValue();
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, Boolean.valueOf(this.A07), this.A04, this.A05, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A06};
    }
}
