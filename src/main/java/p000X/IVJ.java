package p000X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes8.dex */
public final class IVJ extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29V A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29T A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;
    public static final CharSequence A08 = " \u00b7 ";
    public static final CharSequence A07 = "\u2026";

    public IVJ() {
        super("MessageWithDateComponent");
    }

    public static final C44301x5 A05(C41681s6 c41681s6, C29V c29v, C29T c29t, MigColorScheme migColorScheme, CharSequence charSequence, int i, int i2) {
        C2H1 c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, charSequence, null, null, 1.0f, Float.MAX_VALUE, i, true, false, true, false, false, false, false);
        C44301x5 c44301x5 = new C44301x5();
        c2h1.measure(c41681s6, i2, View.MeasureSpec.makeMeasureSpec(0, 0), c44301x5);
        return c44301x5;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        FbUserSession fbUserSession = this.A01;
        CharSequence charSequence = this.A05;
        CharSequence charSequence2 = this.A04;
        int i3 = this.A00;
        C29T c29t = this.A03;
        C29V c29v = this.A02;
        boolean z = this.A06;
        AbstractC93764aE.A0k(0, c41681s6, fbUserSession, charSequence);
        AbstractC22361AkM.A0z(5, charSequence2, c29t, c29v);
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(c41681s6.A0C, 66203);
        if (AbstractC18130li.A0Q(charSequence)) {
            return C26D.A00(c41681s6).A00;
        }
        CharSequence charSequenceA0x = AbstractC36437HSs.A0x(" \u00b7 ", charSequence2);
        CharSequence charSequenceA0x2 = AbstractC36437HSs.A0x(charSequence, charSequenceA0x);
        C24750yX.A0F(charSequenceA0x2);
        if (charSequenceA0x2 != null && charSequenceA0x2.length() != 0) {
            int i4 = i3 + 1;
            if (A05(c41681s6, c29v, c29t, migColorSchemeA0Z, charSequenceA0x2, i3, i).A00 != A05(c41681s6, c29v, c29t, migColorSchemeA0Z, charSequenceA0x2, i4, i).A00) {
                CharSequence charSequenceA0x3 = AbstractC36437HSs.A0x("\u2026", charSequenceA0x);
                C24750yX.A0F(charSequenceA0x3);
                int iMin = Math.min(charSequence.length(), 500);
                charSequenceA0x2 = AbstractC36437HSs.A0x(charSequence.subSequence(0, iMin), charSequenceA0x3);
                C24750yX.A0C(charSequenceA0x2);
                int i5 = 0;
                while (i5 <= iMin) {
                    int i6 = (i5 + iMin) / 2;
                    if (i6 < 0 || i6 > charSequence.length()) {
                        break;
                    }
                    CharSequence charSequenceA0x4 = AbstractC36437HSs.A0x(charSequence.subSequence(0, i6), charSequenceA0x3);
                    C24750yX.A0F(charSequenceA0x4);
                    if (charSequenceA0x4 != null && charSequenceA0x4.length() != 0) {
                        if (A05(c41681s6, c29v, c29t, migColorSchemeA0Z, charSequenceA0x4, i3, i).A00 != A05(c41681s6, c29v, c29t, migColorSchemeA0Z, charSequenceA0x4, i4, i).A00) {
                            iMin = i6 - 1;
                        }
                    }
                    i5 = i6 + 1;
                    charSequenceA0x2 = charSequenceA0x4;
                }
            }
        }
        if (z) {
            C24750yX.A0F(charSequenceA0x2);
            int length = charSequenceA0x.length();
            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(charSequenceA0x2);
            spannableStringBuilderA0A.setSpan(new ForegroundColorSpan(migColorSchemeA0Z.BCT()), charSequenceA0x2.length() - length, charSequenceA0x2.length(), 33);
            charSequenceA0x2 = spannableStringBuilderA0A;
        }
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c29v, null, c29t, migColorSchemeA0Z, null, charSequenceA0x2, null, null, 1.0f, Float.MAX_VALUE, i3, true, false, true, false, false, false, false);
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A04, this.A01, Integer.valueOf(this.A00), this.A05, Boolean.valueOf(this.A06), this.A03};
    }
}
