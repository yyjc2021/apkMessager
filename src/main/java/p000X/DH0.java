package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes6.dex */
public final class DH0 implements InterfaceC88834Ce {

    /* renamed from: $t */
    public final int f1212$t;
    public final Object A00;

    public DH0(Object obj, int i) {
        this.f1212$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC88834Ce
    public boolean C9p(MotionEvent motionEvent, RecyclerView recyclerView) {
        boolean z;
        if (this.f1212$t != 0) {
            z = false;
            C18O.A1K(recyclerView, 0, motionEvent);
            if (motionEvent.getAction() == 0 && recyclerView.A0g() == 2) {
                C23065AwW c23065AwW = (C23065AwW) this.A00;
                float f = NestedScrollView.A0T;
                c23065AwW.A08.A0t();
                c23065AwW.A0S = false;
                InterfaceC880948m interfaceC880948m = c23065AwW.A0P;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                c23065AwW.A0P = null;
                C23065AwW.A02(c23065AwW, 1000L);
            }
        } else {
            C24750yX.A0G(motionEvent, 1);
            GestureDetector gestureDetector = ((C23341B4m) this.A00).A00;
            z = false;
            if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
        }
        return z;
    }

    @Override // p000X.InterfaceC88834Ce
    public void CPg(boolean z) {
    }

    @Override // p000X.InterfaceC88834Ce
    public void Cab(MotionEvent motionEvent, RecyclerView recyclerView) {
    }
}
