package p000X;

import android.graphics.drawable.Animatable;

/* loaded from: classes8.dex */
public abstract class JFQ {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(Animatable animatable, boolean z) {
        C24750yX.A0G(animatable, 0);
        if (animatable instanceof C111655Li) {
            Object obj = ((C111655Li) animatable).A00;
            C24750yX.A0C(obj);
            if (obj instanceof InterfaceC76573fZ) {
                InterfaceC76573fZ interfaceC76573fZ = (InterfaceC76573fZ) obj;
                InterfaceC76573fZ interfaceC76573fZCqC = interfaceC76573fZ.CqC();
                boolean zIsPlaying = interfaceC76573fZ.isPlaying();
                if (z) {
                    if (zIsPlaying) {
                        return;
                    }
                    interfaceC76573fZCqC.ChI();
                    return;
                } else {
                    if (zIsPlaying) {
                        interfaceC76573fZCqC.stop();
                        return;
                    }
                    return;
                }
            }
        }
        boolean zIsRunning = animatable.isRunning();
        if (z) {
            if (zIsRunning) {
                return;
            }
            animatable.start();
        } else if (zIsRunning) {
            animatable.stop();
        }
    }
}
