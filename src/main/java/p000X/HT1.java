package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.facebook.orca.R;
import java.util.Locale;

/* loaded from: classes8.dex */
public abstract class HT1 extends Resources {
    public final Resources A00;

    public HT1(Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.A00 = resources;
        C1GQ.A00(this, HT1.class);
    }

    public CharSequence A02(int i) {
        return super.getQuantityText(R.plurals._name_removed__res_0x7f120039, i);
    }

    public void A03() {
        Resources resources = this.A00;
        A04(resources.getConfiguration(), resources.getDisplayMetrics());
    }

    public void A04(Configuration configuration, DisplayMetrics displayMetrics) {
        Resources resources = this.A00;
        Configuration configuration2 = resources.getConfiguration();
        DisplayMetrics displayMetrics2 = resources.getDisplayMetrics();
        if (configuration.equals(configuration2)) {
            configuration = configuration2;
        } else {
            Locale locale = configuration2.locale;
            configuration.setLocale(locale);
            Locale localeA01 = C05D.A01(locale);
            if (!localeA01.equals(locale)) {
                configuration.setLayoutDirection(localeA01);
            }
        }
        if (displayMetrics.equals((Object) displayMetrics2)) {
            displayMetrics = displayMetrics2;
        }
        updateConfiguration(configuration, displayMetrics);
    }

    public abstract C1GN A05(Context context);

    public void A06(Locale locale) {
        int i;
        C02M.A05("updateLocale", -340916930);
        try {
            Resources resources = this.A00;
            Configuration configuration = resources.getConfiguration();
            if (locale.equals(configuration.locale)) {
                i = 1951644376;
            } else {
                configuration.locale = locale;
                resources.updateConfiguration(configuration, resources.getDisplayMetrics());
                A03();
                i = 1081026940;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(1783237095);
            throw th;
        }
    }
}
