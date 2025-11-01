package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase;
import com.facebook.wearable.common.comms.rtc.hera.video.core.GlRectDrawer;
import com.facebook.wearable.common.comms.rtc.hera.video.core.GlTextureFrameBuffer;
import com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrameDrawer;
import com.facebook.wearable.common.comms.rtc.hera.video.core.YuvConverter;
import com.facebook.wearable.common.comms.rtc.hera.video.mixer.RawVideoMixer;
import com.facebook.wearable.common.comms.rtc.hera.video.util.RawVideoFrameDistributor;
import com.instagram.direct.modularsync.orchestrator.MDCoreResnapshotHandler;
import com.meta.foa.performancelogging.messagingready.FOAMessagingReadyLogger;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.ArrayList;
import java.util.TreeSet;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kcu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43310Kcu extends C0NU implements Function1 {

    /* renamed from: $t */
    public final int f2501$t = 1;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43310Kcu(RawVideoMixer rawVideoMixer, InterfaceC09350Kg interfaceC09350Kg) {
        super(1, interfaceC09350Kg);
        this.A05 = rawVideoMixer;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
        if (this.f2501$t == 0) {
            return new C43310Kcu((RawVideoMixer) this.A05, interfaceC09350Kg);
        }
        Integer num = (Integer) this.A02;
        return new C43310Kcu((InterfaceC60206UDl) this.A04, (MDCoreResnapshotHandler) this.A05, (FOAMessagingReadyLogger) this.A01, num, interfaceC09350Kg, (Function1) this.A03);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((C43310Kcu) create((InterfaceC09350Kg) obj)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0194  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        RawVideoMixer rawVideoMixer;
        C48M c48m;
        ArrayList arrayListA0u;
        int i;
        if (this.f2501$t != 0) {
            if (this.A00 != 0) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            C06E c06e = AbstractC41991JtM.A01;
            Integer num = (Integer) this.A02;
            AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
            AbstractC41991JtM.A02(num, "execute_resnapshot", awakeTimeSinceBootClock.now());
            AbstractC41991JtM.A02((Integer) this.A02, "resnapshot_store_data", awakeTimeSinceBootClock.now());
            AbstractC41991JtM.A02((Integer) this.A02, "resnapshot", awakeTimeSinceBootClock.now());
            Integer num2 = (Integer) this.A02;
            if (num2 != null) {
                AbstractC41991JtM.A01(num2, num2, "inbox_resnapshot_request_success");
            }
            InterfaceC44802L6g interfaceC44802L6gA00 = JGG.A00().A00((Integer) this.A02);
            if (interfaceC44802L6gA00 != null) {
                C39412Ioc c39412Ioc = (C39412Ioc) interfaceC44802L6gA00;
                C142236l4 c142236l4 = c39412Ioc.A03;
                C24750yX.A0G(c142236l4, 0);
                ((AbstractC56275RzR) c39412Ioc).A01.succeedForUserFlow(c142236l4, c39412Ioc, null);
                C39412Ioc.A00(c39412Ioc);
            }
            InterfaceC60206UDl interfaceC60206UDl = (InterfaceC60206UDl) this.A04;
            if (interfaceC60206UDl != null) {
                C56714SSx c56714SSx = (C56714SSx) interfaceC60206UDl;
                AbstractC56275RzR.A04(c56714SSx.A0A, "snapshot_store_inbox", c56714SSx);
            }
            FOAMessagingReadyLogger fOAMessagingReadyLogger = (FOAMessagingReadyLogger) this.A01;
            if (fOAMessagingReadyLogger != null) {
                fOAMessagingReadyLogger.onSnapshotStoreInboxSuccess();
            }
            C24750yX.A0I("MDCoreResnapshotHandler", "Inbox resnapshot succeeded");
            C18960nH.A0E("MDCoreResnapshotHandler", "Inbox resnapshot succeeded");
            Function1 function1 = (Function1) this.A03;
            Integer num3 = C0RG.A00;
            C24750yX.A0G(num3, 1);
            J2V j2v = new J2V();
            j2v.A00 = num3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            function1.invoke(j2v);
            return C0Es.A00;
        }
        C0AY c0ay = C0AY.A02;
        int i2 = this.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                rawVideoMixer = (RawVideoMixer) this.A05;
                c48m = rawVideoMixer.A03;
                this.A01 = c48m;
                this.A02 = rawVideoMixer;
                this.A00 = 1;
                if (c48m.Bej(this) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        rawVideoMixer = (RawVideoMixer) this.A04;
                        c48m = (C48M) this.A01;
                        C0AX.A01(obj);
                        rawVideoMixer.A05 = (HandlerThreadC51365Orl) obj;
                        return C0Es.A00;
                    }
                    rawVideoMixer = (RawVideoMixer) this.A02;
                    c48m = (C48M) this.A01;
                    C0AX.A01(obj);
                    this.A01 = c48m;
                    this.A02 = rawVideoMixer;
                    this.A03 = this;
                    this.A04 = rawVideoMixer;
                    this.A00 = 3;
                    C0PP c0ppA15 = AbstractC22357AkI.A15(this);
                    EglBase.Context context = rawVideoMixer.A01;
                    RawVideoFrameDistributor rawVideoFrameDistributor = rawVideoMixer.A02;
                    C22477AmH c22477AmH = new C22477AmH(41, rawVideoMixer, c0ppA15);
                    C24750yX.A0G(rawVideoFrameDistributor, 3);
                    HandlerThreadC51365Orl handlerThreadC51365Orl = new HandlerThreadC51365Orl("Hera.RawVideoMixer");
                    handlerThreadC51365Orl.A04 = "Hera.RawVideoMixer";
                    handlerThreadC51365Orl.A03 = rawVideoFrameDistributor;
                    handlerThreadC51365Orl.A08 = c22477AmH;
                    handlerThreadC51365Orl.A06 = new TreeSet(new C55008RWt());
                    EglBase eglBaseCreate = EglBase.CC.create(context, EglBase.CONFIG_PIXEL_BUFFER);
                    handlerThreadC51365Orl.A01 = eglBaseCreate;
                    GlRectDrawer glRectDrawer = new GlRectDrawer();
                    YuvConverter yuvConverter = new YuvConverter();
                    VideoFrameDrawer videoFrameDrawer = new VideoFrameDrawer();
                    C52654Pr2 c52654Pr2 = new C52654Pr2();
                    c52654Pr2.A04 = handlerThreadC51365Orl;
                    c52654Pr2.A00 = eglBaseCreate;
                    c52654Pr2.A01 = glRectDrawer;
                    c52654Pr2.A03 = yuvConverter;
                    c52654Pr2.A02 = videoFrameDrawer;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    handlerThreadC51365Orl.A02 = c52654Pr2;
                    arrayListA0u = AnonymousClass001.A0u(3);
                    i = 0;
                    do {
                        arrayListA0u.add(new GlTextureFrameBuffer(6408));
                        i++;
                    } while (i < 3);
                    handlerThreadC51365Orl.A05 = arrayListA0u;
                    handlerThreadC51365Orl.A07 = new LinkedBlockingQueue(arrayListA0u);
                    handlerThreadC51365Orl.A0B = 480;
                    handlerThreadC51365Orl.A09 = 480;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    handlerThreadC51365Orl.start();
                    obj = c0ppA15.A00();
                    if (obj == c0ay) {
                        return c0ay;
                    }
                    rawVideoMixer.A05 = (HandlerThreadC51365Orl) obj;
                    return C0Es.A00;
                }
                rawVideoMixer = (RawVideoMixer) this.A02;
                c48m = (C48M) this.A01;
                C0AX.A01(obj);
            }
            if (rawVideoMixer.A05 != null) {
                WarpLog.Companion.m478d("Hera.RawVideoMixer", "Already started.");
                return C0Es.A00;
            }
            RawVideoFrameDistributor rawVideoFrameDistributor2 = rawVideoMixer.A02;
            this.A01 = c48m;
            this.A02 = rawVideoMixer;
            this.A00 = 2;
            if (rawVideoFrameDistributor2.start(this) == c0ay) {
                return c0ay;
            }
            this.A01 = c48m;
            this.A02 = rawVideoMixer;
            this.A03 = this;
            this.A04 = rawVideoMixer;
            this.A00 = 3;
            C0PP c0ppA152 = AbstractC22357AkI.A15(this);
            EglBase.Context context2 = rawVideoMixer.A01;
            RawVideoFrameDistributor rawVideoFrameDistributor3 = rawVideoMixer.A02;
            C22477AmH c22477AmH2 = new C22477AmH(41, rawVideoMixer, c0ppA152);
            C24750yX.A0G(rawVideoFrameDistributor3, 3);
            HandlerThreadC51365Orl handlerThreadC51365Orl2 = new HandlerThreadC51365Orl("Hera.RawVideoMixer");
            handlerThreadC51365Orl2.A04 = "Hera.RawVideoMixer";
            handlerThreadC51365Orl2.A03 = rawVideoFrameDistributor3;
            handlerThreadC51365Orl2.A08 = c22477AmH2;
            handlerThreadC51365Orl2.A06 = new TreeSet(new C55008RWt());
            EglBase eglBaseCreate2 = EglBase.CC.create(context2, EglBase.CONFIG_PIXEL_BUFFER);
            handlerThreadC51365Orl2.A01 = eglBaseCreate2;
            GlRectDrawer glRectDrawer2 = new GlRectDrawer();
            YuvConverter yuvConverter2 = new YuvConverter();
            VideoFrameDrawer videoFrameDrawer2 = new VideoFrameDrawer();
            C52654Pr2 c52654Pr22 = new C52654Pr2();
            c52654Pr22.A04 = handlerThreadC51365Orl2;
            c52654Pr22.A00 = eglBaseCreate2;
            c52654Pr22.A01 = glRectDrawer2;
            c52654Pr22.A03 = yuvConverter2;
            c52654Pr22.A02 = videoFrameDrawer2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            handlerThreadC51365Orl2.A02 = c52654Pr22;
            arrayListA0u = AnonymousClass001.A0u(3);
            i = 0;
            do {
                arrayListA0u.add(new GlTextureFrameBuffer(6408));
                i++;
            } while (i < 3);
            handlerThreadC51365Orl2.A05 = arrayListA0u;
            handlerThreadC51365Orl2.A07 = new LinkedBlockingQueue(arrayListA0u);
            handlerThreadC51365Orl2.A0B = 480;
            handlerThreadC51365Orl2.A09 = 480;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            handlerThreadC51365Orl2.start();
            obj = c0ppA152.A00();
            if (obj == c0ay) {
            }
            rawVideoMixer.A05 = (HandlerThreadC51365Orl) obj;
            return C0Es.A00;
        } finally {
            c48m.DGa(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43310Kcu(InterfaceC60206UDl interfaceC60206UDl, MDCoreResnapshotHandler mDCoreResnapshotHandler, FOAMessagingReadyLogger fOAMessagingReadyLogger, Integer num, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        super(1, interfaceC09350Kg);
        this.A02 = num;
        this.A04 = interfaceC60206UDl;
        this.A01 = fOAMessagingReadyLogger;
        this.A05 = mDCoreResnapshotHandler;
        this.A03 = function1;
    }
}
