package p000X;

import android.app.Dialog;
import android.content.res.TypedArray;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;

/* loaded from: classes8.dex */
public final class IUW extends AbstractC63432tz {
    public static final int A09;
    public static final int A0A;
    public static final int A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Dialog A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JYO A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    static {
        int i = EnumC41571rt.A07.attr;
        A0B = i;
        A09 = EnumC41571rt.A01.attr;
        A0A = i;
    }

    public IUW() {
        super("SurveyHeaderComponent");
        this.A00 = A09;
        this.A01 = A0A;
        this.A02 = C01892.fb_ic_app_facebook_circle_filled_20;
        this.A03 = A0B;
        this.A04 = 2132031379;
        this.A05 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        } else if (i == 842544598) {
            Object[] objArr = c89744Gn.A03;
            JYO jyo = (JYO) AbstractC36435HSq.A1I(objArr);
            Dialog dialog = (Dialog) objArr[1];
            try {
                try {
                    jyo.A00(EnumC39887IwW.CLICK_CROSS_OUT);
                } catch (C79303mM e) {
                    C18960nH.A0M("Survey Remix: ", "%s: Cancelling the survey violated the state machine. PLEASE FIX.", e, "Survey Remix: ");
                }
                return null;
            } finally {
                dialog.dismiss();
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2GF c2gfA0E;
        JYO jyo = this.A07;
        Dialog dialog = this.A06;
        boolean z = this.A08;
        int i = this.A04;
        int i2 = this.A03;
        int i3 = this.A05;
        int i4 = this.A00;
        int i5 = this.A02;
        int i6 = this.A01;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0L();
        anonymousClass273A01.A14(i4);
        anonymousClass273A01.A2S(EnumC49622Gn.SPACE_BETWEEN);
        anonymousClass273A01.A2R(C28u.FLEX_START);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A2S(EnumC49622Gn.FLEX_START);
        anonymousClass273A012.A2U();
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2S(i5);
        c2ggA05.A2Q(i6);
        c2ggA05.A0a(24.0f);
        c2ggA05.A0p(24.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c2ggA05.A1s(anonymousClass277, 12.0f);
        anonymousClass273A012.A2P(AbstractC22352AkD.A0E(c2ggA05));
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A2r(i);
        c2imA05.A2p(i2);
        c2imA05.A2t(C01882._name_removed__res_0x7f190017);
        c2imA05.A2u(i3);
        AbstractC36436HSr.A1Q(anonymousClass273A012, c2imA05);
        anonymousClass273A01.A2P(anonymousClass273A012.A00);
        if (z) {
            C2GG c2ggA052 = C2GF.A05(c41681s6);
            c2ggA052.A2S(C01892.fb_ic_cross_outline_24);
            c2ggA052.A0a(16.0f);
            c2ggA052.A0p(16.0f);
            c2ggA052.A1s(anonymousClass277, 12.0f);
            c2ggA052.A1a(c41681s6.A0G(IUW.class, "SurveyHeaderComponent", new Object[]{jyo, dialog}, 842544598));
            c2ggA052.A17(2132031367);
            c2gfA0E = AbstractC22352AkD.A0E(c2ggA052);
        } else {
            c2gfA0E = null;
        }
        return AbstractC22352AkD.A0S(c2gfA0E, anonymousClass273A01);
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        Integer numA0a = null;
        Integer numA0a2 = null;
        Integer numA0c = null;
        Integer numA0a3 = null;
        Integer numA0a4 = null;
        Integer numA0a5 = null;
        TypedArray typedArrayA03 = c41681s6.A03(0, AbstractC43441vY.A21);
        for (int i = 0; i < typedArrayA03.getIndexCount(); i++) {
            int index = typedArrayA03.getIndex(i);
            if (index == 3) {
                numA0a = AbstractC36440HSv.A0a(typedArrayA03, index, 2132031379);
            } else if (index == 0) {
                numA0a2 = AbstractC36440HSv.A0a(typedArrayA03, index, A0B);
            } else if (index == 4) {
                numA0c = AbstractC36440HSv.A0c(typedArrayA03, index, 0);
            } else if (index == 1) {
                numA0a3 = AbstractC36440HSv.A0a(typedArrayA03, index, A09);
            } else if (index == 14) {
                numA0a4 = AbstractC36440HSv.A0a(typedArrayA03, index, C01892.fb_ic_app_facebook_circle_filled_20);
            } else if (index == 2) {
                numA0a5 = AbstractC36440HSv.A0a(typedArrayA03, index, A0A);
            }
        }
        typedArrayA03.recycle();
        if (numA0a != null) {
            this.A04 = numA0a.intValue();
        }
        if (numA0a2 != null) {
            this.A03 = numA0a2.intValue();
        }
        if (numA0c != null) {
            this.A05 = numA0c.intValue();
        }
        if (numA0a3 != null) {
            this.A00 = numA0a3.intValue();
        }
        if (numA0a4 != null) {
            this.A02 = numA0a4.intValue();
        }
        if (numA0a5 != null) {
            this.A01 = numA0a5.intValue();
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A06, Boolean.valueOf(this.A08), Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), Integer.valueOf(this.A04), Integer.valueOf(this.A05), this.A07};
    }
}
