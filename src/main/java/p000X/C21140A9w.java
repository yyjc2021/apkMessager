package p000X;

import com.facebook.cameracore.mediapipeline.services.audio.implementation.AudioServiceConfigurationHybrid;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost;
import com.facebook.jni.HybridData;
import java.lang.ref.WeakReference;

/* renamed from: X.A9w */
/* loaded from: classes5.dex */
public final class C21140A9w implements InterfaceC21933Acs {
    public final /* synthetic */ AudioServiceConfigurationHybrid A00;

    public C21140A9w(AudioServiceConfigurationHybrid audioServiceConfigurationHybrid) {
        this.A00 = audioServiceConfigurationHybrid;
    }

    @Override // p000X.InterfaceC21933Acs
    public /* bridge */ /* synthetic */ void COk(C21139A9v c21139A9v, Object obj) {
        AudioPlatformComponentHost audioPlatformComponentHost = (AudioPlatformComponentHost) obj;
        C207839te c207839te = this.A00.mConfiguration;
        WeakReference weakReference = c207839te.A02;
        if ((weakReference != null ? weakReference.get() : null) == audioPlatformComponentHost) {
            c207839te.A02 = null;
        }
        HybridData hybridData = audioPlatformComponentHost.mHybridData;
        if (hybridData != null) {
            hybridData.resetNative();
        }
    }
}
