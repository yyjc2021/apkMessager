package p000X;

import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.cameracore.view.CameraPreviewFlashView;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.composer.capturebutton.CaptureButton;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import java.io.File;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K4D implements InterfaceC55902Rs4 {
    public int A00;
    public final FbUserSession A01;
    public final /* synthetic */ J6X A02;

    public K4D(FbUserSession fbUserSession, J6X j6x) {
        this.A02 = j6x;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC55902Rs4
    public void COM(C52828Pu7 c52828Pu7) {
        J6X j6x = this.A02;
        AbstractC186918qp.A00(j6x.A06).markerPoint(5505197, "ON_VIDEO_RECORDING_FINISHED");
        File file = j6x.A0B;
        if (file == null || c52828Pu7 == null) {
            C273418w.A06(j6x.A07).DBR("MessengerCameraController", "Video capture finished, but no output uri found.");
            j6x.A0A.A00();
        } else {
            Uri uriFromFile = Uri.fromFile(file);
            C5VT c5vt = c52828Pu7.A00 == 1 ? C5VT.A07 : C5VT.A06;
            MediaResourceSendSource mediaResourceSendSource = MediaResourceSendSource.A03;
            MediaResourceCameraPosition mediaResourceCameraPosition = MediaResourceCameraPosition.A01;
            int i = c52828Pu7.A02;
            int i2 = c52828Pu7.A01;
            int i3 = this.A00;
            if (i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3) {
                throw C18N.A0k();
            }
            if (c5vt != C5VT.A07 && c5vt != C5VT.A06) {
                throw C18N.A0k();
            }
            C5VV c5vv = C5VV.A03;
            C22891AtO c22891AtO = j6x.A09;
            JUL jul = new JUL();
            jul.A02 = i;
            jul.A00 = i2;
            jul.A01 = i3;
            jul.A07 = mediaResourceSendSource;
            jul.A06 = mediaResourceCameraPosition;
            jul.A05 = c5vv;
            jul.A03 = JUL.A08;
            jul.A04 = c22891AtO;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C273418w.A0E(j6x.A08).execute(new RunnableC43096KXs(uriFromFile, this, j6x, jul));
        }
        j6x.A0B = null;
    }

    @Override // p000X.InterfaceC55902Rs4
    public void CON(Exception exc) {
        C24750yX.A0G(exc, 0);
        J6X j6x = this.A02;
        j6x.A0A.A00();
        AbstractC165617oR.A1T((C133746Pz) j6x.A05.get(), 2132019672);
        C18960nH.A0H("montage_camera_core_take_video", "onRecordingError", exc);
        j6x.A0B = null;
        AbstractC186918qp.A00(j6x.A06).markerEnd(5505196, (short) 4);
        AbstractC186918qp.A00(j6x.A06).markerEnd(5505197, (short) 4);
    }

    @Override // p000X.InterfaceC55902Rs4
    public void COR() {
        C39193IiO c39193IiO = this.A02.A0A.A00.A0T;
        if (c39193IiO != null) {
            CameraPreviewFlashView cameraPreviewFlashView = c39193IiO.A07;
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.25f, 0.0f);
            alphaAnimation.setDuration(50L);
            alphaAnimation.setInterpolator(new LinearInterpolator());
            alphaAnimation.setAnimationListener(new K18(cameraPreviewFlashView, 1));
            cameraPreviewFlashView.setVisibility(0);
            cameraPreviewFlashView.startAnimation(alphaAnimation);
            c39193IiO.A0U();
        }
    }

    @Override // p000X.InterfaceC55902Rs4
    public void COV() {
        JND jnd;
        Window window;
        J6X j6x = this.A02;
        this.A00 = ((P2U) j6x.A03).A00 / 90;
        AbstractC186918qp.A00(j6x.A06).markerEnd(5505196, (short) 2);
        JNE jne = j6x.A0A.A00.A0U;
        if (jne == null || (jnd = jne.A00.A01) == null) {
            return;
        }
        IYw iYw = jnd.A00;
        if (((AbstractC37789HxV) iYw).A02 != null) {
            FragmentActivity activity = iYw.getActivity();
            if (activity != null && (window = activity.getWindow()) != null) {
                window.addFlags(128);
            }
            C41976Jt4 c41976Jt4 = ((AbstractC37789HxV) iYw).A02;
            if (c41976Jt4 != null) {
                C42349K4c c42349K4c = c41976Jt4.A00;
                CallerContext callerContext = C42349K4c.A1j;
                C7Sr c7Sr = c42349K4c.A1L.A0B;
                c7Sr.A0F = true;
                JVT jvt = c7Sr.A07;
                C42349K4c c42349K4c2 = jvt.A00;
                C62082rd c62082rdA03 = c42349K4c2.A14.A03();
                if (c42349K4c2.A1F == null) {
                    c42349K4c2.A1F = new C37227Hkr(c42349K4c2.A01);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    CanvasEditorView canvasEditorView = c42349K4c2.A1J;
                    canvasEditorView.addView(c42349K4c2.A1F, 0, layoutParams);
                    canvasEditorView.setMotionEventSplittingEnabled(true);
                }
                View view = c62082rdA03.mView;
                if (view != null) {
                    C37227Hkr c37227Hkr = c42349K4c2.A1F;
                    C40647JMp c40647JMp = c42349K4c2.A1A;
                    c37227Hkr.A00 = view;
                    c37227Hkr.A01 = c40647JMp;
                }
                if (C273418w.A0D(c7Sr.A05) != C02P.A0j) {
                    c7Sr.A06.A0Z();
                }
                C42349K4c c42349K4c3 = jvt.A00;
                IZN izn = c42349K4c3.A18.A03;
                if (izn != null) {
                    IZN.A00(((AbstractC41979JtA) izn).A04, izn.A01, izn);
                    CaptureButton captureButton = izn.A0B;
                    if (captureButton != null && captureButton.A08 == C0RG.A01) {
                        captureButton.A08 = C0RG.A0C;
                        captureButton.invalidate();
                        captureButton.A04 = SystemClock.elapsedRealtime();
                        JQ9 jq9 = captureButton.A06;
                        if (jq9 != null) {
                            captureButton.A09 = Long.valueOf(jq9.A00.A0a.A0S.A00.A1L.A06.A05.ordinal() != 4 ? ((InterfaceC44442Kwk) r5.A0T.get()).Bj4(r5.A06) : 1500L);
                        }
                        ((UAL) C273418w.A0D(captureButton.A0O)).Chx(captureButton.A0S);
                    }
                }
                c7Sr.A0B.D6B(C0RG.A01);
                c42349K4c3.A1G.A05();
                c7Sr.A09.A00.A0T();
            }
        }
    }
}
