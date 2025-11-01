package p000X;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectAttribution;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectManifest;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHost;

/* loaded from: classes10.dex */
public final class P1v extends AbstractC201739hl {

    /* renamed from: $t */
    public final int f3114$t;
    public final Object A00;

    public P1v(Object obj, int i) {
        this.f3114$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC201739hl
    public void A00() {
    }

    @Override // p000X.AbstractC201739hl
    public void A01(EffectAttribution effectAttribution, EffectManifest effectManifest, EffectServiceHost effectServiceHost, String str) {
    }

    @Override // p000X.AbstractC201739hl
    public void A02(EffectManifest effectManifest) {
    }

    @Override // p000X.AbstractC201739hl
    public void A03(String str) {
        if (2 - this.f3114$t == 0) {
            QXU qxu = (QXU) this.A00;
            if (qxu.A0D) {
                return;
            }
            qxu.A0C.A0M(qxu.A0A);
            qxu.A0D = true;
        }
    }

    @Override // p000X.AbstractC201739hl
    public void A04(String str) {
    }

    @Override // p000X.AbstractC201739hl
    public void A05(String str, Throwable th) {
    }
}
