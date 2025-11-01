package p000X;

import com.facebook.android.maps.model.LatLngBounds;
import com.facebook.maps.FbMapFragmentDelegate;
import com.facebook.maps.GenericMapsFragment;

/* renamed from: X.KAt */
/* loaded from: classes8.dex */
public final class C42521KAt implements InterfaceC55675Rmc {

    /* renamed from: $t */
    public final int f2383$t;
    public final Object A00;

    public C42521KAt(Object obj, int i) {
        this.f2383$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55675Rmc
    public void CDj(InterfaceC44620Kze interfaceC44620Kze) {
        switch (this.f2383$t) {
            case 0:
                break;
            case 1:
                GenericMapsFragment genericMapsFragment = (GenericMapsFragment) this.A00;
                interfaceC44620Kze.BLe().D1d();
                interfaceC44620Kze.D1e(true);
                genericMapsFragment.A05 = true;
                interfaceC44620Kze.D28(genericMapsFragment);
                return;
            case 2:
                GenericMapsFragment.A02((GenericMapsFragment) this.A00, interfaceC44620Kze);
                return;
            default:
                C40890JWt c40890JWt = (C40890JWt) this.A00;
                LatLngBounds latLngBounds = c40890JWt.A02;
                if (latLngBounds != null) {
                    interfaceC44620Kze.Bke(C41619JkZ.A01(latLngBounds, c40890JWt.A00));
                    return;
                }
                return;
        }
        while (true) {
            InterfaceC55675Rmc interfaceC55675Rmc = (InterfaceC55675Rmc) ((FbMapFragmentDelegate) this.A00).A02.poll();
            if (interfaceC55675Rmc == null) {
                return;
            } else {
                interfaceC55675Rmc.CDj(interfaceC44620Kze);
            }
        }
    }
}
