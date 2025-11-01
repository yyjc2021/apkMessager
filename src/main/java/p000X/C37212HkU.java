package p000X;

import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.photo.ZoomablePhotoMessageVitoView;

/* renamed from: X.HkU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37212HkU extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ C39242IkF A00;

    public C37212HkU(C39242IkF c39242IkF) {
        this.A00 = c39242IkF;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        JVP jvp;
        C40899JXc c40899JXc;
        J7l j7l;
        C111895Mg c111895Mg;
        C42027Ju7 c42027Ju7;
        C111895Mg c111895Mg2;
        C42027Ju7 c42027Ju72;
        C24750yX.A0G(motionEvent, 0);
        C39242IkF c39242IkF = this.A00;
        CallerContext callerContext = C39242IkF.A0L;
        if (c39242IkF.A0F && c39242IkF.A0G) {
            C39242IkF.A00(c39242IkF, false);
            return true;
        }
        ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView = c39242IkF.A0C;
        Float fValueOf = null;
        if (zoomablePhotoMessageVitoView != null && (c111895Mg2 = zoomablePhotoMessageVitoView.A01) != null && (c42027Ju72 = c111895Mg2.A04) != null) {
            fValueOf = Float.valueOf(c42027Ju72.A07());
        }
        if (fValueOf == null) {
            fValueOf = Float.valueOf(1.0f);
        }
        if (fValueOf.floatValue() > 1.0f) {
            PointF pointFA0P = AbstractC36438HSt.A0P(motionEvent);
            if (zoomablePhotoMessageVitoView != null && (c111895Mg = zoomablePhotoMessageVitoView.A01) != null && (c42027Ju7 = c111895Mg.A04) != null) {
                c42027Ju7.A09(c42027Ju7.A08(pointFA0P), pointFA0P, 1.0f, 100L);
            }
        }
        JQ7 jq7 = c39242IkF.A09;
        if (jq7 == null || (jvp = jq7.A01.A07) == null || (c40899JXc = jvp.A00.A0B) == null) {
            return false;
        }
        MediaViewFragment mediaViewFragment = c40899JXc.A00;
        if (!mediaViewFragment.A0x) {
            if (mediaViewFragment.A0U != null) {
                C40995JaQ c40995JaQ = mediaViewFragment.A0I;
                if (c40995JaQ != null) {
                    if (c40995JaQ.A09.A0J) {
                        MediaViewFragment.A0E(mediaViewFragment);
                        C40995JaQ c40995JaQ2 = mediaViewFragment.A0I;
                        if (c40995JaQ2 != null) {
                            c40995JaQ2.A04();
                            C27638Cz5 c27638Cz5 = mediaViewFragment.A0M;
                            if (c27638Cz5 != null) {
                                c27638Cz5.A02();
                            }
                            j7l = mediaViewFragment.A0U;
                            if (j7l != null) {
                                C40995JaQ c40995JaQ3 = mediaViewFragment.A0I;
                                if (c40995JaQ3 != null) {
                                    j7l.A00(c40995JaQ3.A09.A0J);
                                }
                            }
                        }
                    } else {
                        MediaViewFragment.A0I(mediaViewFragment);
                        C40995JaQ c40995JaQ4 = mediaViewFragment.A0I;
                        if (c40995JaQ4 != null) {
                            c40995JaQ4.A06();
                            C27638Cz5 c27638Cz52 = mediaViewFragment.A0M;
                            if (c27638Cz52 != null) {
                                c27638Cz52.A03();
                            }
                            j7l = mediaViewFragment.A0U;
                            if (j7l != null) {
                            }
                        }
                    }
                }
                C24750yX.A0O("mediaViewPagerController");
                throw C0RU.createAndThrow();
            }
            MediaViewFragment.A0J(mediaViewFragment);
        }
        return true;
    }
}
