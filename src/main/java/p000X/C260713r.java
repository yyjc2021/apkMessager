package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.13r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C260713r {
    public static AnonymousClass158 A00;

    @NeverInline
    public static synchronized AnonymousClass158 A00() {
        AnonymousClass158 anonymousClass158;
        anonymousClass158 = A00;
        if (anonymousClass158 == null) {
            anonymousClass158 = new AnonymousClass158();
            A00 = anonymousClass158;
        }
        return anonymousClass158;
    }
}
