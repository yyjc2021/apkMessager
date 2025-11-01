package p000X;

import android.os.Bundle;
import android.os.Parcelable;

/* renamed from: X.JUz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40847JUz {
    public final Bundle A00(InterfaceC30062E6z interfaceC30062E6z, InterfaceC44164Ks8 interfaceC44164Ks8, AnonymousClass473 anonymousClass473) {
        AbstractC93764aE.A13(anonymousClass473, interfaceC30062E6z, interfaceC44164Ks8);
        Bundle bundleA0G = C18N.A0G();
        if (interfaceC30062E6z instanceof Parcelable) {
            Parcelable parcelable = (Parcelable) interfaceC30062E6z;
            if (parcelable != null) {
                bundleA0G.putParcelable("fragment_props", parcelable);
            }
        } else {
            N4H.A00(bundleA0G, interfaceC30062E6z, "fragment_props");
        }
        N4H.A00(bundleA0G, interfaceC44164Ks8, "bottomsheet_container");
        N4H.A00(bundleA0G, anonymousClass473, "session");
        return bundleA0G;
    }
}
