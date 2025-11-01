package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ProgressBar;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.9W3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9W3 extends HTS implements LifecycleObserver {
    public ProgressBar A00;
    public C4EB A01;
    public C49Y A02;
    public HRG A03;
    public MediaResource A04;

    public final boolean A00() {
        HRG hrg = this.A03;
        if (hrg != null) {
            return hrg.BFW(this.A04).A03 == C0RG.A0N;
        }
        throw AnonymousClass001.A0O();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onLifecyclePause() {
        this.A00.setProgress(0);
        C4EB c4eb = this.A01;
        if (c4eb.BaV()) {
            c4eb.DGl();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onLifecycleResume() {
        int iMin = 0;
        if (!A00()) {
            C4EB c4eb = this.A01;
            if (!c4eb.BaV()) {
                c4eb.Cm1();
            }
            MediaResource mediaResource = this.A04;
            HRG hrg = this.A03;
            iMin = (int) Math.min(100.0d, (hrg != null ? hrg.B7l(mediaResource) : 0.0d) * 100.0d);
        }
        this.A00.setProgress(iMin);
    }

    public final void setColor(int i) {
        Drawable progressDrawable = this.A00.getProgressDrawable();
        if (progressDrawable == null) {
            throw AnonymousClass001.A0O();
        }
        progressDrawable.setColorFilter(i, PorterDuff.Mode.SRC_IN);
    }
}
