package p000X;

import android.R;
import android.content.Context;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.composer.theme.customization.model.ThemeCustomizationPickerParams;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public class D4h {
    public final Context A00;
    public final Fragment A01;
    public final C0X0 A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final String A07;
    public final Function0 A08;

    public D4h(Context context, Fragment fragment, C0X0 c0x0, FbUserSession fbUserSession, String str, Function0 function0) {
        C18O.A1N(c0x0, 3, fbUserSession);
        this.A00 = context;
        this.A01 = fragment;
        this.A02 = c0x0;
        this.A03 = fbUserSession;
        this.A07 = str;
        this.A08 = function0;
        this.A06 = AbstractC165607oQ.A0J();
        this.A04 = AbstractC22354AkF.A0U(context);
        this.A05 = C273518x.A00(82601);
    }

    public static final void A00(D4h d4h, ThreadThemeInfo threadThemeInfo, ImmutableList immutableList, long j) {
        Window window;
        FragmentActivity activity = d4h.A01.getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            C43411vV.A02(window, 0);
        }
        ImmutableList.m410of();
        C2N6.A07(immutableList, "themeOptions");
        AbstractC26457Cdr.A00(new ThemeCustomizationPickerParams(null, threadThemeInfo, immutableList, j), d4h.A07, null, false, true, true, false, false, false, false).A0x(d4h.A02, "MessengerAccountThemePickerLauncherActivity");
    }

    public final void A01(ThreadThemeInfo threadThemeInfo, ImmutableList immutableList, Long l) {
        boolean z;
        this.A08.invoke();
        C0X0 c0x0 = this.A02;
        if (c0x0.A1S() || c0x0.A0B) {
            z = false;
        } else {
            if (l != null && immutableList != null) {
                String str = this.A07;
                if (!(!C24750yX.areEqual(str != null ? C24750yX.A04(str) : null, C24750yX.A04("FB_BENEFITS_CENTER")))) {
                    A00(this, threadThemeInfo, immutableList, l.longValue());
                    return;
                }
                long jLongValue = l.longValue();
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A04);
                C24750yX.A0G(migColorSchemeA0o, 0);
                CAd cAd = new CAd();
                ((B3P) cAd).A00 = migColorSchemeA0o;
                cAd.A00 = new C27327Csk((D0J) AbstractC272018e.A05(69529), this, threadThemeInfo, immutableList, jLongValue);
                D0J.A00(this.A03, "branded_chat_interstitial", "impression", "form", str, null);
                C0A7 c0a7 = new C0A7(c0x0);
                c0a7.A0S(cAd, CAd.__redex_internal_original_name, R.id.content);
                c0a7.A0N(cAd);
                c0a7.A06();
                return;
            }
            ((C27522Cwe) C273418w.A0D(this.A05)).A00(this.A01.mView, AbstractC165627oS.A0o(this.A04));
            z = true;
        }
        FragmentActivity activity = this.A01.getActivity();
        if (activity != null) {
            if (z) {
                AbstractC27672Czh.A01(activity);
            } else {
                activity.finish();
            }
        }
    }
}
