package p000X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes6.dex */
public final class DJZ implements InterfaceC118555i8 {

    /* renamed from: $t */
    public final int f1235$t;
    public float A00;
    public float A01;

    public DJZ(int i) {
        this.f1235$t = i;
    }

    @Override // p000X.InterfaceC118555i8
    public EnumC140496hk C9o(MotionEvent motionEvent, RecyclerView recyclerView) {
        boolean zA0V = C24750yX.A0V(recyclerView, motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.A00 = motionEvent.getX();
            this.A01 = motionEvent.getY();
        } else if (action == 2) {
            boolean zA1S = AbstractC93754aD.A1S((AbstractC165607oQ.A01(this.A01, motionEvent.getY()) > Math.abs(this.A00 - motionEvent.getX()) ? 1 : (AbstractC165607oQ.A01(this.A01, motionEvent.getY()) == Math.abs(this.A00 - motionEvent.getX()) ? 0 : -1)));
            boolean zCanScrollHorizontally = recyclerView.canScrollHorizontally(-1);
            if (zA1S && recyclerView.getParent() != null && zCanScrollHorizontally) {
                recyclerView.getParent().requestDisallowInterceptTouchEvent(zA0V);
            }
        }
        return EnumC140496hk.A02;
    }
}
