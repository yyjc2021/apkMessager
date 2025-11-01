package com.facebook.video.heroplayer.service.live;

import android.content.Context;
import android.os.Handler;
import com.facebook.video.heroplayer.service.ServiceEventCallbackImpl;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import p000X.C02M;
import p000X.C115825ca;
import p000X.C115855cd;
import p000X.C115905cj;
import p000X.C116475dj;
import p000X.C116495dl;
import p000X.C139376fn;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C6NL;
import p000X.InterfaceC119595kQ;
import p000X.InterfaceC165427nw;
import p000X.R49;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public class HeroDashLiveManagerImpl {
    public final C115905cj A00;
    public final ServiceEventCallbackImpl A01;

    public HeroDashLiveManagerImpl(Context context, HeroPlayerSetting heroPlayerSetting, InterfaceC119595kQ interfaceC119595kQ, AtomicReference atomicReference, C115825ca c115825ca, InterfaceC165427nw interfaceC165427nw) {
        this.A00 = new C115905cj(context, c115825ca, new C115855cd(null), heroPlayerSetting.abrSetting, heroPlayerSetting, interfaceC165427nw);
        this.A01 = new ServiceEventCallbackImpl(interfaceC119595kQ, heroPlayerSetting.mEventLogSetting, atomicReference);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(Handler handler, C139376fn c139376fn, C116475dj c116475dj, int i) {
        boolean z;
        ServiceEventCallbackImpl serviceEventCallbackImpl = this.A01;
        C115905cj c115905cj = this.A00;
        C18O.A1M(handler, 0, c115905cj);
        C02M.A05("UnifiedPrefetchManager.prefetchLive", 1263928853);
        try {
            C116495dl c116495dl = c116475dj.A03;
            Map map = c116475dj.A0H;
            HeroPlayerSetting heroPlayerSetting = c116475dj.A0C;
            InterfaceC119595kQ interfaceC119595kQ = c116475dj.A04;
            C6NL c6nlA05 = C116475dj.A05(serviceEventCallbackImpl, c139376fn, c116475dj);
            C24750yX.A0G(interfaceC119595kQ, 8);
            R49 r49 = new R49();
            r49.A04 = c115905cj;
            r49.A08 = map;
            r49.A06 = heroPlayerSetting;
            r49.A01 = handler;
            r49.A00 = i;
            r49.A03 = serviceEventCallbackImpl;
            r49.A05 = c139376fn;
            r49.A02 = interfaceC119595kQ;
            r49.A07 = c6nlA05;
            if (!heroPlayerSetting.isIgVideoQplPipelineEnabled) {
                z = heroPlayerSetting.isVideoPrefetchQplPipelineEnabled;
            }
            r49.A09 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c116495dl.A04(r49, heroPlayerSetting.prefetchTaskQueueRetryNumber, heroPlayerSetting.prefetchTaskQueuePutInFront);
            C02M.A00(-1450226400);
        } catch (Throwable th) {
            C02M.A00(-1834876043);
            throw th;
        }
    }
}
