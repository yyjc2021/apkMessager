package p000X;

import android.graphics.Path;
import android.graphics.PathMeasure;

/* renamed from: X.6QV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QV {
    public Path A00;
    public PathMeasure A01;
    public float[] A02;
    public final AbstractC56263RzF A03;
    public final C6QR A04;

    public C6QV(AbstractC56263RzF abstractC56263RzF, C6QR c6qr) {
        this.A03 = abstractC56263RzF;
        this.A04 = c6qr;
        if (abstractC56263RzF.A0b != null) {
            Path path = new Path();
            this.A00 = path;
            this.A01 = new PathMeasure(path, false);
            this.A02 = new float[((C158697cP[]) abstractC56263RzF.A0b.A00)[0].A02.length];
        }
    }
}
