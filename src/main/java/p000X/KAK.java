package p000X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class KAK implements InterfaceC118555i8 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b3, code lost:
    
        if (r3 != false) goto L11;
     */
    @Override // p000X.InterfaceC118555i8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC140496hk C9o(MotionEvent motionEvent, RecyclerView recyclerView) {
        float y;
        int iAbs;
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            int actionIndex = motionEvent.getActionIndex();
            boolean z = false;
            if (action != 0) {
                if (action == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.A00);
                    if (iFindPointerIndex >= 0) {
                        int iA00 = C27L.A00(motionEvent.getX(iFindPointerIndex));
                        int iA002 = C27L.A00(motionEvent.getY(iFindPointerIndex));
                        if (recyclerView.A0g() != 1) {
                            int i = iA00 - this.A02;
                            int i2 = iA002 - this.A03;
                            AbstractC882949k abstractC882949k = recyclerView.A0K;
                            Preconditions.checkNotNull(abstractC882949k);
                            if (abstractC882949k.A1o() && (iAbs = Math.abs(i2)) > this.A01 && (recyclerView.A0K.A1n() || iAbs > Math.abs(i))) {
                                z = true;
                            }
                            if (recyclerView.A0K.A1n()) {
                                int iAbs2 = Math.abs(i);
                                if (iAbs2 <= this.A01 || (!recyclerView.A0K.A1o() && iAbs2 <= Math.abs(i2) * 1.0f)) {
                                }
                            }
                        }
                    }
                } else if (action == 5) {
                    this.A00 = motionEvent.getPointerId(actionIndex);
                    this.A02 = C27L.A00(motionEvent.getX(actionIndex));
                    y = motionEvent.getY(actionIndex);
                }
                return EnumC140496hk.A02;
            }
            this.A00 = motionEvent.getPointerId(0);
            this.A02 = C27L.A00(motionEvent.getX());
            y = motionEvent.getY();
            this.A03 = C27L.A00(y);
            return EnumC140496hk.A02;
        }
        return EnumC140496hk.A03;
    }
}
