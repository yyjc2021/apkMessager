package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent;

/* loaded from: classes5.dex */
public final class A8D implements View.OnTouchListener {

    /* renamed from: $t */
    public final int f740$t;
    public final Object A00;

    public A8D(Object obj, int i) {
        this.f740$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f740$t) {
            case 0:
                GestureDetector gestureDetector = ((C135536Wz) this.A00).A03;
                if (gestureDetector == null) {
                    throw AnonymousClass001.A0O();
                }
                gestureDetector.onTouchEvent(motionEvent);
                return true;
            case 1:
                AbstractC167517se.A02(((C149686y7) this.A00).A02, DeactivatePluginsAndSoftInputEvent.A03);
                return false;
            default:
                return ((C8tG) this.A00).A0H.onTouchEvent(motionEvent);
        }
    }
}
