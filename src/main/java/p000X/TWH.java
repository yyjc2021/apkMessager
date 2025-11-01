package p000X;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TWH {
    public Map A00 = null;
    public final String A01;

    public TWH(String str) {
        this.A01 = str;
    }

    public static TWH A00() {
        return new TWH("errorCode");
    }

    public static TWH A01() {
        return new TWH("logEventKey");
    }

    public static TWH A02() {
        return new TWH("inferenceCommonLogEvent");
    }

    public static TWH A03(String str) {
        return new TWH(str);
    }

    public static C58543TMy A04(EnumC56721STe enumC56721STe, TWH twh) {
        twh.A0L(new C59380TnK(enumC56721STe, 1));
        return twh.A0K();
    }

    public static C58543TMy A05(EnumC56721STe enumC56721STe, TWH twh, int i) {
        twh.A0L(new C59380TnK(enumC56721STe, i));
        return twh.A0K();
    }

    public static C58543TMy A06(EnumC56721STe enumC56721STe, String str) {
        TWH twh = new TWH(str);
        twh.A0L(new C59380TnK(enumC56721STe, 2));
        return twh.A0K();
    }

    public static C58543TMy A07(EnumC56721STe enumC56721STe, String str) {
        TWH twh = new TWH(str);
        twh.A0L(new C59380TnK(enumC56721STe, 3));
        return twh.A0K();
    }

    public static C58543TMy A08(EnumC56721STe enumC56721STe, String str) {
        TWH twh = new TWH(str);
        twh.A0L(new C59380TnK(enumC56721STe, 4));
        return twh.A0K();
    }

    public static C58543TMy A09(EnumC56721STe enumC56721STe, String str) {
        TWH twh = new TWH(str);
        twh.A0L(new C59380TnK(enumC56721STe, 5));
        return twh.A0K();
    }

    public static C58543TMy A0A(EnumC56721STe enumC56721STe, String str) {
        TWH twh = new TWH(str);
        twh.A0L(new C59380TnK(enumC56721STe, 6));
        return twh.A0K();
    }

    public static C58543TMy A0B(EnumC56721STe enumC56721STe, String str) {
        TWH twh = new TWH(str);
        twh.A0L(new C59380TnK(enumC56721STe, 7));
        return twh.A0K();
    }

    public static C58543TMy A0C(EnumC56722STf enumC56722STf, TWH twh) {
        twh.A0L(new C59383TnN(enumC56722STf, 1));
        return twh.A0K();
    }

    public static C58543TMy A0D(EnumC56722STf enumC56722STf, TWH twh, int i) {
        twh.A0L(new C59383TnN(enumC56722STf, i));
        return twh.A0K();
    }

    public static C58543TMy A0E(EnumC56722STf enumC56722STf, String str) {
        TWH twh = new TWH(str);
        twh.A0L(new C59383TnN(enumC56722STf, 2));
        return twh.A0K();
    }

    public static C58543TMy A0F(EnumC56722STf enumC56722STf, String str) {
        TWH twh = new TWH(str);
        twh.A0L(new C59383TnN(enumC56722STf, 3));
        return twh.A0K();
    }

    public static C58543TMy A0G(EnumC56722STf enumC56722STf, String str) {
        TWH twh = new TWH(str);
        twh.A0L(new C59383TnN(enumC56722STf, 4));
        return twh.A0K();
    }

    public static C58543TMy A0H(EnumC56722STf enumC56722STf, String str) {
        TWH twh = new TWH(str);
        twh.A0L(new C59383TnN(enumC56722STf, 5));
        return twh.A0K();
    }

    public static C58543TMy A0I(EnumC56722STf enumC56722STf, String str) {
        TWH twh = new TWH(str);
        twh.A0L(new C59383TnN(enumC56722STf, 6));
        return twh.A0K();
    }

    public static C58543TMy A0J(EnumC56722STf enumC56722STf, String str) {
        TWH twh = new TWH(str);
        twh.A0L(new C59383TnN(enumC56722STf, 7));
        return twh.A0K();
    }

    public C58543TMy A0K() {
        String str = this.A01;
        Map map = this.A00;
        Map mapEmptyMap = map == null ? Collections.emptyMap() : Collections.unmodifiableMap(AbstractC50863Ofy.A12(map));
        C58543TMy c58543TMy = new C58543TMy();
        c58543TMy.A00 = str;
        c58543TMy.A01 = mapEmptyMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58543TMy;
    }

    public void A0L(Annotation annotation) {
        Map mapA0w = this.A00;
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
            this.A00 = mapA0w;
        }
        mapA0w.put(annotation.annotationType(), annotation);
    }
}
