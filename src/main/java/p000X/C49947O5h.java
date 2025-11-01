package p000X;

import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Looper;
import android.util.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.O5h, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49947O5h implements InterfaceC55885Rrg {
    public C46775MPh A00;
    public Map A01;

    @Override // p000X.InterfaceC55885Rrg
    public void AvR(OXI oxi) {
        if (oxi == null) {
            throw AnonymousClass001.A0R("callback == null");
        }
        C46775MPh c46775MPh = this.A00;
        Iterator<String> it = c46775MPh.A00.getAllProviders().iterator();
        Location location = null;
        while (it.hasNext()) {
            try {
                Location locationA00 = AbstractC12440a2.A00(c46775MPh.A00, AnonymousClass001.A0h(it));
                if (locationA00 != null && AbstractC47440MiA.A00(locationA00, location)) {
                    location = locationA00;
                }
            } catch (IllegalArgumentException e) {
                Log.e("AndroidLocationEngine", e.toString());
            }
        }
        if (location != null) {
            oxi.onSuccess(C47869Mpe.A00(location));
        } else {
            oxi.onFailure(new Exception("Last location unavailable"));
        }
    }

    @Override // p000X.InterfaceC55885Rrg
    public void Cp2(OXI oxi) {
        if (oxi == null) {
            throw AnonymousClass001.A0R("callback == null");
        }
        C46775MPh c46775MPh = this.A00;
        Map map = this.A01;
        LocationListener locationListener = (LocationListener) (map != null ? map.remove(oxi) : null);
        if (locationListener != null) {
            AbstractC12440a2.A01(locationListener, c46775MPh.A00);
        }
    }

    @Override // p000X.InterfaceC55885Rrg
    public void CrN(Looper looper, OXI oxi, QWS qws) {
        Looper mainLooper = looper;
        if (qws == null) {
            throw AnonymousClass001.A0R("request == null");
        }
        if (oxi == null) {
            throw AnonymousClass001.A0R("callback == null");
        }
        C46775MPh c46775MPh = this.A00;
        Map concurrentHashMap = this.A01;
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap();
            this.A01 = concurrentHashMap;
        }
        Object obj = concurrentHashMap.get(oxi);
        Object obj2 = obj;
        if (obj == null) {
            NRI nri = new NRI();
            nri.A00 = oxi;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            obj2 = nri;
        }
        this.A01.put(oxi, obj2);
        if (looper == null) {
            mainLooper = Looper.getMainLooper();
        }
        LocationListener locationListener = (LocationListener) obj2;
        LocationManager locationManager = c46775MPh.A00;
        Criteria criteria = new Criteria();
        criteria.setAccuracy(1);
        criteria.setCostAllowed(true);
        criteria.setPowerRequirement(3);
        String bestProvider = locationManager.getBestProvider(criteria, true);
        if (bestProvider == null) {
            bestProvider = "passive";
        }
        LocationManager locationManager2 = c46775MPh.A00;
        long j = qws.A01;
        C0ET.A00();
        locationManager2.requestLocationUpdates(bestProvider, j, 0.0f, locationListener, mainLooper);
    }
}
