package p000X;

import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class NiS implements InterfaceC55856Rr9 {
    public static final Map A04 = new LGT(1);
    public static final Map A05 = AnonymousClass001.A0w();
    public MS1 A00;
    public C48189Mvb A01;
    public C0M4 A02;
    public C0M4 A03;

    @Override // p000X.InterfaceC55856Rr9
    public void AlA(OTP otp) {
        AlB(otp);
    }

    @Override // p000X.InterfaceC55856Rr9
    public void AlB(OTP otp) {
        C48189Mvb c48189Mvb = this.A01;
        MS1 ms1 = this.A00;
        ((Executor) C272118f.A01(16413)).execute(new OFQ(otp, (OTX) this.A02.get(), ms1, c48189Mvb, (InterfaceC22254Aia) this.A03.get()));
    }

    @Override // p000X.InterfaceC55856Rr9
    public NjK AlC() {
        C48189Mvb c48189Mvb = this.A01;
        MS1 ms1 = this.A00;
        OTX otx = (OTX) this.A02.get();
        InterfaceC22254Aia interfaceC22254Aia = (InterfaceC22254Aia) this.A03.get();
        if (c48189Mvb.A08 == null) {
            C48189Mvb.A00(otx, ms1, c48189Mvb, interfaceC22254Aia);
        }
        NjK njK = c48189Mvb.A08;
        Preconditions.checkNotNull(njK);
        return njK;
    }
}
