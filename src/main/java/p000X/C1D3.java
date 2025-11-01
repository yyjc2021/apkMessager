package p000X;

import android.util.LruCache;
import com.facebook.endtoend.EndToEnd;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1D3 */
/* loaded from: classes2.dex */
public final class C1D3 {
    public final LruCache A00;
    public final LruCache A01;
    public final C1D5 A02;
    public final AtomicReference A03;
    public final InterfaceC12750aj A04;
    public static final Locale A06 = Locale.US;
    public static final Locale A05 = Locale.ENGLISH;
    public static final Locale A07 = new Locale("fb", "HA");

    public C1D3() {
        C1D5 c1d5 = (C1D5) C272118f.A01(65799);
        C62752sj c62752sj = new C62752sj(0);
        this.A02 = c1d5;
        this.A04 = c62752sj;
        this.A00 = new LruCache(5);
        this.A01 = new LruCache(5);
        this.A03 = new AtomicReference();
    }

    public static boolean A00() {
        C0M4 c0m4 = ((C33071bG) AbstractC272018e.A05(67680)).A00.A00;
        return ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).Ac4(36311414458879029L) || ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).Ac4(36311414458944566L);
    }

    public String A01() {
        Locale localeA06 = (Locale) this.A03.get();
        if (localeA06 == null) {
            localeA06 = A06(A04());
        }
        return AbstractC33061bF.A02(localeA06);
    }

    public String A02() {
        String str;
        String strA01 = A01();
        if (A00()) {
            Integer numA02 = ((C77413if) C272118f.A01(132462)).A02();
            if (numA02 != C0RG.A0C) {
                str = numA02 == C0RG.A01 ? "Qaau" : "Qaag";
            }
            String[] strArrSplit = strA01.split("_", 2);
            return AbstractC10760Rg.A12(strArrSplit[0], "_", str, "_", strArrSplit[1]);
        }
        return strA01;
    }

    public Locale A03() {
        Locale localeA06 = A06(A04());
        return "fil".equals(localeA06.getLanguage()) ? new Locale("tl", localeA06.getCountry()) : localeA06;
    }

    public Locale A04() {
        Locale locale = (Locale) this.A04.get();
        if (EndToEnd.isRunningEndToEndTest()) {
            String strA01 = EndToEnd.A01("fb.e2e.e2e_locale", false, false);
            if (strA01 == null) {
                strA01 = AbstractC12590aM.A02("fb.e2e.e2e_locale");
            }
            if (strA01 != null) {
                Locale locale2 = A07;
                if (locale2.toString().equals(strA01)) {
                    locale = locale2;
                } else {
                    String[] strArrSplit = strA01.split("_");
                    int length = strArrSplit.length;
                    if (length == 1) {
                        locale2 = new Locale(strArrSplit[0]);
                    } else if (length == 2) {
                        locale2 = new Locale(strArrSplit[0], strArrSplit[1]);
                    }
                    locale = locale2;
                }
            }
        }
        Object obj = this.A02.A03.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        Set set = (Set) obj;
        if (!set.isEmpty() && !set.contains(locale.getLanguage())) {
            LruCache lruCache = this.A00;
            Object locale3 = lruCache.get(locale);
            if (locale3 == null) {
                locale3 = new Locale(locale.getLanguage(), locale.getCountry());
                lruCache.put(locale, locale3);
            }
            if (!set.contains(locale3.toString()) && !locale.toString().equals(A07.toString())) {
                locale = A06;
            }
        }
        return ("my_MM".equals(locale.toString()) && ((C77413if) C272118f.A01(132462)).A02() == C0RG.A0C) ? new Locale("en", "US") : locale;
    }

    public Locale A05() {
        Locale localeA04 = (Locale) this.A03.get();
        if (localeA04 == null) {
            localeA04 = A04();
        }
        String language = localeA04.getLanguage();
        return (language.equals("fb") || language.equals("qz")) ? new Locale("en", localeA04.getCountry(), localeA04.getVariant()) : localeA04;
    }

    public Locale A06(Locale locale) {
        Object obj = this.A02.A03.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        Set set = (Set) obj;
        if (set.isEmpty()) {
            return locale;
        }
        LruCache lruCache = this.A00;
        Locale locale2 = (Locale) lruCache.get(locale);
        if (locale2 == null) {
            locale2 = new Locale(locale.getLanguage(), locale.getCountry());
            lruCache.put(locale, locale2);
        }
        if (set.contains(locale2.toString())) {
            return locale2;
        }
        String language = locale.getLanguage();
        if (!set.contains(language)) {
            return A05;
        }
        LruCache lruCache2 = this.A01;
        Locale locale3 = (Locale) lruCache2.get(language);
        if (locale3 != null) {
            return locale3;
        }
        Locale locale4 = new Locale(language);
        lruCache2.put(language, locale4);
        return locale4;
    }

    @NeverInline
    public Set A07() {
        Object obj = this.A02.A03.get();
        if (obj != null) {
            return (Set) obj;
        }
        throw AnonymousClass001.A0O();
    }
}
