package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;
import com.facebook.messaging.media.editing.MultimediaEditorScrimOverlayView;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;

/* renamed from: X.KWd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43055KWd implements Runnable {
    public static final String __redex_internal_original_name = "PostCaptureEffectViewController$PostCaptureEffectCallback$onFaceCountReady$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C53779Qay A01;
    public final /* synthetic */ boolean A02;

    public RunnableC43055KWd(C53779Qay c53779Qay, int i, boolean z) {
        this.A02 = z;
        this.A01 = c53779Qay;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z = this.A02;
        if (z) {
            C53779Qay c53779Qay = this.A01;
            C52829Pu8 c52829Pu8 = c53779Qay.A09;
            if (c52829Pu8 != null) {
                c52829Pu8.A01();
            }
            C53779Qay.A00(c53779Qay.A01, c53779Qay);
            c53779Qay.A07(c53779Qay.A0B, c53779Qay.A0D);
        }
        C40655JMx c40655JMx = this.A01.A07;
        int i = this.A00;
        boolean zA1T = C18O.A1T(i);
        C42349K4c c42349K4c = c40655JMx.A00;
        CallerContext callerContext = C42349K4c.A1j;
        C42041JuR c42041JuR = c42349K4c.A11;
        if (c42041JuR.A0X == null) {
            c42041JuR.A0X = C41094Jc3.A00(c42041JuR.A0a, c42041JuR.A0G, new JYU(c42041JuR));
        }
        if (c42041JuR.A0W == null) {
            c42041JuR.A0W = C41094Jc3.A00(c42041JuR.A0a, c42041JuR.A0G, new JYU(c42041JuR));
        }
        JXB jxb = c42041JuR.A0X;
        TriState triState = jxb.A03;
        jxb.A03 = TriState.valueOf(zA1T);
        CircularArtPickerView circularArtPickerView = jxb.A05;
        if (circularArtPickerView != null && circularArtPickerView.getVisibility() == 0 && !triState.isSet()) {
            JXB.A00(jxb);
        }
        JXB jxb2 = c42041JuR.A0W;
        TriState triState2 = jxb2.A03;
        jxb2.A03 = TriState.valueOf(zA1T);
        CircularArtPickerView circularArtPickerView2 = jxb2.A05;
        if (circularArtPickerView2 != null && circularArtPickerView2.getVisibility() == 0 && !triState2.isSet()) {
            JXB.A00(jxb2);
        }
        if (z) {
            KD9 kd9 = c42349K4c.A1L.A0Q;
            kd9.A0O = null;
            kd9.A0a = null;
            MultimediaEditorScrimOverlayView multimediaEditorScrimOverlayView = c42349K4c.A1J.A0T;
            if (multimediaEditorScrimOverlayView != null && multimediaEditorScrimOverlayView.getVisibility() != 0) {
                multimediaEditorScrimOverlayView.setVisibility(0);
            }
        }
        if (i != -1) {
            c42349K4c.A0g.get();
            c42349K4c.A0b.get();
            AbstractC36439HSu.A0c(c42349K4c.A1D.A0A, null, c42349K4c.A1L.A0Q.A00, false).toString();
        }
    }
}
