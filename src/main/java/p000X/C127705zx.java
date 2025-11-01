package p000X;

import android.graphics.PointF;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5zx */
/* loaded from: classes4.dex */
public final class C127705zx extends C7CJ {
    private float A00(C112065Mx c112065Mx, float f) {
        Object obj;
        Number number;
        Object obj2 = c112065Mx.A0E;
        if (obj2 == null || (obj = c112065Mx.A07) == null) {
            throw AnonymousClass001.A0P("Missing values for keyframe.");
        }
        C50936OhI c50936OhI = this.A02;
        if (c50936OhI != null && (number = (Number) c50936OhI.A01(obj2, obj, c112065Mx.A0A, c112065Mx.A06.floatValue(), f, A05(), this.A01)) != null) {
            return number.floatValue();
        }
        float fFloatValue = c112065Mx.A01;
        if (fFloatValue == -3987645.8f) {
            fFloatValue = ((Number) obj2).floatValue();
            c112065Mx.A01 = fFloatValue;
        }
        float fFloatValue2 = c112065Mx.A00;
        if (fFloatValue2 == -3987645.8f) {
            fFloatValue2 = ((Number) c112065Mx.A07).floatValue();
            c112065Mx.A00 = fFloatValue2;
        }
        PointF pointF = C5NB.A00;
        return fFloatValue + (f * (fFloatValue2 - fFloatValue));
    }

    @Override // p000X.AbstractC50930OhC
    public /* bridge */ /* synthetic */ Object A07(C112065Mx c112065Mx, float f) {
        return Float.valueOf(A00(c112065Mx, f));
    }

    @NeverInline
    public float A0D() {
        return A00(this.A06.Ahg(), A04());
    }
}
