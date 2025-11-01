package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4pE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C101804pE {
    public static final Object A00 = new Object();
    public static volatile C101804pE A01;

    public static String A00(String tag) {
        int length = tag.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            tag = tag.substring(0, 20);
        }
        sb.append(tag);
        return sb.toString();
    }

    @NeverInline
    public static void A01() {
        synchronized (A00) {
            if (A01 == null) {
                A01 = new C101804pE();
            }
        }
    }
}
