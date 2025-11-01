package p000X;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class TNw {
    public static SRU A00(C56681SRk c56681SRk, String str) throws UnsupportedEncodingException {
        C1ZW.A02(c56681SRk);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Map mapA00 = AbstractC48604NBw.A00(new URI(C18Q.A0H("?", str)));
            SRU sru = new SRU();
            sru.A05 = AnonymousClass001.A0c(ECE.A00(218), mapA00);
            sru.A03 = AnonymousClass001.A0c(ECE.A00(93), mapA00);
            sru.A00 = AnonymousClass001.A0c(ECE.A00(217), mapA00);
            sru.A02 = AnonymousClass001.A0c(ECE.A00(94), mapA00);
            sru.A04 = AnonymousClass001.A0c("utm_term", mapA00);
            sru.A01 = AnonymousClass001.A0c("utm_id", mapA00);
            sru.A06 = AnonymousClass001.A0c("anid", mapA00);
            sru.A07 = AnonymousClass001.A0c("gclid", mapA00);
            sru.A08 = AnonymousClass001.A0c("dclid", mapA00);
            sru.A09 = AnonymousClass001.A0c("aclid", mapA00);
            return sru;
        } catch (URISyntaxException e) {
            c56681SRk.A0J("No valid campaign data found", e);
            return null;
        }
    }

    public static String A01(Locale locale) {
        if (locale == null) {
            return null;
        }
        String language = locale.getLanguage();
        if (TextUtils.isEmpty(language)) {
            return null;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(language.toLowerCase(locale));
        if (!TextUtils.isEmpty(locale.getCountry())) {
            sbA0k.append("-");
            sbA0k.append(locale.getCountry().toLowerCase(locale));
        }
        return sbA0k.toString();
    }

    public static void A02(Map map, String str, String str2) {
        if (str2 == null || map.containsKey(str)) {
            return;
        }
        map.put(str, str2);
    }
}
