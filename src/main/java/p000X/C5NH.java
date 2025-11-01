package p000X;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.5NH */
/* loaded from: classes4.dex */
public final class C5NH {
    public PointF A00;
    public boolean A01;
    public final List A02;

    public C5NH(PointF pointF, List list, boolean z) {
        this.A00 = pointF;
        this.A01 = z;
        this.A02 = new ArrayList(list);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ShapeData{numCurves=");
        sbA0k.append(this.A02.size());
        sbA0k.append("closed=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0f(sbA0k);
    }

    public C5NH() {
        this.A02 = new ArrayList();
    }
}
