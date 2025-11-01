package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Brj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25178Brj extends C1H4 {
    public final View.OnClickListener A00;
    public final EnumC34131dQ A01;
    public final MigColorScheme A02;
    public final Integer A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public static final long A07 = C18O.A05(EnumC45451zD.A07);
    public static final long A09 = AbstractC22359AkK.A07();
    public static final long A08 = AbstractC22358AkJ.A07();

    public C25178Brj(View.OnClickListener onClickListener, EnumC34131dQ enumC34131dQ, MigColorScheme migColorScheme, Integer num, Integer num2, String str, String str2) {
        C18O.A1N(migColorScheme, 1, num);
        this.A02 = migColorScheme;
        this.A01 = enumC34131dQ;
        this.A06 = str;
        this.A05 = str2;
        this.A04 = num;
        this.A03 = num2;
        this.A00 = onClickListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0176  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        U9Q c2o6;
        C29V c29v;
        boolean z2;
        int length;
        C29V c29v2;
        Integer num;
        EnumC45781zm enumC45781zm;
        C24750yX.A0G(c479229a, 0);
        String str = this.A05;
        boolean z3 = true;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
            if (this.A00 != null) {
            }
        }
        Object[] objArr = new Object[0];
        if (!z) {
            throw C18O.A0T("Action click listener can not be null if there is an action", objArr);
        }
        String str2 = this.A06;
        if ((str2 == null || str2.length() == 0) && (str == null || str.length() == 0)) {
            z3 = false;
        }
        Object[] objArr2 = new Object[0];
        if (!z3) {
            throw C18O.A0T("Text input and action can not be null at the same time. Atleast one of these inputs has to be provided", objArr2);
        }
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A02;
        Integer num2 = this.A04;
        int iIntValue = num2.intValue();
        if (iIntValue == 0) {
            c2o6 = new C2O6(167772160, 788529151);
        } else if (iIntValue == 1) {
            c2o6 = EnumC84673wg.A0B;
        } else if (iIntValue == 2) {
            c2o6 = EnumC44601xd.A02;
        } else {
            if (iIntValue != 3) {
                throw C18N.A16();
            }
            c2o6 = new C2O6(-13513658, -13513658);
        }
        int iCsG = migColorScheme.CsG(c2o6);
        Integer num3 = C0RG.A00;
        C29X c29xA0T = AbstractC22360AkL.A0T(AbstractC22362AkN.A0a(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num3, AbstractC165607oQ.A0f(iCsG), 2)), AbstractC165607oQ.A0s(C0RG.A0u, 0, A08), num3, 0), 0, A09);
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC34131dQ enumC34131dQ = this.A01;
        C4A4 c4a4 = null;
        if (enumC34131dQ != null) {
            EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_24;
            int iIntValue2 = num2.intValue();
            if (iIntValue2 == 0 || iIntValue2 == 1) {
                enumC45781zm = EnumC45781zm.A06;
            } else {
                if (iIntValue2 != 2 && iIntValue2 != 3) {
                    throw C18N.A16();
                }
                enumC45781zm = EnumC45781zm.A04;
            }
            c4a4 = new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ, enumC45771zl, C61682qx.A00(AbstractC165637oT.A0S(null, num3, c28u), C0RG.A02, 0, A07), enumC45781zm, migColorScheme, C0RG.A01);
        }
        c2h4A0V.A00(c4a4);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str2 != null && str2.length() != 0) {
            spannableStringBuilder.append((CharSequence) str2);
        }
        if (str != null && (length = str.length()) != 0) {
            String str3 = "";
            if (str2 != null && str2.length() != 0 && (num = this.A03) != null) {
                str3 = 1 - num.intValue() != 0 ? "  \u2022  " : " ";
            }
            spannableStringBuilder.append((CharSequence) str3);
            int length2 = spannableStringBuilder.length();
            int length3 = spannableStringBuilder.length() + length;
            spannableStringBuilder.append((CharSequence) str);
            EFW efwA0p = AbstractC165627oS.A0p();
            Context contextA09 = AbstractC22353AkE.A09(c2h4A0V);
            int iIntValue3 = num2.intValue();
            if (iIntValue3 == 0 || iIntValue3 == 1) {
                c29v2 = C29V.A07;
            } else {
                if (iIntValue3 != 2 && iIntValue3 != 3) {
                    throw C18N.A16();
                }
                c29v2 = C29V.A0G;
            }
            spannableStringBuilder.setSpan(efwA0p.A00(contextA09, new A8B(this, 1), c29v2, migColorScheme, num3, null), length2, length3, 33);
        }
        spannableStringBuilder.append((CharSequence) " ");
        int iIntValue4 = num2.intValue();
        if (iIntValue4 == 0 || iIntValue4 == 1) {
            c29v = C29V.A09;
        } else {
            if (iIntValue4 != 2 && iIntValue4 != 3) {
                throw C18N.A16();
            }
            c29v = C29V.A0G;
        }
        C29T c29t = C29T.A04;
        if (str != null) {
            z2 = str.length() == 0;
        }
        boolean z4 = !z2;
        C29X c29xA0N = AbstractC22362AkN.A0N(null, 9.0d, 0);
        String string = spannableStringBuilder.toString();
        if (string != null) {
            c29xA0N = AbstractC165637oT.A0U(c29xA0N, string, 0);
        }
        return AbstractC22354AkF.A0b(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0N, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, spannableStringBuilder, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, z4, true, false, false, false, true), c41681s6, c2h4A0V, c29xA0T);
    }
}
