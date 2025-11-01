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
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IVg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38691IVg extends AbstractC63432tz {
    public static final MigColorScheme A0C = LightColorScheme.A00();

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnFocusChangeListener A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnLayoutChangeListener A02;
    public C89744Gn A03;
    public C89744Gn A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47743MnS A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    public C38691IVg() {
        super("EditFieldComponent");
        this.A06 = A0C;
    }

    public static IJW A05(C41681s6 c41681s6) {
        C38691IVg c38691IVg = new C38691IVg();
        IJW ijw = new IJW(c38691IVg, c41681s6, 0, 0);
        ijw.A03 = new String[]{"stateContainer"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        ijw.A02 = bitSetA1D;
        ijw.A01 = c38691IVg;
        ijw.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ijw;
    }

    public static void A06(C41681s6 c41681s6, I06 i06, C37290Hmc c37290Hmc, MigColorScheme migColorScheme, boolean z) {
        Context context = c41681s6.A0C;
        int iA00 = C0CS.A00(context, 4.0f);
        int iA002 = C0CS.A00(context, AbstractC165607oQ.A02(EnumC45451zD.A07));
        int iA003 = C0CS.A00(context, AbstractC165607oQ.A02(EnumC45451zD.A05));
        c37290Hmc.setPadding(z ? C0CS.A00(context, 60.0f) : iA002, iA003, iA002, iA003);
        c37290Hmc.setHintTextColor(migColorScheme.B5o());
        AbstractC22355AkG.A16(c37290Hmc, migColorScheme);
        c37290Hmc.setTextSize(2, AbstractC49822Hj.A03(C29T.A09).textSizeSp);
        i06.setPadding(iA00, iA00, iA00, iA00);
        i06.A02(migColorScheme.BCT());
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        c44301x5.A01 = View.MeasureSpec.getSize(i);
        c44301x5.A00 = C0CS.A00(c41681s6.A0C, 52.0f);
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        C47743MnS c47743MnS = this.A05;
        MigColorScheme migColorScheme = this.A06;
        boolean z = this.A0B;
        boolean z2 = this.A0A;
        View.OnFocusChangeListener onFocusChangeListener = this.A01;
        View.OnLayoutChangeListener onLayoutChangeListener = this.A02;
        C37290Hmc c37290Hmc = (C37290Hmc) AbstractC36436HSr.A0N(viewGroup);
        I06 i06 = (I06) viewGroup.getChildAt(1);
        Typeface typeface = c37290Hmc.A00;
        if (typeface != null) {
            c37290Hmc.setTypeface(typeface);
        }
        c37290Hmc.setFocusable(true);
        c37290Hmc.setFocusableInTouchMode(true);
        c37290Hmc.setClickable(true);
        c37290Hmc.setLongClickable(true);
        c37290Hmc.setCursorVisible(true);
        C1GB c1gb = c41681s6.A02;
        c37290Hmc.A04 = c1gb == null ? null : ((C38691IVg) c1gb).A03;
        c37290Hmc.addTextChangedListener(c37290Hmc.A01);
        c37290Hmc.A06 = c47743MnS;
        C1GB c1gb2 = c41681s6.A02;
        c37290Hmc.A03 = c1gb2 == null ? null : ((C38691IVg) c1gb2).A04;
        c37290Hmc.A05 = i06;
        c37290Hmc.setOnFocusChangeListener(onFocusChangeListener);
        if (onLayoutChangeListener != null) {
            c37290Hmc.addOnLayoutChangeListener(onLayoutChangeListener);
        }
        if (!AbstractC22356AkH.A0p(c37290Hmc).equals(c47743MnS.A00) && (!TextUtils.isEmpty(AbstractC22356AkH.A0p(c37290Hmc)) || !TextUtils.isEmpty(c47743MnS.A00))) {
            c37290Hmc.setText(c47743MnS.A00);
        }
        if (z2) {
            AbstractC49542Gf.A03(c37290Hmc);
        }
        i06.A03 = true;
        i06.A01 = c37290Hmc;
        i06.setOnClickListener(i06.A00);
        i06.A02 = c47743MnS;
        i06.A03();
        c37290Hmc.setBackgroundResource(C01903.transparent_drawable);
        A06(c41681s6, i06, c37290Hmc, migColorScheme, z);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        C47743MnS c47743MnS = this.A05;
        MigColorScheme migColorScheme = this.A06;
        int i = this.A00;
        CharSequence charSequence = this.A07;
        boolean z = this.A0B;
        boolean z2 = this.A09;
        String str = this.A08;
        View.OnFocusChangeListener onFocusChangeListener = this.A01;
        View.OnLayoutChangeListener onLayoutChangeListener = this.A02;
        C37290Hmc c37290Hmc = (C37290Hmc) AbstractC36436HSr.A0N(viewGroup);
        I06 i06 = (I06) viewGroup.getChildAt(1);
        Typeface typefaceA00 = C2I4.A04.A00(c41681s6.A0C);
        c37290Hmc.A00 = typefaceA00;
        c37290Hmc.setTypeface(typefaceA00);
        c37290Hmc.setHint(charSequence);
        c37290Hmc.setContentDescription(charSequence);
        c37290Hmc.A06 = c47743MnS;
        c37290Hmc.setImeOptions(i);
        c37290Hmc.A05 = i06;
        c37290Hmc.setOnFocusChangeListener(onFocusChangeListener);
        if (onLayoutChangeListener != null) {
            c37290Hmc.addOnLayoutChangeListener(onLayoutChangeListener);
        }
        c37290Hmc.setImportantForAutofill(z2 ? 2 : 1);
        c37290Hmc.setAutofillHints(z ? new String[]{"phone"} : new String[]{"emailAddress", "username", "phone"});
        if (str != null) {
            c37290Hmc.setTag(str);
        }
        if (!AbstractC22356AkH.A0p(c37290Hmc).equals(c47743MnS.A00) && (!TextUtils.isEmpty(AbstractC22356AkH.A0p(c37290Hmc)) || !TextUtils.isEmpty(c47743MnS.A00))) {
            c37290Hmc.setText(c47743MnS.A00);
            c37290Hmc.setSelection(c47743MnS.A00.length());
        }
        i06.A03 = true;
        i06.A01 = c37290Hmc;
        i06.setOnClickListener(i06.A00);
        i06.A02 = c47743MnS;
        i06.A03();
        c37290Hmc.setBackgroundResource(C01903.transparent_drawable);
        A06(c41681s6, i06, c37290Hmc, migColorScheme, z);
        if (z) {
            c37290Hmc.setInputType(4098);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        C37290Hmc c37290Hmc = (C37290Hmc) AbstractC36436HSr.A0N(viewGroup);
        c37290Hmc.removeTextChangedListener(c37290Hmc.A01);
        c37290Hmc.A03 = null;
        c37290Hmc.setOnFocusChangeListener(null);
        c37290Hmc.removeOnLayoutChangeListener(c37290Hmc.A02);
        c37290Hmc.A02 = null;
        c37290Hmc.A04 = null;
        I06 i06 = (I06) viewGroup.getChildAt(1);
        i06.setOnClickListener(null);
        i06.A01 = null;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C38691IVg c38691IVg = (C38691IVg) c1gb;
                MigColorScheme migColorScheme = this.A06;
                MigColorScheme migColorScheme2 = c38691IVg.A06;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                if (this.A09 == c38691IVg.A09) {
                    String str = this.A08;
                    String str2 = c38691IVg.A08;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                    CharSequence charSequence = this.A07;
                    CharSequence charSequence2 = c38691IVg.A07;
                    if (charSequence != null) {
                        if (!charSequence.equals(charSequence2)) {
                            return false;
                        }
                    } else if (charSequence2 != null) {
                        return false;
                    }
                    if (this.A00 == c38691IVg.A00 && this.A0A == c38691IVg.A0A) {
                        View.OnFocusChangeListener onFocusChangeListener = this.A01;
                        View.OnFocusChangeListener onFocusChangeListener2 = c38691IVg.A01;
                        if (onFocusChangeListener != null) {
                            if (!onFocusChangeListener.equals(onFocusChangeListener2)) {
                                return false;
                            }
                        } else if (onFocusChangeListener2 != null) {
                            return false;
                        }
                        View.OnLayoutChangeListener onLayoutChangeListener = this.A02;
                        View.OnLayoutChangeListener onLayoutChangeListener2 = c38691IVg.A02;
                        if (onLayoutChangeListener != null) {
                            if (!onLayoutChangeListener.equals(onLayoutChangeListener2)) {
                                return false;
                            }
                        } else if (onLayoutChangeListener2 != null) {
                            return false;
                        }
                        if (this.A0B == c38691IVg.A0B) {
                            C47743MnS c47743MnS = this.A05;
                            C47743MnS c47743MnS2 = c38691IVg.A05;
                            if (c47743MnS != null) {
                                if (!c47743MnS.equals(c47743MnS2)) {
                                    return false;
                                }
                            } else if (c47743MnS2 != null) {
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
        C45761zk c45761zk = (C45761zk) AbstractC22354AkF.A0u();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        C37290Hmc c37290Hmc = new C37290Hmc(context);
        c37290Hmc.A01 = new C42131JyC(c37290Hmc, 2);
        c37290Hmc.setOnEditorActionListener(c37290Hmc);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37290Hmc.setSingleLine(true);
        c37290Hmc.setTextAlignment(5);
        c37290Hmc.setTextDirection(0);
        relativeLayout.addView(c37290Hmc, new RelativeLayout.LayoutParams(-1, -1));
        I06 i06 = new I06(context);
        i06.A00 = K09.A00(i06, 29);
        AbstractC165607oQ.A1E(i06.getContext(), i06, 2132030420);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC36436HSr.A0y(context, i06, c45761zk.A00());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C0CS.A00(context, 32.0f), -2);
        layoutParams.addRule(11);
        layoutParams.addRule(15);
        relativeLayout.addView(i06, layoutParams);
        return relativeLayout;
    }
}
