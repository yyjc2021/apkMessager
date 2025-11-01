package p000X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes6.dex */
public final class DJX implements InterfaceC118555i8 {
    public float A00;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    @Override // p000X.InterfaceC118555i8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC140496hk C9o(MotionEvent motionEvent, RecyclerView recyclerView) {
        boolean zA0Q = C24750yX.A0Q(0, recyclerView, motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.A00 = motionEvent.getX();
        } else if (action == zA0Q) {
            this.A00 = 0.0f;
            recyclerView.getParent().requestDisallowInterceptTouchEvent(false);
        } else if (action != 2) {
            if (action == 3) {
            }
        } else if (AbstractC165607oQ.A01(motionEvent.getX(), this.A00) > 10.0f) {
            recyclerView.getParent().requestDisallowInterceptTouchEvent(zA0Q);
            return EnumC140496hk.A04;
        }
        return EnumC140496hk.A02;
    }
}
