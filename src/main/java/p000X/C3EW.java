package p000X;

import android.content.res.Resources;
import java.util.Locale;

/* renamed from: X.3EW, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3EW {
    public static final boolean A00(Resources resources) {
        Locale locale = resources.getConfiguration().locale;
        return AbstractC061004r.A0I(locale.getLanguage(), new String[]{new Locale("hi").getLanguage(), new Locale("th").getLanguage(), new Locale("uk").getLanguage()});
    }
}
