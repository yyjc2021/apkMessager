package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableString;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.JtG */
/* loaded from: classes8.dex */
public abstract class AbstractC41985JtG {
    public static final String A00(C36881iW c36881iW) {
        if (c36881iW == null) {
            throw AnonymousClass001.A0O();
        }
        String strA0G = c36881iW.A0G(C1O2.NORMAL, "");
        C24750yX.A0C(strA0G);
        return strA0G;
    }

    public static final void A01(Context context, TextView textView, MigColorScheme migColorScheme) {
        boolean zA1Y = AbstractC22357AkI.A1Y(migColorScheme);
        CharSequence text = textView.getText();
        C24750yX.A0F(text);
        String strA0t = AbstractC18130li.A0V(text, "Terms of Service.", zA1Y) ? "Terms of Service." : AbstractC18130li.A0V(text, C18N.A0t(context, 2132033927), zA1Y) ? C18N.A0t(context, 2132033927) : text.toString();
        SpannableString spannableStringA0d = AbstractC36435HSq.A0d(text);
        C22580Anz c22580Anz = new C22580Anz(migColorScheme, context, 24);
        if (AbstractC18130li.A08(text, strA0t, zA1Y ? 1 : 0, zA1Y) > -1) {
            spannableStringA0d.setSpan(c22580Anz, AbstractC18130li.A08(text, strA0t, zA1Y ? 1 : 0, zA1Y), AbstractC18130li.A08(text, strA0t, zA1Y ? 1 : 0, zA1Y) + strA0t.length(), 33);
        }
        textView.setText(spannableStringA0d, TextView.BufferType.SPANNABLE);
        AbstractC36439HSu.A1E(textView);
        textView.setHighlightColor(zA1Y ? 1 : 0);
    }

    public static final void A02(AppCompatImageView appCompatImageView, FragmentActivity fragmentActivity) {
        C24750yX.A0G(appCompatImageView, 0);
        boolean zA04 = A04(fragmentActivity);
        int i = C01872._name_removed__res_0x7f180264;
        if (zA04) {
            i = C01872._name_removed__res_0x7f180265;
        }
        appCompatImageView.setColorFilter(fragmentActivity.getColor(i), PorterDuff.Mode.SRC_IN);
    }

    public static final void A03(QuickPerformanceLogger quickPerformanceLogger, String str, String str2, int i, int i2) {
        C24750yX.A0G(quickPerformanceLogger, 0);
        if (str != null) {
            quickPerformanceLogger.markerAnnotate(i, i2, "CARRIER_NAME_KEY", str);
        }
        if (str2 != null) {
            quickPerformanceLogger.markerAnnotate(i, i2, "FEATURE_KEY", str2);
        }
    }

    public static final boolean A04(FragmentActivity fragmentActivity) {
        return ((C33151bO) AbstractC29061Hl.A06(AbstractC22361AkM.A0B(fragmentActivity), 68393)).A00();
    }
}
