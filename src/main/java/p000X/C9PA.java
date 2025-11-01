package p000X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01892;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.common.collect.ImmutableList;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.9PA */
/* loaded from: classes5.dex */
public final class C9PA extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22207Ahi A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C206569qw A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C206599qz A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22056Aes A05;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A07;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Set A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Function1 A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    public C9PA() {
        super("ReactionsPickerCollectionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        BottomSheetBehavior bottomSheetBehavior;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -143478346:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                CYO cyo = ((C27062CoD) obj).A00;
                C9PA c9pa = (C9PA) c4aq;
                FbUserSession fbUserSession = c9pa.A01;
                InterfaceC22207Ahi interfaceC22207Ahi = c9pa.A02;
                Function1 function1 = c9pa.A09;
                InterfaceC22056Aes interfaceC22056Aes = c9pa.A05;
                Set set = c9pa.A08;
                boolean z = c9pa.A0C;
                ImmutableList immutableList = c9pa.A06;
                C206599qz c206599qz = c9pa.A04;
                boolean z2 = c9pa.A0B;
                C24750yX.A0G(c41681s6, 0);
                C18Q.A0J(1, fbUserSession, interfaceC22207Ahi, function1, interfaceC22056Aes);
                C18O.A1P(set, 5, immutableList);
                C24750yX.A0G(cyo, 10);
                int i = (int) (Resources.getSystem().getDisplayMetrics().heightPixels * 0.85d);
                new C44101wk(c41681s6);
                C197129Qf c197129Qf = new C197129Qf();
                c197129Qf.A01 = fbUserSession;
                c197129Qf.A00 = cyo.A01;
                c197129Qf.A02 = interfaceC22207Ahi;
                c197129Qf.A07 = function1;
                c197129Qf.A04 = interfaceC22056Aes;
                c197129Qf.A06 = set;
                c197129Qf.A08 = z;
                c197129Qf.A03 = c206599qz;
                c197129Qf.A05 = immutableList;
                return new C24962BoF(c197129Qf, i, cyo.A02, z2);
            case 378110312:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                String str = ((C27484Cvt) obj).A01;
                C206569qw c206569qw = ((C9PA) c4aq2).A03;
                C18P.A1I(c206569qw, str);
                A2C a2c = c206569qw.A00;
                a2c.A0W = true;
                LithoView lithoView = a2c.A04;
                if (lithoView == null) {
                    C24750yX.A0O("customEmojiPickerView");
                    throw C0RU.createAndThrow();
                }
                String strA0r = AbstractC93744aC.A0r(str);
                if (strA0r == null) {
                    strA0r = "";
                }
                A2C.A00(lithoView, a2c, strA0r, false);
                return null;
            case 1017201426:
                C4AQ c4aq3 = c89744Gn.A00.A01;
                boolean z3 = ((C123565ri) obj).A01;
                C206569qw c206569qw2 = ((C9PA) c4aq3).A03;
                C24750yX.A0G(c206569qw2, 1);
                if (z3 && (bottomSheetBehavior = c206569qw2.A00.A0J) != null) {
                    bottomSheetBehavior.A0B(3);
                    return null;
                }
                break;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A01;
        Drawable drawable = this.A00;
        boolean z = this.A0A;
        Integer num = this.A07;
        String strA0O = c41681s6.A0O();
        InterfaceC22207Ahi interfaceC22207Ahi = this.A02;
        C9h0 c9h0 = new C9h0();
        c9h0.A01 = strA0O;
        c9h0.A00 = interfaceC22207Ahi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable c99t = (Drawable) c41681s6.A0N(c9h0, strA0O, 0);
        if (c99t == null) {
            InterfaceC22207Ahi interfaceC22207Ahi2 = this.A02;
            C24750yX.A0G(interfaceC22207Ahi2, 1);
            Context contextA00 = C41681s6.A00(c41681s6);
            c99t = new C99T(contextA00, 30.0f, interfaceC22207Ahi2.BCm(contextA00));
            c41681s6.A0U(c9h0, c99t, strA0O, 0);
        }
        String strA0O2 = c41681s6.A0O();
        C201299gq c201299gq = new C201299gq();
        c201299gq.A00 = strA0O2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ColorStateList colorStateList = (ColorStateList) c41681s6.A0N(c201299gq, strA0O2, 1);
        if (colorStateList == null) {
            colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_enabled}}, new int[]{-3355444});
            c41681s6.A0U(c201299gq, colorStateList, strA0O2, 1);
        }
        String strA0O3 = c41681s6.A0O();
        InterfaceC22207Ahi interfaceC22207Ahi3 = this.A02;
        C9h1 c9h1 = new C9h1();
        c9h1.A01 = strA0O3;
        c9h1.A00 = interfaceC22207Ahi3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ColorStateList colorStateList2 = (ColorStateList) c41681s6.A0N(c9h1, strA0O3, 2);
        if (colorStateList2 == null) {
            InterfaceC22207Ahi interfaceC22207Ahi4 = this.A02;
            C24750yX.A0G(interfaceC22207Ahi4, 1);
            colorStateList2 = new ColorStateList(new int[][]{new int[]{R.attr.state_enabled}}, new int[]{interfaceC22207Ahi4.Ale(C41681s6.A00(c41681s6))});
            c41681s6.A0U(c9h1, colorStateList2, strA0O3, 2);
        }
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(drawable, 2);
        C195309Jd c195309JdA05 = C196889Ph.A05(c41681s6);
        c195309JdA05.A2P(new C479929i());
        int iIntValue = num != null ? num.intValue() : 60;
        C196889Ph c196889Ph = c195309JdA05.A01;
        c196889Ph.A00 = iIntValue;
        c196889Ph.A02 = drawable;
        c195309JdA05.A02.set(2);
        c195309JdA05.A01.A07 = c41681s6.A0D(C9PA.class, "ReactionsPickerCollectionComponent", -143478346);
        c195309JdA05.A2Q(new C479929i());
        c195309JdA05.A01.A05 = new C479929i().makeShallowCopy();
        c195309JdA05.A02.set(1);
        C196889Ph c196889PhA2N = c195309JdA05.A2N();
        C24750yX.A0C(c196889PhA2N);
        if (!z) {
            return c196889PhA2N;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(anonymousClass273A01, AbstractC165637oT.A0K(C61682qx.A00(null, C0RG.A06, 0, AbstractC165617oR.A06()), AbstractC165607oQ.A0s(C0RG.A1O, 0, AbstractC165627oS.A0F()), 0, AbstractC165617oR.A04()));
        BZI bziA06 = C25497BxZ.A06(c41681s6);
        bziA06.A2P(fbUserSession);
        C25497BxZ c25497BxZ = bziA06.A01;
        c25497BxZ.A06 = c99t;
        c25497BxZ.A00 = C01892.fb_ic_cross_circle_filled_16;
        C89744Gn c89744GnA0E = c41681s6.A0E(C9PA.class, "ReactionsPickerCollectionComponent", 1017201426);
        C25497BxZ c25497BxZ2 = bziA06.A01;
        c25497BxZ2.A0A = c89744GnA0E;
        c25497BxZ2.A04 = colorStateList;
        bziA06.A2Q(new C78673l8(null, EnumC78663l7.A0m, C0RG.A0C, C0RG.A0R));
        bziA06.A01.A0J = false;
        C89744Gn c89744GnA07 = c41681s6.A07(C9PA.class, "ReactionsPickerCollectionComponent");
        C25497BxZ c25497BxZ3 = bziA06.A01;
        c25497BxZ3.A0B = c89744GnA07;
        c25497BxZ3.A05 = colorStateList2;
        c25497BxZ3.A02 = 2132032702;
        anonymousClass273A01.A2P(bziA06.A2N());
        c26uA01.A2O(anonymousClass273A01);
        return AbstractC165607oQ.A0X(c26uA01, c196889PhA2N);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A09, Boolean.valueOf(this.A0A), this.A01, this.A07, this.A04, this.A00, this.A05, this.A06, this.A03, this.A08, Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0C)};
    }
}
