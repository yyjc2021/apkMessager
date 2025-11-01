package p000X;

import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import com.facebook.cameracore.mediapipeline.dataproviders.location.implementation.LocationDataProviderImpl;
import com.facebook.native_bridge.NativeDataPromise;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.List;

/* renamed from: X.NqL, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49544NqL implements OWR {
    public final /* synthetic */ AbstractC48671NGa A00;

    public C49544NqL(AbstractC48671NGa abstractC48671NGa) {
        this.A00 = abstractC48671NGa;
    }

    @Override // p000X.OWR
    public void C3G(MM9 mm9) {
        AbstractC48671NGa abstractC48671NGa = this.A00;
        C18960nH.A05(abstractC48671NGa.A01(), "Failed to request location updates", mm9);
        if (abstractC48671NGa.A04 != null) {
            abstractC48671NGa.A07.A0B();
            abstractC48671NGa.A04 = null;
        }
    }

    @Override // p000X.OWR
    public void CDB(C48673NGf c48673NGf) throws IOException {
        try {
            AbstractC48671NGa abstractC48671NGa = this.A00;
            LocationDataProviderImpl locationDataProviderImpl = abstractC48671NGa.A02;
            if (locationDataProviderImpl != null) {
                locationDataProviderImpl.onLocationDataUpdated(AbstractC48671NGa.A00(abstractC48671NGa, c48673NGf));
            }
            if (abstractC48671NGa.A09 == null) {
                Geocoder geocoder = abstractC48671NGa.A01;
                Location location = c48673NGf.A00;
                List<Address> fromLocation = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                Preconditions.checkNotNull(fromLocation);
                if (!fromLocation.isEmpty()) {
                    String locality = ((Address) C18N.A0p(fromLocation)).getLocality();
                    abstractC48671NGa.A09 = locality;
                    NativeDataPromise nativeDataPromise = abstractC48671NGa.A08;
                    if (nativeDataPromise != null && !abstractC48671NGa.A0A) {
                        nativeDataPromise.setValue(locality);
                        abstractC48671NGa.A0A = true;
                    }
                    InterfaceC50445OTa interfaceC50445OTa = abstractC48671NGa.A03;
                    if (interfaceC50445OTa != null) {
                        interfaceC50445OTa.BuP();
                    }
                }
            }
            if (abstractC48671NGa.A02 != null || abstractC48671NGa.A04 == null) {
                return;
            }
            abstractC48671NGa.A07.A0B();
            abstractC48671NGa.A04 = null;
        } catch (IOException e) {
            C18960nH.A05(this.A00.A01(), "Error while handling location changed", e);
        }
    }
}
