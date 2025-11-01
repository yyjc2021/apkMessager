package p000X;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$style.C01942;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes8.dex */
public final class IUF extends AbstractC63432tz {
    public static final StyleSpan A0D = new StyleSpan(0);
    public static final CallerContext A0E = CallerContext.A0B("FigCardHeaderComponentSpec");

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Uri A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Uri A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A07;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    public IUF() {
        super("FigCardHeaderComponent");
        this.A00 = 0;
        this.A0B = true;
        this.A0C = true;
        this.A02 = -15173646;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        SpannableString spannableStringValueOf;
        float f;
        C1GB c1gbA2N;
        IG4 ig4A05;
        FbUserSession fbUserSession = this.A07;
        CharSequence charSequence = this.A0A;
        Drawable drawable = this.A04;
        int iA03 = this.A02;
        int i = this.A01;
        int i2 = this.A00;
        Drawable drawable2 = this.A03;
        Uri uri = this.A05;
        boolean z = this.A0C;
        boolean z2 = this.A0B;
        C89744Gn c89744Gn = this.A08;
        C1GB c1gbA0T = null;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(charSequence, 2);
        AbstractC272018e.A05(147629);
        AbstractC272018e.A05(67704);
        if (iA03 == -15173646) {
            iA03 = AbstractC22353AkE.A03(c41681s6.A0C, EnumC41571rt.A01);
        }
        Context context = c41681s6.A0C;
        C41611rx c41611rx = C41601rw.A02;
        int iA01 = c41611rx.A01(context);
        int length = charSequence.length();
        if (i > 0) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append((Object) charSequence);
            sbA0k.append(" \u2022 ");
            spannableStringValueOf = AbstractC36435HSq.A0d(AbstractC93734aB.A1A(sbA0k, i));
        } else {
            spannableStringValueOf = SpannableString.valueOf(charSequence);
            C24750yX.A0C(spannableStringValueOf);
        }
        C24750yX.A0C(context);
        Integer num = C0RG.A0C;
        Integer num2 = C0RG.A00;
        Typeface typefaceA00 = C43911wQ.A00(context, null, num2, num);
        C37197HkF c37197HkF = new C37197HkF("sans-serif");
        c37197HkF.A00 = typefaceA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        spannableStringValueOf.setSpan(c37197HkF, 0, length, 33);
        int i3 = length + 1;
        int length2 = spannableStringValueOf.length();
        if (i3 < length2) {
            spannableStringValueOf.setSpan(new ForegroundColorSpan(c41611rx.A03(context, EnumC41571rt.A2G)), i3, length2, 33);
            spannableStringValueOf.setSpan(A0D, i3, length2, 33);
            Typeface typefaceA002 = C43911wQ.A00(context, null, num2, C0RG.A01);
            C37197HkF c37197HkF2 = new C37197HkF("sans-serif");
            c37197HkF2.A00 = typefaceA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            spannableStringValueOf.setSpan(c37197HkF2, i3, length2, 33);
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0Z(0.0f);
        anonymousClass273A01.A2Q(C28u.FLEX_START);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A1t(AnonymousClass277.START, 12.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
        anonymousClass273A01.A1t(anonymousClass277, i2 > 0 ? 0 : 12);
        anonymousClass273A01.A0g(40.0f);
        anonymousClass273A01.A14(R.attr._name_removed__res_0x7f040534);
        if (drawable != null) {
            f = 8.0f;
            C24750yX.A0G(A0E, 2);
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2T(drawable);
            c2ggA05.A2P(iA01);
            c2ggA05.A00.A03 = null;
            c2ggA05.A0Z(0.0f);
            AbstractC22356AkH.A1C(c2ggA05);
            c2ggA05.A0z(4.0f);
            c2ggA05.A1s(anonymousClass277, 8.0f);
            C45811zp c45811zp = C45801zo.A03;
            ColorFilter colorFilterA00 = C45811zp.A00(iA03);
            ShapeDrawable shapeDrawableA0G = AbstractC22358AkJ.A0G();
            shapeDrawableA0G.setColorFilter(colorFilterA00);
            c2ggA05.A1Q(shapeDrawableA0G);
            anonymousClass273A01.A2O(c2ggA05);
        } else {
            f = 8.0f;
        }
        if (i2 == zA0Q || i2 != 4) {
            c1gbA2N = null;
        } else {
            int iA032 = c41611rx.A03(context, EnumC41571rt.A1x);
            CallerContext callerContext = A0E;
            C24750yX.A0G(callerContext, 2);
            if (drawable2 != null) {
                C2GG c2ggA052 = C2GF.A05(c41681s6);
                c2ggA052.A2T(drawable2);
                c2ggA052.A2P(iA032);
                c2ggA052.A00.A03 = null;
                ig4A05 = c2ggA052;
            } else if (uri != null) {
                C53E c53eA06 = C53C.A06(c41681s6);
                C53G c53gA0E = AbstractC165607oQ.A0E();
                C45811zp c45811zp2 = C45801zo.A03;
                c53gA0E.A05 = C45811zp.A00(iA032);
                AbstractC165617oR.A18(c53eA06, c53gA0E);
                c53eA06.A2T(callerContext);
                c53eA06.A2P(uri);
                ig4A05 = c53eA06;
            } else {
                ig4A05 = C38644ITk.A05(c41681s6);
            }
            ig4A05.A0Z(0.0f);
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.ALL;
            ig4A05.A1x(anonymousClass2772, 4.0f);
            ig4A05.A1t(anonymousClass2772, 10.0f);
            ig4A05.A1s(AnonymousClass277.RIGHT, 2.0f);
            ig4A05.A1a(c89744Gn);
            AbstractC165607oQ.A1M(ig4A05);
            ig4A05.A2L(null);
            ig4A05.A1R(((AbstractC88894Cm) ig4A05).A01.A0C.getDrawable(C01903.fig_round_foreground_selector));
            c1gbA2N = ig4A05.A2N();
        }
        anonymousClass273A01.A2H(zA0Q);
        C2IM c2imA05 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f046a);
        c2imA05.A36(false);
        c2imA05.A34(spannableStringValueOf);
        c2imA05.A2l(2);
        c2imA05.A39(false);
        c2imA05.A2R();
        c2imA05.A0Y(1.0f);
        c2imA05.A0Z(1.0f);
        c2imA05.A0v(f);
        c2imA05.A1s(anonymousClass277, 2.0f);
        anonymousClass273A01.A2O(c2imA05);
        anonymousClass273A01.A2P(c1gbA2N);
        C1GB c1gbA0T2 = null;
        if (z) {
            C37912I0f c37912I0f = new C37912I0f(c41681s6);
            c37912I0f.AUx(0.0f);
            c37912I0f.A0j(C2GD.ABSOLUTE);
            c37912I0f.A0f(AnonymousClass277.TOP, 0.0f);
            c37912I0f.A0f(AnonymousClass277.LEFT, 0.0f);
            c37912I0f.A0f(AnonymousClass277.RIGHT, 0.0f);
            c1gbA0T = c37912I0f.A0T(A0E);
        }
        anonymousClass273A01.A2P(c1gbA0T);
        if (z2) {
            C37912I0f c37912I0f2 = new C37912I0f(c41681s6);
            c37912I0f2.AUx(0.0f);
            c37912I0f2.A0j(C2GD.ABSOLUTE);
            c37912I0f2.A0f(AnonymousClass277.BOTTOM, 0.0f);
            c37912I0f2.A0f(AnonymousClass277.LEFT, 0.0f);
            c37912I0f2.A0f(AnonymousClass277.RIGHT, 0.0f);
            c1gbA0T2 = c37912I0f2.A0T(A0E);
        }
        anonymousClass273A01.A2P(c1gbA0T2);
        C1GB c1gbA2N2 = anonymousClass273A01.A2N();
        C24750yX.A0C(c1gbA2N2);
        return c1gbA2N2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, null, this.A03, this.A09, Integer.valueOf(this.A00), this.A05, Integer.valueOf(this.A01), this.A07, Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0C), this.A04, AbstractC22354AkF.A0r(), Integer.valueOf(this.A02), this.A06, this.A0A};
    }
}
