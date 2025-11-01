package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3jV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC77843jV {
    @NeverInline
    public static final C3jX A00(String str) {
        for (C3jX c3jX : C3jX.values()) {
            if (C24750yX.areEqual(c3jX.dbValue, str)) {
                return c3jX;
            }
        }
        return null;
    }
}
