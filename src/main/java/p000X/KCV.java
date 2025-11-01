package p000X;

import android.graphics.Rect;
import android.graphics.RectF;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.editing.photo.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerPhotoViewer;
import com.facebook.messaging.media.editing.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerView;
import com.facebook.messaging.montage.composer.ColorAdjustmentGLSurfaceView;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class KCV implements InterfaceC44443Kwl {
    public final /* synthetic */ C42349K4c A00;

    public KCV(C42349K4c c42349K4c) {
        this.A00 = c42349K4c;
    }

    @Override // p000X.InterfaceC44443Kwl
    public void Byz(Rect rect, RectF rectF, C2D2 c2d2, int i) {
        ColorAdjustmentGLSurfaceView colorAdjustmentGLSurfaceView;
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        KDA kda = c42349K4c.A1L;
        KD1 kd1 = kda.A0F;
        C2D2 c2d22 = kd1.A03;
        if (c2d22 != null) {
            c2d22.close();
        }
        kd1.A03 = c2d2;
        kd1.A00 = rect;
        kd1.A01 = rectF;
        kd1.A06 = Integer.valueOf(i);
        InterfaceC44619Kzd interfaceC44619KzdA00 = KDA.A00(kda);
        if (interfaceC44619KzdA00 instanceof MultimediaEditorVirtualVideoPlayerPhotoViewer) {
            MultimediaEditorVirtualVideoPlayerPhotoViewer multimediaEditorVirtualVideoPlayerPhotoViewer = (MultimediaEditorVirtualVideoPlayerPhotoViewer) interfaceC44619KzdA00;
            C41890JrB c41890JrB = multimediaEditorVirtualVideoPlayerPhotoViewer.A01;
            if (!C24750yX.areEqual(rectF, c41890JrB.A0A) || i != c41890JrB.A05) {
                c41890JrB.A0A = rectF;
                c41890JrB.A05 = i;
                C41890JrB.A00(c41890JrB);
            }
            multimediaEditorVirtualVideoPlayerPhotoViewer.A09(multimediaEditorVirtualVideoPlayerPhotoViewer.A01.A04);
            C41890JrB c41890JrB2 = multimediaEditorVirtualVideoPlayerPhotoViewer.A01;
            MultimediaEditorVirtualVideoPlayerPhotoViewer.A02(multimediaEditorVirtualVideoPlayerPhotoViewer, c41890JrB2.A07, c41890JrB2.A06, c41890JrB2.A09, c41890JrB2.A08, c41890JrB2.A05);
            MultimediaEditorVirtualVideoPlayerView multimediaEditorVirtualVideoPlayerView = (MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(multimediaEditorVirtualVideoPlayerPhotoViewer.A03);
            C41890JrB c41890JrB3 = multimediaEditorVirtualVideoPlayerPhotoViewer.A01;
            float f = c41890JrB3.A01;
            float f2 = c41890JrB3.A02;
            float fA01 = c41890JrB3.A01();
            C41890JrB c41890JrB4 = multimediaEditorVirtualVideoPlayerPhotoViewer.A01;
            float f3 = c41890JrB4.A05;
            float f4 = c41890JrB4.A03;
            JXQ jxq = multimediaEditorVirtualVideoPlayerView.A02;
            if (jxq != null) {
                double d = f;
                double d2 = f2;
                double dSqrt = Math.sqrt((d * d) + (d2 * d2)) / f4;
                double dAtan2 = Math.atan2(d2, d) - Math.toRadians(f3);
                double d3 = -dSqrt;
                float fCos = (float) (d3 * Math.cos(dAtan2));
                float fSin = (float) (d3 * Math.sin(dAtan2));
                P6R p6r = new P6R();
                p6r.A01 = fCos;
                p6r.A02 = fSin;
                p6r.A04 = 1.0f / f4;
                p6r.A03 = -f3;
                p6r.A00 = fA01;
                p6r.A05 = false;
                InterfaceC44622Kzg interfaceC44622Kzg = jxq.A09;
                if (interfaceC44622Kzg != null) {
                    interfaceC44622Kzg.DHy(PfR.A05, p6r, "crop_media_effect");
                }
            }
        } else {
            Preconditions.checkNotNull(interfaceC44619KzdA00);
            interfaceC44619KzdA00.DA7(AbstractC22353AkE.A0D(c2d2), C42349K4c.A02(c42349K4c));
        }
        C53779Qay c53779Qay = c42349K4c.A1I;
        if (c53779Qay != null) {
            c53779Qay.A04(c2d2.A07());
            if (kda.A0K.Ba8()) {
                c42349K4c.A1I.A03();
            }
        }
        J7F j7f = c42349K4c.A15;
        if (j7f != null && (colorAdjustmentGLSurfaceView = j7f.A01) != null) {
            colorAdjustmentGLSurfaceView.queueEvent(new KWX(rectF, colorAdjustmentGLSurfaceView, i));
            colorAdjustmentGLSurfaceView.requestRender();
        }
        c42349K4c.A0T();
    }

    @Override // p000X.InterfaceC44443Kwl
    public void onDismiss() {
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        if (c42349K4c.A1g || EnumC40731qI.A03 == c42349K4c.A1a || !c42349K4c.A0c()) {
            return;
        }
        c42349K4c.A07.A04();
    }
}
