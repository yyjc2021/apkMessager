package p000X;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.4ak */
/* loaded from: classes4.dex */
public final class C94064ak extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A0F;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC94054aj A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C2IH A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C2IH A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C2I4 A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C2I4 A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0M;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0N;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public Integer A0O;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0P;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Q;
    public static final C2IH A0T = C2IH.A06;
    public static final C2I4 A0V = C2I4.A03;
    public static final C2IH A0U = C2IH.A04;
    public static final C2I4 A0W = C2I4.A04;
    public static final EnumC94054aj A0S = EnumC94054aj.A02;
    public static final Layout.Alignment A0R = Layout.Alignment.ALIGN_NORMAL;

    public C94064ak() {
        super("BaseMigButton");
        this.A00 = Integer.MIN_VALUE;
        this.A01 = Integer.MIN_VALUE;
        this.A02 = Integer.MIN_VALUE;
        this.A03 = Integer.MIN_VALUE;
        this.A04 = Integer.MIN_VALUE;
        this.A05 = 1;
        this.A06 = Integer.MIN_VALUE;
        this.A07 = Integer.MIN_VALUE;
        this.A08 = Integer.MIN_VALUE;
        this.A0H = A0S;
        this.A0I = A0U;
        this.A0K = A0W;
        this.A0D = A0R;
        this.A0J = A0T;
        this.A0L = A0V;
        this.A0A = Integer.MIN_VALUE;
    }

    public static C94074al A05(C41681s6 c41681s6) {
        return new C94074al(c41681s6, new C94064ak());
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            View.OnClickListener onClickListener = ((C94064ak) c4aq).A0E;
            C24750yX.A0G(view, 1);
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return null;
            }
        } else {
            if (i == -1336101728) {
                C112665Pu c112665Pu = (C112665Pu) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                MotionEvent motionEvent = c112665Pu.A00;
                View view2 = c112665Pu.A01;
                boolean z = ((C94064ak) c4aq2).A0Q;
                C24750yX.A0G(c41681s6, 0);
                C24750yX.A0G(motionEvent, 1);
                C24750yX.A0G(view2, 2);
                if (z) {
                    Context context = c41681s6.A0C;
                    if (motionEvent.getActionMasked() == 0 && view2.getStateListAnimator() == null) {
                        view2.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, R.anim._name_removed__res_0x7f010059));
                    }
                }
                return false;
            }
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        FbUserSession fbUserSession = this.A0F;
        CharSequence charSequence = this.A0N;
        int i = this.A09;
        Drawable drawable = this.A0B;
        C2I4 c2i4 = this.A0L;
        C2IH c2ih = this.A0J;
        CharSequence charSequence2 = this.A0M;
        C2I4 c2i42 = this.A0K;
        C2IH c2ih2 = this.A0I;
        Drawable drawable2 = this.A0C;
        C1GB c1gbA2N = this.A0G;
        EnumC94054aj enumC94054aj = this.A0H;
        int iA00 = this.A08;
        int i2 = this.A07;
        int dimensionPixelSize = this.A04;
        Integer num = this.A0O;
        int iA002 = this.A03;
        int iA003 = this.A0A;
        int i3 = this.A01;
        boolean z = this.A0P;
        boolean z2 = this.A0Q;
        int i4 = this.A05;
        Layout.Alignment alignment = this.A0D;
        int dimensionPixelSize2 = this.A00;
        int dimensionPixelSize3 = this.A02;
        int i5 = this.A06;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(drawable, 4);
        C24750yX.A0G(c2i4, 5);
        C24750yX.A0G(c2ih, 6);
        C24750yX.A0G(c2i42, 8);
        C24750yX.A0G(c2ih2, 9);
        C24750yX.A0G(enumC94054aj, 12);
        C24750yX.A0G(alignment, 23);
        C94094an c94094anA05 = C94084am.A05(c41681s6);
        EnumC94054aj enumC94054aj2 = EnumC94054aj.A02;
        if (enumC94054aj != enumC94054aj2 || charSequence == null) {
            charSequence = "";
        }
        C94084am c94084am = c94094anA05.A00;
        c94084am.A0G = charSequence;
        c94084am.A0B = alignment;
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        c94094anA05.A00.A08 = c2i4.A00(context);
        c94094anA05.A2Q(c2ih.textSizeResId);
        c94094anA05.A00.A0F = charSequence2;
        Typeface typefaceA00 = c2i42.A00(context);
        C94084am c94084am2 = c94094anA05.A00;
        c94084am2.A07 = typefaceA00;
        int i6 = c2ih2.textSizeResId;
        C41731sB c41731sB = c94094anA05.A02;
        c94084am2.A04 = c41731sB.A05(i6);
        c94094anA05.A2M(z);
        c94094anA05.A1Q(drawable);
        c94094anA05.A00.A09 = enumC94054aj == enumC94054aj2 ? drawable2 : null;
        if (enumC94054aj != enumC94054aj2) {
            if (i2 == Integer.MIN_VALUE) {
                i2 = i;
            }
            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66205);
            C22876At8 c22876At8A05 = C22877At9.A05(c41681s6);
            c22876At8A05.A2Q(migColorScheme);
            if (iA00 == Integer.MIN_VALUE) {
                iA00 = C0CS.A00(context, 24.0f);
            }
            C22877At9 c22877At9 = c22876At8A05.A01;
            c22877At9.A00 = iA00;
            c22877At9.A01 = new C2O6(i2, i2);
            c1gbA2N = c22876At8A05.A2N();
        }
        c94094anA05.A00.A0D = c1gbA2N == null ? null : c1gbA2N.makeShallowCopy();
        c94094anA05.A00.A0H = num;
        if (dimensionPixelSize == Integer.MIN_VALUE) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
        }
        C94084am c94084am3 = c94094anA05.A00;
        c94084am3.A02 = dimensionPixelSize;
        c94084am3.A00 = i;
        c94084am3.A0C = ImageView.ScaleType.FIT_CENTER;
        if (i3 == Integer.MIN_VALUE) {
            i3 = 2132344832;
        }
        c94084am3.A01 = c41731sB.A05(i3);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        if (iA003 == Integer.MIN_VALUE) {
            iA003 = C0CS.A00(context, 0.0f);
        }
        c94094anA05.A20(anonymousClass277, iA003);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        if (iA002 == Integer.MIN_VALUE) {
            iA002 = C0CS.A00(context, 16.0f);
        }
        c94094anA05.A20(anonymousClass2772, iA002);
        c94094anA05.A00.A03 = i4;
        C1GE c1ge = C1GE.A03;
        c94094anA05.A1a(c41681s6.A06(c1ge, C94064ak.class, "BaseMigButton", null, -1351902487));
        c94094anA05.A1i(c41681s6.A06(c1ge, C94064ak.class, "BaseMigButton", null, -1336101728));
        if (i5 == Integer.MIN_VALUE) {
            int dimensionPixelSize4 = dimensionPixelSize3;
            if (dimensionPixelSize3 == Integer.MIN_VALUE) {
                dimensionPixelSize4 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190015);
            }
            i5 = dimensionPixelSize4 * 2;
        }
        c94094anA05.A1H(i5);
        if (dimensionPixelSize3 == Integer.MIN_VALUE) {
            dimensionPixelSize3 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190015);
        }
        if (i4 > 1) {
            c94094anA05.A1F(dimensionPixelSize3);
        } else {
            c94094anA05.A19(dimensionPixelSize3);
        }
        if (z2) {
            AbstractC1283062i.A01(c94094anA05, C01882._name_removed__res_0x7f190008);
        }
        if (dimensionPixelSize2 == Integer.MIN_VALUE) {
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190008);
        }
        ViewOutlineProvider viewOutlineProviderA00 = dimensionPixelSize2 == 0 ? C2OD.A00() : C2OD.A02(dimensionPixelSize2);
        if (viewOutlineProviderA00 != null) {
            c94094anA05.A1T(viewOutlineProviderA00);
        }
        C1GB c1gbA2N2 = AnonymousClass050.isZeroAlphaLoggingEnabled ? c94094anA05.A2N() : c94094anA05.A00;
        C24750yX.A0C(c1gbA2N2);
        return c1gbA2N2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0B, Integer.valueOf(this.A00), Boolean.valueOf(this.A0P), this.A0F, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), this.A0G, this.A0C, this.A0O, Integer.valueOf(this.A04), Boolean.valueOf(this.A0Q), this.A0E, Integer.valueOf(this.A05), Integer.valueOf(this.A06), Integer.valueOf(this.A07), Integer.valueOf(this.A08), this.A0H, this.A0M, this.A0I, this.A0K, this.A0N, this.A0D, Integer.valueOf(this.A09), this.A0J, this.A0L, Integer.valueOf(this.A0A)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C94064ak c94064ak = (C94064ak) super.makeShallowCopy();
        c94064ak.A0G = AbstractC93754aD.A0R(c94064ak.A0G);
        return c94064ak;
    }
}
