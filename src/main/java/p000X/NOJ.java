package p000X;

import android.content.Context;
import android.hardware.display.VirtualDisplay;
import android.media.MediaRecorder;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.Handler;
import android.os.StrictMode;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.screencast.ScreencastService;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaType;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NOJ {
    public VirtualDisplay A00;
    public MediaRecorder A01;
    public MediaProjection A02;
    public C47846MpH A03;
    public Mv6 A04;
    public File A05;
    public Long A06;
    public Long A07;
    public Runnable A08;
    public boolean A09;
    public final L9S A0B = AbstractC44814L6t.A0F();
    public final C0Js A0C = ECI.A0G();
    public final Handler A0A = new Handler();
    public final Runnable A0D = new RunnableC50028O8w(this);

    public static final void A00(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            C18O.A0M().A0H(context, C18N.A0E(context, ScreencastService.class));
        }
    }

    public static final void A01(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            C18O.A0M().A0J(context, C18N.A0E(context, ScreencastService.class));
        }
    }

    public static final void A02(Context context, NOJ noj) throws IllegalStateException {
        MediaRecorder mediaRecorder = noj.A01;
        if (mediaRecorder != null) {
            try {
                mediaRecorder.stop();
            } catch (RuntimeException e) {
                NHJ.A02("ScreencastController", "screencast stop exception", e);
            }
            mediaRecorder.release();
        }
        noj.A01 = null;
        VirtualDisplay virtualDisplay = noj.A00;
        if (virtualDisplay != null) {
            virtualDisplay.release();
        }
        noj.A00 = null;
        MediaProjection mediaProjection = noj.A02;
        if (mediaProjection != null) {
            mediaProjection.stop();
        }
        noj.A02 = null;
        A01(context);
    }

    @NeverInline
    public static final void A03(NOJ noj) {
        Handler handler = noj.A0A;
        handler.removeCallbacks(noj.A0D);
        Runnable runnable = noj.A08;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        noj.A08 = null;
    }

    public final void A04(Context context) throws IllegalStateException {
        Mv6 mv6;
        A03(this);
        this.A09 = false;
        AbstractC93754aD.A13(context);
        A02(context, this);
        File file = this.A05;
        if (file == null || (mv6 = this.A04) == null) {
            return;
        }
        NKT.A01();
        N08 n08 = mv6.A02;
        C52W c52w = (C52W) C272118f.A01(131190);
        long j = n08.A00;
        String str = n08.A03;
        N3P n3p = n08.A01;
        C47R[] c47rArr = BugReportAttachment.A05;
        n3p.A0B = new BugReportAttachment(BugReportAttachmentMediaSource.A05, BugReportAttachmentMediaType.A05, file, "BugReportScreencastPresenter");
        c52w.A0D(new NE8(n3p), str, j);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05(MediaProjection mediaProjection) throws IllegalStateException {
        MediaProjection mediaProjection2;
        String str;
        String str2;
        this.A02 = mediaProjection;
        Mv6 mv6 = this.A04;
        if (mv6 == null) {
            return;
        }
        FbUserSession fbUserSession = mv6.A01;
        Context context = mv6.A00;
        String str3 = mv6.A04;
        String str4 = mv6.A05;
        WindowManager windowManager = NKT.A00;
        if (windowManager != null) {
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
            C27053Co4 c27053Co4 = new C27053Co4(fbUserSession);
            View.OnTouchListener onTouchListener = NKT.A02;
            C18P.A1J(fbUserSession, onTouchListener);
            C38465IMk c38465IMk = new C38465IMk();
            c38465IMk.A01 = fbUserSession;
            c38465IMk.A02 = c27053Co4;
            c38465IMk.A00 = onTouchListener;
            c38465IMk.A03 = str3;
            c38465IMk.A04 = str4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ComponentTree componentTreeA00 = ComponentTree.A01(c38465IMk, c41681s6A0L).A00();
            LithoView lithoViewA04 = LithoView.A04(c41681s6A0L, componentTreeA00);
            NKT.A01 = lithoViewA04;
            lithoViewA04.A12(componentTreeA00);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 0, 0, 2038, 40, -3);
            layoutParams.gravity = 87;
            windowManager.addView(NKT.A01, layoutParams);
        }
        NOJ noj = mv6.A03;
        DisplayMetrics displayMetricsA08 = C18O.A08(context);
        C24750yX.A0C(displayMetricsA08);
        if (noj.A02 == null) {
            str = "ScreencastController";
            str2 = "No media projection. Did you get permission from the user?";
        } else {
            if (noj.A01 == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                noj.A05 = noj.A0B.A08(C0RG.A00, AbstractC50862Ofx.A00(73), ".mp4");
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                File file = noj.A05;
                if (file == null) {
                    NHJ.A02("ScreencastController", "Couldn't create a screen file.", null);
                } else {
                    MediaRecorder mediaRecorder = new MediaRecorder();
                    mediaRecorder.setVideoSource(2);
                    mediaRecorder.setOutputFormat(2);
                    mediaRecorder.setVideoEncoder(2);
                    mediaRecorder.setVideoEncodingBitRate(8000000);
                    mediaRecorder.setVideoFrameRate(30);
                    mediaRecorder.setVideoSize(Math.min(720, displayMetricsA08.widthPixels), Math.min(1280, displayMetricsA08.heightPixels));
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                    StrictMode.allowThreadDiskWrites();
                    try {
                        try {
                            mediaRecorder.setOutputFile(file.getCanonicalPath());
                            mediaRecorder.prepare();
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                        } catch (IOException e) {
                            NHJ.A02("ScreencastController", "Failed preparing media recorder", e);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                            mediaRecorder = null;
                        }
                        noj.A01 = mediaRecorder;
                        if (mediaRecorder != null && (mediaProjection2 = noj.A02) != null) {
                            noj.A00 = mediaProjection2.createVirtualDisplay("ScreencastController", displayMetricsA08.widthPixels, displayMetricsA08.heightPixels, displayMetricsA08.densityDpi, 16, mediaRecorder.getSurface(), null, null);
                            mediaRecorder.start();
                            noj.A09 = true;
                        }
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                        throw th;
                    }
                }
                if (noj.A09) {
                    return;
                }
                A03(noj);
                noj.A07 = Long.valueOf(noj.A0C.now());
                noj.A06 = Long.valueOf(LocationComponentOptions.STALE_STATE_DELAY_MS);
                OCG ocg = new OCG(context, noj);
                noj.A08 = ocg;
                Handler handler = noj.A0A;
                handler.postDelayed(ocg, LocationComponentOptions.STALE_STATE_DELAY_MS);
                handler.post(noj.A0D);
                return;
            }
            str = "ScreencastController";
            str2 = "Media recorder already exists. A screencast is already recording.";
        }
        NHJ.A02(str, str2, null);
        if (noj.A09) {
        }
    }
}
