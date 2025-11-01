package p000X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Hsv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37562Hsv extends AbstractC42318K2x {
    public int A00;
    public int A01;
    public final /* synthetic */ KAL A02;

    public C37562Hsv(KAL kal) {
        this.A02 = kal;
    }

    @Override // p000X.InterfaceC88834Ce
    public boolean C9p(MotionEvent motionEvent, RecyclerView recyclerView) {
        C24750yX.A0G(motionEvent, 1);
        if (motionEvent.getAction() == 1) {
            KAL kal = this.A02;
            int iFindPointerIndex = motionEvent.findPointerIndex(kal.A02);
            if (iFindPointerIndex >= 0) {
                this.A00 = kal.A00 - C27L.A00(motionEvent.getX(iFindPointerIndex));
                this.A01 = kal.A01 - C27L.A00(motionEvent.getY(iFindPointerIndex));
            }
        }
        return false;
    }
}
