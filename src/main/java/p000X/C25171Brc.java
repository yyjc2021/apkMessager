package p000X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Brc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25171Brc extends C1H4 {
    public static final C29T A06 = C29T.A02;
    public int A00;
    public int A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public CharSequence A04;
    public Function1 A05;

    private final C2H1 A05(InterfaceC881248q interfaceC881248q, C2JG c2jg) {
        CharSequence charSequence = this.A04;
        C29T c29t = A06;
        C29V c29v = C29V.A0G;
        MigColorScheme migColorScheme = this.A03;
        int i = AbstractC165627oS.A1Y(c2jg) ? Integer.MAX_VALUE : this.A00;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(this.A03.BCT());
        String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132031509);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) strA08);
        spannableStringBuilder.setSpan(foregroundColorSpan, 0, spannableStringBuilder.length(), 33);
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, AbstractC43861wL.A03, AbstractC165607oQ.A0b(new C29707Dx0(19, c2jg, this)), null, C29W.A08, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, charSequence, spannableStringBuilder, charSequence, 1.0f, Float.MAX_VALUE, i, true, true, true, false, false, false, false);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        float f;
        C24750yX.A0G(c479229a, 0);
        CharSequence charSequence = this.A04;
        if (charSequence == null || charSequence.length() == 0) {
            return null;
        }
        C2JG c2jgA00 = C2JB.A00(c479229a, C29452Dsr.A00);
        if (!AbstractC165627oS.A1Y(c2jgA00)) {
            return A05(c479229a, c2jgA00);
        }
        C41731sB c41731sBA01 = AbstractC480329m.A01(c479229a);
        C2I2 c2i2DGF = C71283Po.A00.DGF(AbstractC49822Hj.A05(A06));
        C4J2 c4j2 = c2i2DGF.A02;
        if (c4j2 instanceof C49932Hw) {
            f = ((C49932Hw) c4j2).A00;
        } else {
            if (!(c4j2 instanceof C36996Hgl)) {
                throw C18N.A16();
            }
            f = c2i2DGF.A00 * ((C36996Hgl) c4j2).A00;
        }
        int iA02 = c41731sBA01.A02(f) * (this.A01 - 1);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c479229a.A06);
        c22826AsKA05.A2R(A05(c479229a, c2jgA00));
        C22827AsL c22827AsL = c22826AsKA05.A01;
        c22827AsL.A09 = true;
        c22826AsKA05.A2P(12.0f);
        c22826AsKA05.A1C(iA02);
        c22827AsL.A03 = C28030DJb.A00;
        return c22826AsKA05.A2N();
    }
}
