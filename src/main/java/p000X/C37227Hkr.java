package p000X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.Hkr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37227Hkr extends View {
    public View A00;
    public C40647JMp A01;

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.A00 == null) {
            return false;
        }
        C40647JMp c40647JMp = this.A01;
        if (c40647JMp != null) {
            IYw iYw = (IYw) C41910JrZ.A00(c40647JMp.A00);
            if (!iYw.A1a()) {
                return false;
            }
            J3K j3k = iYw.A02;
            if (j3k == null) {
                throw AnonymousClass001.A0O();
            }
            if (!j3k.A00.A07.A0E()) {
                return false;
            }
        }
        this.A00.dispatchTouchEvent(motionEvent);
        return true;
    }
}
