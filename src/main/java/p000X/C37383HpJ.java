package p000X;

import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;

/* renamed from: X.HpJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37383HpJ extends ContentFrameLayout {
    public final /* synthetic */ HZ0 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37383HpJ(Context context, HZ0 hz0) {
        super(context, null);
        this.A00 = hz0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.A00.A0b(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int iA0K = AbstractC36435HSq.A0K(motionEvent);
            int iA0L = AbstractC36435HSq.A0L(motionEvent);
            if (iA0K < -5 || iA0L < -5 || iA0K > getWidth() + 5 || iA0L > getHeight() + 5) {
                HZ0 hz0 = this.A00;
                hz0.A0Y(hz0.A0T(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(AbstractC36437HSs.A0U(getContext(), i));
    }
}
