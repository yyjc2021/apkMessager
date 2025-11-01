package p000X;

import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayContainerConstraintView;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayPlayerView;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8Pi */
/* loaded from: classes5.dex */
public final class C176878Pi {
    public C4Z1 A00;
    public final Set A01 = new CopyOnWriteArraySet();

    public final void A00(C4Z1 c4z1) {
        if (this.A00 == c4z1) {
            this.A00 = null;
            Iterator it = this.A01.iterator();
            while (it.hasNext()) {
                CoplayContainerConstraintView coplayContainerConstraintView = ((C206039py) it.next()).A00;
                coplayContainerConstraintView.A05 = true;
                CoplayPlayerView coplayPlayerView = coplayContainerConstraintView.A04;
                if (coplayPlayerView != null) {
                    coplayPlayerView.A02();
                }
            }
        }
    }
}
