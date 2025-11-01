package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.LEj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44960LEj {
    @NeverInline
    public static final C44961LEk A00(String str) {
        C24750yX.A0G(str, 0);
        try {
            return new C44961LEk(AbstractC44810L6p.A1b(str, 11));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
