package p000X;

import com.facebook.cameracore.mediapipeline.arengineservices.messengereffectservicehost.MessengerEffectServiceHost;

/* renamed from: X.AVj, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21663AVj implements Runnable {
    public static final RunnableC21663AVj A00 = new RunnableC21663AVj();
    public static final String __redex_internal_original_name = "MessengerEffectsAssetWarmUpManager$loadServiceLibrary$1";

    @Override // java.lang.Runnable
    public final void run() {
        MessengerEffectServiceHost.ensureLibraryLoaded();
    }
}
