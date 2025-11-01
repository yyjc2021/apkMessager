package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class Ev8 extends C1H4 {
    public C34010G0a A00;
    public C33831FwX A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C6J9 c6j9 = (C6J9) AbstractC51082Nu.A00(c479229a, this.A01.A00);
        if (c6j9 == null) {
            return C2H5.A0R(c479229a.A06);
        }
        C34010G0a c34010G0a = this.A00;
        C35202Gmn c35202Gmn = c34010G0a.A00;
        boolean z = c34010G0a.A01;
        IHO ihoA05 = C38656ITx.A05(c35202Gmn.A03.A0A);
        PlayerOrigin playerOrigin = c35202Gmn.A05;
        C38656ITx c38656ITx = ihoA05.A01;
        c38656ITx.A00 = playerOrigin;
        BitSet bitSet = ihoA05.A02;
        bitSet.set(0);
        c38656ITx.A01 = c35202Gmn.A06;
        bitSet.set(1);
        c38656ITx.A02 = c6j9;
        bitSet.set(2);
        c38656ITx.A05 = AbstractC22353AkE.A0q(c35202Gmn.A07);
        c38656ITx.A03 = Boolean.valueOf(z);
        c38656ITx.A04 = false;
        return ihoA05.A2N();
    }
}
