package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.media.AudioManager;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.messenger.neue.MainActivity;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRsysDelegate;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdk;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.p104rp.platform.metaai.rsys.pregeneratesdp.PregenerateSdpWrapper;
import com.facebook.p104rp.platform.p105ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import com.facebook.rendercore.text.RCTextView;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callintent.gen.CallIntent;
import com.facebook.rsys.callintent.gen.CallIntentFactory;
import com.facebook.rsys.callintent.gen.CallIntentFactoryListener;
import com.facebook.rsys.devicestats.gen.BatteryStatsReader;
import com.facebook.rsys.execution.gen.Task;
import com.facebook.rsys.execution.gen.TaskExecutor;
import com.facebook.rsys.overlayconfigmanager.OverlayConfigManagerHolder;
import com.facebook.rsys.roomtypecalling.gen.CallingAppContextUtils;
import com.facebook.rsys.sdk.RsysSdkImpl;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8zL */
/* loaded from: classes5.dex */
public final class C191228zL extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f596$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C191228zL(Object obj, int i) {
        super(0);
        this.f596$t = i;
        this.A00 = obj;
    }

    public static C03b A00(Object obj, int i) {
        return AnonymousClass016.A01(new C191228zL(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x01a7 A[RETURN] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Function0 function0;
        switch (this.f596$t) {
            case 0:
                return new C22713AqE(this.A00, 10);
            case 1:
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Could not find the extension ");
                return AnonymousClass001.A0b(this.A00, sbA0k);
            case 2:
                C7n7 c7n7 = (C7n7) this.A00;
                c7n7.AsU().C8z(c7n7);
                return C0Es.A00;
            case 3:
                C37320HnQ c37320HnQ = (C37320HnQ) this.A00;
                c37320HnQ.A04 = null;
                c37320HnQ.A03 = null;
                c37320HnQ.A00.setEmpty();
                InterfaceC164557mN interfaceC164557mNA01 = C1075053c.A01();
                Object drawable = c37320HnQ.getDrawable();
                C24750yX.A0K(drawable, AbstractC22351AkC.A00(4));
                interfaceC164557mNA01.Cmq((C7n7) drawable);
                return C0Es.A00;
            case 4:
                return C29Z.A00(this.A00.getClass());
            case 5:
                ((RCTextView) this.A00).A08();
                return C0Es.A00;
            case 6:
                Context contextA00 = FbInjector.A00();
                C24750yX.A0F(contextA00);
                return AbstractC203719ls.A00(contextA00, null, ((MessengerMetaAiRealTimeSessionController) this.A00).A08, null, new AG1(), (C174248Br) C273318u.A05(contextA00, 66370), C0RG.A00, null, AbstractC42501to.A00);
            case 7:
                MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController = (MessengerMetaAiRealTimeSessionController) this.A00;
                return new TFD(messengerMetaAiRealTimeSessionController.A08.A02() ? (C201509hJ) messengerMetaAiRealTimeSessionController.A0A.getValue() : null, (ExecutorService) C18N.A0q(messengerMetaAiRealTimeSessionController.A0D));
            case 8:
                InterfaceC873644t interfaceC873644t = (InterfaceC873644t) C272118f.A01(68522);
                MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController2 = (MessengerMetaAiRealTimeSessionController) this.A00;
                C273418w.A0G(messengerMetaAiRealTimeSessionController2.A04);
                return new C191168zF(interfaceC873644t, AbstractC10760Rg.A0Z("file://", C101714ov.A00(messengerMetaAiRealTimeSessionController2.A00).getPath()));
            case 9:
                MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController3 = (MessengerMetaAiRealTimeSessionController) this.A00;
                return new MessengerMetaAiRsysDelegate(C18N.A0D(), messengerMetaAiRealTimeSessionController3.A00, (C201509hJ) messengerMetaAiRealTimeSessionController3.A0A.getValue());
            case 10:
                MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController4 = (MessengerMetaAiRealTimeSessionController) this.A00;
                return new MetaAiRsysSdk((MessengerMetaAiRsysDelegate) messengerMetaAiRealTimeSessionController4.A0E.getValue(), (BatteryStatsReader) C273418w.A0D(messengerMetaAiRealTimeSessionController4.A02), ((FbUserSessionImpl) messengerMetaAiRealTimeSessionController4.A00).A02, AbstractC43031uk.A02(C0RG.A0N));
            case 11:
                Intent intent = new Intent(FbInjector.A00(), (Class<?>) MainActivity.class);
                intent.putExtra(AbstractC76793hO.A00(117), true);
                Context contextA0D = C18N.A0D();
                MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController5 = (MessengerMetaAiRealTimeSessionController) this.A00;
                FbUserSession fbUserSession = messengerMetaAiRealTimeSessionController5.A00;
                C24750yX.A0G(fbUserSession, 0);
                C83953vD c83953vD = new C83953vD(C273418w.A06(messengerMetaAiRealTimeSessionController5.A03), "SecurePendingIntent");
                C50202Iy c50202Iy = C50202Iy.A01;
                C24750yX.A0C(c50202Iy);
                AGO ago = new AGO(contextA0D, intent, c83953vD, fbUserSession, c50202Iy.A00(C2J0.A0B), AbstractC165617oR.A0D(messengerMetaAiRealTimeSessionController5.A05).A04(EnumC34131dQ.A42), AbstractC165617oR.A0D(messengerMetaAiRealTimeSessionController5.A05).A04(EnumC34131dQ.A5Z), AbstractC165617oR.A0D(messengerMetaAiRealTimeSessionController5.A05).A04(EnumC34131dQ.A55), AbstractC165617oR.A0D(messengerMetaAiRealTimeSessionController5.A05).A04(EnumC34131dQ.A57));
                return new C185578o2(C18N.A0D(), ago, ago.A00(), fbUserSession, 496);
            case 12:
                return this.A00;
            case 13:
                return new C27258CrW(C18N.A0D(), new C27472Cvg((D9q) this.A00));
            case 14:
                return new D3W(C18N.A0D(), ((D9q) this.A00).A05, AbstractC12100Xa.A0x(C18O.A0w(C18O.A0k(C1CO.A08(), 36888615114573609L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)));
            case 15:
                PregenerateSdpWrapper pregenerateSdpWrapper = (PregenerateSdpWrapper) this.A00;
                C24750yX.A0K(pregenerateSdpWrapper, "null cannot be cast to non-null type com.facebook.rp.platform.metaai.rsys.pregeneratesdp.PregenerateSdpWrapper");
                return pregenerateSdpWrapper.A00;
            case 16:
                CallContext callContextCreateCallContext = CallingAppContextUtils.CProxy.createCallContext(((MetaAiRsysSdk) this.A00).A04, null, null, 0, null, null, null, null, null, null, null, null, true, null, null);
                C24750yX.A0C(callContextCreateCallContext);
                return callContextCreateCallContext;
            case 17:
                return new C29976E3r(this.A00, 48);
            case 18:
                return ((D3V) ((MetaAiRsysSdkRealTimeSession) this.A00).A0E.getValue()).A06;
            case 19:
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A00;
                return new D3V(metaAiRsysSdkRealTimeSession.A08, metaAiRsysSdkRealTimeSession.A09);
            case 20:
                return ((MetaAiRsysSdkRealTimeSession) this.A00).A05.A05;
            case 21:
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = (MetaAiRsysSdkRealTimeSession) this.A00;
                String str = metaAiRsysSdkRealTimeSession2.A09;
                C4D0 c4d0 = metaAiRsysSdkRealTimeSession2.A0K;
                CUs cUs = metaAiRsysSdkRealTimeSession2.A01;
                return new C27372Ctf(str, c4d0, !cUs.A03, !cUs.A01);
            case 22:
                return new C27333Csr(((MetaAiRsysSdkRealTimeSession) this.A00).A09);
            case 23:
                function0 = ((C8PU) this.A00).A08;
                return function0.invoke();
            case 24:
                Object systemService = ((C27350CtC) this.A00).A02.getSystemService("audio");
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                return systemService;
            case 25:
                return AbstractC42831uN.A02(((C26162CUt) this.A00).A04);
            case 26:
                C26162CUt c26162CUt = (C26162CUt) this.A00;
                return new C27350CtC(c26162CUt.A00, (C4D0) c26162CUt.A02.getValue());
            case 27:
                return Boolean.valueOf(AbstractC79973nY.A04.remove(this.A00));
            case 28:
                return ((FbUserSessionImpl) ((FbUserSession) ((C80113nm) this.A00).A00())).A02;
            case 29:
                VideoRenderSurface videoRenderSurfaceCreateRenderSurface = ((SurfaceViewVideoViewController) this.A00).A04.createRenderSurface();
                C24750yX.A0C(videoRenderSurfaceCreateRenderSurface);
                return videoRenderSurfaceCreateRenderSurface;
            case 30:
                function0 = ((C90Y) this.A00).A00.A04;
                if (function0 == null) {
                    return null;
                }
                return function0.invoke();
            case 31:
                RsysSdkImpl rsysSdkImpl = (RsysSdkImpl) this.A00;
                AbstractC12320Yq.A01("RsysSdkImpl::initCallIntentFactory");
                try {
                    CallIntentFactory callIntentFactoryCreateInstance = CallIntentFactory.CProxy.createInstance((TaskExecutor) rsysSdkImpl.A0D.getValue(), (CallIntentFactoryListener) rsysSdkImpl.A0C.getValue(), null);
                    C24750yX.A0C(callIntentFactoryCreateInstance);
                    return callIntentFactoryCreateInstance;
                } finally {
                    AbstractC12330Yr.A00();
                }
            case 32:
                final RsysSdkImpl rsysSdkImpl2 = (RsysSdkImpl) this.A00;
                return new CallIntentFactoryListener() { // from class: X.90t
                    @Override // com.facebook.rsys.callintent.gen.CallIntentFactoryListener
                    public void onCallIntentDismissed(CallIntent callIntent) {
                    }

                    @Override // com.facebook.rsys.callintent.gen.CallIntentFactoryListener
                    public void onIncomingCallIntent(final CallIntent callIntent) {
                        C24750yX.A0G(callIntent, 0);
                        final RsysSdkImpl rsysSdkImpl3 = rsysSdkImpl2;
                        if (!rsysSdkImpl3.A0G) {
                            rsysSdkImpl3.A05.execute(new Task() { // from class: X.9U9
                                @Override // com.facebook.rsys.execution.gen.Task
                                public void run() {
                                    CopyOnWriteArraySet copyOnWriteArraySet = rsysSdkImpl3.A09;
                                    CallIntent callIntent2 = callIntent;
                                    Iterator it = copyOnWriteArraySet.iterator();
                                    while (it.hasNext()) {
                                        ((C1915790w) it.next()).A00(callIntent2);
                                    }
                                }
                            }, 0L);
                        } else {
                            if (!((TaskExecutor) rsysSdkImpl3.A0D.getValue()).isCurrent()) {
                                throw AnonymousClass001.A0P("CallIntentFactory invoked onIncomingCallIntent on non-signaling thread");
                            }
                            Iterator it = rsysSdkImpl3.A09.iterator();
                            while (it.hasNext()) {
                                ((C1915790w) it.next()).A00(callIntent);
                            }
                        }
                    }

                    @Override // com.facebook.rsys.callintent.gen.CallIntentFactoryListener
                    public void onIncomingCollision(CallIntent callIntent) {
                    }

                    @Override // com.facebook.rsys.callintent.gen.CallIntentFactoryListener
                    public void onMessageError(int i, McfReference mcfReference, String str2) {
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                int[] iArr = new C177288Ry().A00;
                iArr[172] = 2;
                iArr[197] = 2;
                iArr[648] = 1;
                if (((AnonymousClass910) this.A00).A01 != null) {
                    iArr[503] = 2;
                    iArr[799] = 2;
                }
                return Arrays.copyOf(iArr, 5549);
            case 34:
                function0 = ((C1915990y) this.A00).A00;
                if (function0 == null) {
                }
                return function0.invoke();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                function0 = ((C1915990y) this.A00).A06;
                return function0.invoke();
            case 36:
                function0 = ((C1915990y) this.A00).A07;
                return function0.invoke();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                function0 = ((C1915990y) this.A00).A08;
                return function0.invoke();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C1915990y c1915990y = (C1915990y) this.A00;
                ArrayList arrayList = new ArrayList(3);
                arrayList.add(new AnonymousClass910(c1915990y.A00));
                OverlayConfigLayerInterface overlayConfigLayerInterface = c1915990y.A03;
                if (overlayConfigLayerInterface != null) {
                    arrayList.add(overlayConfigLayerInterface);
                }
                arrayList.add(c1915990y.A02);
                return new OverlayConfigManagerHolder(arrayList);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                function0 = ((C1915990y) this.A00).A09;
                return function0.invoke();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                function0 = ((C1915990y) this.A00).A0A;
                return function0.invoke();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                final AnonymousClass924 anonymousClass924 = (AnonymousClass924) this.A00;
                return new AudioManager.AudioRecordingCallback() { // from class: X.92E
                    @Override // android.media.AudioManager.AudioRecordingCallback
                    public void onRecordingConfigChanged(List list) {
                        super.onRecordingConfigChanged(list);
                        AnonymousClass924.A00(anonymousClass924);
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((C176398Lm) this.A00).A0A("failed to set player source");
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C9AM c9am = (C9AM) this.A00;
                c9am.A0B(0, c9am.A0J.size(), C9YI.A05);
                return C0Es.A00;
            case 44:
                return C18P.A0b(C1CO.A08(), 36323509085425940L);
            case 45:
                return C18P.A0b(C1CO.A08(), 36323509085032719L);
            case 46:
                return AbstractC165617oR.A0l((Fragment) this.A00, 66204);
            case 47:
                Drawable drawable2 = (Drawable) ((C39003Ieb) this.A00).A06.getValue();
                C24750yX.A0G(drawable2, 0);
                return new C5M2(drawable2);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
                shapeDrawable.getPaint().setColor(AbstractC165627oS.A0o(((C39003Ieb) this.A00).A02).B7V());
                shapeDrawable.setIntrinsicWidth(600);
                shapeDrawable.setIntrinsicHeight(800);
                shapeDrawable.setBounds(0, 0, shapeDrawable.getIntrinsicWidth(), shapeDrawable.getIntrinsicHeight());
                return shapeDrawable;
            default:
                return AbstractC175878It.A01((View) this.A00, AbstractC36434HSp.A00(219));
        }
    }
}
