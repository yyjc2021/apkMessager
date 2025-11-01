package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8AF, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8AF {
    @NeverInline
    public static final C78303kQ A00(int i) {
        if (i <= 0) {
            return null;
        }
        return new C78303kQ(i, i, 2048.0f, 0.6666667f);
    }

    @NeverInline
    public static final C78303kQ A01(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        return new C78303kQ(i, i2, 2048.0f, 0.6666667f);
    }
}
