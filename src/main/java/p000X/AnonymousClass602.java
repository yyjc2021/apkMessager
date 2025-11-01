package p000X;

import android.graphics.PointF;

/* renamed from: X.602 */
/* loaded from: classes4.dex */
public final class AnonymousClass602 extends C7CJ {
    public static int A00(AnonymousClass602 anonymousClass602, C112065Mx c112065Mx, float f) {
        Object obj;
        Number number;
        Object obj2 = c112065Mx.A0E;
        if (obj2 == null || (obj = c112065Mx.A07) == null) {
            throw AnonymousClass001.A0P("Missing values for keyframe.");
        }
        C50936OhI c50936OhI = anonymousClass602.A02;
        if (c50936OhI != null && (number = (Number) c50936OhI.A01(obj2, obj, c112065Mx.A0A, c112065Mx.A06.floatValue(), f, anonymousClass602.A05(), anonymousClass602.A01)) != null) {
            return number.intValue();
        }
        int iIntValue = c112065Mx.A03;
        if (iIntValue == 784923401) {
            iIntValue = ((Number) obj2).intValue();
            c112065Mx.A03 = iIntValue;
        }
        int iIntValue2 = c112065Mx.A02;
        if (iIntValue2 == 784923401) {
            iIntValue2 = ((Number) c112065Mx.A07).intValue();
            c112065Mx.A02 = iIntValue2;
        }
        PointF pointF = C5NB.A00;
        return (int) (iIntValue + (f * (iIntValue2 - iIntValue)));
    }

    @Override // p000X.AbstractC50930OhC
    public /* bridge */ /* synthetic */ Object A07(C112065Mx c112065Mx, float f) {
        return Integer.valueOf(A00(this, c112065Mx, f));
    }
}
