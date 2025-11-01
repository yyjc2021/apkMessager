package p000X;

import java.util.Map;

/* loaded from: classes5.dex */
public final class A22 {
    public static final A22 A01 = new A22();
    public final Map A00 = AnonymousClass001.A0w();

    public String A00(Integer num) {
        String strA0e = C18O.A0e();
        this.A00.put(num.intValue() != 0 ? "link_redirect" : "profile_redirect", strA0e);
        return strA0e;
    }

    public String A01(Integer num) {
        Map map = this.A00;
        String str = num.intValue() != 0 ? "link_redirect" : "profile_redirect";
        return !map.containsKey(str) ? A00(num) : AnonymousClass001.A0c(str, map);
    }
}
