package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.plugins.fbstorieseditor.impl.MontageFbStoriesEditorLauncherImpl;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.KXs */
/* loaded from: classes8.dex */
public final class RunnableC43096KXs implements Runnable {
    public static final String __redex_internal_original_name = "LiteVideoCaptureController$RecordingCallback$onRecordingEnded$1";
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ K4D A01;
    public final /* synthetic */ J6X A02;
    public final /* synthetic */ JUL A03;

    public RunnableC43096KXs(Uri uri, K4D k4d, J6X j6x, JUL jul) {
        this.A02 = j6x;
        this.A01 = k4d;
        this.A00 = uri;
        this.A03 = jul;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00b6  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        JND jnd;
        Window window;
        Uri uriBNj;
        C40848JVa c40848JVa = this.A02.A0A;
        final Uri uri = this.A00;
        JUL jul = this.A03;
        C24750yX.A0G(jul, 2);
        C41793Jng c41793Jng = c40848JVa.A00;
        c41793Jng.A04(true);
        JNE jne = c41793Jng.A0U;
        if (jne == null || uri == null) {
            return;
        }
        JND jnd2 = jne.A00.A01;
        if (jnd2 != null) {
            IYw iYw = jnd2.A00;
            final C41976Jt4 c41976Jt4 = ((AbstractC37789HxV) iYw).A02;
            if (c41976Jt4 != null) {
                ((AbstractC37789HxV) iYw).A07 = false;
                final int i = jul.A02;
                final int i2 = jul.A00;
                final int i3 = jul.A01;
                final C5VV c5vv = jul.A05;
                final C22891AtO c22891AtO = jul.A04;
                if (c5vv != null) {
                    C42349K4c c42349K4c = c41976Jt4.A00;
                    CallerContext callerContext = C42349K4c.A1j;
                    GDL gdl = (GDL) c42349K4c.A0e.get();
                    FbUserSession fbUserSession = c42349K4c.A06;
                    C5VS c5vs = new C5VS();
                    c5vs.A0G = uri;
                    c5vs.A0O = c5vv;
                    C5VO c5vo = C5VO.A0I;
                    c5vs.A07(c5vo);
                    MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vs);
                    MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
                    gdl.A01(fbUserSession, montageComposerFragment.A0A, mediaResourceA0p);
                    JYW jyw = c42349K4c.A1R;
                    C6HV c6hv = montageComposerFragment.A0A;
                    Context context = c42349K4c.A01;
                    C34072G3i c34072G3i = jyw.A00.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = c34072G3i.A03;
                    c1ye.A05("messaging.montage.composer.fbstorieseditor.MontageFbStoriesEditorLauncherSpec", "isVideoCaptureUnified");
                    try {
                        if (C34072G3i.A00(c34072G3i)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.montage.composer.fbstorieseditor.impl.MontageFbStoriesEditorLauncherImpl", "isVideoCaptureUnified");
                            try {
                                try {
                                    MontageFbStoriesEditorLauncherImpl montageFbStoriesEditorLauncherImpl = c34072G3i.A02;
                                    C24750yX.A0G(context, 1);
                                    if (AbstractC147896v0.A0B(montageFbStoriesEditorLauncherImpl.A00, c6hv)) {
                                        boolean z = C18N.A1V(C1DO.A0A, C1CO.A08(), 36314781712917298L);
                                        if (z) {
                                            String str = c42349K4c.A1b;
                                            Preconditions.checkNotNull(str);
                                            Runnable runnable = new Runnable() { // from class: X.KZo
                                                public static final String __redex_internal_original_name = "MontageComposerController$CanvasListener$$ExternalSyntheticLambda0";

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    C41976Jt4 c41976Jt42 = c41976Jt4;
                                                    Uri uri2 = uri;
                                                    int i4 = i;
                                                    int i5 = i2;
                                                    int i6 = i3;
                                                    C5VV c5vv2 = c5vv;
                                                    C22891AtO c22891AtO2 = c22891AtO;
                                                    C42349K4c c42349K4c2 = c41976Jt42.A00;
                                                    CallerContext callerContext2 = C42349K4c.A1j;
                                                    c42349K4c2.A1L.A05(uri2, c22891AtO2, c5vv2, i4, i5, i6);
                                                }
                                            };
                                            C34072G3i c34072G3i2 = jyw.A00.A00;
                                            atomicInteger.getAndIncrement();
                                            c1ye = c34072G3i2.A03;
                                            c1ye.A05("messaging.montage.composer.fbstorieseditor.MontageFbStoriesEditorLauncherSpec", "onMontageVideoCapture");
                                            try {
                                                if (C34072G3i.A00(c34072G3i2)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.montage.composer.fbstorieseditor.impl.MontageFbStoriesEditorLauncherImpl", "onMontageVideoCapture");
                                                    try {
                                                        try {
                                                            MontageFbStoriesEditorLauncherImpl montageFbStoriesEditorLauncherImpl2 = c34072G3i2.A02;
                                                            C24750yX.A0G(str, 2);
                                                            MontageFbStoriesEditorLauncherImpl.A00(context, montageFbStoriesEditorLauncherImpl2.A00, new RunnableC43100KXw(context, uri, montageFbStoriesEditorLauncherImpl2, str), runnable, str);
                                                            C18P.A18(c1ye);
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } finally {
                                                    }
                                                }
                                            } finally {
                                            }
                                        }
                                        uriBNj = c42349K4c.A1L.A0Q.BNj();
                                        if (uriBNj != null) {
                                            C41976Jt4.A02(c41976Jt4, ConstantsKt.CAMERA_ID_FRONT);
                                        } else {
                                            C5VS c5vs2 = new C5VS();
                                            c5vs2.A0G = uriBNj;
                                            c5vs2.A07(c5vo);
                                            ((JYD) c42349K4c.A0u.get()).A00(fbUserSession, new KCA(c41976Jt4, 1), AbstractC93734aB.A0p(c5vs2));
                                        }
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            } finally {
                            }
                        }
                        c42349K4c.A1L.A05(uri, c22891AtO, c5vv, i, i2, i3);
                        uriBNj = c42349K4c.A1L.A0Q.BNj();
                        if (uriBNj != null) {
                        }
                    } finally {
                    }
                }
            }
        }
        JNE jne2 = c41793Jng.A0U;
        if (jne2 == null || (jnd = jne2.A00.A01) == null) {
            return;
        }
        IYw iYw2 = jnd.A00;
        if (((AbstractC37789HxV) iYw2).A02 != null) {
            FragmentActivity activity = iYw2.getActivity();
            if (activity != null && (window = activity.getWindow()) != null) {
                window.clearFlags(128);
            }
            C41976Jt4 c41976Jt42 = ((AbstractC37789HxV) iYw2).A02;
            if (c41976Jt42 != null) {
                C42349K4c c42349K4c2 = c41976Jt42.A00;
                CallerContext callerContext2 = C42349K4c.A1j;
                C7Sr c7Sr = c42349K4c2.A1L.A0B;
                c7Sr.A0F = false;
                c7Sr.A0B.D6B(C0RG.A0N);
                c7Sr.A07.A00.A1G.A05();
                c7Sr.A09.A00.A0T();
            }
        }
    }
}
