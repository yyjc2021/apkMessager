package p000X;

import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.SeekBar;

/* renamed from: X.HoM */
/* loaded from: classes8.dex */
public final class C37345HoM extends SeekBar {
    public SeekBar.OnSeekBarChangeListener A00;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.HoM) */
    public static synchronized boolean A00(C37345HoM c37345HoM, int i) {
        synchronized (c37345HoM) {
            int progress = c37345HoM.getProgress();
            super.setProgress(i);
            if (progress == c37345HoM.getProgress()) {
                return false;
            }
            c37345HoM.onSizeChanged(c37345HoM.getWidth(), c37345HoM.getHeight(), 0, 0);
            return true;
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.rotate(-90.0f);
        canvas.translate(-getHeight(), 0.0f);
        super.onDraw(canvas);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i2, i);
        setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1559369316);
        super.onSizeChanged(i2, i, i4, i3);
        C0DX.A0C(-1996461759, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0057  */
    @Override // android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(1078792087);
        if (!isEnabled()) {
            C0DX.A0B(411045267, iA05);
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            setPressed(true);
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.A00;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStartTrackingTouch(this);
            }
        } else if (action == 1) {
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener2 = this.A00;
            if (onSeekBarChangeListener2 != null) {
                onSeekBarChangeListener2.onStopTrackingTouch(this);
            }
            setPressed(false);
        } else if (action == 2) {
            if (getParent() != null) {
                AbstractC36436HSr.A1D(this, true);
            }
            A00(this, getMax() - ((int) AbstractC36436HSr.A04(this, getMax() * motionEvent.getY())));
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener3 = this.A00;
            if (onSeekBarChangeListener3 != null) {
                onSeekBarChangeListener3.onProgressChanged(this, getProgress(), true);
            }
        } else if (action == 3) {
        }
        C0DX.A0B(1657418245, iA05);
        return true;
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.A00 = onSeekBarChangeListener;
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener;
        boolean zA1U = AbstractC93754aD.A1U(i, getProgress());
        super.setProgress(i);
        onSizeChanged(getWidth(), getHeight(), 0, 0);
        if (zA1U && (onSeekBarChangeListener = this.A00) != null) {
            onSeekBarChangeListener.onProgressChanged(this, getProgress(), false);
        }
    }
}
