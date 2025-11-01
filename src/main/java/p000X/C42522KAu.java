package p000X;

import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;
import com.facebook.messaging.business.commerce.model.retail.ShipmentTrackingEvent;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.KAu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42522KAu implements InterfaceC55675Rmc {
    public final /* synthetic */ LatLng A00;
    public final /* synthetic */ LatLng A01;
    public final /* synthetic */ C40890JWt A02;
    public final /* synthetic */ ImmutableList A03;

    public C42522KAu(LatLng latLng, LatLng latLng2, C40890JWt c40890JWt, ImmutableList immutableList) {
        this.A02 = c40890JWt;
        this.A00 = latLng;
        this.A01 = latLng2;
        this.A03 = immutableList;
    }

    @Override // p000X.InterfaceC55675Rmc
    public void CDj(InterfaceC44620Kze interfaceC44620Kze) {
        LatLng latLngA00;
        interfaceC44620Kze.clear();
        QXI qxi = new QXI();
        C40890JWt c40890JWt = this.A02;
        qxi.A02 = c40890JWt.A03;
        LatLng latLng = this.A00;
        qxi.A01 = latLng;
        qxi.A00 = 2.0f;
        interfaceC44620Kze.A6b(qxi);
        QXI qxi2 = new QXI();
        qxi2.A00 = 1.0f;
        qxi2.A02 = c40890JWt.A04;
        float[] fArr = qxi2.A07;
        fArr[0] = 0.5f;
        fArr[1] = 0.5f;
        qxi2.A01 = latLng;
        interfaceC44620Kze.A6b(qxi2);
        LatLng latLng2 = this.A01;
        qxi2.A01 = latLng2;
        interfaceC44620Kze.A6b(qxi2);
        JRG jrg = new JRG();
        jrg.A01 = 855638016;
        float f = c40890JWt.A01;
        jrg.A00 = f;
        List list = jrg.A02;
        list.add(latLng);
        ImmutableList immutableList = this.A03;
        if (immutableList.isEmpty() || (latLngA00 = C40890JWt.A00(((ShipmentTrackingEvent) C18N.A0p(immutableList)).A01)) == null) {
            latLngA00 = latLng2;
        }
        list.add(latLngA00);
        if (list.size() >= 2) {
            interfaceC44620Kze.A7J(jrg);
        }
        JRG jrg2 = new JRG();
        jrg2.A01 = -16743169;
        jrg2.A00 = f;
        JY1 jy1 = new JY1();
        jy1.A01(latLng);
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            LatLng latLngA002 = C40890JWt.A00(((ShipmentTrackingEvent) it.next()).A01);
            if (latLngA002 != null) {
                jrg2.A02.add(latLngA002);
                qxi2.A01 = latLngA002;
                jy1.A01(latLngA002);
                interfaceC44620Kze.A6b(qxi2);
            }
        }
        List list2 = jrg2.A02;
        list2.add(latLng2);
        if (list2.size() >= 2) {
            interfaceC44620Kze.A7J(jrg2);
        }
        jy1.A01(latLng2);
        LatLngBounds latLngBoundsA00 = jy1.A00();
        c40890JWt.A02 = latLngBoundsA00;
        int i = c40890JWt.A00;
        C41619JkZ c41619JkZ = new C41619JkZ();
        c41619JkZ.A01 = 2;
        c41619JkZ.A04 = latLngBoundsA00;
        c41619JkZ.A02 = i;
        interfaceC44620Kze.Bke(c41619JkZ);
    }
}
