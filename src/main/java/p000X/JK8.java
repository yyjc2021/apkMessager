package p000X;

import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public abstract class JK8 {
    public static final C0K4 A04;
    public static final C0K4 A0B;
    public static final Pattern A0A = Pattern.compile("\\s+");
    public static final Pattern A07 = Pattern.compile("((?<=(^|\\W))((\uf000[a-z0-9_]+(\\.[a-z0-9_]+)*)|(\uf000)))", 2);
    public static final Pattern A01 = AbstractC36436HSr.A0s("((?<=(^|\\W))(@meta ai|(@[a-z0-9_]+(\\.[a-z0-9_]+)*)))", 2);
    public static final Pattern A02 = AbstractC36436HSr.A0s("(@\\[\\][\\u200a]?[0-9]+)", 2);
    public static final Pattern A00 = AbstractC36436HSr.A0s("(@[a-z0-9_]+(\\.[a-z0-9_]+)*)", 2);
    public static final Pattern A06 = AbstractC36436HSr.A0s("((?<=(^|\\W))(#[a-z0-9_]+(\\.[a-z0-9_]+)*))", 2);
    public static final Pattern A03 = AbstractC36436HSr.A0r("[\u2000-\u200a\u3000]+");
    public static final Pattern A05 = AbstractC36436HSr.A0s("\\$((\\d{1,3}(,\\d{3})*)|\\d+)(\\.\\d{1,2})?(?=\\s|\\.\\s|\\,\\s|$|\\.$|\\,$|\\?|\\!)", 2);
    public static final Pattern A09 = AbstractC36436HSr.A0s("^https?://www\\.threads\\.(?:com|net)/@([\\w\\-\\.]+)/post/([\\w\\-]+)/.*$", 2);
    public static final Pattern A08 = AbstractC36436HSr.A0s("^https?://www\\.meta\\.ai/@([\\w\\-\\.]+)/p/([\\w\\-]+)/?.*$", 2);

    static {
        Integer num = C0RG.A01;
        A04 = AnonymousClass016.A00(num, C43465Kfu.A00);
        A0B = AnonymousClass016.A00(num, C43466Kfv.A00);
    }
}
