package p000X;

import android.view.MotionEvent;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EXq extends AbstractC1932299r {
    public final /* synthetic */ HQB A00;
    public final /* synthetic */ ImmutableList A01;
    public final /* synthetic */ boolean A02;

    public EXq(HQB hqb, ImmutableList immutableList, boolean z) {
        this.A01 = immutableList;
        this.A02 = z;
        this.A00 = hqb;
    }

    @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (f2 >= 0.0f) {
            return true;
        }
        if (AbstractC22359AkK.A04(this.A01) <= (this.A02 ? 2 : 3)) {
            return true;
        }
        this.A00.C43();
        return true;
    }
}
