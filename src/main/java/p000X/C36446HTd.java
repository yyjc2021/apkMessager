package p000X;

import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HTd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C36446HTd {
    public final InterfaceC162187iK A00;

    @NeverInline
    public C36446HTd(InterfaceC162187iK interfaceC162187iK) {
        C24750yX.A0G(interfaceC162187iK, 1);
        this.A00 = interfaceC162187iK;
    }

    public Drawable A00(Resources resources, Drawable drawable, C53F c53f) {
        C53V c53v = ((HTG) c53f).A05;
        return C112685Pw.A00.A03(resources, drawable, ((HTG) c53f).A04, c53v);
    }

    public void A01(C111675Lk c111675Lk, C53F c53f) {
        C24750yX.A0G(c111675Lk, 0);
        InterfaceC84623wX interfaceC84623wX = ((HTG) c53f).A01;
        C24750yX.A0G(interfaceC84623wX, 0);
        if (!AbstractC54002ao.A01(c111675Lk.A04, interfaceC84623wX)) {
            c111675Lk.A04 = interfaceC84623wX;
            c111675Lk.A05 = null;
            C111675Lk.A00(c111675Lk);
            c111675Lk.invalidateSelf();
        }
        PointF pointF = ((HTG) c53f).A00;
        if (!AbstractC54002ao.A01(c111675Lk.A03, pointF)) {
            if (pointF == null) {
                c111675Lk.A03 = null;
            } else {
                PointF pointF2 = c111675Lk.A03;
                if (pointF2 == null) {
                    pointF2 = new PointF();
                    c111675Lk.A03 = pointF2;
                }
                pointF2.set(pointF);
            }
            C111675Lk.A00(c111675Lk);
            c111675Lk.invalidateSelf();
        }
        c111675Lk.setColorFilter(c53f.A05);
    }
}
