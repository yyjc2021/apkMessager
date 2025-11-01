package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.editing.trimmer.VideoEditGalleryTrimmerFilmstripView;
import com.facebook.messaging.media.editing.video.player.VVPMultimediaEditorVideoPlayer;
import com.facebook.messaging.media.editing.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerView;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.storage.cask.fbapps.FBCask;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.base.Preconditions;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jno */
/* loaded from: classes8.dex */
public final class C41801Jno {
    public int A00;
    public Context A01;
    public Uri A02;
    public FbUserSession A03;
    public HTL A04;
    public HTL A05;
    public C0M4 A06;
    public C0M4 A07;
    public JTN A08;
    public JUO A09;
    public C41919Jrk A0A;
    public J6R A0B;
    public CanvasEditorView A0C;
    public C6HV A0D;
    public VideoPlayerParams A0E;
    public EFY A0F;
    public C43961wV A0G;
    public ExecutorService A0H;
    public Future A0I;
    public boolean A0J;

    public static InterfaceC44616Kza A00(C41801Jno c41801Jno) {
        CanvasEditorView canvasEditorView = c41801Jno.A0C;
        Preconditions.checkNotNull(canvasEditorView.A0W());
        return canvasEditorView.A0W();
    }

    public static void A01(C41801Jno c41801Jno, int i) {
        JUO juo;
        Uri uriFromFile;
        Preconditions.checkNotNull(c41801Jno.A0B);
        if (!c41801Jno.A0B.A07 || (juo = c41801Jno.A09) == null) {
            return;
        }
        int i2 = juo.A01;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(juo.A07.getPath());
        sbA0k.append(File.separator);
        sbA0k.append("video_editing_frame_");
        sbA0k.append(juo.A08);
        sbA0k.append("_");
        sbA0k.append((i / i2) * i2);
        File fileA0G = AnonymousClass001.A0G(AnonymousClass001.A0e(".jpg", sbA0k));
        if (!fileA0G.exists() || (uriFromFile = Uri.fromFile(fileA0G)) == null) {
            c41801Jno.A0C.A0N.setVisibility(8);
            return;
        }
        ImageView imageView = c41801Jno.A0C.A0N;
        if (!imageView.isShown()) {
            imageView.setVisibility(0);
        }
        imageView.setImageURI(uriFromFile);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JTN A02() {
        boolean z;
        JTN jtn = this.A08;
        JTN jtn2 = new JTN();
        jtn2.A02 = jtn.A02;
        jtn2.A04 = jtn.A04;
        jtn2.A03 = jtn.A03;
        jtn2.A00 = jtn.A00;
        jtn2.A01 = jtn.A01;
        C41919Jrk c41919Jrk = this.A0A;
        Preconditions.checkNotNull(c41919Jrk);
        int iA04 = c41919Jrk.A04();
        int iA03 = this.A0A.A03();
        if (iA04 == -1) {
            z = iA03 != -1;
        }
        jtn2.A02 = new C40756JRb(z, iA03, iA04);
        return jtn2;
    }

    public File A03(FbUserSession fbUserSession) {
        return ((FBCask) this.A06.get()).A03(fbUserSession, new C2OR(AbstractC10760Rg.A01("USER_SCOPED_TEMP_FOLDER_", "MONTAGE_VIDEO_TRIMMING", ((N22) C1C7.A04(fbUserSession, 114893)).A00.getCacheDir())), 451743877);
    }

    public void A04(int i, int i2) {
        InterfaceC44622Kzg interfaceC44622Kzg;
        InterfaceC44622Kzg interfaceC44622Kzg2;
        this.A08.A03 = true;
        this.A00 = i;
        FbUserSession fbUserSession = this.A03;
        InterfaceC44616Kza interfaceC44616KzaA00 = A00(this);
        if (interfaceC44616KzaA00 instanceof VVPMultimediaEditorVideoPlayer) {
            this.A07.get();
            if (C18N.A1X(C1CO.A05(fbUserSession), 72341671765876197L)) {
                VVPMultimediaEditorVideoPlayer vVPMultimediaEditorVideoPlayer = (VVPMultimediaEditorVideoPlayer) interfaceC44616KzaA00;
                vVPMultimediaEditorVideoPlayer.A06 = true;
                vVPMultimediaEditorVideoPlayer.A01 = i;
                vVPMultimediaEditorVideoPlayer.A00 = i2;
                C54044Qmv c54044QmvA00 = VVPMultimediaEditorVideoPlayer.A00(vVPMultimediaEditorVideoPlayer);
                if (c54044QmvA00 != null) {
                    JXQ jxq = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(vVPMultimediaEditorVideoPlayer.A04)).A02;
                    if (jxq != null && (interfaceC44622Kzg2 = jxq.A09) != null) {
                        interfaceC44622Kzg2.pause();
                    }
                    JXQ jxq2 = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(vVPMultimediaEditorVideoPlayer.A04)).A02;
                    if (jxq2 != null && (interfaceC44622Kzg = jxq2.A09) != null) {
                        interfaceC44622Kzg.DIT(c54044QmvA00, 0L);
                    }
                    JXQ jxq3 = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(vVPMultimediaEditorVideoPlayer.A04)).A02;
                    if (jxq3 != null) {
                        jxq3.A01();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(int i, boolean z) {
        InterfaceC44622Kzg interfaceC44622Kzg;
        InterfaceC44622Kzg interfaceC44622Kzg2;
        this.A08.A03 = true;
        FbUserSession fbUserSession = this.A03;
        InterfaceC44616Kza interfaceC44616KzaA00 = A00(this);
        if (interfaceC44616KzaA00 instanceof VVPMultimediaEditorVideoPlayer) {
            this.A07.get();
            if (C18N.A1X(C1CO.A05(fbUserSession), 72341671765876197L)) {
                VVPMultimediaEditorVideoPlayer vVPMultimediaEditorVideoPlayer = (VVPMultimediaEditorVideoPlayer) interfaceC44616KzaA00;
                if (z) {
                    vVPMultimediaEditorVideoPlayer.A01 = i;
                    JXQ jxq = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(vVPMultimediaEditorVideoPlayer.A04)).A02;
                    if (jxq != null && (interfaceC44622Kzg2 = jxq.A09) != null) {
                        interfaceC44622Kzg2.pause();
                    }
                    ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(vVPMultimediaEditorVideoPlayer.A04)).A0X(0L);
                } else {
                    vVPMultimediaEditorVideoPlayer.A00 = i;
                    JXQ jxq2 = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(vVPMultimediaEditorVideoPlayer.A04)).A02;
                    if (jxq2 != null && (interfaceC44622Kzg = jxq2.A09) != null) {
                        interfaceC44622Kzg.pause();
                    }
                    ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(vVPMultimediaEditorVideoPlayer.A04)).A0X(TimeUnit.MILLISECONDS.toNanos(i));
                }
            } else {
                A00(this).DDD();
                A00(this).Bcv(i);
            }
        }
        A01(this, i);
    }

    public void A06(FbUserSession fbUserSession) {
        this.A08.A03 = false;
        this.A08 = new JTN();
        if (this.A09 != null) {
            ImageView imageView = this.A0C.A0N;
            if (!imageView.isShown()) {
                imageView.setVisibility(0);
            }
            imageView.setImageURI(null);
            Future future = this.A0I;
            if (future != null) {
                if (!future.isDone() && !this.A0I.isCancelled()) {
                    this.A0I.cancel(true);
                }
                this.A0I = null;
            }
            this.A09 = null;
        }
        C41919Jrk c41919Jrk = this.A0A;
        Preconditions.checkNotNull(c41919Jrk);
        K4R k4r = c41919Jrk.A0M;
        k4r.A08 = null;
        K4R.A00(k4r);
        C40292J8n c40292J8n = c41919Jrk.A0H;
        c40292J8n.A09 = false;
        c40292J8n.A00.removeCallbacks(c40292J8n.A08);
        c40292J8n.A08 = c40292J8n.A07;
        c41919Jrk.A0Q = false;
        this.A0H.execute(new KUW(fbUserSession, this));
        C41919Jrk c41919Jrk2 = this.A0A;
        Preconditions.checkNotNull(c41919Jrk2);
        c41919Jrk2.A0H.A00();
        C40914JXr c40914JXr = c41919Jrk2.A0J;
        C41919Jrk.A02(c41919Jrk2, c40914JXr.A01(0));
        int i = (int) c41919Jrk2.A06;
        int i2 = c41919Jrk2.A04;
        if (i2 > 0 && i > i2) {
            i = i2;
        }
        int iA01 = c40914JXr.A01(i);
        c41919Jrk2.A0H.A00();
        VideoEditGalleryTrimmerFilmstripView videoEditGalleryTrimmerFilmstripView = c41919Jrk2.A0G.A04;
        if (videoEditGalleryTrimmerFilmstripView != null) {
            videoEditGalleryTrimmerFilmstripView.A0U(iA01);
        }
    }

    /* JADX WARN: Finally extract failed */
    public void A07(FbUserSession fbUserSession) {
        float f;
        int i;
        RectF rectF = new RectF(VideoDataSource.A0D);
        EnumC90224Ix enumC90224Ix = EnumC90224Ix.A03;
        Uri uri = this.A02;
        Preconditions.checkNotNull(uri);
        VideoDataSource videoDataSource = new VideoDataSource(rectF, null, uri, C4DM.A03, enumC90224Ix, null);
        C6J1 c6j1 = new C6J1();
        c6j1.A0Z = videoDataSource;
        c6j1.A26 = true;
        c6j1.A27 = false;
        AbstractC36439HSu.A1T(c6j1, uri);
        this.A0E = new VideoPlayerParams(c6j1);
        this.A07.get();
        boolean zA05 = C81463qK.A05(fbUserSession, this.A0D, C0RG.A0C);
        CanvasEditorView canvasEditorView = this.A0C;
        canvasEditorView.A0F = this.A0E;
        canvasEditorView.A0I = zA05;
        CanvasEditorView.A03(AbstractC36439HSu.A0H(canvasEditorView), canvasEditorView);
        this.A0C.A0b(fbUserSession, null, null, false, this.A08.A04);
        this.A0J = true;
        this.A0G.A01().setVisibility(0);
        EFY efy = this.A0F;
        Preconditions.checkNotNull(efy);
        Preconditions.checkNotNull(this.A0B);
        if (this.A0B.A07) {
            if (this.A09 == null) {
                if (efy.A0B % 180 == 0) {
                    f = efy.A0C;
                    i = efy.A0A;
                } else {
                    f = efy.A0A;
                    i = efy.A0C;
                }
                float f2 = f / i;
                HTL htl = this.A04;
                Context context = this.A01;
                Uri uri2 = this.A02;
                long j = efy.A0D;
                File fileA03 = A03(fbUserSession);
                AbstractC272018e.A0F(htl);
                try {
                    JUO juo = new JUO();
                    juo.A06 = AbstractC36435HSq.A0s(541);
                    juo.A05 = (C4KU) AbstractC36436HSr.A0p();
                    juo.A04 = uri2;
                    juo.A03 = j;
                    juo.A00 = f2;
                    juo.A07 = fileA03;
                    juo.A08 = C18O.A0e();
                    juo.A02 = AbstractC36438HSt.A0A(context, 100.0f, 1);
                    int i2 = 500;
                    long j2 = juo.A03;
                    if (j2 > 10000) {
                        i2 = 2000;
                        if (j2 <= 120000) {
                            i2 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                        }
                    }
                    juo.A01 = i2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    this.A09 = juo;
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            }
            if (this.A0I == null) {
                this.A0I = this.A0H.submit(new KRZ(this));
            }
        }
        C41919Jrk c41919Jrk = this.A0A;
        Preconditions.checkNotNull(c41919Jrk);
        long j3 = c41919Jrk.A06;
        if (j3 > 0) {
            boolean z = c41919Jrk.A0Q;
            VideoEditGalleryTrimmerFilmstripView videoEditGalleryTrimmerFilmstripView = c41919Jrk.A0L;
            if (z) {
                videoEditGalleryTrimmerFilmstripView.setVisibility(0);
                return;
            }
            c41919Jrk.A0E = videoEditGalleryTrimmerFilmstripView.A05;
            View view = videoEditGalleryTrimmerFilmstripView.A04;
            c41919Jrk.A0B = view;
            c41919Jrk.A0A = videoEditGalleryTrimmerFilmstripView.A03;
            c41919Jrk.A08 = videoEditGalleryTrimmerFilmstripView.A01;
            c41919Jrk.A09 = videoEditGalleryTrimmerFilmstripView.A02;
            if (view != null) {
                view.setContentDescription(C18O.A0f(c41919Jrk.A07, 0L, 2132027636));
            }
            View view2 = c41919Jrk.A0A;
            if (view2 != null) {
                view2.setContentDescription(C18O.A0f(c41919Jrk.A07, Long.valueOf(AbstractC93734aB.A07(j3)), 2132027637));
            }
            videoEditGalleryTrimmerFilmstripView.getViewTreeObserver().addOnPreDrawListener(new K11(c41919Jrk));
            c41919Jrk.A0Q = true;
        }
    }
}
