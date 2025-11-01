package p000X;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R7P implements InterfaceC55690Rmr, InterfaceC55691Rms {
    public InterfaceC55690Rmr A00;
    public InterfaceC56033Ruf A01;
    public AtomicInteger A02;
    public volatile InterfaceC55692Rmt A03;
    public volatile UUID A04;
    public volatile boolean A05;
    public volatile boolean A06;

    public void A00(InterfaceC55692Rmt interfaceC55692Rmt) {
        if (this.A03 != interfaceC55692Rmt) {
            if (this.A03 != null) {
                this.A01.CpF(this.A03);
            }
            this.A03 = interfaceC55692Rmt;
            if (this.A03 != null) {
                this.A01.A74(this.A03);
            }
        }
    }

    public boolean A01() {
        if (!this.A05) {
            return false;
        }
        this.A05 = false;
        if (this.A03 != null) {
            this.A01.CpF(this.A03);
        }
        this.A01.Coe(this);
        return true;
    }

    @Override // p000X.InterfaceC55690Rmr
    public void C3I(C55177Rbq c55177Rbq) {
        InterfaceC55690Rmr interfaceC55690Rmr;
        int i = c55177Rbq.mCameraError;
        String message = c55177Rbq.getMessage();
        if (i == 2 || i == 100) {
            A01();
        } else {
            this.A01.Coe(this);
        }
        if (!this.A06 || (interfaceC55690Rmr = this.A00) == null) {
            return;
        }
        C55177Rbq c55177Rbq2 = new C55177Rbq(message);
        c55177Rbq2.mCameraError = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC55690Rmr.C3I(c55177Rbq2);
        this.A00 = null;
    }

    @Override // p000X.InterfaceC55691Rms
    public void CD8(String str, String str2) {
        InterfaceC55690Rmr interfaceC55690Rmr;
        A01();
        String strA0Z = AbstractC10760Rg.A0Z("Local Eviction from: ", str2);
        if (!this.A06 || (interfaceC55690Rmr = this.A00) == null) {
            return;
        }
        C55177Rbq c55177Rbq = new C55177Rbq(strA0Z);
        c55177Rbq.mCameraError = 2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC55690Rmr.C3I(c55177Rbq);
        this.A00 = null;
    }
}
