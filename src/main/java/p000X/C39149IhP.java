package p000X;

import android.view.ViewGroup;
import com.facebook.video.engine.api.VideoPlayerParams;

/* renamed from: X.IhP */
/* loaded from: classes8.dex */
public final class C39149IhP extends AbstractC36482HUz {
    public double A00;
    public double A01;
    public ViewGroup A02;
    public boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:31:0x001f  */
    @Override // p000X.AbstractC36482HUz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0d(C6J9 c6j9, boolean z) {
        boolean z2;
        VideoPlayerParams videoPlayerParams;
        C24750yX.A0G(c6j9, 0);
        double d = c6j9.A00;
        if (d != 0.0d) {
            z2 = Math.abs(d - this.A00) > 0.001d;
        }
        if (!z) {
            if (z2) {
            }
            videoPlayerParams = c6j9.A03;
            if (videoPlayerParams != null || videoPlayerParams.A0Z == null) {
            }
            this.A03 = true;
            return;
        }
        this.A01 = -1.0d;
        if (d != 0.0d) {
            this.A00 = d;
        }
        ViewGroup viewGroup = ((AbstractC36482HUz) this).A01;
        if (viewGroup != null) {
            HWZ.A00(viewGroup, this.A02, this.A00, this.A01, false, false);
        }
        videoPlayerParams = c6j9.A03;
        if (videoPlayerParams != null) {
        }
    }
}
