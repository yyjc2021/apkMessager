package p000X;

import android.view.MotionEvent;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public final class H5Q implements C4Ib {
    public final /* synthetic */ F02 A00;

    public H5Q(F02 f02) {
        this.A00 = f02;
    }

    @Override // p000X.C4Ib
    public boolean ADi(MotionEvent motionEvent) {
        F02 f02 = this.A00;
        ThreadViewSurfaceOptions threadViewSurfaceOptions = F02.A0G;
        C34231dc c34231dc = f02.A0D;
        Preconditions.checkNotNull(c34231dc);
        return c34231dc.ADi(motionEvent);
    }
}
