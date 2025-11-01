package p000X;

import java.util.List;

/* renamed from: X.Hbh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36694Hbh {
    public static String A00(Integer num, List list) {
        char c = num == C0RG.A00 ? '/' : '|';
        StringBuilder sb = new StringBuilder();
        for (Object obj : list) {
            sb.append(c);
            sb.append(obj);
        }
        return sb.toString();
    }

    public static String A01(String str, String str2) {
        return (str2 == null || str2.equals("")) ? str : AbstractC10760Rg.A0k(str, "#", str2);
    }
}
