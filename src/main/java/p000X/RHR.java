package p000X;

import androidx.media3.common.Timeline;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RHR implements InterfaceC55767Rp2 {
    public boolean A00;
    public final RHL A01 = new RHL(this);
    public final C52620PqR A02;
    public final /* synthetic */ C54134Qpx A03;

    public RHR(C54134Qpx c54134Qpx) {
        this.A03 = c54134Qpx;
        C52620PqR c52620PqR = new C52620PqR();
        c52620PqR.A02 = 65536;
        c52620PqR.A01 = 0;
        c52620PqR.A03 = new C52412Pmt[100];
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c52620PqR;
    }

    @Override // p000X.InterfaceC55767Rp2
    public void CVL(Timeline timeline, InterfaceC55962RtK interfaceC55962RtK) {
        C54134Qpx c54134Qpx = this.A03;
        c54134Qpx.A00 = timeline;
        if (this.A00) {
            return;
        }
        this.A00 = true;
        Object objA0C = timeline.A0C(0);
        C52830Pu9 c52830Pu9 = new C52830Pu9();
        c52830Pu9.A04 = objA0C;
        c52830Pu9.A00 = -1;
        c52830Pu9.A01 = -1;
        c52830Pu9.A03 = -1L;
        c52830Pu9.A02 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC56198Rxz interfaceC56198RxzALN = interfaceC55962RtK.ALN(c52830Pu9, this.A02, 0L);
        c54134Qpx.A01 = interfaceC56198RxzALN;
        interfaceC56198RxzALN.CiU(this.A01, 0L);
    }
}
