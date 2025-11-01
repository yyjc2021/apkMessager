package p000X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;

/* renamed from: X.Hki, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37225Hki extends TouchDelegate {
    public int A00;
    public Rect A01;
    public Rect A02;
    public Rect A03;
    public View A04;
    public boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    @Override // android.view.TouchDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float width;
        int height;
        int iA0K = AbstractC36435HSq.A0K(motionEvent);
        int iA0L = AbstractC36435HSq.A0L(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 2) {
                if (!this.A05) {
                    return false;
                }
                if (!this.A02.contains(iA0K, iA0L)) {
                    Rect rect = this.A01;
                    width = iA0K - rect.left;
                    height = iA0L - rect.top;
                }
                motionEvent.setLocation(width, height);
                return this.A04.dispatchTouchEvent(motionEvent);
            }
            if (action != 3) {
                return false;
            }
            boolean z = this.A05;
            this.A05 = false;
            if (!z) {
                return false;
            }
        } else {
            if (!this.A03.contains(iA0K, iA0L)) {
                return false;
            }
            this.A05 = true;
        }
        if (!this.A01.contains(iA0K, iA0L)) {
            View view = this.A04;
            width = view.getWidth() / 2;
            height = view.getHeight() / 2;
        }
        motionEvent.setLocation(width, height);
        return this.A04.dispatchTouchEvent(motionEvent);
    }
}
