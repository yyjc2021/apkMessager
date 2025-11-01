package p000X;

import com.facebook.android.maps.model.CameraPosition;
import com.facebook.android.maps.model.LatLng;

/* renamed from: X.KAh */
/* loaded from: classes8.dex */
public final class C42509KAh implements InterfaceC55671RmY {
    public final /* synthetic */ C42523KAv A00;

    public C42509KAh(C42523KAv c42523KAv) {
        this.A00 = c42523KAv;
    }

    @Override // p000X.InterfaceC55671RmY
    public final void Bsj(CameraPosition cameraPosition) {
        C24750yX.A0G(cameraPosition, 0);
        LatLng latLng = cameraPosition.A03;
        C40616JLk c40616JLk = this.A00.A0B;
        double d = latLng.A00;
        double d2 = latLng.A01;
        C37744Hvw c37744Hvw = c40616JLk.A00.A05;
        if (c37744Hvw == null) {
            C24750yX.A0O("locationSharingPresenter");
            throw C0RU.createAndThrow();
        }
        c37744Hvw.A0F(d, d2);
    }
}
