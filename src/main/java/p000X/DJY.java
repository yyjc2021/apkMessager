package p000X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes6.dex */
public final class DJY implements InterfaceC118555i8 {

    /* renamed from: $t */
    public final int f1234$t;
    public final Object A00;

    public DJY(Object obj, int i) {
        this.f1234$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC118555i8
    public final EnumC140496hk C9o(MotionEvent motionEvent, RecyclerView recyclerView) {
        if (this.f1234$t != 0) {
            C24750yX.A0G(recyclerView, 0);
            recyclerView.getParent().requestDisallowInterceptTouchEvent(!((C24840BmH) this.A00).A0C);
        } else {
            C24750yX.A0G(motionEvent, 1);
            if (motionEvent.getAction() == 0) {
                ((C1075453g) this.A00).A00();
            }
        }
        return EnumC140496hk.A02;
    }
}
