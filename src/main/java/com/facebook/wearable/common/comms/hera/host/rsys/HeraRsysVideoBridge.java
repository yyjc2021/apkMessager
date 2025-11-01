package com.facebook.wearable.common.comms.hera.host.rsys;

import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraVideoBridge;
import com.facebook.wearable.common.comms.rtc.hera.util.Log;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase14Impl;
import com.facebook.wearable.common.comms.rtc.hera.video.core.YuvConverter;
import com.facebook.wearable.common.comms.rtc.hera.video.mixer.RawVideoMixer;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import org.webrtc.VideoFrame;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC51210Oml;
import p000X.AbstractC51862P6v;
import p000X.AbstractC53246Q8x;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0M7;
import p000X.C0RG;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.C42911uX;
import p000X.C43309Kct;
import p000X.C48M;
import p000X.C52407Pmn;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC55550RkJ;
import p000X.InterfaceC55554RkN;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class HeraRsysVideoBridge implements IHeraVideoBridge {
    public final EglBase eglBase;
    public AbstractC51862P6v forwardFrameInput;
    public final C48M forwardFrameInputMutex;
    public InterfaceC55550RkJ forwardFrameSink;
    public AbstractC51862P6v peerFrameInput;
    public final C48M peerFrameInputMutex;
    public InterfaceC55550RkJ peerFrameSink;
    public final InterfaceC55554RkN peerVideoProxy;
    public final Object sharedEglContext;
    public final C0K4 yuvConverter$delegate;

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.host.rsys.HeraRsysVideoBridge", m489f = "HeraRsysVideoBridge.kt", i = {0, 0}, m490l = {123}, m491m = "deinitForwardVideoProxy", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    /* renamed from: com.facebook.wearable.common.comms.hera.host.rsys.HeraRsysVideoBridge$deinitForwardVideoProxy$1 */
    public final class C02821 extends C0M7 {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C02821(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HeraRsysVideoBridge.this.deinitForwardVideoProxy(this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.host.rsys.HeraRsysVideoBridge", m489f = "HeraRsysVideoBridge.kt", i = {0, 0}, m490l = {123}, m491m = "deinitPeerVideoProxy", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    /* renamed from: com.facebook.wearable.common.comms.hera.host.rsys.HeraRsysVideoBridge$deinitPeerVideoProxy$1 */
    public final class C02831 extends C0M7 {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C02831(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HeraRsysVideoBridge.this.deinitPeerVideoProxy(this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.host.rsys.HeraRsysVideoBridge", m489f = "HeraRsysVideoBridge.kt", i = {0, 0, 0, 1, 1, 1}, m490l = {123, 70}, m491m = "maybeInitForwardVideoProxy", n = {"this", "newForwardVideoSink", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "videoSink"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    /* renamed from: com.facebook.wearable.common.comms.hera.host.rsys.HeraRsysVideoBridge$maybeInitForwardVideoProxy$1 */
    public final class C02841 extends C0M7 {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public C02841(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HeraRsysVideoBridge.this.maybeInitForwardVideoProxy(null, this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.host.rsys.HeraRsysVideoBridge", m489f = "HeraRsysVideoBridge.kt", i = {0, 0, 0, 1, 1, 1}, m490l = {123, 94}, m491m = "maybeInitPeerVideoProxy", n = {"this", "videoSink", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "videoSink"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    /* renamed from: com.facebook.wearable.common.comms.hera.host.rsys.HeraRsysVideoBridge$maybeInitPeerVideoProxy$1 */
    public final class C02851 extends C0M7 {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public C02851(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HeraRsysVideoBridge.this.maybeInitPeerVideoProxy(null, this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.host.rsys.HeraRsysVideoBridge", m489f = "HeraRsysVideoBridge.kt", i = {0, 1}, m490l = {110, 111}, m491m = "release", n = {"this", "this"}, s = {"L$0", "L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.host.rsys.HeraRsysVideoBridge$release$1 */
    public final class C02861 extends C0M7 {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C02861(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HeraRsysVideoBridge.this.release(this);
        }
    }

    public HeraRsysVideoBridge(InterfaceC55554RkN interfaceC55554RkN) {
        C24750yX.A0G(interfaceC55554RkN, 1);
        this.peerVideoProxy = interfaceC55554RkN;
        int[] iArr = EglBase.CONFIG_PIXEL_BUFFER;
        EglBase.CC cc = EglBase.CC.$redex_init_class;
        EglBase14Impl eglBase14Impl = new EglBase14Impl(null, iArr);
        this.eglBase = eglBase14Impl;
        this.sharedEglContext = eglBase14Impl.getEglBaseContext();
        this.peerFrameInputMutex = new C42911uX();
        this.forwardFrameInputMutex = new C42911uX();
        this.yuvConverter$delegate = AnonymousClass016.A00(C0RG.A0C, HeraRsysVideoBridge$yuvConverter$2.INSTANCE);
        ((AbstractC51210Oml) interfaceC55554RkN).A00 = new C02811();
    }

    private final YuvConverter getYuvConverter() {
        return (YuvConverter) this.yuvConverter$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraVideoBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object deinitForwardVideoProxy(InterfaceC09350Kg interfaceC09350Kg) {
        C02821 c02821;
        C48M c48m;
        HeraRsysVideoBridge heraRsysVideoBridge;
        if (interfaceC09350Kg instanceof C02821) {
            c02821 = (C02821) interfaceC09350Kg;
            int i = c02821.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02821.label = i - Integer.MIN_VALUE;
            } else {
                c02821 = new C02821(interfaceC09350Kg);
            }
        }
        Object obj = c02821.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c02821.label;
        if (i2 == 0) {
            AbstractC50863Ofy.A1N(obj);
            c48m = this.forwardFrameInputMutex;
            c02821.L$0 = this;
            c02821.L$1 = c48m;
            c02821.label = 1;
            if (c48m.Bej(c02821) == c0ay) {
                return c0ay;
            }
            heraRsysVideoBridge = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c48m = (C48M) c02821.L$1;
            heraRsysVideoBridge = (HeraRsysVideoBridge) c02821.L$0;
            C0AX.A01(obj);
        }
        try {
            AbstractC51862P6v abstractC51862P6v = heraRsysVideoBridge.forwardFrameInput;
            if (abstractC51862P6v != null) {
                abstractC51862P6v.release();
            }
            heraRsysVideoBridge.forwardFrameInput = null;
            heraRsysVideoBridge.forwardFrameSink = null;
            return C0Es.A00;
        } finally {
            c48m.DGa(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraVideoBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object deinitPeerVideoProxy(InterfaceC09350Kg interfaceC09350Kg) {
        C02831 c02831;
        C48M c48m;
        HeraRsysVideoBridge heraRsysVideoBridge;
        if (interfaceC09350Kg instanceof C02831) {
            c02831 = (C02831) interfaceC09350Kg;
            int i = c02831.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02831.label = i - Integer.MIN_VALUE;
            } else {
                c02831 = new C02831(interfaceC09350Kg);
            }
        }
        Object obj = c02831.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c02831.label;
        if (i2 == 0) {
            AbstractC50863Ofy.A1N(obj);
            c48m = this.peerFrameInputMutex;
            c02831.L$0 = this;
            c02831.L$1 = c48m;
            c02831.label = 1;
            if (c48m.Bej(c02831) == c0ay) {
                return c0ay;
            }
            heraRsysVideoBridge = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c48m = (C48M) c02831.L$1;
            heraRsysVideoBridge = (HeraRsysVideoBridge) c02831.L$0;
            C0AX.A01(obj);
        }
        try {
            AbstractC51862P6v abstractC51862P6v = heraRsysVideoBridge.peerFrameInput;
            if (abstractC51862P6v != null) {
                abstractC51862P6v.release();
            }
            heraRsysVideoBridge.peerFrameInput = null;
            heraRsysVideoBridge.peerFrameSink = null;
            return C0Es.A00;
        } finally {
            c48m.DGa(null);
        }
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraVideoBridge
    public void forwardVideoFrame(Object obj) {
        C24750yX.A0G(obj, 0);
        if (this.forwardFrameInputMutex.DG7()) {
            AbstractC51862P6v abstractC51862P6v = this.forwardFrameInput;
            if (abstractC51862P6v != null) {
                RSVideoFrame rSVideoFrame = (RSVideoFrame) obj;
                VideoFrame.I420Buffer i420 = rSVideoFrame.getVideoFrame().buffer.toI420();
                if (i420 != null) {
                    com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame videoFrameA00 = AbstractC53246Q8x.A00(getYuvConverter(), new VideoFrame(i420, rSVideoFrame.getVideoFrame().rotation, rSVideoFrame.getVideoFrame().timestampNs));
                    C24750yX.A0G(videoFrameA00, 1);
                    C52407Pmn c52407Pmn = new C52407Pmn();
                    c52407Pmn.A00 = videoFrameA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    abstractC51862P6v.A01(c52407Pmn);
                    i420.release();
                    videoFrameA00.release();
                }
            }
            this.forwardFrameInputMutex.DGa(null);
        }
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraVideoBridge
    public Object getSharedEglContext() {
        return this.sharedEglContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraVideoBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object maybeInitForwardVideoProxy(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C02841 c02841;
        C48M c48m;
        HeraRsysVideoBridge heraRsysVideoBridge;
        InterfaceC55550RkJ interfaceC55550RkJ;
        AbstractC51862P6v abstractC51862P6v;
        if (interfaceC09350Kg instanceof C02841) {
            c02841 = (C02841) interfaceC09350Kg;
            int i = c02841.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02841.label = i - Integer.MIN_VALUE;
            } else {
                c02841 = new C02841(interfaceC09350Kg);
            }
        }
        Object objA00 = c02841.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c02841.label;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                c48m = this.forwardFrameInputMutex;
                c02841.L$0 = this;
                c02841.L$1 = obj;
                c02841.L$2 = c48m;
                c02841.label = 1;
                if (c48m.Bej(c02841) == c0ay) {
                    return c0ay;
                }
                heraRsysVideoBridge = this;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    interfaceC55550RkJ = (InterfaceC55550RkJ) c02841.L$2;
                    c48m = (C48M) c02841.L$1;
                    heraRsysVideoBridge = (HeraRsysVideoBridge) c02841.L$0;
                    try {
                        C0AX.A01(objA00);
                        AbstractC51862P6v abstractC51862P6v2 = (AbstractC51862P6v) objA00;
                        abstractC51862P6v2.A00(true);
                        heraRsysVideoBridge.forwardFrameInput = abstractC51862P6v2;
                        heraRsysVideoBridge.forwardFrameSink = interfaceC55550RkJ;
                        C0Es c0Es = C0Es.A00;
                        c48m.DGa(null);
                        return c0Es;
                    } catch (Throwable th) {
                        th = th;
                        c48m.DGa(null);
                        throw th;
                    }
                }
                c48m = (C48M) c02841.L$2;
                obj = c02841.L$1;
                heraRsysVideoBridge = (HeraRsysVideoBridge) c02841.L$0;
                C0AX.A01(objA00);
            }
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.wearable.common.comms.rtc.hera.intf.IMultiRawVideoSink");
            interfaceC55550RkJ = (InterfaceC55550RkJ) obj;
            if (C24750yX.areEqual(heraRsysVideoBridge.forwardFrameSink, interfaceC55550RkJ)) {
                C0Es c0Es2 = C0Es.A00;
                c48m.DGa(null);
                return c0Es2;
            }
            if (heraRsysVideoBridge.forwardFrameSink != null && (abstractC51862P6v = heraRsysVideoBridge.forwardFrameInput) != null) {
                abstractC51862P6v.release();
            }
            c02841.L$0 = heraRsysVideoBridge;
            c02841.L$1 = c48m;
            c02841.L$2 = interfaceC55550RkJ;
            c02841.label = 2;
            objA00 = Log.A00("Hera.RawVideoMixer", "addFrameInput()", c02841, new C43309Kct((RawVideoMixer) interfaceC55550RkJ, null, 0));
            if (objA00 == c0ay) {
                return c0ay;
            }
            AbstractC51862P6v abstractC51862P6v22 = (AbstractC51862P6v) objA00;
            abstractC51862P6v22.A00(true);
            heraRsysVideoBridge.forwardFrameInput = abstractC51862P6v22;
            heraRsysVideoBridge.forwardFrameSink = interfaceC55550RkJ;
            C0Es c0Es3 = C0Es.A00;
            c48m.DGa(null);
            return c0Es3;
        } catch (Throwable th2) {
            th = th2;
            c48m.DGa(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraVideoBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object maybeInitPeerVideoProxy(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C02851 c02851;
        C48M c48m;
        HeraRsysVideoBridge heraRsysVideoBridge;
        InterfaceC55550RkJ interfaceC55550RkJ;
        AbstractC51862P6v abstractC51862P6v;
        if (interfaceC09350Kg instanceof C02851) {
            c02851 = (C02851) interfaceC09350Kg;
            int i = c02851.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02851.label = i - Integer.MIN_VALUE;
            } else {
                c02851 = new C02851(interfaceC09350Kg);
            }
        }
        Object objA00 = c02851.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c02851.label;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                c48m = this.peerFrameInputMutex;
                c02851.L$0 = this;
                c02851.L$1 = obj;
                c02851.L$2 = c48m;
                c02851.label = 1;
                if (c48m.Bej(c02851) == c0ay) {
                    return c0ay;
                }
                heraRsysVideoBridge = this;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    interfaceC55550RkJ = (InterfaceC55550RkJ) c02851.L$2;
                    c48m = (C48M) c02851.L$1;
                    heraRsysVideoBridge = (HeraRsysVideoBridge) c02851.L$0;
                    try {
                        C0AX.A01(objA00);
                        AbstractC51862P6v abstractC51862P6v2 = (AbstractC51862P6v) objA00;
                        abstractC51862P6v2.A00(true);
                        heraRsysVideoBridge.peerFrameInput = abstractC51862P6v2;
                        heraRsysVideoBridge.peerFrameSink = interfaceC55550RkJ;
                        C0Es c0Es = C0Es.A00;
                        c48m.DGa(null);
                        return c0Es;
                    } catch (Throwable th) {
                        th = th;
                        c48m.DGa(null);
                        throw th;
                    }
                }
                c48m = (C48M) c02851.L$2;
                obj = c02851.L$1;
                heraRsysVideoBridge = (HeraRsysVideoBridge) c02851.L$0;
                C0AX.A01(objA00);
            }
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.wearable.common.comms.rtc.hera.intf.IMultiRawVideoSink");
            interfaceC55550RkJ = (InterfaceC55550RkJ) obj;
            if (C24750yX.areEqual(heraRsysVideoBridge.peerFrameSink, interfaceC55550RkJ)) {
                C0Es c0Es2 = C0Es.A00;
                c48m.DGa(null);
                return c0Es2;
            }
            if (heraRsysVideoBridge.peerFrameSink != null && (abstractC51862P6v = heraRsysVideoBridge.peerFrameInput) != null) {
                abstractC51862P6v.release();
            }
            c02851.L$0 = heraRsysVideoBridge;
            c02851.L$1 = c48m;
            c02851.L$2 = interfaceC55550RkJ;
            c02851.label = 2;
            objA00 = Log.A00("Hera.RawVideoMixer", "addFrameInput()", c02851, new C43309Kct((RawVideoMixer) interfaceC55550RkJ, null, 0));
            if (objA00 == c0ay) {
                return c0ay;
            }
            AbstractC51862P6v abstractC51862P6v22 = (AbstractC51862P6v) objA00;
            abstractC51862P6v22.A00(true);
            heraRsysVideoBridge.peerFrameInput = abstractC51862P6v22;
            heraRsysVideoBridge.peerFrameSink = interfaceC55550RkJ;
            C0Es c0Es3 = C0Es.A00;
            c48m.DGa(null);
            return c0Es3;
        } catch (Throwable th2) {
            th = th2;
            c48m.DGa(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraVideoBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object release(InterfaceC09350Kg interfaceC09350Kg) {
        C02861 c02861;
        HeraRsysVideoBridge heraRsysVideoBridge;
        if (interfaceC09350Kg instanceof C02861) {
            c02861 = (C02861) interfaceC09350Kg;
            int i = c02861.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02861.label = i - Integer.MIN_VALUE;
            } else {
                c02861 = new C02861(interfaceC09350Kg);
            }
        }
        Object obj = c02861.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c02861.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            c02861.L$0 = this;
            c02861.label = 1;
            if (deinitPeerVideoProxy(c02861) == c0ay) {
                return c0ay;
            }
            heraRsysVideoBridge = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                heraRsysVideoBridge = (HeraRsysVideoBridge) c02861.L$0;
                C0AX.A01(obj);
                AbstractC51210Oml abstractC51210Oml = (AbstractC51210Oml) heraRsysVideoBridge.peerVideoProxy;
                abstractC51210Oml.A00 = null;
                ((YuvConverter) abstractC51210Oml.A02.getValue()).release();
                heraRsysVideoBridge.eglBase.release();
                return C0Es.A00;
            }
            heraRsysVideoBridge = (HeraRsysVideoBridge) c02861.L$0;
            C0AX.A01(obj);
        }
        c02861.L$0 = heraRsysVideoBridge;
        c02861.label = 2;
        if (heraRsysVideoBridge.deinitForwardVideoProxy(c02861) == c0ay) {
            return c0ay;
        }
        AbstractC51210Oml abstractC51210Oml2 = (AbstractC51210Oml) heraRsysVideoBridge.peerVideoProxy;
        abstractC51210Oml2.A00 = null;
        ((YuvConverter) abstractC51210Oml2.A02.getValue()).release();
        heraRsysVideoBridge.eglBase.release();
        return C0Es.A00;
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.host.rsys.HeraRsysVideoBridge$1 */
    public final class C02811 extends C0RQ implements Function3 {
        public C02811() {
            super(3);
        }

        public final void invoke(com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame videoFrame, Object obj, int i) {
            C24750yX.A0G(videoFrame, 0);
            if (HeraRsysVideoBridge.this.peerFrameInputMutex.DG7()) {
                AbstractC51862P6v abstractC51862P6v = HeraRsysVideoBridge.this.peerFrameInput;
                if (abstractC51862P6v != null) {
                    C52407Pmn c52407Pmn = new C52407Pmn();
                    c52407Pmn.A00 = videoFrame;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    abstractC51862P6v.A01(c52407Pmn);
                }
                HeraRsysVideoBridge.this.peerFrameInputMutex.DGa(null);
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame) obj, obj2, AnonymousClass001.A01(obj3));
            return C0Es.A00;
        }
    }
}
