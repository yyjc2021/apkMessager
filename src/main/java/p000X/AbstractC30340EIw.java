package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.EIw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30340EIw {
    @NeverInline
    public static void A00(C30280EGi c30280EGi, StringBuilder sb, boolean z) {
        String str;
        sb.append(z);
        sb.append(',');
        switch (c30280EGi.A01.intValue()) {
            case 0:
                str = "NOT_STARTED";
                break;
            case 1:
                str = "STARTED";
                break;
            default:
                str = "NETWORK_CONTENT_DISPLAYED";
                break;
        }
        sb.append(str);
    }
}
