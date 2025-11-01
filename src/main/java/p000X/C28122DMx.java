package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import java.lang.ref.WeakReference;

/* renamed from: X.DMx */
/* loaded from: classes6.dex */
public final class C28122DMx implements InterfaceC164217lm {
    @Override // p000X.InterfaceC164217lm
    public C62082rd AnQ(Parcelable parcelable) {
        C24750yX.A0K(parcelable, "null cannot be cast to non-null type com.facebook.messaging.games.extension.discovery.GamesDiscoveryExtensionParams");
        C24750yX.A0G(parcelable, 0);
        C23361B5h c23361B5h = new C23361B5h();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("extension_params", parcelable);
        c23361B5h.setArguments(bundleA0G);
        return c23361B5h;
    }

    @Override // p000X.InterfaceC164217lm
    public EnumC32538FOo AnS() {
        return EnumC32538FOo.A0F;
    }

    @Override // p000X.InterfaceC164217lm
    public /* synthetic */ C62082rd AnT(Parcelable parcelable, WeakReference weakReference) {
        return null;
    }
}
