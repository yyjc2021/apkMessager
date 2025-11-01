package p000X;

import com.facebook.android.maps.model.CameraPosition;
import com.facebook.android.maps.model.LatLng;

/* renamed from: X.KAi */
/* loaded from: classes8.dex */
public final class C42510KAi implements InterfaceC55671RmY {
    public final /* synthetic */ C42524KAw A00;

    public C42510KAi(C42524KAw c42524KAw) {
        this.A00 = c42524KAw;
    }

    @Override // p000X.InterfaceC55671RmY
    public void Bsj(CameraPosition cameraPosition) {
        LatLng latLng = cameraPosition.A03;
        C40617JLl c40617JLl = this.A00.A0I;
        c40617JLl.A00.A06.A0F(latLng.A00, latLng.A01);
    }
}
