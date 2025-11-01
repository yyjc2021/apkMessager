package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Collections;
import java.util.List;

@Deprecated
/* renamed from: X.4am */
/* loaded from: classes4.dex */
public final class C94084am extends AbstractC63432tz {
    public static final Typeface A0J;
    public static final Typeface A0K;
    public static final Layout.Alignment A0L;
    public static final Layout.Alignment A0M;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public int A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImageView.ScaleType A0C;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C41181JdV A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public Integer A0H;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "backgroundState")
    public List A0I;

    static {
        Typeface typeface = Typeface.DEFAULT;
        C24750yX.A0D(typeface);
        A0J = typeface;
        A0K = typeface;
        A0L = Layout.Alignment.ALIGN_NORMAL;
        A0M = Layout.Alignment.ALIGN_CENTER;
    }

    public C94084am() {
        super("Button");
        this.A0I = Collections.emptyList();
        this.A00 = 268435455;
        this.A02 = -1;
        this.A03 = 1;
        this.A0A = A0M;
        this.A07 = A0K;
        this.A0B = A0L;
        this.A08 = A0J;
    }

    public static C94094an A05(C41681s6 c41681s6) {
        C94084am c94084am = new C94084am();
        C94094an c94094an = new C94094an(c94084am, c41681s6, 0, 0);
        c94094an.A00 = c94084am;
        c94094an.A01 = c41681s6;
        return c94094an;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0036 A[PHI: r2
      0x0036: PHI (r2v3 X.2IM) = (r2v0 X.2IM), (r2v4 X.2IM) binds: [B:52:0x0075, B:40:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x007c A[PHI: r2
      0x007c: PHI (r2v1 X.2IM) = (r2v0 X.2IM), (r2v4 X.2IM) binds: [B:54:0x007a, B:40:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2IK A06(ColorStateList colorStateList, Typeface typeface, Layout.Alignment alignment, C41681s6 c41681s6, C41181JdV c41181JdV, CharSequence charSequence, int i, int i2, int i3) {
        C2IM c2imA05;
        if (c41181JdV == null) {
            if (charSequence == null || charSequence.length() == 0) {
                return null;
            }
            c2imA05 = C2IK.A05(c41681s6, 0);
            c2imA05.A36(false);
            c2imA05.A34(charSequence);
            c2imA05.A2s(i);
            c2imA05.A37(i2 == 1);
            c2imA05.A2l(i2);
            c2imA05.A2v(typeface);
            c2imA05.A2w(alignment);
            c2imA05.A2x(TextUtils.TruncateAt.END);
            c2imA05.A39(false);
            if (colorStateList != null) {
                c2imA05.A01.A0S = colorStateList;
            } else if (i3 != 268435455) {
                c2imA05.A2o(i3);
            }
        } else {
            if (charSequence == null) {
                return null;
            }
            if (charSequence.length() != 0) {
                c2imA05 = C2IK.A05(c41681s6, 0);
                c2imA05.A36(false);
                c2imA05.A34(charSequence);
                c2imA05.A2s(i);
                c2imA05.A37(i2 == 1);
                c2imA05.A2l(i2);
                c2imA05.A2v(typeface);
                c2imA05.A2w(alignment);
                c2imA05.A2R();
                c2imA05.A0Y(1.0f);
                c2imA05.A0Z(1.0f);
                if (colorStateList != null) {
                }
            }
        }
        c2imA05.A0C();
        c2imA05.A0Z(1.0f);
        return c2imA05.A2N();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        StateListDrawable stateListDrawable;
        C2GO c2go;
        C1GB c1gbA2N;
        Drawable drawable = this.A09;
        C1GB c1gb = this.A0D;
        CharSequence charSequence = this.A0G;
        CharSequence charSequence2 = this.A0F;
        int i = this.A03;
        int i2 = this.A00;
        Integer num = this.A0H;
        ColorStateList colorStateList = this.A06;
        int i3 = this.A02;
        Layout.Alignment alignment = this.A0B;
        Layout.Alignment alignment2 = this.A0A;
        int i4 = this.A05;
        int i5 = this.A04;
        Typeface typeface = this.A08;
        Typeface typeface2 = this.A07;
        int i6 = this.A01;
        ImageView.ScaleType scaleType = this.A0C;
        List list = this.A0I;
        C41181JdV c41181JdV = this.A0E;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(alignment, 11);
        C24750yX.A0G(alignment2, 12);
        C24750yX.A0G(typeface2, 16);
        if (list == null || list.isEmpty()) {
            stateListDrawable = null;
        } else {
            stateListDrawable = new StateListDrawable();
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                C7QV c7qv = (C7QV) list.get(i7);
                stateListDrawable.addState(new int[]{c7qv.A02}, new HXF(c7qv.A01, 0, 15, c7qv.A00, 0, false));
            }
        }
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (drawable != null) {
            int iIntValue = num != null ? num.intValue() : i2;
            Drawable drawableA03 = drawable;
            if (colorStateList != null) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawableA03 = constantState.newDrawable(context.getResources()).mutate();
                }
                drawableA03.setTintList(colorStateList);
            } else if (iIntValue != 268435455) {
                C45811zp c45811zp = C45801zo.A03;
                Resources resources = context.getResources();
                C24750yX.A0C(resources);
                drawableA03 = c45811zp.A03(resources, drawable, iIntValue);
            }
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2S(drawableA03);
            c49312FhA05.A2T(scaleType);
            c49312FhA05.A0Z(0.0f);
            c49312FhA05.A0C();
            c2go = c49312FhA05;
            if (i3 >= 0) {
                c49312FhA05.A1J(i3);
                c49312FhA05.A19(i3);
                c2go = c49312FhA05;
            }
        } else if (c1gb != null) {
            C2GO c2goA00 = C2GL.A00(c41681s6);
            c2goA00.A2P(c1gb);
            c2go = c2goA00;
        } else {
            c2go = null;
        }
        C1GB c1gbA06 = A06(colorStateList, typeface, alignment, c41681s6, c41181JdV, charSequence, i4, i, i2);
        if (i5 != 0) {
            i4 = i5;
        }
        C2IK c2ikA06 = A06(colorStateList, typeface2, alignment2, c41681s6, c41181JdV, charSequence2, i4, 1, i2);
        if ((c1gbA06 != null || c2ikA06 != null) && c2go != null) {
            c2go.A1y(AnonymousClass277.END, i6);
        }
        StringBuilder sb = new StringBuilder();
        if (charSequence != null && charSequence.length() != 0) {
            AbstractC49542Gf.A08(charSequence, sb, true);
        }
        if (charSequence2 != null && charSequence2.length() != 0) {
            AbstractC49542Gf.A08(charSequence2, sb, true);
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0Z(0.0f);
        anonymousClass273A01.A2Q(C28u.FLEX_START);
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        anonymousClass273A01.A2S(EnumC49622Gn.CENTER);
        if (c2go == null || (c1gbA2N = c2go.A2N()) == null) {
            c1gbA2N = c1gb;
        }
        anonymousClass273A01.A2P(c1gbA2N);
        if (c2ikA06 != null) {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A2P(c1gbA06);
            C2GO c2goA002 = C2GL.A00(c41681s6);
            c2goA002.A2P(c2ikA06);
            c2goA002.A0s(2.0f);
            c26uA01.A2P(c2goA002.A2N());
            c26uA01.A2R(c28u);
            c26uA01.A0C();
            c1gbA06 = c26uA01.A00;
        }
        anonymousClass273A01.A2P(c1gbA06);
        anonymousClass273A01.A1Q(stateListDrawable);
        anonymousClass273A01.A28((drawable == null || !(charSequence == null || charSequence.length() == 0)) ? "android.widget.Button" : C18M.A00(69));
        anonymousClass273A01.A2H(true);
        anonymousClass273A01.A2L(sb.toString());
        anonymousClass273A01.A0E();
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0I, Integer.valueOf(this.A00), this.A06, C18N.A0g(), Integer.valueOf(this.A01), this.A0D, this.A09, this.A0H, Integer.valueOf(this.A02), Integer.valueOf(this.A03), this.A0C, null, this.A0F, this.A0A, Integer.valueOf(this.A04), this.A07, this.A0G, this.A0B, this.A0E, Integer.valueOf(this.A05), this.A08};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C94084am c94084am = (C94084am) super.makeShallowCopy();
        c94084am.A0D = AbstractC93754aD.A0R(c94084am.A0D);
        return c94084am;
    }
}
