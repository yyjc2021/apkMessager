package p000X;

import java.util.Map;

/* renamed from: X.3yg */
/* loaded from: classes3.dex */
public final class C85563yg {
    public static final void A00(C85543ye c85543ye, int i) {
        c85543ye.A00((byte) (i & 255));
        c85543ye.A00((byte) ((65280 & i) >> 8));
        c85543ye.A00((byte) ((16711680 & i) >> 16));
        c85543ye.A00((byte) ((i & (-16777216)) >> 24));
    }

    public static final void A01(C85543ye c85543ye, long j) {
        c85543ye.A00((byte) (255 & j));
        c85543ye.A00((byte) ((65280 & j) >> 8));
        c85543ye.A00((byte) ((16711680 & j) >> 16));
        c85543ye.A00((byte) ((4278190080L & j) >> 24));
        c85543ye.A00((byte) ((1095216660480L & j) >> 32));
        c85543ye.A00((byte) ((280375465082880L & j) >> 40));
        c85543ye.A00((byte) ((71776119061217280L & j) >> 48));
        c85543ye.A00((byte) ((j & (-72057594037927936L)) >> 56));
    }

    public final void A02(C85543ye c85543ye, String str) {
        C24750yX.A0G(str, 1);
        byte[] bytes = str.getBytes(AbstractC90904Mc.A01);
        C24750yX.A0C(bytes);
        int length = bytes.length;
        A00(c85543ye, length);
        int i = c85543ye.A00 + length;
        byte[] bArr = c85543ye.A01;
        int length2 = bArr.length;
        if (i >= length2) {
            byte[] bArr2 = new byte[(length2 + length) * 2];
            c85543ye.A01 = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        System.arraycopy(bytes, 0, c85543ye.A01, c85543ye.A00, length);
        c85543ye.A00 += length;
    }

    public final void A03(C85543ye c85543ye, Map map) {
        if (map == null) {
            A00(c85543ye, 0);
            return;
        }
        A00(c85543ye, map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            A02(c85543ye, str);
            A02(c85543ye, str2);
        }
    }
}
