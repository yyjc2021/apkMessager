package p000X;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* renamed from: X.Ovb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51569Ovb extends C7CJ {
    public C5N3 A00;
    public final PathMeasure A01;
    public final PointF A02;
    public final float[] A03;
    public final float[] A04;

    public C51569Ovb(List list) {
        super(list);
        this.A02 = new PointF();
        this.A03 = new float[2];
        this.A04 = new float[2];
        this.A01 = new PathMeasure();
    }

    @Override // p000X.AbstractC50930OhC
    public /* bridge */ /* synthetic */ Object A07(C112065Mx c112065Mx, float f) {
        float f2;
        float f3;
        C5N3 c5n3 = (C5N3) c112065Mx;
        Path path = c5n3.A00;
        if (path == null) {
            return c112065Mx.A0E;
        }
        C50936OhI c50936OhI = super.A02;
        if (c50936OhI != null) {
            Object objA01 = c50936OhI.A01(c5n3.A0E, c5n3.A07, c5n3.A0A, c5n3.A06.floatValue(), A05(), f, super.A01);
            if (objA01 != null) {
                return objA01;
            }
        }
        if (this.A00 != c5n3) {
            this.A01.setPath(path, false);
            this.A00 = c5n3;
        }
        PathMeasure pathMeasure = this.A01;
        float length = pathMeasure.getLength();
        float f4 = f * length;
        float[] fArr = this.A03;
        float[] fArr2 = this.A04;
        pathMeasure.getPosTan(f4, fArr, fArr2);
        PointF pointF = this.A02;
        pointF.set(fArr[0], fArr[1]);
        if (f4 < 0.0f) {
            f2 = fArr2[0] * f4;
            f3 = fArr2[1] * f4;
        } else {
            if (f4 <= length) {
                return pointF;
            }
            float f5 = f4 - length;
            f2 = fArr2[0] * f5;
            f3 = fArr2[1] * f5;
        }
        pointF.offset(f2, f3);
        return pointF;
    }
}
