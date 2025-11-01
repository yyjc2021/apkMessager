package p000X;

import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioDevice;
import com.facebook.rsys.appdrivenaudio.gen.NativeAppDrivenAudioDevice;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutorService;

/* loaded from: classes11.dex */
public final class TFD {
    public long A00;
    public long A01;
    public String A02;
    public final AppDrivenAudioDevice A03;
    public final C201509hJ A04;
    public final ExecutorService A05;

    @NeverInline
    public /* synthetic */ TFD(C201509hJ c201509hJ, ExecutorService executorService) {
        AppDrivenAudioDevice appDrivenAudioDeviceCreate = NativeAppDrivenAudioDevice.CProxy.create();
        C18P.A1J(executorService, appDrivenAudioDeviceCreate);
        this.A05 = executorService;
        this.A04 = c201509hJ;
        this.A03 = appDrivenAudioDeviceCreate;
    }

    public final void A00(String str) {
        C78333kU.A01("AndroidAudioStateManager", "teardownAudioStateForRtcInternal::begin");
        if (str.equals(this.A02)) {
            this.A03.reset();
            C201509hJ c201509hJ = this.A04;
            if (c201509hJ != null) {
                c201509hJ.A00();
            }
            this.A00 = 0L;
            this.A01 = 0L;
            this.A02 = null;
            C78333kU.A01("AndroidAudioStateManager", "teardownAudioStateForRtcInternal::end");
        }
    }
}
