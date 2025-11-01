package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56022ep {
    public final Integer A00;
    public final String A01;
    public final String A02;
    public final Map A03;

    public C56022ep(Integer num, String str, String str2, Map map) {
        this.A02 = str;
        this.A01 = str2;
        this.A03 = map == null ? new HashMap() : new HashMap(map);
        this.A00 = num;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.A01;
        if (str != null && !str.isEmpty()) {
            sb.append(str);
        }
        String str2 = this.A02;
        if (str2 != null && !str2.isEmpty()) {
            if (sb.length() > 0) {
                sb.append(":");
            }
            sb.append(str2);
        }
        return sb.toString();
    }
}
