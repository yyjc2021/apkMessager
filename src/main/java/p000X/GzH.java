package p000X;

import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* loaded from: classes7.dex */
public final class GzH implements InterfaceC258412u {
    public final C51002Nl A01 = (C51002Nl) C272118f.A01(16780);
    public final C02P A00 = (C02P) AbstractC93734aB.A11();

    @Override // p000X.InterfaceC258412u
    public int Aar() {
        return this.A01.A05.A09;
    }

    @Override // p000X.InterfaceC258412u
    public int ApR() {
        AbstractC93764aE.A0i();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        int iOrdinal = this.A00.ordinal();
        if (iOrdinal == 1 || iOrdinal == 17) {
            return this.A01.A05.A0F;
        }
        int iA00 = C1Vd.A00(AbstractC33542FrM.A00, interfaceC90164IoA08, this.A01.A05.A0F);
        return (iA00 < 60 || iA00 > 1800) ? MapboxConstants.ANIMATION_DURATION : iA00;
    }

    @Override // p000X.InterfaceC258412u
    public int B5h() {
        return this.A01.A05.A0N;
    }
}
