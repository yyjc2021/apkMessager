package p000X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes8.dex */
public final class KAL implements InterfaceC118555i8 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a2, code lost:
    
        if (r9 == false) goto L37;
     */
    @Override // p000X.InterfaceC118555i8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC140496hk C9o(MotionEvent motionEvent, RecyclerView recyclerView) {
        float y;
        boolean zA0Q = C24750yX.A0Q(0, recyclerView, motionEvent);
        int action = motionEvent.getAction();
        int actionIndex = motionEvent.getActionIndex();
        boolean z = false;
        if (action != 0) {
            if (action == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.A02);
                if (iFindPointerIndex >= 0) {
                    int iA00 = C27L.A00(motionEvent.getX(iFindPointerIndex));
                    int iA002 = C27L.A00(motionEvent.getY(iFindPointerIndex));
                    AbstractC882949k abstractC882949k = recyclerView.A0K;
                    if (abstractC882949k == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (recyclerView.A0g() != zA0Q) {
                        int i = iA00 - this.A00;
                        int i2 = iA002 - this.A01;
                        if (abstractC882949k.A1o()) {
                            double dAbs = Math.abs(i2);
                            if (dAbs > this.A03 && (abstractC882949k.A1n() || dAbs > Math.abs(i))) {
                                z = true;
                            }
                        }
                        if (abstractC882949k.A1n()) {
                            double dAbs2 = Math.abs(i);
                            if (dAbs2 <= this.A03 || (!abstractC882949k.A1o() && dAbs2 <= 1.0d * Math.abs(i2))) {
                            }
                        }
                    }
                }
                return EnumC140496hk.A03;
            }
            if (action == 5) {
                this.A02 = motionEvent.getPointerId(actionIndex);
                this.A00 = C27L.A00(motionEvent.getX(actionIndex));
                y = motionEvent.getY(actionIndex);
            }
            return EnumC140496hk.A02;
        }
        this.A02 = motionEvent.getPointerId(0);
        this.A00 = C27L.A00(motionEvent.getX());
        y = motionEvent.getY();
        this.A01 = C27L.A00(y);
        return EnumC140496hk.A02;
    }
}
