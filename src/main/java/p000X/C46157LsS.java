package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.LsS */
/* loaded from: classes9.dex */
public final class C46157LsS extends AbstractC63432tz {
    public static final MigColorScheme A09 = LightColorScheme.A00();

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;
    public C89744Gn A01;
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47923MqY A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C46157LsS() {
        super("PasswordEditComponent");
        this.A04 = A09;
        this.A00 = 0;
    }

    public static C46133Lrn A05(C41681s6 c41681s6) {
        C46157LsS c46157LsS = new C46157LsS();
        C46133Lrn c46133Lrn = new C46133Lrn(c46157LsS, c41681s6, 0, 0);
        c46133Lrn.A03 = new String[]{"stateContainer"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c46133Lrn.A02 = bitSetA1D;
        c46133Lrn.A01 = c46157LsS;
        c46133Lrn.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46133Lrn;
    }

    public static void A06(Context context, C45239LaT c45239LaT, LJQ ljq, MigColorScheme migColorScheme) {
        int iB7S = migColorScheme.B7S();
        if (C0BV.A01(iB7S)) {
            iB7S = EnumC22631Aot.BLUE.colorInt;
        }
        int iA00 = C0CS.A00(context, 5.0f);
        int iA002 = C0CS.A00(context, AbstractC165607oQ.A02(EnumC45451zD.A07));
        int iA003 = C0CS.A00(context, AbstractC22353AkE.A00());
        ljq.setPadding(iA002, iA003, C0CS.A00(context, 28.0f) + iA002, iA003);
        ljq.setHintTextColor(migColorScheme.B5o());
        AbstractC22355AkG.A16(ljq, migColorScheme);
        ljq.setTextSize(2, AbstractC49822Hj.A03(C29T.A09).textSizeSp);
        c45239LaT.setPadding(iA00, iA00, iA00, iA00);
        c45239LaT.A00 = iB7S;
        C45239LaT.A01(c45239LaT);
        c45239LaT.A01 = migColorScheme.BCT();
        C45239LaT.A01(c45239LaT);
        C45239LaT.A00(c45239LaT);
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        c44301x5.A01 = View.MeasureSpec.getSize(i);
        c44301x5.A00 = C0CS.A00(c41681s6.A0C, 52.0f);
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        MigColorScheme migColorScheme = this.A04;
        LJQ ljq = (LJQ) AbstractC36436HSr.A0N(viewGroup);
        Typeface typeface = ljq.A00;
        if (typeface != null) {
            ljq.setTypeface(typeface);
        }
        C1GB c1gb = c41681s6.A02;
        ljq.A03 = c1gb == null ? null : ((C46157LsS) c1gb).A02;
        ljq.addTextChangedListener(ljq.A01);
        C1GB c1gb2 = c41681s6.A02;
        ljq.A02 = c1gb2 == null ? null : ((C46157LsS) c1gb2).A01;
        C45239LaT c45239LaT = (C45239LaT) viewGroup.getChildAt(1);
        c45239LaT.A03 = ljq;
        c45239LaT.setOnClickListener(c45239LaT.A02);
        ljq.A04 = c45239LaT;
        ljq.setBackgroundResource(C01903.transparent_drawable);
        A06(c41681s6.A0C, c45239LaT, ljq, migColorScheme);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        int i;
        ViewGroup viewGroup = (ViewGroup) obj;
        C47923MqY c47923MqY = this.A03;
        MigColorScheme migColorScheme = this.A04;
        int i2 = this.A00;
        CharSequence charSequence = this.A05;
        boolean z = this.A07;
        boolean z2 = this.A08;
        String str = this.A06;
        LJQ ljq = (LJQ) AbstractC36436HSr.A0N(viewGroup);
        C45239LaT c45239LaT = (C45239LaT) viewGroup.getChildAt(1);
        C2I4 c2i4 = C2I4.A04;
        Context context = c41681s6.A0C;
        Typeface typefaceA00 = c2i4.A00(context);
        ljq.A00 = typefaceA00;
        ljq.setTypeface(typefaceA00);
        ljq.setHint(charSequence);
        ljq.setContentDescription(charSequence);
        ljq.A06 = z;
        ljq.A05 = c47923MqY;
        ljq.setImeOptions(i2);
        ljq.setImportantForAutofill(ECH.A00(z2 ? 1 : 0));
        ljq.setAutofillHints("password");
        if (str != null) {
            ljq.setTag(str);
        }
        if (!AbstractC22356AkH.A0p(ljq).equals(c47923MqY.A00) && (!TextUtils.isEmpty(AbstractC22356AkH.A0p(ljq)) || !TextUtils.isEmpty(c47923MqY.A00))) {
            ljq.setText(c47923MqY.A00);
        }
        String str2 = c47923MqY.A00;
        if (!z) {
            i = TextUtils.isEmpty(str2) ? 4 : 0;
        }
        c45239LaT.setVisibility(i);
        c45239LaT.A04 = c47923MqY;
        boolean z3 = c45239LaT.A05;
        boolean z4 = c47923MqY.A01;
        if (z3 != z4) {
            c45239LaT.A05 = z4;
            C45239LaT.A01(c45239LaT);
            C45239LaT.A00(c45239LaT);
        }
        ljq.setInputType((c47923MqY.A01 ? 144 : 128) | 1);
        ljq.setBackgroundResource(C01903.transparent_drawable);
        A06(context, c45239LaT, ljq, migColorScheme);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        LJQ ljq = (LJQ) AbstractC36436HSr.A0N(viewGroup);
        ljq.removeTextChangedListener(ljq.A01);
        ljq.A02 = null;
        ljq.A03 = null;
        C45239LaT c45239LaT = (C45239LaT) viewGroup.getChildAt(1);
        c45239LaT.setOnClickListener(null);
        c45239LaT.A03 = null;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C46157LsS c46157LsS = (C46157LsS) c1gb;
                if (this.A07 == c46157LsS.A07) {
                    MigColorScheme migColorScheme = this.A04;
                    MigColorScheme migColorScheme2 = c46157LsS.A04;
                    if (migColorScheme != null) {
                        if (migColorScheme.equals(migColorScheme2)) {
                        }
                    } else if (migColorScheme2 != null) {
                        return false;
                    }
                    if (this.A08 == c46157LsS.A08) {
                        String str = this.A06;
                        String str2 = c46157LsS.A06;
                        if (str != null) {
                            if (!str.equals(str2)) {
                                return false;
                            }
                        } else if (str2 != null) {
                            return false;
                        }
                        CharSequence charSequence = this.A05;
                        CharSequence charSequence2 = c46157LsS.A05;
                        if (charSequence != null) {
                            if (!charSequence.equals(charSequence2)) {
                                return false;
                            }
                        } else if (charSequence2 != null) {
                            return false;
                        }
                        if (this.A00 == c46157LsS.A00) {
                            C47923MqY c47923MqY = this.A03;
                            C47923MqY c47923MqY2 = c46157LsS.A03;
                            if (c47923MqY != null) {
                                if (!c47923MqY.equals(c47923MqY2)) {
                                    return false;
                                }
                            } else if (c47923MqY2 != null) {
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        LJQ ljq = new LJQ(context);
        ljq.A01 = new C48778Naq(ljq, 1);
        ljq.setOnEditorActionListener(ljq);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ljq.setSingleLine(true);
        ljq.setTextAlignment(5);
        ljq.setTextDirection(0);
        relativeLayout.addView(ljq, new RelativeLayout.LayoutParams(-1, -1));
        C45239LaT c45239LaT = new C45239LaT(context);
        c45239LaT.A02 = ViewOnClickListenerC48818NbV.A00(c45239LaT, 52);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c45239LaT.setImageDrawable(context.getResources().getDrawable(C01892.ic_eye, null));
        C45239LaT.A00(c45239LaT);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C0CS.A00(context, 28.0f), -2);
        layoutParams.addRule(21);
        layoutParams.addRule(15);
        relativeLayout.addView(c45239LaT, layoutParams);
        return relativeLayout;
    }
}
