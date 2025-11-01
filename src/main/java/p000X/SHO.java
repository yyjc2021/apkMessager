package p000X;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;

/* loaded from: classes11.dex */
public final class SHO extends AbstractC56265RzH {
    public float A00;
    public Paint A01;
    public Path A02;
    public Path A03;
    public Path A04;
    public Path A05;
    public PathMeasure A06;
    public boolean A07;
    public boolean A08;

    @Override // p000X.AbstractC56265RzH
    public void A07() {
        super.A07();
        Path path = this.A02;
        if (path != null) {
            path.rewind();
        }
        Path path2 = this.A05;
        if (path2 != null) {
            path2.rewind();
        }
    }
}
