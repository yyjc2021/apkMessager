package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: X.4Cr */
/* loaded from: classes3.dex */
public class C4Cr {
    public final Context A00;
    public final C1D3 A01;

    public C4Cr(Context context, C1D3 c1d3) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c1d3, 2);
        this.A00 = context;
        this.A01 = c1d3;
    }

    public final ImmutableCollection A00() {
        Locale[] availableLocales = Locale.getAvailableLocales();
        C24750yX.A0C(availableLocales);
        String[] locales = Resources.getSystem().getAssets().getLocales();
        if (locales == null) {
            throw AnonymousClass001.A0O();
        }
        C1F6 c1f6 = new C1F6();
        for (Locale locale : availableLocales) {
            if (!C24750yX.areEqual(locale.getLanguage(), "gu") && !C24750yX.areEqual(locale.getLanguage(), "pa")) {
                c1f6.A08(locale.toString());
                c1f6.A08(locale.getLanguage());
            }
        }
        for (String str : locales) {
            Locale localeA00 = C05D.A00(str);
            c1f6.A08(localeA00.toString());
            c1f6.A08(localeA00.getLanguage());
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        C24750yX.A0C(immutableSetBuild);
        Set setA07 = this.A01.A07();
        C24750yX.A0C(setA07);
        TreeMap treeMap = new TreeMap();
        Iterator it = setA07.iterator();
        while (it.hasNext()) {
            Locale localeA002 = C05D.A00(AnonymousClass001.A0h(it));
            Locale localeA01 = C05D.A01(localeA002);
            if (!immutableSetBuild.contains(localeA01.toString())) {
                boolean zContains = immutableSetBuild.contains(localeA01.getLanguage());
                String language = localeA002.getLanguage();
                if (zContains) {
                    if (!C24750yX.areEqual(language, "zh")) {
                        treeMap.put(localeA002.getLanguage(), new Locale(localeA002.getLanguage()));
                    }
                } else if (C24750yX.areEqual(language, "fb") || (C24750yX.areEqual(localeA002.getLanguage(), "qz") && immutableSetBuild.contains("my"))) {
                }
            }
            treeMap.put(localeA002.toString(), localeA002);
        }
        Collection collectionValues = ImmutableMap.copyOf((Map) treeMap).values();
        C24750yX.A0C(collectionValues);
        return (ImmutableCollection) collectionValues;
    }

    public final void A01(String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return;
        }
        Locale localeA00 = C05D.A00(str);
        C02M.A05("LanguageSwitcherCommon.setAppLocale", -674763843);
        try {
            Context context = this.A00;
            Resources resources = context.getResources();
            Configuration configuration = resources.getConfiguration();
            if (!C24750yX.areEqual(localeA00, configuration.locale)) {
                configuration.locale = localeA00;
                resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            Locale localeA01 = C05D.A01(localeA00);
            C1D3 c1d3 = this.A01;
            if ((!c1d3.A07().contains(localeA00.getLanguage()) && !c1d3.A07().contains(localeA00.toString())) || (applicationInfo.flags & 4194304) == 0) {
                localeA01 = Locale.US;
            }
            Resources resources2 = context.getResources();
            Configuration configuration2 = resources2.getConfiguration();
            configuration2.setLayoutDirection(localeA01);
            resources2.updateConfiguration(configuration2, resources2.getDisplayMetrics());
            Locale.setDefault(C05D.A01(localeA00));
            C02M.A00(-1286436675);
        } catch (Throwable th) {
            C02M.A00(1669974185);
            throw th;
        }
    }
}
