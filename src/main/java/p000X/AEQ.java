package p000X;

import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.hintcard.RestrictHintCardPluginImplementation;

/* loaded from: classes5.dex */
public final class AEQ implements E8M {
    public final /* synthetic */ RestrictHintCardPluginImplementation A00;

    public AEQ(RestrictHintCardPluginImplementation restrictHintCardPluginImplementation) {
        this.A00 = restrictHintCardPluginImplementation;
    }

    @Override // p000X.E8M
    public void BnT(boolean z) {
        if (z) {
            this.A00.A07.A00();
        }
    }
}
