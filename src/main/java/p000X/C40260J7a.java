package p000X;

import android.animation.ValueAnimator;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.media.picker.MediaPickerTitleView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.J7a, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40260J7a {
    public ValueAnimator A00;
    public C45761zk A01;
    public MediaPickerEnvironment A02;
    public MediaPickerTitleView A03;
    public MigColorScheme A04;
    public boolean A05;

    public void A00(boolean z) {
        if (z == this.A05 || this.A00 == null) {
            return;
        }
        this.A05 = z;
        this.A03.setSelected(z);
        ValueAnimator valueAnimator = this.A00;
        if (z) {
            C0ID.A00(valueAnimator);
        } else {
            valueAnimator.reverse();
        }
    }
}
