package p000X;

import android.location.Address;
import com.facebook.messaging.location.model.NearbyPlace;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Glw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35182Glw implements InterfaceC55678Rmf {
    @Override // p000X.InterfaceC55678Rmf
    public /* bridge */ /* synthetic */ ImmutableList DFX(C48673NGf c48673NGf, Object obj) {
        ImmutableList immutableListM410of;
        ImmutableCollection immutableCollection = (ImmutableCollection) obj;
        if (immutableCollection == null || immutableCollection.isEmpty()) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableCollection);
            while (c4ggA0e.hasNext()) {
                Address address = (Address) c4ggA0e.next();
                String addressLine = address.getAddressLine(0);
                builder.add((Object) new NearbyPlace(null, Double.valueOf(address.getLatitude()), Double.valueOf(address.getLongitude()), null, null, address.getAddressLine(0), null, addressLine, null, false, false, false));
            }
            immutableListM410of = builder.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }
}
