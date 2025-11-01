package p000X;

import android.view.MotionEvent;
import android.view.View;
import java.util.Map;

/* loaded from: classes8.dex */
public final class K0V implements View.OnTouchListener {
    public final /* synthetic */ C41696Jly A00;

    public K0V(C41696Jly c41696Jly) {
        this.A00 = c41696Jly;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C41860Jqg c41860Jqg;
        C24750yX.A0G(motionEvent, 1);
        C41696Jly c41696Jly = this.A00;
        Map map = C41696Jly.A07;
        if (c41696Jly.A05 != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                c41860Jqg = c41696Jly.A05;
                C24750yX.A0K(c41860Jqg, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.doodle.ColorViewModel");
                c41860Jqg.A05 = true;
            } else if (action == 1 || action == 3 || action == 4) {
                c41860Jqg = c41696Jly.A05;
                C24750yX.A0K(c41860Jqg, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.doodle.ColorViewModel");
                c41860Jqg.A05 = false;
            }
            C41860Jqg.A00(c41860Jqg);
            return false;
        }
        return false;
    }
}
