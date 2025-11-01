package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes9.dex */
public final class LEE {
    public static final char[] A03 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public final C36724HcC A00;
    public final String A01;
    public final Map A02;

    @NeverInline
    public LEE(C36724HcC c36724HcC, String str, Map map) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A02 = map;
        this.A00 = c36724HcC;
    }

    private final void A00(StringBuilder sb, Object obj) {
        if (obj != null) {
            if ((obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof String) || (obj instanceof Enum)) {
                sb.append(obj);
                return;
            }
            if (obj instanceof List) {
                Iterator it = AbstractC12100Xa.A0m((Iterable) obj).iterator();
                while (it.hasNext()) {
                    A00(sb, it.next());
                }
            } else {
                if (!(obj instanceof Map)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    AnonymousClass001.A1D(obj, "Unexpected object value type ", sbA0k);
                    throw C18O.A0R(sbA0k);
                }
                Map map = (Map) obj;
                C24750yX.A0G(map, 0);
                for (Map.Entry entry : new TreeMap(map).entrySet()) {
                    A00(sb, entry.getKey());
                    A00(sb, entry.getValue());
                }
            }
        }
    }

    public String A01() throws NoSuchAlgorithmException {
        LBY lbyA01;
        C36724HcC c36724HcC = this.A00;
        if (c36724HcC != null && (lbyA01 = c36724HcC.A00.A01(this.A01)) != null) {
            return lbyA01.A01;
        }
        C1D3 c1d3 = (C1D3) AbstractC47542Mk8.A00.getValue();
        String strA01 = c1d3 != null ? c1d3.A01() : "";
        String strA00 = LD2.A00();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A01);
        sbA0k.append(":");
        Map map = this.A02;
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        A00(sbA0k2, map);
        AnonymousClass001.A1F(C24750yX.A03(sbA0k2), ":", "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093", sbA0k);
        sbA0k.append(":");
        sbA0k.append(strA01);
        if (strA00.length() > 0) {
            sbA0k.append(":");
            sbA0k.append(strA00);
        }
        String strA03 = C24750yX.A03(sbA0k);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        C24750yX.A0C(messageDigest);
        messageDigest.update(AbstractC44812L6r.A1Z(strA03));
        byte[] bArrDigest = messageDigest.digest();
        C24750yX.A0C(bArrDigest);
        char[] cArr = new char[40];
        int length = bArrDigest.length;
        for (int i = 0; i < length; i++) {
            int i2 = bArrDigest[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = A03;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LEE) {
                LEE lee = (LEE) obj;
                if (!C24750yX.areEqual(this.A01, lee.A01) || !C24750yX.areEqual(this.A02, lee.A02) || !C24750yX.areEqual(this.A00, lee.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, AbstractC93734aB.A03(this.A01)) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksCacheKeyInputs(appID=");
        sbA0k.append(this.A01);
        sbA0k.append(", params=");
        sbA0k.append(this.A02);
        sbA0k.append(", bloksBundleQueryStore=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
