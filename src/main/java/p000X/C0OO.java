package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0OO, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0OO {
    public static void A00(Object obj) {
        if (obj == null) {
            throw new AssertionError();
        }
    }

    public static void A01(Object obj, String str) {
        if (obj == null) {
            throw AnonymousClass001.A0J(str);
        }
    }

    @NeverInline
    public static void A02(boolean z, String str) {
        if (!z) {
            throw AnonymousClass001.A0J(str);
        }
    }
}
