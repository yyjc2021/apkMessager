package p000X;

import android.view.MotionEvent;
import android.view.View;
import java.util.List;

/* loaded from: classes8.dex */
public final class K0U implements View.OnTouchListener {
    public final /* synthetic */ K4X A00;

    public K0U(K4X k4x) {
        this.A00 = k4x;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 1);
        int action = motionEvent.getAction();
        if (action != 1 && action != 3 && action != 4) {
            return false;
        }
        K4X k4x = this.A00;
        C2C8 c2c8 = K4X.A0F;
        JQ5 jq5 = k4x.A0A;
        if (jq5 == null) {
            return false;
        }
        C37594HtS c37594HtS = jq5.A01;
        List list = C44C.A0J;
        C41631Jkm c41631Jkm = c37594HtS.A05;
        c41631Jkm.A07.A03();
        InterfaceC44279Ku0 interfaceC44279Ku0 = c41631Jkm.A01;
        if (interfaceC44279Ku0 == null) {
            return false;
        }
        interfaceC44279Ku0.CMI(false);
        return false;
    }
}
