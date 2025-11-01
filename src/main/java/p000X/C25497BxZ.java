package p000X;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import java.util.BitSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxZ */
/* loaded from: classes6.dex */
public final class C25497BxZ extends AbstractC63432tz {
    public static final EnumC39872IwH A0L = EnumC39872IwH.A03;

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

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A07;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A08;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A09;
    public C89744Gn A0A;
    public C89744Gn A0B;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C57162hE A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC39872IwH A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0F;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0I;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0J;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0K;

    public C25497BxZ() {
        super("ContentSearchBoxComponent");
        this.A0E = A0L;
        this.A01 = C01882._name_removed__res_0x7f19001b;
        this.A0I = true;
        this.A0J = true;
        this.A02 = 2132020800;
        this.A03 = C01882._name_removed__res_0x7f190031;
    }

    private C57162hE A05(C41681s6 c41681s6) {
        String strA0O = c41681s6.A0O();
        C57162hE c57162hE = this.A0D;
        CYJ cyj = new CYJ();
        cyj.A01 = strA0O;
        cyj.A00 = c57162hE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C57162hE c57162hEA0Q = (C57162hE) c41681s6.A0N(cyj, strA0O, 0);
        if (c57162hEA0Q == null) {
            c57162hEA0Q = this.A0D;
            if (c57162hEA0Q == null) {
                c57162hEA0Q = AbstractC22352AkD.A0Q();
            }
            c41681s6.A0U(cyj, c57162hEA0Q, strA0O, 0);
        }
        return c57162hEA0Q;
    }

    public static BZI A06(C41681s6 c41681s6) {
        C25497BxZ c25497BxZ = new C25497BxZ();
        BZI bzi = new BZI(c25497BxZ, c41681s6, 0, 0);
        bzi.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        bzi.A02 = bitSetA1D;
        bzi.A01 = c25497BxZ;
        bzi.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzi;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0089  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        C89744Gn c89744Gn3;
        C4b5 c4b5;
        C89744Gn c89744Gn4;
        switch (c89744Gn.A01) {
            case -1974694341:
                C123565ri c123565ri = (C123565ri) obj;
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                View view = c123565ri.A00;
                boolean z = c123565ri.A01;
                C1GB c1gb = c41681s6.A02;
                if (c1gb != null && (c89744Gn4 = ((C25497BxZ) c1gb).A0A) != null) {
                    C123565ri c123565ri2 = new C123565ri();
                    c123565ri2.A00 = view;
                    c123565ri2.A01 = z;
                    c4b5 = c123565ri2;
                    c89744Gn3 = c89744Gn4;
                    break;
                }
                return null;
            case -1718545249:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s62 = c1gf.A00;
                C25497BxZ c25497BxZ = (C25497BxZ) c4aq;
                C25584Byy c25584Byy = (C25584Byy) AbstractC165617oR.A0K(c41681s62);
                String str = c25497BxZ.A0F;
                AtomicBoolean atomicBoolean = c25584Byy.A03;
                C57162hE c57162hEA05 = c25497BxZ.A05(c41681s62);
                if (atomicBoolean.getAndSet(false)) {
                    C169037vG.A0A(c41681s62, c57162hEA05);
                }
                if (!TextUtils.isEmpty(str) && Objects.equal(C169037vG.A08(c41681s62, c57162hEA05), str)) {
                    int length = str.length();
                    C169037vG.A0B(c41681s62, c57162hEA05, length, length);
                    return null;
                }
                return null;
            case -1700087366:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s63 = c1gf2.A00;
                C169037vG.A0D(c41681s63, ((C25497BxZ) c4aq2).A05(c41681s63), "");
                return null;
            case -1351902487:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C41681s6 c41681s64 = c1gf3.A00;
                C25497BxZ c25497BxZ2 = (C25497BxZ) c4aq3;
                C89744Gn c89744Gn5 = c25497BxZ2.A0C;
                boolean z2 = c25497BxZ2.A0I;
                C57162hE c57162hEA052 = c25497BxZ2.A05(c41681s64);
                if (c89744Gn5 != null && !z2) {
                    c4b5 = new C4b5();
                    c89744Gn3 = c89744Gn5;
                    break;
                } else {
                    C169037vG.A0A(c41681s64, c57162hEA052);
                    return null;
                }
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 378110312:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                C1GF c1gf4 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf4.A01;
                C41681s6 c41681s65 = c1gf4.A00;
                EditText editText = c27484Cvt.A00;
                String str2 = c27484Cvt.A01;
                C25584Byy c25584Byy2 = (C25584Byy) AbstractC165617oR.A0K(c41681s65);
                int i = ((C25497BxZ) c4aq4).A00;
                boolean z3 = c25584Byy2.A04;
                C1GB c1gb2 = c41681s65.A02;
                if (c1gb2 != null && (c89744Gn2 = ((C25497BxZ) c1gb2).A0B) != null) {
                    if (!Platform.stringIsNullOrEmpty(str2)) {
                        boolean z4 = i != 0;
                        if (z3 != z4) {
                            c41681s65.A0S(AbstractC22360AkL.A0S(Boolean.valueOf(z4)), "updateState:ContentSearchBoxComponent.onUpdateClearIconVisibility");
                        }
                        C27484Cvt c27484Cvt2 = new C27484Cvt();
                        c27484Cvt2.A00 = editText;
                        c27484Cvt2.A01 = str2;
                        c4b5 = c27484Cvt2;
                        c89744Gn3 = c89744Gn2;
                        break;
                    }
                }
                return null;
            case 1803022739:
                Object obj2 = ((C2KF) obj).A00;
                if (obj2 instanceof View) {
                    AbstractC49542Gf.A03((View) obj2);
                    return null;
                }
                return null;
            default:
                return null;
        }
        c89744Gn3.A00(c4b5);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C38519IOm c38519IOm;
        C25584Byy c25584Byy = (C25584Byy) AbstractC165617oR.A0K(c41681s6);
        int i = this.A00;
        int i2 = this.A02;
        int i3 = this.A01;
        int i4 = this.A03;
        C1GB c1gb = this.A08;
        C1GB c1gb2 = this.A09;
        Drawable drawable = this.A06;
        boolean z = this.A0I;
        boolean z2 = this.A0H;
        boolean z3 = this.A0K;
        List list = this.A0G;
        EnumC39872IwH enumC39872IwH = this.A0E;
        String str = c25584Byy.A02;
        boolean z4 = c25584Byy.A04;
        ColorStateList colorStateList = c25584Byy.A00;
        ColorStateList colorStateList2 = c25584Byy.A01;
        C57162hE c57162hEA05 = A05(c41681s6);
        C2GF c2gfA0E = null;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A1Q(drawable);
        anonymousClass273A01.A21(AnonymousClass277.HORIZONTAL, i3);
        anonymousClass273A01.A0T();
        anonymousClass273A01.A2P(c1gb);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0T();
        anonymousClass273A012.A2U();
        if (z3 && list != null && TextUtils.isEmpty(C169037vG.A08(c41681s6, c57162hEA05))) {
            C24750yX.A0G(enumC39872IwH, 3);
            c38519IOm = new C38519IOm();
            c38519IOm.A02 = list;
            c38519IOm.A00 = colorStateList;
            c38519IOm.A01 = enumC39872IwH;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c38519IOm = null;
        }
        anonymousClass273A012.A2P(c38519IOm);
        C169057vI c169057vIA05 = C169037vG.A05(c41681s6, 0);
        c169057vIA05.A15(0);
        c169057vIA05.A0K();
        AbstractC165607oQ.A1N(c169057vIA05, c41681s6, C25497BxZ.class, "ContentSearchBoxComponent");
        c169057vIA05.A01.A0D = AbstractC22352AkD.A06(0);
        c169057vIA05.A1b(c41681s6.A0A(C25497BxZ.class, "ContentSearchBoxComponent"));
        c169057vIA05.A1d(c41681s6.A0E(C25497BxZ.class, "ContentSearchBoxComponent", -1718545249));
        c169057vIA05.A01.A0h = z;
        c169057vIA05.A2S(colorStateList);
        if (z3) {
            i2 = 2132020795;
        }
        c169057vIA05.A2Q(i2);
        c169057vIA05.A01.A02 = 0;
        c169057vIA05.A2Y(str);
        c169057vIA05.A20(AnonymousClass277.ALL, 0);
        c169057vIA05.A1G(C01882._name_removed__res_0x7f190002);
        c169057vIA05.A01.A04 = 1;
        c169057vIA05.A2R(1);
        c169057vIA05.A1m(c57162hEA05);
        c169057vIA05.A2W(c41681s6.A07(C25497BxZ.class, "ContentSearchBoxComponent"));
        c169057vIA05.A1l(c41681s6.A0C(C25497BxZ.class, "ContentSearchBoxComponent"));
        c169057vIA05.A2T(colorStateList2);
        c169057vIA05.A01.A09 = c169057vIA05.A02.A05(i4);
        anonymousClass273A012.A2P(c169057vIA05.A2O());
        anonymousClass273A012.A0E();
        anonymousClass273A01.A2O(anonymousClass273A012);
        anonymousClass273A01.A2P(c1gb2);
        if (z4 && z && !z2) {
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            AbstractC165607oQ.A1M(c2ggA05);
            c2ggA05.A2S(i);
            AbstractC22354AkF.A1H(c2ggA05, c41681s6, C25497BxZ.class, "ContentSearchBoxComponent", -1700087366);
            c2ggA05.A2R(C01872._name_removed__res_0x7f1800df);
            c2ggA05.A17(2132017758);
            c2ggA05.A0w(C8t6.A00(C0RG.A0C));
            c2gfA0E = AbstractC22352AkD.A0E(c2ggA05);
        }
        return AbstractC22352AkD.A0S(c2gfA0E, anonymousClass273A01);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25584Byy();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x001a  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        boolean z;
        C25584Byy c25584Byy = (C25584Byy) abstractC64162vT;
        String str = this.A0F;
        int i = this.A00;
        ColorStateList colorStateList = this.A04;
        ColorStateList colorStateList2 = this.A05;
        boolean z2 = this.A0J;
        String str2 = str;
        if (str == null) {
            str2 = "";
        }
        if (!Platform.stringIsNullOrEmpty(str)) {
            z = i != 0;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        AtomicBoolean atomicBoolean = new AtomicBoolean(z2);
        if (colorStateList == null) {
            colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_enabled}}, new int[]{c41681s6.A0C.getColor(C01872._name_removed__res_0x7f18004c)});
        }
        if (colorStateList2 == null) {
            colorStateList2 = new ColorStateList(new int[][]{new int[]{R.attr.state_enabled}}, new int[]{c41681s6.A0C.getColor(C01872._name_removed__res_0x7f180058)});
        }
        c25584Byy.A02 = str2;
        c25584Byy.A03 = atomicBoolean;
        c25584Byy.A04 = boolValueOf.booleanValue();
        c25584Byy.A00 = colorStateList;
        c25584Byy.A01 = colorStateList2;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{C18N.A0g(), this.A0G, this.A06, Integer.valueOf(C01872._name_removed__res_0x7f1800df), Integer.valueOf(this.A00), this.A0E, this.A07, Boolean.valueOf(this.A0H), this.A04, Integer.valueOf(this.A01), AbstractC93734aB.A10(), this.A0F, Boolean.valueOf(this.A0I), this.A08, this.A09, this.A0D, Boolean.valueOf(this.A0J), Boolean.valueOf(this.A0K), this.A05, Integer.valueOf(this.A02), this.A0C, Integer.valueOf(this.A03)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25497BxZ c25497BxZ = (C25497BxZ) super.makeShallowCopy();
        c25497BxZ.A08 = AbstractC22356AkH.A0L(c25497BxZ.A08);
        C1GB c1gb = c25497BxZ.A09;
        c25497BxZ.A09 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c25497BxZ;
    }
}
