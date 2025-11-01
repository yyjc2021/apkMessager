package p000X;

import android.location.Location;
import java.util.List;

/* loaded from: classes10.dex */
public final class RFO implements OXI {
    public final /* synthetic */ C54646RGi A00;

    public RFO(C54646RGi c54646RGi) {
        this.A00 = c54646RGi;
    }

    @Override // p000X.OXI
    public void onFailure(Exception exc) {
    }

    @Override // p000X.OXI
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        InterfaceC55674Rmb interfaceC55674Rmb = (InterfaceC55674Rmb) this.A00.A01;
        List list = ((C47869Mpe) obj).A00;
        interfaceC55674Rmb.CGg(list.isEmpty() ? null : (Location) C18N.A0p(list));
    }
}
