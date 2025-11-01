package p000X;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.RatingBar;

/* renamed from: X.HoF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37341HoF extends RatingBar {
    public C41669JlS A00;

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmap = this.A00.A00;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }
}
