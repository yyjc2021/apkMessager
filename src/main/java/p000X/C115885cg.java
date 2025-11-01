package p000X;

import java.util.HashSet;

/* renamed from: X.5cg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115885cg {
    public static String A00 = "goog.exo.core";
    public static boolean A01 = true;
    public static final HashSet A02 = new HashSet();

    public static synchronized void A00(String str) {
        if (A02.add(str)) {
            A00 = AbstractC10760Rg.A0k(A00, ", ", str);
        }
    }
}
