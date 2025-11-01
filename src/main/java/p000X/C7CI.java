package p000X;

import android.graphics.PointF;

/* renamed from: X.7CI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7CI extends C7CJ {
    public C5N6 A00;

    @Override // p000X.AbstractC50930OhC
    public /* bridge */ /* synthetic */ Object A07(C112065Mx c112065Mx, float f) {
        Object obj;
        Object objA01;
        Object obj2 = c112065Mx.A0E;
        if (obj2 == null || (obj = c112065Mx.A07) == null) {
            throw AnonymousClass001.A0P("Missing values for keyframe.");
        }
        C5N6 c5n6 = (C5N6) obj2;
        C5N6 c5n62 = (C5N6) obj;
        C50936OhI c50936OhI = this.A02;
        if (c50936OhI != null && (objA01 = c50936OhI.A01(c5n6, c5n62, c112065Mx.A0A, c112065Mx.A06.floatValue(), f, A05(), this.A01)) != null) {
            return objA01;
        }
        C5N6 c5n63 = this.A00;
        float f2 = c5n6.A00;
        float f3 = c5n62.A00;
        PointF pointF = C5NB.A00;
        float f4 = f2 + (f * (f3 - f2));
        float f5 = c5n6.A01;
        float f6 = f5 + (f * (c5n62.A01 - f5));
        c5n63.A00 = f4;
        c5n63.A01 = f6;
        return c5n63;
    }
}
