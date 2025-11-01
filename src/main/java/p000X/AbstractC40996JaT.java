package p000X;

import android.app.LocaleManager;
import android.os.LocaleList;

/* renamed from: X.JaT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40996JaT {
    public static LocaleList A00(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    public static void A01(LocaleList localeList, Object obj) {
        ((LocaleManager) obj).setApplicationLocales(localeList);
    }
}
