package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DFQ implements View.OnTouchListener {
    public GestureDetector A00;
    public C27245CrJ A01;
    public boolean A02;

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 1);
        int action = motionEvent.getAction();
        if ((action == 1 || action == 3) && this.A02) {
            this.A02 = false;
            C27245CrJ c27245CrJ = this.A01;
            if (c27245CrJ != null) {
                C27577Cxv c27577Cxv = c27245CrJ.A02;
                FbUserSession fbUserSession = c27245CrJ.A01.A00;
                C23923BRa c23923BRa = c27245CrJ.A00;
                c27577Cxv.A01(fbUserSession, c23923BRa.A02.A02, c23923BRa.A03);
            }
        }
        return this.A00.onTouchEvent(motionEvent);
    }
}
