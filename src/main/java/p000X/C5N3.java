package p000X;

import android.graphics.Path;
import android.graphics.PointF;

/* renamed from: X.5N3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5N3 extends C112065Mx {
    public Path A00;
    public final C112065Mx A01;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5N3(C111875Me c111875Me, C112065Mx c112065Mx) {
        Object obj = c112065Mx.A0E;
        Object obj2 = c112065Mx.A07;
        super(c112065Mx.A0B, c112065Mx.A0C, c112065Mx.A0D, c111875Me, c112065Mx.A06, obj, obj2, c112065Mx.A0A);
        this.A01 = c112065Mx;
        A03();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03() {
        boolean z;
        Object obj;
        Object obj2;
        Object obj3 = this.A07;
        if (obj3 == null || (obj2 = this.A0E) == null) {
            z = false;
        } else {
            PointF pointF = (PointF) obj3;
            boolean zEquals = ((PointF) obj2).equals(pointF.x, pointF.y);
            z = true;
            if (!zEquals) {
            }
        }
        Object obj4 = this.A0E;
        if (obj4 == null || (obj = this.A07) == null || z) {
            return;
        }
        PointF pointF2 = (PointF) obj4;
        PointF pointF3 = (PointF) obj;
        C112065Mx c112065Mx = this.A01;
        PointF pointF4 = c112065Mx.A04;
        PointF pointF5 = c112065Mx.A05;
        Path path = new Path();
        path.moveTo(pointF2.x, pointF2.y);
        if (pointF4 == null || pointF5 == null || (pointF4.length() == 0.0f && pointF5.length() == 0.0f)) {
            path.lineTo(pointF3.x, pointF3.y);
        } else {
            float f = pointF4.x + pointF2.x;
            float f2 = pointF2.y + pointF4.y;
            float f3 = pointF3.x;
            float f4 = f3 + pointF5.x;
            float f5 = pointF3.y;
            path.cubicTo(f, f2, f4, f5 + pointF5.y, f3, f5);
        }
        this.A00 = path;
    }
}
