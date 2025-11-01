package p000X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes6.dex */
public final class DJW implements InterfaceC118555i8 {
    @Override // p000X.InterfaceC118555i8
    public EnumC140496hk C9o(MotionEvent motionEvent, RecyclerView recyclerView) {
        C24750yX.A0I(recyclerView, motionEvent);
        if (recyclerView.getParent() != null) {
            recyclerView.getParent().requestDisallowInterceptTouchEvent(AbstractC22354AkF.A1Z(recyclerView) && (motionEvent.getAction() == 0 || motionEvent.getAction() == 2));
        }
        return EnumC140496hk.A02;
    }
}
