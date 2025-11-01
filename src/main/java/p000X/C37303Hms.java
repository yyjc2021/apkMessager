package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* renamed from: X.Hms */
/* loaded from: classes8.dex */
public final class C37303Hms extends FrameLayout {
    public boolean A00;
    public final /* synthetic */ C42019Jtv A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37303Hms(Context context, C42019Jtv c42019Jtv) {
        super(context, null);
        this.A01 = c42019Jtv;
        this.A00 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        if (zDispatchKeyEvent || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return zDispatchKeyEvent;
        }
        C42019Jtv c42019Jtv = this.A01;
        if (c42019Jtv.A0Y) {
            InterfaceC44228KtA interfaceC44228KtA = c42019Jtv.A0K;
            if (interfaceC44228KtA != null) {
                interfaceC44228KtA.Bt4();
            }
            c42019Jtv.A07();
        }
        return true;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.A00 = true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.A00) {
            this.A01.A09();
            this.A00 = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0098  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        int i;
        int iA05 = C0DX.A05(-1484008975);
        C42019Jtv c42019Jtv = this.A01;
        if (c42019Jtv.A0I == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
            i = 793468234;
        } else {
            if (motionEvent.getActionMasked() == 0) {
                int iA0K = AbstractC36435HSq.A0K(motionEvent);
                int iA0L = AbstractC36435HSq.A0L(motionEvent);
                int left = c42019Jtv.A0I.getLeft();
                int top = c42019Jtv.A0I.getTop();
                if (iA0L >= c42019Jtv.A0I.getPaddingTop() + top) {
                    if (iA0L < AbstractC36436HSr.A0B(c42019Jtv.A0I, top + c42019Jtv.A0I.getHeight()) && iA0K >= c42019Jtv.A0I.getPaddingLeft() + left && iA0K < (left + c42019Jtv.A0I.getWidth()) - c42019Jtv.A0I.getPaddingRight()) {
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                        i = -384228635;
                    }
                }
                if (c42019Jtv.A0Y) {
                    InterfaceC44228KtA interfaceC44228KtA = c42019Jtv.A0K;
                    if (interfaceC44228KtA != null) {
                        interfaceC44228KtA.Bt4();
                    }
                    c42019Jtv.A07();
                }
                i = -578600842;
            } else if (motionEvent.getAction() == 4) {
                if (c42019Jtv.A0Y) {
                    InterfaceC44228KtA interfaceC44228KtA2 = c42019Jtv.A0K;
                    if (interfaceC44228KtA2 != null) {
                        interfaceC44228KtA2.Bt4();
                    }
                    c42019Jtv.A07();
                }
                zOnTouchEvent = c42019Jtv.A0W ? true : super.onTouchEvent(motionEvent);
                i = -865591420;
            }
        }
        C0DX.A0B(i, iA05);
        return zOnTouchEvent;
    }
}
