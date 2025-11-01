package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.view.Display;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.audiograph.AudioGraphClientProvider;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.screenshare.gen.ScreenShareApi;
import com.facebook.scaledtextureview.ScaledTextureView;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.webrtc.legacy.SurfaceTextureHelper;
import redex.C$StoreFenceHelper;

/* renamed from: X.AAl */
/* loaded from: classes5.dex */
public final class C21155AAl implements InterfaceC22300AjN {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public Context A05;
    public Intent A06;
    public Point A07;
    public VirtualDisplay A08;
    public MediaProjection A09;
    public Surface A0A;
    public FbUserSession A0B;
    public C9HE A0C;
    public C1Ae A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public C273418w A0K;
    public C273418w A0L;
    public C273418w A0M;
    public C8J4 A0N;
    public InterfaceC21969AdS A0O;
    public C201159ga A0P;
    public InterfaceC22235AiE A0Q;
    public Runnable A0R;
    public String A0S;
    public AtomicBoolean A0T;
    public SurfaceTextureHelper A0U;
    public long A0V;
    public InterfaceC22092Afa A0W;

    public static final Point A00(C21155AAl c21155AAl) {
        int i;
        Object systemService = c21155AAl.A05.getSystemService("window");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        C1BN.A0G(AbstractC93744aC.A0f(c21155AAl.A0D, 65552));
        int iA08 = C18N.A08(C1CO.A08(), 36593417715582437L);
        int i2 = point.x;
        if (iA08 < i2 && iA08 < (i = point.y)) {
            if (i2 >= i) {
                point.y = iA08;
                point.x = (iA08 * i2) / i;
                return point;
            }
            point.x = iA08;
            point.y = (iA08 * i) / i2;
        }
        return point;
    }

    public static final MediaProjection A01(Intent intent, MediaProjectionManager mediaProjectionManager, C21155AAl c21155AAl, int i) throws PackageManager.NameNotFoundException, SecurityException {
        C1BN.A0G(AbstractC93744aC.A0f(c21155AAl.A0D, 65552));
        MediaProjection mediaProjection = null;
        if (intent != null) {
            try {
                mediaProjection = mediaProjectionManager.getMediaProjection(i, intent);
                return mediaProjection;
            } catch (Exception e) {
                if (Build.VERSION.SDK_INT < 29 || !C18N.A1X(C1CO.A08(), 2342154951953551462L)) {
                    C273418w.A06(c21155AAl.A0G).DBK("ScreenSharingViewCoordinator", "Screen sharing failed to start.", e, 1);
                    return mediaProjection;
                }
                ((C208899wK) C273418w.A0D(c21155AAl.A0K)).A00();
            }
        }
        return mediaProjection;
    }

    private final void A02() {
        SurfaceTextureHelper surfaceTextureHelper = this.A0U;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.stopListening();
            if (surfaceTextureHelper.isTextureInUse) {
                AbstractC78323kT.A00(EnumC78313kS.A1r, null, null, null, AbstractC93754aD.A0y("callback", "startListeningToTextureUpdates", C18N.A17(Property.SYMBOL_Z_ORDER_SOURCE, "ScreenSharingViewCoordinator")));
            }
            surfaceTextureHelper.startListening(new AWF(this));
            this.A0T.set(true);
            AbstractC165617oR.A1T((C133746Pz) C273418w.A0D(this.A0L), 2132032377);
        }
    }

    private final void A03(FbUserSession fbUserSession) {
        C201159ga c201159ga = this.A0P;
        if (c201159ga != null) {
            c201159ga.A03.set(false);
        }
        this.A0P = null;
        VirtualDisplay virtualDisplay = this.A08;
        if (virtualDisplay != null) {
            virtualDisplay.release();
        }
        this.A08 = null;
        Surface surface = this.A0A;
        if (surface != null) {
            surface.release();
        }
        this.A0A = null;
        A04(fbUserSession);
        this.A0U = null;
    }

    private final void A04(FbUserSession fbUserSession) {
        SurfaceTextureHelper surfaceTextureHelper;
        AtomicBoolean atomicBoolean = this.A0T;
        if (!atomicBoolean.get() || (surfaceTextureHelper = this.A0U) == null) {
            return;
        }
        atomicBoolean.set(false);
        C8Pz c8Pz = (C8Pz) ((InterfaceC22282Aj2) AbstractC165617oR.A0m(this.A0D, fbUserSession, 66444));
        C8Pz.A00(c8Pz).A02(c8Pz.A04, new C191248zN(c8Pz, 0), "screen_sharing_did_stop", "SCREEN_SHARING");
        surfaceTextureHelper.stopListening();
        if (surfaceTextureHelper.isTextureInUse) {
            AbstractC78323kT.A00(EnumC78313kS.A1r, null, null, null, AbstractC93754aD.A0y("callback", "stopListeningToTextureUpdates", C18N.A17(Property.SYMBOL_Z_ORDER_SOURCE, "ScreenSharingViewCoordinator")));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.facebook.auth.usersession.FbUserSession, int] */
    public static final void A05(final FbUserSession fbUserSession, final C21155AAl c21155AAl) {
        String str;
        String str2;
        ?? r4;
        C78353kW c78353kW;
        String str3;
        MediaProjection mediaProjection = c21155AAl.A09;
        if (mediaProjection == null) {
            c78353kW = C78343kV.A03;
            str3 = "Trying to startInternal screen sharing with null MediaProjection";
        } else {
            if (c21155AAl.A0Q != null) {
                c21155AAl.A07 = A00(c21155AAl);
                C78353kW c78353kW2 = C78343kV.A03;
                AbstractC165607oQ.A1T(c78353kW2, "ScreenSharingViewCoordinator", "Start screen sharing");
                InterfaceC22235AiE interfaceC22235AiE = c21155AAl.A0Q;
                SurfaceTextureHelper surfaceTextureHelper = interfaceC22235AiE != null ? interfaceC22235AiE.getSurfaceTextureHelper() : null;
                c21155AAl.A0U = surfaceTextureHelper;
                SurfaceTexture surfaceTexture = surfaceTextureHelper != null ? surfaceTextureHelper.surfaceTexture : 0;
                if (surfaceTexture != 0) {
                    Point point = c21155AAl.A07;
                    if (point == null) {
                        C24750yX.A0O("size");
                        throw C0RU.createAndThrow();
                    }
                    r4 = point.x;
                    surfaceTexture.setDefaultBufferSize(r4, point.y);
                }
                c21155AAl.A0A = new Surface(surfaceTexture);
                Context context = c21155AAl.A05;
                int i = C18O.A08(context).densityDpi;
                try {
                    if (context.getApplicationInfo().targetSdkVersion >= 34) {
                        mediaProjection.registerCallback(new MediaProjection.Callback() { // from class: X.99V
                            @Override // android.media.projection.MediaProjection.Callback
                            public void onStop() {
                                String str4;
                                C78343kV.A03.A05("ScreenSharingViewCoordinator", "Media projection onStop triggered", C18N.A1Z());
                                FbUserSession fbUserSession2 = fbUserSession;
                                if (!C18N.A1X(C1CO.A08(), 2342167574860551877L) || (str4 = c21155AAl.A0S) == null) {
                                    return;
                                }
                                C8GT c8gt = (C8GT) AbstractC29061Hl.A06(fbUserSession2, 66079);
                                if (c8gt.A05(str4)) {
                                    ((InterfaceC22282Aj2) AbstractC29061Hl.A06(fbUserSession2, 66444)).BhC("media_projection_on_stop");
                                    c8gt.A04(str4, C0RG.A15);
                                }
                            }
                        }, null);
                    }
                    Point point2 = c21155AAl.A07;
                    if (point2 == null) {
                        C24750yX.A0O("size");
                        throw C0RU.createAndThrow();
                    }
                    c21155AAl.A08 = mediaProjection.createVirtualDisplay("rtc_screensharing", point2.x, point2.y, i, 16, c21155AAl.A0A, null, null);
                    SurfaceTextureHelper surfaceTextureHelper2 = c21155AAl.A0U;
                    if (surfaceTextureHelper2 != null) {
                        surfaceTextureHelper2.stopListening();
                    }
                    c21155AAl.A02();
                    C208369ut c208369ut = (C208369ut) C273418w.A0D(c21155AAl.A0J);
                    FbUserSession fbUserSession2 = c21155AAl.A0B;
                    if (c208369ut.A00(fbUserSession2)) {
                        C201159ga c201159ga = c21155AAl.A0P;
                        if (c201159ga != null) {
                            c201159ga.A03.set(false);
                        }
                        c21155AAl.A0P = null;
                        C80113nm c80113nmA00 = AbstractC79973nY.A00();
                        if (c80113nmA00 == null || (str2 = c80113nmA00.A04) == null) {
                            str = "Not starting screen share audio. Cannot find active call.";
                        } else {
                            InterfaceC186928qq interfaceC186928qqA0U = AbstractC165617oR.A0U(str2);
                            if (interfaceC186928qqA0U == null) {
                                str = "Not starting screen share audio. Cannot find rsys call.";
                            } else {
                                ScreenShareApi screenShareApi = (ScreenShareApi) InterfaceC186928qq.A00(ScreenShareApi.CONVERTER, interfaceC186928qqA0U);
                                if (screenShareApi == null) {
                                    str = "Not starting screen share audio. ScreenShareApi is not available.";
                                } else {
                                    Executor executorA1F = AbstractC93734aB.A1F(16414);
                                    C199399bQ c199399bQ = new C199399bQ();
                                    c199399bQ.A00 = screenShareApi;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    AbstractC165617oR.A19(c21155AAl.A0J, fbUserSession2, 0);
                                    float fAkJ = (float) ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37156367671099662L);
                                    C200049d7 c200049d7 = new C200049d7();
                                    c200049d7.A00 = fAkJ;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C21814Aap c21814Aap = C21814Aap.A00;
                                    C18O.A1M(executorA1F, 1, c21814Aap);
                                    C201159ga c201159ga2 = new C201159ga();
                                    c201159ga2.A02 = executorA1F;
                                    c201159ga2.A00 = c199399bQ;
                                    c201159ga2.A01 = c200049d7;
                                    c201159ga2.A04 = c21814Aap;
                                    c201159ga2.A03 = new AtomicBoolean();
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c201159ga2.A00(mediaProjection);
                                    c21155AAl.A0P = c201159ga2;
                                }
                            }
                        }
                        AbstractC165607oQ.A1T(c78353kW2, "ScreenSharingViewCoordinator", str);
                    }
                    InterfaceC22092Afa interfaceC22092Afa = c21155AAl.A0W;
                    if (interfaceC22092Afa != null) {
                        interfaceC22092Afa.Btj();
                    }
                    ((InterfaceC22282Aj2) AbstractC165617oR.A0m(c21155AAl.A0D, fbUserSession, 66444)).BhB(c21155AAl.A01);
                    C8J4 c8j4 = c21155AAl.A0N;
                    c8j4.enable();
                    c8j4.D0s(AnonymousClass001.A09(), c21155AAl.A0O);
                    ((C4C8) C273418w.A0D(c21155AAl.A0I)).Cht(c21155AAl.A0R, c21155AAl.A04);
                    return;
                } catch (SecurityException e) {
                    c78353kW2.A06("ScreenSharingViewCoordinator", "Could not start screen sharing", e);
                    AbstractC165617oR.A1T((C133746Pz) C273418w.A0D(c21155AAl.A0L), 2132032368);
                    InterfaceC22092Afa interfaceC22092Afa2 = c21155AAl.A0W;
                    if (interfaceC22092Afa2 != null) {
                        interfaceC22092Afa2.BtU();
                    }
                    c21155AAl.A03(r4);
                    MediaProjection mediaProjection2 = c21155AAl.A09;
                    if (mediaProjection2 != null) {
                        mediaProjection2.stop();
                    }
                    c21155AAl.A09 = null;
                    return;
                }
            }
            c78353kW = C78343kV.A03;
            str3 = "Trying to startInternal screen sharing with null MediaCaptureSink";
        }
        c78353kW.A06("ScreenSharingViewCoordinator", str3, new Object[0]);
        InterfaceC22092Afa interfaceC22092Afa3 = c21155AAl.A0W;
        if (interfaceC22092Afa3 != null) {
            interfaceC22092Afa3.BtU();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean] */
    public static final void A06(C21155AAl c21155AAl) {
        boolean z;
        EnumC78313kS enumC78313kS = EnumC78313kS.A1j;
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        String str = c80113nmA00 != null ? c80113nmA00.A04 : null;
        int iIsBackgroundRestricted = 0;
        try {
            iIsBackgroundRestricted = AbstractC165637oT.A0C(c21155AAl.A05).isBackgroundRestricted();
            z = iIsBackgroundRestricted;
        } catch (RuntimeException e) {
            C78343kV.A03.A01("ScreenSharingViewCoordinator", "Failed to get isBackgroundRestricted", e, new Object[iIsBackgroundRestricted]);
            z = iIsBackgroundRestricted;
        }
        AbstractC78323kT.A00(enumC78313kS, null, str, null, C18O.A0x("is_app_restricted", String.valueOf(z)));
        AbstractC165617oR.A1T((C133746Pz) C273418w.A0D(c21155AAl.A0L), 2132032368);
        InterfaceC22092Afa interfaceC22092Afa = c21155AAl.A0W;
        if (interfaceC22092Afa != null) {
            interfaceC22092Afa.BtU();
        }
    }

    public final boolean A07() {
        if (this.A02 < 1) {
            return false;
        }
        long jA01 = C273418w.A01(this.A0E);
        long j = this.A0V;
        if (j < 0) {
            this.A0V = jA01;
            j = jA01;
        }
        if (jA01 < j) {
            return true;
        }
        long j2 = jA01 - j;
        long j3 = this.A02;
        if (j2 <= j3) {
            jA01 = j + j3;
        }
        this.A0V = jA01;
        return false;
    }

    @Override // p000X.InterfaceC22250AiV
    public void AEn() {
    }

    @Override // p000X.InterfaceC22300AjN, p000X.InterfaceC22250AiV
    public Integer Adc() {
        return C0RG.A00;
    }

    @Override // p000X.InterfaceC22300AjN, p000X.InterfaceC22250AiV
    public InterfaceC22260Aig Al9() {
        return null;
    }

    @Override // p000X.InterfaceC22250AiV
    public Object BKT(View view) {
        return null;
    }

    @Override // p000X.InterfaceC22250AiV
    public /* synthetic */ boolean Bch() {
        return false;
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void CwQ(AudioGraphClientProvider audioGraphClientProvider) {
    }

    @Override // p000X.InterfaceC22300AjN
    public void CxE(int i, Intent intent) {
        this.A00 = i;
        this.A06 = intent;
    }

    @Override // p000X.InterfaceC22250AiV
    public void Cye(ScaledTextureView scaledTextureView) {
    }

    @Override // p000X.InterfaceC22300AjN
    public void D0y(String str) {
        this.A0S = str;
    }

    @Override // p000X.InterfaceC22300AjN
    public void D1C(InterfaceC22235AiE interfaceC22235AiE) {
        interfaceC22235AiE.setCamera(this);
        this.A0Q = interfaceC22235AiE;
    }

    @Override // p000X.InterfaceC22250AiV
    public void D3U(C201209gf c201209gf) {
    }

    @Override // p000X.InterfaceC22300AjN
    public void D4F(InterfaceC22092Afa interfaceC22092Afa) {
        this.A0W = interfaceC22092Afa;
    }

    @Override // p000X.InterfaceC22300AjN
    public void DE5(int i) {
        this.A02 = 1000 / i;
    }

    @Override // p000X.InterfaceC22300AjN, p000X.InterfaceC22250AiV
    public ListenableFuture DEN(C4LW c4lw) {
        return AbstractC165617oR.A0h(new C51784P2p(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, "Swap Camera is currently not implemented for screen sharing"));
    }

    @Override // p000X.InterfaceC22250AiV
    public void DHn(int i) {
    }

    @Override // p000X.InterfaceC22250AiV
    public void DIz(int i) {
    }

    @Override // p000X.InterfaceC22300AjN, p000X.InterfaceC22250AiV
    public void destroy() {
        stop();
    }

    @Override // p000X.InterfaceC22300AjN
    public void pause() {
        FbUserSession fbUserSession = C19p.A07;
        A04(C273418w.A04(this.A0M));
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00bf  */
    @Override // p000X.InterfaceC22300AjN, p000X.InterfaceC22250AiV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void start() throws PackageManager.NameNotFoundException, SecurityException {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A0M);
        if (this.A08 == null || this.A0A == null) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            this.A04 = mobileConfigUnsafeContext.AxI(36593417714796004L);
            if (this.A00 != -1) {
                throw AnonymousClass001.A0P("Did not receive permission from user to startInternal screen sharing");
            }
            if (this.A06 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Object systemService = this.A05.getSystemService("media_projection");
            if (systemService == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) systemService;
            MediaProjection mediaProjectionA01 = A01(this.A06, mediaProjectionManager, this, this.A00);
            this.A09 = mediaProjectionA01;
            if (mediaProjectionA01 == null && Build.VERSION.SDK_INT >= 29) {
                long jAxI = mobileConfigUnsafeContext.AxI(36593417716631015L);
                if (jAxI == 0) {
                    this.A01++;
                    this.A09 = A01(this.A06, mediaProjectionManager, this, this.A00);
                } else if (jAxI > 0) {
                    AnonymousClass001.A09().postDelayed(new ATX(mediaProjectionManager, fbUserSessionA04, this), jAxI);
                }
                if (this.A09 == null) {
                }
            } else {
                if (this.A09 == null) {
                    A05(fbUserSessionA04, this);
                    return;
                }
                A06(this);
            }
        }
        if (this.A09 == null || this.A0Q == null || this.A08 == null || this.A0A == null || this.A0T.get()) {
            return;
        }
        A02();
        ((InterfaceC22282Aj2) AbstractC165617oR.A0m(this.A0D, fbUserSessionA04, 66444)).BhB(this.A01);
        ((C4C8) C273418w.A0D(this.A0I)).Cht(this.A0R, this.A04);
    }

    @Override // p000X.InterfaceC22300AjN, p000X.InterfaceC22250AiV
    public void stop() {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A0M);
        A03(fbUserSessionA04);
        MediaProjection mediaProjection = this.A09;
        if (mediaProjection != null) {
            mediaProjection.stop();
        }
        this.A09 = null;
        C8J4 c8j4 = this.A0N;
        c8j4.DHC();
        c8j4.disable();
        C8Pz c8Pz = (C8Pz) ((InterfaceC22282Aj2) AbstractC165617oR.A0m(this.A0D, fbUserSessionA04, 66444));
        long jA01 = c8Pz.A01 != -1 ? C273418w.A01(c8Pz.A06) - c8Pz.A01 : -1L;
        C8Pz.A00(c8Pz).A02(c8Pz.A04, new AGG(jA01), "screen_sharing_mode_stop", "SCREEN_SHARING");
        C199409bR c199409bR = (C199409bR) C273418w.A0D(c8Pz.A08);
        String strA0e = c199409bR.A00;
        if (strA0e == null) {
            strA0e = C18O.A0e();
            c199409bR.A00 = strA0e;
        }
        Integer num = c8Pz.A02;
        String str = "disconnection";
        switch (num == null ? -1 : num.intValue()) {
            case 0:
                str = "exit_from_footer_button";
                break;
            case 1:
                str = "exit_from_self_view";
                break;
            case 2:
                str = "track_ended";
                break;
            case 3:
                str = "screen_sharing_take_over";
                break;
            case 4:
                str = "route_take_over";
                break;
            case 5:
                str = "disabled_by_moderator";
                break;
        }
        C8Pz.A01(c8Pz, "session_stop", null, strA0e, str, jA01);
        this.A0C = null;
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public /* synthetic */ void suggestTargetFps(FbUserSession fbUserSession, int i) {
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public /* synthetic */ int suggestVideoCaptureSettings(int i, int i2, int i3) {
        return 0;
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void suggestVideoResolution(int i, int i2) {
    }
}
