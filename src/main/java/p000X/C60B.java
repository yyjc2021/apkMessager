package p000X;

import android.graphics.PointF;

/* renamed from: X.60B */
/* loaded from: classes4.dex */
public final class C60B extends C7CJ {
    public static int A00(C60B c60b, C112065Mx c112065Mx, float f) {
        Object obj;
        Float f2;
        Number number;
        Object obj2 = c112065Mx.A0E;
        if (obj2 == null || (obj = c112065Mx.A07) == null) {
            throw AnonymousClass001.A0P("Missing values for keyframe.");
        }
        C50936OhI c50936OhI = c60b.A02;
        if (c50936OhI != null && (f2 = c112065Mx.A06) != null && (number = (Number) c50936OhI.A01(obj2, obj, c112065Mx.A0A, f2.floatValue(), f, c60b.A05(), c60b.A01)) != null) {
            return number.intValue();
        }
        PointF pointF = C5NB.A00;
        return AbstractC53793QbP.A02(Math.max(0.0f, Math.min(1.0f, f)), AnonymousClass001.A01(obj2), AnonymousClass001.A01(c112065Mx.A07));
    }

    @Override // p000X.AbstractC50930OhC
    public /* bridge */ /* synthetic */ Object A07(C112065Mx c112065Mx, float f) {
        return Integer.valueOf(A00(this, c112065Mx, f));
    }
}
