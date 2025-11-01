package p000X;

import android.util.Log;

/* loaded from: classes10.dex */
public final class R0V implements InterfaceC56065RvF {
    public final /* synthetic */ C6K3 A00;

    public R0V(C6K3 c6k3) {
        this.A00 = c6k3;
    }

    @Override // p000X.InterfaceC56065RvF
    public InterfaceC164687mb[] AKK() {
        try {
            return new InterfaceC164687mb[]{(InterfaceC164687mb) Class.forName("androidx.media3.extractor.ogg.OggExtractor").getConstructor(null).newInstance(null)};
        } catch (Exception e) {
            Log.e("HeroExo2VodInitHelper", "Error while creating ogg Extractor", e);
            throw AnonymousClass001.A0U(e);
        }
    }
}
