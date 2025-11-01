package p000X;

import android.graphics.PointF;
import java.util.List;

/* renamed from: X.5zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C127685zv extends C7CJ {
    public final PointF A00;

    public C127685zv(List list) {
        super(list);
        this.A00 = new PointF();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.AbstractC50930OhC
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public PointF A08(C112065Mx c112065Mx, float f, float f2, float f3) {
        Object obj;
        PointF pointF;
        Object obj2 = c112065Mx.A0E;
        if (obj2 == null || (obj = c112065Mx.A07) == null) {
            throw AnonymousClass001.A0P("Missing values for keyframe.");
        }
        PointF pointF2 = (PointF) obj2;
        PointF pointF3 = (PointF) obj;
        C50936OhI c50936OhI = this.A02;
        if (c50936OhI != null && (pointF = (PointF) c50936OhI.A01(pointF2, pointF3, c112065Mx.A0A, c112065Mx.A06.floatValue(), f, A05(), this.A01)) != null) {
            return pointF;
        }
        PointF pointF4 = this.A00;
        float f4 = pointF2.x;
        float f5 = f4 + (f2 * (pointF3.x - f4));
        float f6 = pointF2.y;
        pointF4.set(f5, f6 + (f3 * (pointF3.y - f6)));
        return pointF4;
    }

    @Override // p000X.AbstractC50930OhC
    public /* bridge */ /* synthetic */ Object A07(C112065Mx c112065Mx, float f) {
        return A08(c112065Mx, f, f, f);
    }
}
