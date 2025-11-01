package p000X;

import java.util.HashMap;

/* renamed from: X.6bT */
/* loaded from: classes4.dex */
public final class C137016bT {
    public C179938d4 A00;
    public final HashMap A01 = new HashMap();

    public final C180058dK A00(String str) {
        if (!str.equals("sticker_suggestions")) {
            HashMap map = this.A01;
            if (map.containsKey(str)) {
                return (C180058dK) map.get(str);
            }
        }
        C179938d4 c179938d4 = this.A00;
        if (c179938d4 == null) {
            return null;
        }
        C180058dK c180058dKAfS = c179938d4.A00.A00.AfS(str);
        if (c180058dKAfS == null) {
            return c180058dKAfS;
        }
        this.A01.put(str, c180058dKAfS);
        return c180058dKAfS;
    }
}
