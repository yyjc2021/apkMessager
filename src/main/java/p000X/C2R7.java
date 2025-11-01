package p000X;

import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.Map;

@Deprecated
/* renamed from: X.2R7 */
/* loaded from: classes2.dex */
public class C2R7 {
    public C77173i9 A02;
    public C2L6 A03;
    public String A04;
    public Map A06;
    public boolean A07;
    public long A01 = -1;
    public String A05 = "AUTO_SET";
    public long A00 = -1;

    public C2R7(String str) {
        this.A04 = str;
    }

    public static AbstractC38141kx A00(C2R7 c2r7, String str) {
        Preconditions.checkArgument(!AbstractC29281Ij.A0A(str), "Invalid Key");
        C2L6 c2l6 = c2r7.A03;
        if (c2l6 == null) {
            return null;
        }
        return c2l6.A0G(str);
    }

    public static String A01(C2R7 c2r7) {
        String str;
        C2L6 c2l6 = new C2L6(C38941mF.A00);
        long j = c2r7.A01;
        synchronized (C5PY.class) {
            str = C5PY.A00.format(j / 1000.0d);
        }
        c2l6.A0r("time", str);
        c2l6.A0r("log_type", "client_event");
        c2l6.A0r("name", c2r7.A04);
        String str2 = c2r7.A05;
        if (str2 != null && str2 != "AUTO_SET") {
            c2r7.A0E("process", str2);
        }
        C77173i9 c77173i9 = c2r7.A02;
        if (c77173i9 != null) {
            c2r7.A09(c77173i9, "enabled_features");
        }
        C2L6 c2l62 = c2r7.A03;
        if (c2l62 != null) {
            c2l6.A0i(c2l62, "extra");
        }
        return c2l6.toString();
    }

    public static void A02(C2R7 c2r7) {
        if (c2r7.A03 == null) {
            c2r7.A03 = new C2L6(C38941mF.A00);
        }
    }

    public static void A03(C2R7 c2r7, Map map, boolean z) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof AbstractC38141kx) {
                    c2r7.A09((AbstractC38141kx) value, AnonymousClass001.A0j(entry));
                } else if (value instanceof String) {
                    c2r7.A0E((String) entry.getKey(), (String) value);
                } else if (z && (value instanceof Boolean)) {
                    c2r7.A0G(AnonymousClass001.A0j(entry), AnonymousClass001.A1U(value));
                } else {
                    c2r7.A0A(value, (String) entry.getKey());
                }
            }
        }
    }

    public String A07(String str) {
        AbstractC38141kx abstractC38141kxA00 = A00(this, str);
        if (abstractC38141kxA00 == null) {
            return null;
        }
        return abstractC38141kxA00.toString();
    }

    public String A08(String str) {
        AbstractC38141kx abstractC38141kxA00 = A00(this, str);
        if (abstractC38141kxA00 == null) {
            return null;
        }
        return abstractC38141kxA00.A0L();
    }

    public void A09(AbstractC38141kx abstractC38141kx, String str) {
        A02(this);
        this.A03.A0i(abstractC38141kx, str);
    }

    public void A0A(Object obj, String str) {
        if (obj != null) {
            A0E(str, obj.toString());
        }
    }

    public void A0B(String str, double d) {
        A02(this);
        this.A03.A0l(str, d);
    }

    public void A0C(String str, int i) {
        A02(this);
        this.A03.A0n(str, i);
    }

    public void A0D(String str, long j) {
        A02(this);
        this.A03.A0o(str, j);
    }

    public void A0E(String str, String str2) {
        A02(this);
        if (str2 != null) {
            this.A03.A0r(str, str2);
        }
    }

    public void A0F(String str, String str2) {
        Map mapA0w;
        synchronized (this) {
            mapA0w = this.A06;
            if (mapA0w == null) {
                mapA0w = AnonymousClass001.A0w();
                this.A06 = mapA0w;
            }
        }
        mapA0w.put(str, str2);
    }

    public void A0G(String str, boolean z) {
        A02(this);
        this.A03.A0s(str, z);
    }

    public boolean A0H() {
        Map map;
        synchronized (this) {
            map = this.A06;
        }
        if (map != null) {
            return map.containsKey("upload_this_event_now");
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{"client_event", this.A04, A08("pigeon_reserved_keyword_module")});
    }

    public String toString() {
        return AbstractC10760Rg.A12("client_event", ":", this.A04, ":", A08("pigeon_reserved_keyword_module"));
    }
}
