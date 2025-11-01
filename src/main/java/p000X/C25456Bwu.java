package p000X;

import android.R;
import android.content.Context;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwu */
/* loaded from: classes6.dex */
public final class C25456Bwu extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC46575MGc A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;
    public static final MigColorScheme A08 = LightColorScheme.A00();
    public static final EnumC46575MGc A07 = EnumC46575MGc.PRIMARY;

    public C25456Bwu() {
        super("ButtonComponent");
        this.A03 = A08;
        this.A06 = true;
        this.A02 = A07;
    }

    public static BZL A05(C41681s6 c41681s6) {
        C25456Bwu c25456Bwu = new C25456Bwu();
        BZL bzl = new BZL(c25456Bwu, c41681s6, 0, 0);
        bzl.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        bzl.A02 = bitSetA1D;
        bzl.A01 = c25456Bwu;
        bzl.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzl;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C94094an c94094anA05;
        C24068BZp c24068BZpA06;
        C22824AsI c22824AsIA05;
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A03;
        EnumC46575MGc enumC46575MGc = this.A02;
        CharSequence upperCase = this.A04;
        int i = this.A00;
        CharSequence charSequence = this.A05;
        boolean z = this.A06;
        C1D3 c1d3 = (C1D3) C272118f.A01(16469);
        if (i > 0) {
            upperCase = C18O.A0f(c41681s6.A0C, charSequence, i).toUpperCase(c1d3.A04());
        }
        switch (enumC46575MGc.ordinal()) {
            case 0:
                c22824AsIA05 = C22825AsJ.A05(c41681s6);
                c22824AsIA05.A2R(migColorScheme);
                c22824AsIA05.A2T(upperCase);
                c22824AsIA05.A2P(C01892.ic_instagram);
                c22824AsIA05.A16(C01903.msgr_ig_gradient_rect_button_m4);
                c22824AsIA05.A2M(z);
                return c22824AsIA05.A2N();
            case 1:
                c22824AsIA05 = C22824AsI.A06(c41681s6, migColorScheme);
                c22824AsIA05.A2T(upperCase);
                c22824AsIA05.A2P(C01892.fb_ic_app_facebook_circle_filled_20);
                c22824AsIA05.A01.A00 = 2132344837;
                c22824AsIA05.A2M(z);
                return c22824AsIA05.A2N();
            case 2:
            default:
                c22824AsIA05 = C22824AsI.A06(c41681s6, migColorScheme);
                c22824AsIA05.A2T(upperCase);
                c22824AsIA05.A2M(z);
                return c22824AsIA05.A2N();
            case 3:
                c24068BZpA06 = C24068BZp.A06(fbUserSession, c41681s6);
                c24068BZpA06.A2R(migColorScheme);
                c24068BZpA06.A2T(upperCase);
                c24068BZpA06.A2M(z);
                return c24068BZpA06.A2N();
            case 4:
                Context context = c41681s6.A0C;
                RippleDrawable rippleDrawableA03 = AbstractC50172Iv.A03(C0CS.A00(context, 16.0f), -11809761, -13002470);
                c94094anA05 = C94084am.A05(c41681s6);
                c94094anA05.A00.A0G = upperCase;
                c94094anA05.A00.A08 = C2I4.A03.A00(context);
                c94094anA05.A2O(C2IH.A06.textSizeSp);
                c94094anA05.A1Q(rippleDrawableA03);
                int i2 = EnumC22631Aot.INVERSE_PRIMARY.colorInt;
                C94084am c94084am = c94094anA05.A00;
                c94084am.A00 = i2;
                c94084am.A0C = ImageView.ScaleType.FIT_CENTER;
                c94094anA05.A0i(100.0f);
                c94094anA05.A0a(48.0f);
                c94094anA05.A2M(z);
                AbstractC93744aC.A1D(c94094anA05, EnumC45451zD.A03);
                c94094anA05.A00.A03 = 1;
                c94094anA05.A0D();
                return c94094anA05.A00;
            case 5:
                C24058BZf c24058BZfA05 = C25454Bws.A05(c41681s6);
                c24058BZfA05.A2P(migColorScheme);
                c24058BZfA05.A2R(upperCase);
                c24058BZfA05.A2M(z);
                return c24058BZfA05.A2N();
            case 6:
                Context context2 = c41681s6.A0C;
                float fA00 = C0CS.A00(context2, 16.0f);
                C1282762f c1282762f = new C1282762f();
                c1282762f.A01(251658240);
                c1282762f.A00.put(R.attr.state_pressed, 520093696);
                RippleDrawable rippleDrawableA032 = AbstractC50172Iv.A03(fA00, 0, c1282762f.A00().getColorForState(AbstractC26698Ci6.A02, 0));
                c94094anA05 = C94084am.A05(c41681s6);
                c94094anA05.A00.A0G = upperCase;
                c94094anA05.A2M(z);
                c94094anA05.A00.A0B = Layout.Alignment.ALIGN_CENTER;
                c94094anA05.A2O(C2IH.A05.textSizeSp);
                c94094anA05.A00.A08 = C2I4.A03.A00(context2);
                c94094anA05.A1Q(rippleDrawableA032);
                c94094anA05.A00.A00 = c94094anA05.A02.A03(C01872._name_removed__res_0x7f1802a5);
                EnumC45451zD enumC45451zD = EnumC45451zD.A05;
                AbstractC93744aC.A1D(c94094anA05, enumC45451zD);
                AbstractC165617oR.A1C(c94094anA05, enumC45451zD);
                c94094anA05.A0D();
                return c94094anA05.A00;
            case 7:
                RippleDrawable rippleDrawableA033 = AbstractC50172Iv.A03(C0CS.A00(c41681s6.A0C, 16.0f), -11809761, -13002470);
                c22824AsIA05 = C22824AsI.A06(c41681s6, migColorScheme);
                c22824AsIA05.A2T(upperCase);
                c22824AsIA05.A2P(C01892.fb_ic_app_facebook_circle_filled_20);
                C22825AsJ c22825AsJ = c22824AsIA05.A01;
                c22825AsJ.A01 = 20;
                c22825AsJ.A00 = 2132344837;
                c22824AsIA05.A1Q(rippleDrawableA033);
                c22824AsIA05.A2M(z);
                return c22824AsIA05.A2N();
            case 8:
                c24068BZpA06 = C24068BZp.A06(fbUserSession, c41681s6);
                c24068BZpA06.A2R(migColorScheme);
                c24068BZpA06.A2T(upperCase);
                c24068BZpA06.A01.A02 = ((AbstractC88894Cm) c24068BZpA06).A02.A00.getDrawable(C01892.fb_ic_app_facebook_circle_filled_20);
                C25458Bww c25458Bww = c24068BZpA06.A01;
                c25458Bww.A01 = 20;
                c25458Bww.A00 = 2132344837;
                c24068BZpA06.A2M(z);
                return c24068BZpA06.A2N();
        }
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, Boolean.valueOf(this.A06), this.A02, this.A04, Integer.valueOf(this.A00), this.A05};
    }
}
