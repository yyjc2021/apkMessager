package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import java.lang.ref.WeakReference;

/* renamed from: X.DMy */
/* loaded from: classes6.dex */
public final class C28123DMy implements InterfaceC164217lm {
    @Override // p000X.InterfaceC164217lm
    public C62082rd AnQ(Parcelable parcelable) {
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        C23362B5i c23362B5i = new C23362B5i();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("polling_params", parcelable);
        c23362B5i.setArguments(bundleA0G);
        return c23362B5i;
    }

    @Override // p000X.InterfaceC164217lm
    public EnumC32538FOo AnS() {
        return EnumC32538FOo.A0M;
    }

    @Override // p000X.InterfaceC164217lm
    public /* synthetic */ C62082rd AnT(Parcelable parcelable, WeakReference weakReference) {
        return null;
    }
}
