package com.facebook.wearable.common.comms.rtc.hera.video.mixer;

import com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource;
import com.facebook.wearable.common.comms.rtc.hera.util.Log;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase;
import com.facebook.wearable.common.comms.rtc.hera.video.util.RawVideoFrameDistributor;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC10760Rg;
import p000X.AbstractC41821JoE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C24750yX;
import p000X.C29005Dkv;
import p000X.C36563HYq;
import p000X.C42911uX;
import p000X.C43307Kcp;
import p000X.C43309Kct;
import p000X.C43310Kcu;
import p000X.C48M;
import p000X.HandlerThreadC51365Orl;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC55550RkJ;

/* loaded from: classes8.dex */
public final class RawVideoMixer implements IRawVideoSource, InterfaceC55550RkJ {
    public int A00;
    public final EglBase.Context A01;
    public final RawVideoFrameDistributor A02;
    public final C48M A03;
    public final Function0 A04;
    public volatile HandlerThreadC51365Orl A05;

    public RawVideoMixer(EglBase.Context context, Function0 function0) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
        this.A04 = function0;
        this.A02 = new RawVideoFrameDistributor(context, function0, true);
        this.A03 = new C42911uX();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(int i, InterfaceC09350Kg interfaceC09350Kg) {
        C29005Dkv c29005Dkv;
        C48M c48m;
        RawVideoMixer rawVideoMixer;
        if (C29005Dkv.A01(5, interfaceC09350Kg)) {
            c29005Dkv = (C29005Dkv) interfaceC09350Kg;
            int i2 = c29005Dkv.A01;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29005Dkv.A01 = i2 - Integer.MIN_VALUE;
            } else {
                c29005Dkv = new C29005Dkv(this, interfaceC09350Kg, 5);
            }
        }
        Object obj = c29005Dkv.A04;
        C0AY c0ay = C0AY.A02;
        int i3 = c29005Dkv.A01;
        if (i3 == 0) {
            C0AX.A01(obj);
            if (i % 90 != 0) {
                WarpLog.Companion.m486w("Hera.RawVideoMixer", AbstractC10760Rg.A0V("rotation must be a multiple of 90, got ", i), (Throwable) null);
                throw AnonymousClass001.A0P(C0Es.A00.toString());
            }
            c48m = this.A03;
            c29005Dkv.A02 = this;
            c29005Dkv.A03 = c48m;
            c29005Dkv.A00 = i;
            c29005Dkv.A01 = 1;
            if (c48m.Bej(c29005Dkv) == c0ay) {
                return c0ay;
            }
            rawVideoMixer = this;
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            i = c29005Dkv.A00;
            c48m = (C48M) c29005Dkv.A03;
            rawVideoMixer = (RawVideoMixer) c29005Dkv.A02;
            C0AX.A01(obj);
        }
        try {
            rawVideoMixer.A00 = i;
            HandlerThreadC51365Orl handlerThreadC51365Orl = rawVideoMixer.A05;
            if (handlerThreadC51365Orl != null) {
                handlerThreadC51365Orl.A03(i);
            }
            c48m.DGa(null);
            return C0Es.A00;
        } catch (Throwable th) {
            c48m.DGa(null);
            throw th;
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void addOutput(IRawVideoSource.Output output) {
        C24750yX.A0G(output, 0);
        this.A02.addOutput(output);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x004c  */
    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object release(InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        RawVideoMixer rawVideoMixer;
        if (C43307Kcp.A01(1, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 1);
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
            rawVideoMixer = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            rawVideoMixer = (RawVideoMixer) c43307Kcp.A01;
            C0AX.A01(obj);
        }
        RawVideoFrameDistributor rawVideoFrameDistributor = rawVideoMixer.A02;
        c43307Kcp.A01 = null;
        c43307Kcp.A00 = 2;
        if (rawVideoFrameDistributor.release(c43307Kcp) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void releaseBlocking() {
        C36563HYq.A01(this, 6);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void removeOutput(IRawVideoSource.Output output) {
        C24750yX.A0G(output, 0);
        this.A02.removeOutput(output);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public Object start(InterfaceC09350Kg interfaceC09350Kg) {
        Object objA00 = Log.A00("Hera.RawVideoMixer", "start()", interfaceC09350Kg, new C43310Kcu(this, null));
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void startBlocking() {
        C36563HYq.A01(this, 7);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public Object stop(InterfaceC09350Kg interfaceC09350Kg) {
        Object objA00 = Log.A00("Hera.RawVideoMixer", "stop()", interfaceC09350Kg, new C43309Kct(this, null, 2));
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource
    public void stopBlocking() {
        AbstractC41821JoE.stopBlocking(this);
    }
}
