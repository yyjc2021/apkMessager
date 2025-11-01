package p000X;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

@Deprecated
/* renamed from: X.IUk */
/* loaded from: classes8.dex */
public final class C38669IUk extends AbstractC63432tz {
    public static final int A0T;
    public static final ColorStateList A0U;
    public static final Typeface A0V;
    public static final Typeface A0W;
    public static final EnumC49722Gy A0X;
    public static final int[] A0Y;
    public static final int[] A0Z = {R.attr.fontFamily};
    public static final int[][] A0a;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A00;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A01;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A02;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A03;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.FLOAT)
    public float A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public int A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextUtils.TruncateAt A0M;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A0N;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29W A0O;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC49722Gy A0P;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0Q;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.BOOL)
    public boolean A0R;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.BOOL)
    public boolean A0S;

    static {
        Typeface typeface = Typeface.DEFAULT;
        C24750yX.A0D(typeface);
        A0V = typeface;
        int[][] iArr = {AbstractC36435HSq.A1a(0)};
        A0a = iArr;
        int[] iArr2 = {-16777216};
        A0Y = iArr2;
        A0U = new ColorStateList(iArr, iArr2);
        A0T = typeface.getStyle();
        A0W = typeface;
        A0X = EnumC49722Gy.A04;
    }

    public C38669IUk() {
        super("FigInternalText");
        this.A05 = 0;
        this.A07 = 0;
        this.A08 = 0;
        this.A09 = 0;
        this.A0A = -1;
        this.A0B = Integer.MAX_VALUE;
        this.A0C = Integer.MAX_VALUE;
        this.A0D = -1;
        this.A0E = Integer.MIN_VALUE;
        this.A0F = 0;
        this.A0G = -7829368;
        this.A0S = true;
        this.A04 = 1.0f;
        this.A0J = A0U;
        this.A0H = 13;
        this.A0I = A0T;
        this.A0K = A0W;
        this.A0P = A0X;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IWK iwk = (IWK) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A0N;
        CharSequence charSequenceBjF = this.A0Q;
        int i = this.A05;
        TextUtils.TruncateAt truncateAt = this.A0M;
        float f = this.A00;
        int i2 = this.A06;
        int i3 = this.A07;
        boolean z = this.A0R;
        int i4 = this.A08;
        int i5 = this.A09;
        int i6 = this.A0A;
        int i7 = this.A0B;
        int i8 = this.A0C;
        int i9 = this.A0D;
        int i10 = this.A0E;
        int i11 = this.A0F;
        int i12 = this.A0G;
        float f2 = this.A01;
        float f3 = this.A02;
        float f4 = this.A03;
        boolean z2 = this.A0S;
        float f5 = this.A04;
        Layout.Alignment alignment = this.A0L;
        C29W c29w = this.A0O;
        ColorStateList colorStateList = this.A0J;
        int i13 = this.A0H;
        int i14 = this.A0I;
        Typeface typeface = this.A0K;
        EnumC49722Gy enumC49722Gy = this.A0P;
        int i15 = iwk.A01;
        int i16 = iwk.A00;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(colorStateList, 35);
        C24750yX.A0G(typeface, 40);
        C24750yX.A0G(enumC49722Gy, 41);
        if (charSequenceBjF != null && charSequenceBjF.length() != 0) {
            charSequenceBjF = ((InterfaceC77103i2) C272118f.A01(66287)).BjF(i13, charSequenceBjF);
        }
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A35(false);
        c2imA05.A2k(i);
        c2imA05.A2Y(0.0f);
        c2imA05.A36(false);
        c2imA05.A2x(truncateAt);
        C2IK c2ik = c2imA05.A01;
        c2ik.A01 = f;
        c2ik.A0A = i2;
        c2ik.A0B = -1;
        c2ik.A0C = -1;
        c2ik.A0D = i3;
        c2imA05.A37(z);
        c2ik.A0E = i4;
        c2imA05.A2Z(0.0f);
        c2ik.A0F = i5;
        c2ik.A0G = i6;
        c2imA05.A2l(i7);
        c2ik.A0I = i8;
        c2ik.A0J = i9;
        c2imA05.A2m(i10);
        c2ik.A0L = i11;
        c2imA05.A2n(i12);
        c2imA05.A2g(f4);
        c2imA05.A2c(f2);
        c2imA05.A2e(f3);
        c2imA05.A39(z2);
        c2imA05.A2h(f5);
        c2imA05.A32(null);
        c2imA05.A33(null);
        c2imA05.A34(charSequenceBjF);
        c2imA05.A2w(alignment);
        c2imA05.A30(c29w);
        c2imA05.A2o(0);
        c2ik.A0S = colorStateList;
        c2imA05.A2y(null);
        c2imA05.A2s(i13);
        c2imA05.A2u(i14);
        c2imA05.A2v(typeface);
        c2imA05.A31(enumC49722Gy);
        c2imA05.A1y(AnonymousClass277.TOP, i15);
        c2imA05.A1y(AnonymousClass277.BOTTOM, i16);
        c2ik.A0c = null;
        return c2imA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWK();
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        C187058r7 c187058r7 = new C187058r7();
        C187058r7 c187058r72 = new C187058r7();
        C187058r7 c187058r73 = new C187058r7();
        C187058r7 c187058r74 = new C187058r7();
        C187058r7 c187058r75 = new C187058r7();
        C187058r7 c187058r76 = new C187058r7();
        C187058r7 c187058r77 = new C187058r7();
        C187058r7 c187058r78 = new C187058r7();
        C187058r7 c187058r79 = new C187058r7();
        C187058r7 c187058r710 = new C187058r7();
        C187058r7 c187058r711 = new C187058r7();
        C187058r7 c187058r712 = new C187058r7();
        C187058r7 c187058r713 = new C187058r7();
        C187058r7 c187058r714 = new C187058r7();
        C187058r7 c187058r715 = new C187058r7();
        C187058r7 c187058r716 = new C187058r7();
        C187058r7 c187058r717 = new C187058r7();
        C187058r7 c187058r718 = new C187058r7();
        C187058r7 c187058r719 = new C187058r7();
        C187058r7 c187058r720 = new C187058r7();
        C187058r7 c187058r721 = new C187058r7();
        C187058r7 c187058r722 = new C187058r7();
        C187058r7 c187058r723 = new C187058r7();
        C187058r7 c187058r724 = new C187058r7();
        C187058r7 c187058r725 = new C187058r7();
        C187058r7 c187058r726 = new C187058r7();
        C187058r7 c187058r727 = new C187058r7();
        C24750yX.A0G(c41681s6, 0);
        C41990JtL.A02(c41681s6, c187058r7, c187058r72, c187058r73, c187058r74, c187058r75, c187058r76, c187058r77, c187058r78, c187058r79, c187058r710, c187058r711, c187058r712, c187058r713, c187058r714, c187058r715, c187058r716, c187058r717, c187058r718, c187058r719, c187058r720, c187058r721, c187058r722, c187058r723, c187058r724, c187058r725, c187058r726, c187058r727);
        AbstractC22353AkE.A1M(c187058r714, -16751407);
        TypedArray typedArrayA03 = c41681s6.A03(0, A0Z);
        C24750yX.A0C(typedArrayA03);
        String string = typedArrayA03.getString(0);
        typedArrayA03.recycle();
        Typeface typefaceA00 = AbstractC41167JdH.A00(C41681s6.A00(c41681s6), string);
        Object obj = c187058r7.A00;
        if (obj != null) {
            this.A0M = (TextUtils.TruncateAt) obj;
        }
        Object obj2 = c187058r72.A00;
        if (obj2 != null) {
            this.A00 = C18N.A00(obj2);
        }
        Object obj3 = c187058r73.A00;
        if (obj3 != null) {
            this.A0S = AnonymousClass001.A1U(obj3);
        }
        Object obj4 = c187058r74.A00;
        if (obj4 != null) {
            this.A04 = C18N.A00(obj4);
        }
        Object obj5 = c187058r75.A00;
        if (obj5 != null) {
            this.A0E = AnonymousClass001.A01(obj5);
        }
        Object obj6 = c187058r76.A00;
        if (obj6 != null) {
            this.A0B = AnonymousClass001.A01(obj6);
        }
        Object obj7 = c187058r77.A00;
        if (obj7 != null) {
            this.A0D = AnonymousClass001.A01(obj7);
        }
        Object obj8 = c187058r78.A00;
        if (obj8 != null) {
            this.A0A = AnonymousClass001.A01(obj8);
        }
        Object obj9 = c187058r79.A00;
        if (obj9 != null) {
            this.A0F = AnonymousClass001.A01(obj9);
        }
        Object obj10 = c187058r710.A00;
        if (obj10 != null) {
            this.A0C = AnonymousClass001.A01(obj10);
        }
        Object obj11 = c187058r711.A00;
        if (obj11 != null) {
            this.A0R = AnonymousClass001.A1U(obj11);
        }
        Object obj12 = c187058r712.A00;
        if (obj12 != null) {
            this.A0Q = (CharSequence) obj12;
        }
        Object obj13 = c187058r713.A00;
        if (obj13 != null) {
            this.A0J = (ColorStateList) obj13;
        }
        Object obj14 = c187058r714.A00;
        if (obj14 != null) {
            this.A09 = AnonymousClass001.A01(obj14);
        }
        Object obj15 = c187058r715.A00;
        if (obj15 != null) {
            this.A06 = AnonymousClass001.A01(obj15);
        }
        Object obj16 = c187058r716.A00;
        if (obj16 != null) {
            this.A0H = AnonymousClass001.A01(obj16);
        }
        Object obj17 = c187058r717.A00;
        if (obj17 != null) {
            this.A0O = (C29W) obj17;
        }
        Object obj18 = c187058r718.A00;
        if (obj18 != null) {
            this.A05 = AnonymousClass001.A01(obj18);
        }
        Object obj19 = c187058r719.A00;
        if (obj19 != null) {
            this.A07 = AnonymousClass001.A01(obj19);
        }
        Object obj20 = c187058r720.A00;
        if (obj20 != null) {
            this.A08 = AnonymousClass001.A01(obj20);
        }
        Object obj21 = c187058r721.A00;
        if (obj21 != null) {
            this.A0I = AnonymousClass001.A01(obj21);
        }
        Object obj22 = c187058r722.A00;
        if (obj22 != null) {
            this.A03 = C18N.A00(obj22);
        }
        Object obj23 = c187058r723.A00;
        if (obj23 != null) {
            this.A01 = C18N.A00(obj23);
        }
        Object obj24 = c187058r724.A00;
        if (obj24 != null) {
            this.A02 = C18N.A00(obj24);
        }
        Object obj25 = c187058r725.A00;
        if (obj25 != null) {
            this.A0G = AnonymousClass001.A01(obj25);
        }
        Object obj26 = c187058r726.A00;
        if (obj26 != null) {
            this.A0P = (EnumC49722Gy) obj26;
        }
        if (typefaceA00 != null) {
            this.A0K = typefaceA00;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWK iwk = (IWK) abstractC64162vT;
        int i = this.A0H;
        Typeface typeface = this.A0K;
        if (typeface == null) {
            typeface = A0V;
        }
        C24750yX.A0G(typeface, 1);
        int[] iArrA01 = AbstractC41836JqG.A01(typeface, new C41797Jnk(), i);
        int i2 = iArrA01[2];
        Integer numValueOf = Integer.valueOf(-iArrA01[1]);
        Integer numValueOf2 = Integer.valueOf(-i2);
        iwk.A01 = numValueOf.intValue();
        iwk.A00 = numValueOf2.intValue();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[45];
        C29W c29w = this.A0O;
        Integer numValueOf = Integer.valueOf(this.A05);
        Float fA0o = AbstractC22355AkG.A0o();
        TextUtils.TruncateAt truncateAt = this.A0M;
        Float fValueOf = Float.valueOf(this.A00);
        FbUserSession fbUserSession = this.A0N;
        Integer numValueOf2 = Integer.valueOf(this.A06);
        Integer numA0r = AbstractC22354AkF.A0r();
        System.arraycopy(new Object[]{Float.valueOf(this.A01), Float.valueOf(this.A02), Float.valueOf(this.A03), Boolean.valueOf(this.A0S), Float.valueOf(this.A04), null, this.A0Q, this.A0L, 0, this.A0J, null, null, Integer.valueOf(this.A0H), Integer.valueOf(this.A0I), 0, null, this.A0K, this.A0P}, C18O.A1X(new Object[]{false, c29w, 0, numValueOf, fA0o, false, null, false, truncateAt, fValueOf, fbUserSession, false, numValueOf2, numA0r, numA0r, Integer.valueOf(this.A07), Boolean.valueOf(this.A0R), Integer.valueOf(this.A08), fA0o, Integer.valueOf(this.A09), Integer.valueOf(this.A0A), Integer.valueOf(this.A0B), Integer.valueOf(this.A0C), Integer.valueOf(this.A0D), Integer.valueOf(this.A0E), Integer.valueOf(this.A0F), Integer.valueOf(this.A0G)}, objArr) ? 1 : 0, objArr, 27, 18);
        return objArr;
    }
}
