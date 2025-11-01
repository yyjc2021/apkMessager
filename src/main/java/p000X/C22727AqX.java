package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.AqX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22727AqX {
    public static final C22727AqX A00 = new C22727AqX();

    public static final SpannableString A00(Context context, MigColorScheme migColorScheme, String str, boolean z) {
        C18O.A1L(str, 2, migColorScheme);
        C0DK c0dkA0H = AbstractC165637oT.A0H(context);
        c0dkA0H.A03(AbstractC18140lj.A0Y(str, " ", "\u00a0"));
        if (z) {
            c0dkA0H.A03("\u2060");
            int iApplyDimension = (int) TypedValue.applyDimension(1, 15.0f, ((Resources) C272118f.A01(65574)).getDisplayMetrics());
            Drawable drawableA0A = AbstractC22355AkG.A0F().A0A(EnumC34131dQ.A0x, migColorScheme.BMz());
            drawableA0A.setBounds(0, 0, iApplyDimension, iApplyDimension);
            AbstractC165617oR.A15(c0dkA0H, "\u00a0", new C36587HZx(drawableA0A, 2), 33);
        }
        return c0dkA0H.A00();
    }

    public final SpannableString A01(Context context, FbUserSession fbUserSession, MigColorScheme migColorScheme, String str, String str2, Function0 function0, int i, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC22361AkM.A0y(1, context, str2, migColorScheme);
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(A00(context, migColorScheme, str2, z));
        if (z2) {
            AbstractC165607oQ.A1H(spannableStringBuilderA0A, new TypefaceSpan(Typeface.create(Typeface.DEFAULT, 600, false)), 0, 33);
            AbstractC165607oQ.A1H(spannableStringBuilderA0A, new ForegroundColorSpan(migColorScheme.B7S()), 0, 33);
        }
        C0DK c0dkA0H = AbstractC165637oT.A0H(context);
        c0dkA0H.A02(i);
        if (function0 != null) {
            c0dkA0H.A04(SpannableString.valueOf(spannableStringBuilderA0A), str, new Object[]{new C22580Anz(migColorScheme, function0, 23)}, 33);
        } else {
            c0dkA0H.A07(str, SpannableString.valueOf(spannableStringBuilderA0A));
        }
        C0DK c0dkA0H2 = AbstractC165637oT.A0H(context);
        c0dkA0H2.A03(c0dkA0H.A00());
        return c0dkA0H2.A00();
    }
}
