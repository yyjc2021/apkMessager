package p000X;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;

/* renamed from: X.Hsd */
/* loaded from: classes8.dex */
public final class C37544Hsd extends C4CK {
    public final /* synthetic */ C39312Imk A02;
    public final Calendar A01 = AbstractC41945JsE.A02(null);
    public final Calendar A00 = AbstractC41945JsE.A02(null);

    public C37544Hsd(C39312Imk c39312Imk) {
        this.A02 = c39312Imk;
    }

    @Override // p000X.C4CK
    public void A04(Canvas canvas, C43651vw c43651vw, RecyclerView recyclerView) {
        Object obj;
        C4K7 c4k7 = recyclerView.A0H;
        if (c4k7 instanceof C37494Hrp) {
            AbstractC882949k abstractC882949k = recyclerView.A0K;
            if (abstractC882949k instanceof GridLayoutManager) {
                C37494Hrp c37494Hrp = (C37494Hrp) c4k7;
                GridLayoutManager gridLayoutManager = (GridLayoutManager) abstractC882949k;
                C39312Imk c39312Imk = this.A02;
                Iterator it = AnonymousClass001.A0t().iterator();
                while (it.hasNext()) {
                    C82663sU c82663sU = (C82663sU) it.next();
                    Object obj2 = c82663sU.A00;
                    if (obj2 != null && (obj = c82663sU.A01) != null) {
                        Calendar calendar = this.A01;
                        calendar.setTimeInMillis(AnonymousClass001.A07(obj2));
                        Calendar calendar2 = this.A00;
                        calendar2.setTimeInMillis(AnonymousClass001.A07(obj));
                        int i = calendar.get(1) - c37494Hrp.A00.A04.A05.A04;
                        int i2 = calendar2.get(1) - c37494Hrp.A00.A04.A05.A04;
                        View viewA17 = gridLayoutManager.A17(i);
                        View viewA172 = gridLayoutManager.A17(i2);
                        int i3 = gridLayoutManager.A02;
                        int i4 = i / i3;
                        int i5 = i2 / i3;
                        int i6 = i4;
                        while (i6 <= i5) {
                            if (gridLayoutManager.A17(gridLayoutManager.A02 * i6) != null) {
                                canvas.drawRect(i6 == i4 ? viewA17.getLeft() + AbstractC36435HSq.A0M(viewA17) : 0, r1.getTop() + c39312Imk.A05.A07.A04.top, i6 == i5 ? viewA172.getLeft() + AbstractC36435HSq.A0M(viewA172) : recyclerView.getWidth(), r1.getBottom() - c39312Imk.A05.A07.A04.bottom, c39312Imk.A05.A00);
                            }
                            i6++;
                        }
                    }
                }
            }
        }
    }
}
