package p000X;

import android.graphics.Matrix;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.photo.ZoomablePhotoMessageVitoView;

/* renamed from: X.KGf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42661KGf implements InterfaceC44535KyH {
    public final /* synthetic */ C39242IkF A00;

    public C42661KGf(C39242IkF c39242IkF) {
        this.A00 = c39242IkF;
    }

    @Override // p000X.InterfaceC44535KyH
    public void CbO(Matrix matrix) {
    }

    @Override // p000X.InterfaceC44535KyH
    public void CbP(Matrix matrix) {
        JMM jmm;
        String str;
        C111895Mg c111895Mg;
        C42027Ju7 c42027Ju7;
        C39242IkF c39242IkF = this.A00;
        CallerContext callerContext = C39242IkF.A0L;
        ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView = c39242IkF.A0C;
        boolean zA0A = (zoomablePhotoMessageVitoView == null || (c111895Mg = zoomablePhotoMessageVitoView.A01) == null || (c42027Ju7 = c111895Mg.A04) == null) ? true : c42027Ju7.A0A();
        JQ7 jq7 = c39242IkF.A09;
        if (jq7 != null) {
            boolean z = !zA0A;
            JVP jvp = jq7.A01.A07;
            if (jvp == null || !z) {
                return;
            }
            C40995JaQ c40995JaQ = jvp.A00;
            if (!c40995JaQ.A09.A0J || (jmm = c40995JaQ.A0A) == null) {
                return;
            }
            MediaViewFragment mediaViewFragment = jmm.A00;
            MediaViewFragment.A0E(mediaViewFragment);
            C41971Jsi c41971Jsi = mediaViewFragment.A0T;
            if (c41971Jsi == null) {
                str = "mediaViewOverlayController";
            } else {
                c41971Jsi.A04.setVisibility(8);
                C40995JaQ c40995JaQ2 = mediaViewFragment.A0I;
                str = "mediaViewPagerController";
                if (c40995JaQ2 != null) {
                    if (c40995JaQ2.A09.A0J) {
                        c40995JaQ2.A08(false, c40995JaQ2.A0H);
                    }
                    C40995JaQ c40995JaQ3 = mediaViewFragment.A0I;
                    if (c40995JaQ3 != null) {
                        c40995JaQ3.A04();
                        View view = mediaViewFragment.A09;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        C27638Cz5 c27638Cz5 = mediaViewFragment.A0M;
                        if (c27638Cz5 != null) {
                            c27638Cz5.A02();
                        }
                        View view2 = mediaViewFragment.A08;
                        if (view2 != null) {
                            view2.setPadding(0, 0, 0, 0);
                            mediaViewFragment.A1S(-16777216, -16777216);
                            return;
                        }
                        str = "mediaViewerContainer";
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC44535KyH
    public void CbQ(Matrix matrix) {
    }
}
