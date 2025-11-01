package p000X;

import com.facebook.yoga.YogaNative;

/* renamed from: X.2Gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49682Gt extends C4FT {
    public long A00;

    public C49682Gt(int i) {
        long jJni_YGConfigNewJNI = YogaNative.jni_YGConfigNewJNI();
        if (jJni_YGConfigNewJNI == 0) {
            throw AnonymousClass001.A0P("Failed to allocate native memory");
        }
        this.A00 = jJni_YGConfigNewJNI;
    }

    public void finalize() {
        int iA03 = C0DX.A03(-1238630231);
        try {
            long j = this.A00;
            if (j != 0) {
                this.A00 = 0L;
                YogaNative.jni_YGConfigFreeJNI(j);
            }
            C0DX.A09(649301970, iA03);
        } catch (Throwable th) {
            C0DX.A09(184493016, iA03);
            throw th;
        }
    }

    public C49682Gt() {
        this(0);
    }
}
