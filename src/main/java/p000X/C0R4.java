package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0R4, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0R4 extends C05B {
    @NeverInline
    public static final boolean A01(char c, char c2, boolean z) {
        char upperCase;
        char upperCase2;
        return c == c2 || (z && ((upperCase = Character.toUpperCase(c)) == (upperCase2 = Character.toUpperCase(c2)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)));
    }
}
