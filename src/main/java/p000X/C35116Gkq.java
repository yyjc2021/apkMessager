package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.media.resharehub.model.ReshareHubExtensionParams;
import java.lang.ref.WeakReference;

/* renamed from: X.Gkq */
/* loaded from: classes7.dex */
public final class C35116Gkq implements InterfaceC164217lm {
    @Override // p000X.InterfaceC164217lm
    public C62082rd AnQ(Parcelable parcelable) {
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        ReshareHubExtensionParams reshareHubExtensionParams = (ReshareHubExtensionParams) parcelable;
        C24750yX.A0G(reshareHubExtensionParams, 0);
        C23366B5m c23366B5m = new C23366B5m();
        Bundle bundleA0G = C18N.A0G();
        ECF.A1K(bundleA0G, reshareHubExtensionParams.A00);
        bundleA0G.putString("entry_point", 1 - reshareHubExtensionParams.A01.intValue() != 0 ? "THREAD_VIEW" : "QP");
        bundleA0G.putString("session_id", reshareHubExtensionParams.A02);
        c23366B5m.setArguments(bundleA0G);
        return c23366B5m;
    }

    @Override // p000X.InterfaceC164217lm
    public EnumC32538FOo AnS() {
        return EnumC32538FOo.A0O;
    }

    @Override // p000X.InterfaceC164217lm
    public /* synthetic */ C62082rd AnT(Parcelable parcelable, WeakReference weakReference) {
        return null;
    }
}
