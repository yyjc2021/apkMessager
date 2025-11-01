package com.facebook.wearable.common.comms.rtc.hera.video.util;

import com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer;
import com.facebook.wearable.common.comms.rtc.hera.video.core.GlRectDrawer;
import com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils;
import com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC16950jO;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC41821JoE;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C09H;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0WC;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22449Alp;
import p000X.C22461Am1;
import p000X.C22608AoS;
import p000X.C22611AoV;
import p000X.C24750yX;
import p000X.C36563HYq;
import p000X.C43307Kcp;
import p000X.C51215On6;
import p000X.C52407Pmn;
import p000X.HT6;
import p000X.InterfaceC09350Kg;
import p000X.KTJ;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class RawVideoFrameDistributor implements IRawVideoSource {
    public IRawVideoSource.SurfaceOutput A00;
    public Function2 A01;
    public Function0 A02;
    public final EglBase.Context A03;
    public final Object A04;
    public final Map A05;
    public final Map A06;
    public final Set A07;
    public final C0WC A08;
    public final int[] A09;
    public final C51215On6 A0A;

    public RawVideoFrameDistributor(EglBase.Context context, Function0 function0, boolean z) {
        this.A03 = context;
        this.A02 = function0;
        this.A04 = AnonymousClass001.A0S();
        this.A06 = C18N.A10();
        this.A07 = AbstractC165607oQ.A1B();
        this.A09 = z ? EglBase.CONFIG_RECORDABLE : EglBase.CONFIG_PLAIN;
        this.A08 = AbstractC22352AkD.A10(C18N.A0g());
        this.A05 = C18N.A10();
        C51215On6 c51215On6 = new C51215On6(new C22611AoV(this, 5));
        c51215On6.setOnSinkParamsChanged(new HT6(this, 32));
        this.A0A = c51215On6;
    }

    private final void A00(IRawVideoSource.FrameOutput frameOutput) {
        synchronized (this.A04) {
            this.A05.remove(frameOutput);
            A02(this);
            this.A07.remove(frameOutput);
        }
    }

    private final void A01(IRawVideoSource.SurfaceOutput surfaceOutput) {
        EglRenderer eglRenderer;
        surfaceOutput.onOutputParams = null;
        synchronized (this.A04) {
            this.A05.remove(surfaceOutput);
            A02(this);
            eglRenderer = (EglRenderer) this.A06.remove(surfaceOutput);
        }
        if (eglRenderer != null) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            eglRenderer.releaseEglSurface(new KTJ(countDownLatch));
            surfaceOutput.onBitmapFrameListenerAdded = null;
            ThreadUtils.awaitUninterruptibly(countDownLatch);
            eglRenderer.release();
        }
    }

    public static final void A02(RawVideoFrameDistributor rawVideoFrameDistributor) {
        Function2 function2;
        C09H c09hA1O = AbstractC16950jO.A1O();
        Map map = rawVideoFrameDistributor.A05;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            Object obj = AbstractC22353AkE.A12(itA0u).second;
            if (obj != null) {
                c09hA1O.add(obj);
            }
        }
        C09H c09hA1P = AbstractC16950jO.A1P(c09hA1O);
        Iterator itA0u2 = C18O.A0u(map);
        Number number = null;
        while (itA0u2.hasNext()) {
            C03R c03rA12 = AbstractC22353AkE.A12(itA0u2);
            if (number == null || number.intValue() < C18P.A03((Number) c03rA12.first)) {
                number = (Number) c03rA12.first;
            }
        }
        synchronized (rawVideoFrameDistributor.A04) {
            function2 = rawVideoFrameDistributor.A01;
        }
        if (function2 != null) {
            function2.invoke(number, c09hA1P);
        }
    }

    public final void A03(VideoFrame videoFrame) {
        if (!AnonymousClass001.A1U(this.A08.getValue())) {
            WarpLog.Companion.m486w("Warp.RawVideoFrameDistributor", "onFrame: source is not active", (Throwable) null);
            return;
        }
        synchronized (this.A04) {
            Iterator itA12 = AnonymousClass001.A12(this.A06);
            while (itA12.hasNext()) {
                ((EglRenderer) C18P.A0g(itA12)).onFrame(videoFrame);
            }
            Iterator it = this.A07.iterator();
            while (it.hasNext()) {
                Function1 function1 = ((IRawVideoSource.FrameOutput) it.next()).onFrame;
                C52407Pmn c52407Pmn = new C52407Pmn();
                c52407Pmn.A00 = videoFrame;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(c52407Pmn);
            }
            Function0 function0 = this.A02;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void addOutput(IRawVideoSource.Output output) {
        C24750yX.A0G(output, 0);
        WarpLog.Companion.m478d("Warp.RawVideoFrameDistributor", "addOutput()");
        if (!(output instanceof IRawVideoSource.SurfaceOutput)) {
            if (output instanceof IRawVideoSource.FrameOutput) {
                synchronized (this.A04) {
                    this.A07.add(output);
                }
                output.onOutputParams = new C22449Alp(49, output, this);
                return;
            }
            return;
        }
        IRawVideoSource.SurfaceOutput surfaceOutput = (IRawVideoSource.SurfaceOutput) output;
        synchronized (this.A04) {
            Map map = this.A06;
            if (!map.containsKey(surfaceOutput)) {
                EglRenderer eglRenderer = new EglRenderer(AbstractC10760Rg.A0R("VDist-", ' ', surfaceOutput.hashCode()));
                eglRenderer.init(this.A03, this.A09, new GlRectDrawer());
                eglRenderer.createEglSurface(surfaceOutput.surface);
                surfaceOutput.onBitmapFrameListenerAdded = new C22461Am1(eglRenderer, 24);
                map.put(surfaceOutput, eglRenderer);
                surfaceOutput.onOutputParams = new C22608AoS(33, eglRenderer, this, surfaceOutput);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object release(InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        RawVideoFrameDistributor rawVideoFrameDistributor;
        C0Es c0Es;
        if (C43307Kcp.A01(2, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 2);
            }
        }
        Object obj = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c43307Kcp.A01 = this;
            c43307Kcp.A00 = 1;
            if (stop(c43307Kcp) == c0ay) {
                return c0ay;
            }
            rawVideoFrameDistributor = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            rawVideoFrameDistributor = (RawVideoFrameDistributor) c43307Kcp.A01;
            C0AX.A01(obj);
        }
        synchronized (rawVideoFrameDistributor.A04) {
            Iterator it = AbstractC12100Xa.A0x(rawVideoFrameDistributor.A06.keySet()).iterator();
            while (it.hasNext()) {
                rawVideoFrameDistributor.A01((IRawVideoSource.SurfaceOutput) it.next());
            }
            Iterator it2 = AbstractC12100Xa.A0x(rawVideoFrameDistributor.A07).iterator();
            while (it2.hasNext()) {
                rawVideoFrameDistributor.A00((IRawVideoSource.FrameOutput) it2.next());
            }
            rawVideoFrameDistributor.A02 = null;
            c0Es = C0Es.A00;
        }
        return c0Es;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void releaseBlocking() {
        C36563HYq.A01(this, 6);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void removeOutput(IRawVideoSource.Output output) {
        C24750yX.A0G(output, 0);
        WarpLog.Companion.m478d("Warp.RawVideoFrameDistributor", "removeOutput()");
        if (output instanceof IRawVideoSource.SurfaceOutput) {
            A01((IRawVideoSource.SurfaceOutput) output);
        } else if (output instanceof IRawVideoSource.FrameOutput) {
            A00((IRawVideoSource.FrameOutput) output);
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public Object start(InterfaceC09350Kg interfaceC09350Kg) {
        WarpLog.Companion.m478d("Warp.RawVideoFrameDistributor", "start()");
        Object objEmit = this.A08.emit(AnonymousClass001.A0K(), interfaceC09350Kg);
        return objEmit != C0AY.A02 ? C0Es.A00 : objEmit;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void startBlocking() {
        C36563HYq.A01(this, 7);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public Object stop(InterfaceC09350Kg interfaceC09350Kg) {
        WarpLog.Companion.m478d("Warp.RawVideoFrameDistributor", "stop()");
        Object objEmit = this.A08.emit(C18N.A0g(), interfaceC09350Kg);
        return objEmit != C0AY.A02 ? C0Es.A00 : objEmit;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void stopBlocking() {
        AbstractC41821JoE.stopBlocking(this);
    }

    public RawVideoFrameDistributor() {
        this(null, null, true);
    }
}
