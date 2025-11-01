package p000X;

import android.R;
import android.animation.ValueAnimator;
import android.widget.SeekBar;

/* renamed from: X.HoO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37346HoO extends SeekBar implements SeekBar.OnSeekBarChangeListener {
    public boolean A00;
    public ValueAnimator A01;
    public SeekBar.OnSeekBarChangeListener A02;

    public static final void A01(AbstractC37346HoO abstractC37346HoO, int i, long j) {
        int progress = abstractC37346HoO.getProgress();
        ValueAnimator valueAnimator = abstractC37346HoO.A01;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
        }
        abstractC37346HoO.A01 = null;
        abstractC37346HoO.A00 = true;
        ValueAnimator valueAnimatorA0R = AbstractC36437HSs.A0R(progress, i);
        valueAnimatorA0R.setDuration(j);
        AbstractC36437HSs.A19(valueAnimatorA0R);
        valueAnimatorA0R.addUpdateListener(new C36856HeR(i, 0, abstractC37346HoO));
        C0ID.A00(valueAnimatorA0R);
        abstractC37346HoO.A01 = valueAnimatorA0R;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener;
        C24750yX.A0G(seekBar, 0);
        if ((z || this.A00) && (onSeekBarChangeListener = this.A02) != null) {
            onSeekBarChangeListener.onProgressChanged(seekBar, i, z);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        C24750yX.A0G(seekBar, 0);
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.A02;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStartTrackingTouch(seekBar);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        C24750yX.A0G(seekBar, 0);
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = this.A02;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStopTrackingTouch(seekBar);
        }
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.A02 = onSeekBarChangeListener;
        super.setOnSeekBarChangeListener(this);
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        A01(this, i, getResources().getInteger(R.integer.config_mediumAnimTime));
    }
}
