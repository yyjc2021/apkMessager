package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.SpannableString;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class GQ1 {
    public static final GQ1 A00 = new GQ1();

    public static final boolean A00(Context context) {
        PackageManager packageManager = context.getPackageManager();
        return packageManager != null && (C0Nt.A05(packageManager, "com.facebook.stella", true) || C0Nt.A05(packageManager, AnonymousClass000.A00(19), true));
    }

    public final SpannableString A01(Context context, MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2, Integer num, String str, String str2) {
        String str3 = str;
        AbstractC93764aE.A0k(2, migColorScheme, charSequence, num);
        AbstractC22360AkL.A1P(str3, str2);
        boolean zA00 = A00(context);
        if (zA00) {
            str3 = str2;
        }
        NKb.A01((NKb) AbstractC272018e.A05(101326), Boolean.valueOf(zA00), num);
        C0DK c0dkA0D = AbstractC22361AkM.A0D(context, charSequence);
        c0dkA0D.A03(charSequence2);
        AbstractC165617oR.A15(c0dkA0D, str3, AbstractC165627oS.A0p().A00(context, new ViewOnClickListenerC48799NbC(0, context, num, A00(context)), C29V.A07, migColorScheme, C0RG.A00, str3), 33);
        return c0dkA0D.A00();
    }
}
