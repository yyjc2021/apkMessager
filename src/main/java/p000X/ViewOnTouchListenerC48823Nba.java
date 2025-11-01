package p000X;

import android.view.MotionEvent;
import android.view.View;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: X.Nba, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewOnTouchListenerC48823Nba implements View.OnTouchListener {
    public final LinkedHashSet A00 = AbstractC165607oQ.A1B();

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C24750yX.A0I(view, motionEvent);
        Iterator it = this.A00.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((View.OnTouchListener) it.next()).onTouch(view, motionEvent)) {
                z = true;
            }
        }
        return z;
    }
}
