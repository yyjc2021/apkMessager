package p000X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes7.dex */
public final class H5R implements C4Ib {
    public final /* synthetic */ H6K A00;

    public H5R(H6K h6k) {
        this.A00 = h6k;
    }

    @Override // p000X.C4Ib
    public final boolean ADi(MotionEvent motionEvent) {
        RecyclerView recyclerViewA02;
        H6K h6k = this.A00;
        C143916ny c143916ny = h6k.A02.A00;
        ECI.A1M(c143916ny.A03);
        S3Y s3y = c143916ny.A01;
        if ((s3y != null ? AbstractC165627oS.A1V(s3y.A04() ? 1 : 0) : false) || (recyclerViewA02 = h6k.A04.A05.A02()) == null || !AbstractC57457Snn.A00(recyclerViewA02, motionEvent)) {
            return false;
        }
        return !recyclerViewA02.canScrollVertically(1);
    }
}
