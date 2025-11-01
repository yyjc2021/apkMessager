package p000X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: X.8c6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C179468c6 {
    public View A00;
    public boolean A01;
    public boolean A02;
    public final GestureDetector A03;

    public C179468c6(Context context, final C179458c5 c179458c5) {
        this.A03 = new C184748mW(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.8c7
            public long A00;

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                C24750yX.A0G(motionEvent, 0);
                C179458c5 c179458c52 = c179458c5;
                this.A00 = motionEvent.getEventTime();
                c179458c52.A02(motionEvent);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                this.A01.A02 = false;
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                C24750yX.A0G(motionEvent, 0);
                C179458c5 c179458c52 = c179458c5;
                if (Math.abs(this.A00 - motionEvent.getEventTime()) > ViewConfiguration.getDoubleTapTimeout()) {
                    C179468c6 c179468c6 = this.A01;
                    c179468c6.A02 = true;
                    if (c179468c6.A01) {
                        View view = c179468c6.A00;
                        C24750yX.A0F(view);
                        c179458c52.A00(view, motionEvent);
                    }
                }
            }
        });
    }
}
