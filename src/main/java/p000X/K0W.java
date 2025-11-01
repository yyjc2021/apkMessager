package p000X;

import android.view.MotionEvent;
import android.view.View;
import java.util.Map;

/* loaded from: classes8.dex */
public final class K0W implements View.OnTouchListener {
    public final /* synthetic */ C41633Jko A00;

    public K0W(C41633Jko c41633Jko) {
        this.A00 = c41633Jko;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C40809JTk c40809JTk;
        C24750yX.A0G(motionEvent, 1);
        C41633Jko c41633Jko = this.A00;
        Map map = C41633Jko.A09;
        if (c41633Jko.A06 != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                c40809JTk = c41633Jko.A06;
                C24750yX.A0K(c40809JTk, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.doodle.EmojiViewModel");
                c40809JTk.A04 = true;
            } else if (action == 1 || action == 3 || action == 4) {
                c40809JTk = c41633Jko.A06;
                C24750yX.A0K(c40809JTk, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.doodle.EmojiViewModel");
                c40809JTk.A04 = false;
            }
            C40809JTk.A00(c40809JTk);
            return false;
        }
        return false;
    }
}
