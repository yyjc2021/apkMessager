package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.cameracore.view.CameraPreviewFlashView;
import com.facebook.messaging.montage.composer.plugins.fbstorieseditor.impl.MontageFbStoriesEditorLauncherImpl;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class K49 implements InterfaceC56117RwH {
    public final /* synthetic */ J5A A00;

    public K49(J5A j5a) {
        this.A00 = j5a;
    }

    @Override // p000X.InterfaceC56117RwH
    public void Brx(Bitmap bitmap) {
        C24750yX.A0G(bitmap, 0);
        J5A j5a = this.A00;
        AbstractC186918qp.A00(j5a.A02).markerPoint(5505153, "PHOTO_BITMAP_READY");
        final C2D2 c2d2A00 = HXY.A00(bitmap);
        C24750yX.A0C(c2d2A00);
        try {
            C41657JlG c41657JlG = j5a.A03;
            C41793Jng c41793Jng = c41657JlG.A00;
            int i = c41793Jng.A0Z.A00;
            if (c41793Jng.A0U != null && i != 4 && i != 0) {
                C39193IiO c39193IiO = c41793Jng.A0T;
                if (c39193IiO != null) {
                    CameraPreviewFlashView cameraPreviewFlashView = c39193IiO.A07;
                    cameraPreviewFlashView.setVisibility(8);
                    cameraPreviewFlashView.clearAnimation();
                }
                c41793Jng.A04(false);
                JNE jne = c41793Jng.A0U;
                if (jne != null) {
                    C40825JUc c40825JUcA00 = C41657JlG.A00(c41657JlG);
                    JND jnd = jne.A00.A01;
                    if (jnd != null) {
                        IYw iYw = jnd.A00;
                        final C41976Jt4 c41976Jt4 = ((AbstractC37789HxV) iYw).A02;
                        if (c41976Jt4 != null) {
                            ((AbstractC37789HxV) iYw).A06 = false;
                            int i2 = (((AbstractC37789HxV) iYw).A08 || C273418w.A0D(iYw.A0C) == C02P.A0j) ? 0 : (c40825JUcA00.A01 * 90) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
                            final C5VV c5vv = c40825JUcA00.A03;
                            final C22891AtO c22891AtO = c40825JUcA00.A02;
                            C42349K4c c42349K4c = c41976Jt4.A00;
                            CallerContext callerContext = C42349K4c.A1j;
                            GDL gdl = (GDL) c42349K4c.A0e.get();
                            FbUserSession fbUserSession = c42349K4c.A06;
                            C5VS c5vs = new C5VS();
                            c5vs.A05(c5vv);
                            c5vs.A02();
                            MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vs);
                            MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
                            gdl.A01(fbUserSession, montageComposerFragment.A0A, mediaResourceA0p);
                            JYW jyw = c42349K4c.A1R;
                            C6HV c6hv = montageComposerFragment.A0A;
                            Context context = c42349K4c.A01;
                            if (jyw.A03(context, c6hv)) {
                                String str = c42349K4c.A1b;
                                Preconditions.checkNotNull(str);
                                final int i3 = i2;
                                Runnable runnable = new Runnable() { // from class: X.KYu
                                    public static final String __redex_internal_original_name = "MontageComposerController$CanvasListener$$ExternalSyntheticLambda2";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C41976Jt4 c41976Jt42 = c41976Jt4;
                                        C2D2 c2d2 = c2d2A00;
                                        C5VV c5vv2 = c5vv;
                                        int i4 = i3;
                                        C22891AtO c22891AtO2 = c22891AtO;
                                        C42349K4c c42349K4c2 = c41976Jt42.A00;
                                        CallerContext callerContext2 = C42349K4c.A1j;
                                        c42349K4c2.A1L.A08(c2d2, c22891AtO2, c5vv2, i4);
                                    }
                                };
                                C34072G3i c34072G3i = jyw.A00.A00;
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = c34072G3i.A03;
                                c1ye.A05("messaging.montage.composer.fbstorieseditor.MontageFbStoriesEditorLauncherSpec", "onMontagePhotoCapture");
                                try {
                                    if (C34072G3i.A00(c34072G3i)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.montage.composer.fbstorieseditor.impl.MontageFbStoriesEditorLauncherImpl", "onMontagePhotoCapture");
                                        try {
                                            try {
                                                MontageFbStoriesEditorLauncherImpl montageFbStoriesEditorLauncherImpl = c34072G3i.A02;
                                                C18P.A1I(context, str);
                                                MontageFbStoriesEditorLauncherImpl.A00(context, montageFbStoriesEditorLauncherImpl.A00, new RunnableC43099KXv(context, c2d2A00, montageFbStoriesEditorLauncherImpl, str), runnable, str);
                                                C18P.A18(c1ye);
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        } catch (Throwable th) {
                                            C18P.A18(c1ye);
                                            throw th;
                                        }
                                    }
                                    c1ye.A00();
                                } catch (Throwable th2) {
                                    c1ye.A00();
                                    throw th2;
                                }
                            } else {
                                c42349K4c.A1L.A08(c2d2A00, c22891AtO, c5vv, i2);
                            }
                            C41883Jr4 c41883Jr4 = (C41883Jr4) c42349K4c.A0Y.get();
                            J8Q j8q = c42349K4c.A16;
                            C6HV c6hv2 = j8q.A01.A0A;
                            String str2 = c42349K4c.A1b;
                            boolean zA01 = j8q.A01();
                            ThreadKey threadKey = montageComposerFragment.A0B.A05;
                            C24750yX.A0G(fbUserSession, 0);
                            C24750yX.A0G(c6hv2, 1);
                            if (C41883Jr4.A01(c41883Jr4) && str2 != null && !C18P.A1Z(c41883Jr4.A03)) {
                                if (c41883Jr4.A04) {
                                    C41883Jr4.A00(EnumC40053IzT.PHOTO, threadKey, c41883Jr4, c6hv2, str2, "", zA01);
                                } else {
                                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41883Jr4.A02), C18M.A00(1826));
                                    if (c62112rgA0A.isSampled()) {
                                        AbstractC41817JoA.A02(c62112rgA0A, c6hv2, true);
                                        AbstractC36439HSu.A1L(c62112rgA0A, str2, zA01);
                                        c62112rgA0A.Beo();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } finally {
            c2d2A00.close();
        }
    }

    @Override // p000X.InterfaceC55791Rph
    public void BtS() {
    }

    @Override // p000X.InterfaceC55791Rph
    public void BtV(Exception exc) {
        C24750yX.A0G(exc, 0);
        this.A00.A03.A01(exc);
    }
}
