package p000X;

import android.content.res.Resources;
import android.text.SpannableString;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public abstract class D22 {
    public static final C273418w A00 = C273518x.A00(68618);

    public static final SpannableString A00(Resources resources, MigColorScheme migColorScheme) throws Resources.NotFoundException {
        C0DK c0dk = new C0DK(resources);
        c0dk.A03(resources.getString(2132021725));
        String string = resources.getString(2132021726);
        C99o c99o = new C99o("https://www.facebook.com/communitystandards");
        c99o.A02 = false;
        c99o.A03 = false;
        return AbstractC22364AkP.A08(c0dk, migColorScheme, c99o, string);
    }
}
