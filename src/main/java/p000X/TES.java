package p000X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* loaded from: classes11.dex */
public final class TES {
    public final /* synthetic */ C58778TcW A00;

    public TES(C58778TcW c58778TcW) {
        this.A00 = c58778TcW;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x005e, code lost:
    
        if (r0 <= 0) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Boolean A00(MotionEvent motionEvent, View view) {
        int i;
        TXw tXw = this.A00.A00;
        if (tXw == null || !tXw.A07) {
            return null;
        }
        boolean z = true;
        if (motionEvent.getAction() == 0) {
            tXw.A00 = motionEvent.getX();
            tXw.A01 = motionEvent.getY();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
                tXw.A06 = true;
            }
        }
        if (motionEvent.getAction() == 2) {
            float fA01 = AbstractC165607oQ.A01(motionEvent.getX(), tXw.A00);
            float fA012 = AbstractC165607oQ.A01(motionEvent.getY(), tXw.A01);
            String str = tXw.A05;
            if (str.equals("vertical")) {
                if (fA012 <= 10.0f || fA01 >= 5.0f) {
                    i = (fA012 > 20.0f ? 1 : (fA012 == 20.0f ? 0 : -1));
                }
                return Boolean.valueOf(z);
            }
            if (str.equals("horizontal")) {
                if (fA01 <= 10.0f || fA012 >= 5.0f) {
                    i = (fA01 > 20.0f ? 1 : (fA01 == 20.0f ? 0 : -1));
                }
            } else if (fA01 <= 10.0f && fA012 <= 10.0f) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return false;
    }
}
