package p000X;

/* loaded from: classes8.dex */
public final class KYF implements Runnable {
    public static final String __redex_internal_original_name = "FBIconImpl$get$lambda$14$$inlined$tracePoint$2";
    public final /* synthetic */ K4Z A00;
    public final /* synthetic */ InterfaceC44426KwU A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ C03G A03;
    public final /* synthetic */ C03G A04;

    public KYF(K4Z k4z, InterfaceC44426KwU interfaceC44426KwU, C41797Jnk c41797Jnk, C03G c03g, C03G c03g2) {
        this.A02 = c41797Jnk;
        this.A04 = c03g;
        this.A00 = k4z;
        this.A01 = interfaceC44426KwU;
        this.A03 = c03g2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EnumC40077Izr enumC40077Izr;
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "fbicon_resolve_icon_name");
            C03G c03g = this.A04;
            this.A00.A03.get();
            Integer numBDQ = this.A01.BDQ();
            Object obj = this.A03.element;
            C24750yX.A0F(obj);
            switch (numBDQ.intValue() ^ JC9.A00(AbstractC22356AkH.A0v(obj), "-", "_").hashCode()) {
                case -2079216025:
                    enumC40077Izr = EnumC40077Izr.A02;
                    break;
                case -1832112161:
                    enumC40077Izr = EnumC40077Izr.A05;
                    break;
                case -1831883966:
                    enumC40077Izr = EnumC40077Izr.A08;
                    break;
                case -1729822084:
                    enumC40077Izr = EnumC40077Izr.A01;
                    break;
                case -1623061863:
                    enumC40077Izr = EnumC40077Izr.A0P;
                    break;
                case -1515994903:
                    enumC40077Izr = EnumC40077Izr.A0H;
                    break;
                case -1399679920:
                    enumC40077Izr = EnumC40077Izr.A06;
                    break;
                case -1360216879:
                    enumC40077Izr = EnumC40077Izr.A0B;
                    break;
                case -1291065760:
                    enumC40077Izr = EnumC40077Izr.A0G;
                    break;
                case -948167071:
                    enumC40077Izr = EnumC40077Izr.A09;
                    break;
                case -763586582:
                    enumC40077Izr = EnumC40077Izr.A0M;
                    break;
                case -340254361:
                    enumC40077Izr = EnumC40077Izr.A0L;
                    break;
                case -320360519:
                    enumC40077Izr = EnumC40077Izr.A03;
                    break;
                case -286031436:
                    enumC40077Izr = EnumC40077Izr.A0Q;
                    break;
                case 121:
                    enumC40077Izr = EnumC40077Izr.A0S;
                    break;
                case 3715:
                    enumC40077Izr = EnumC40077Izr.A0R;
                    break;
                case 99656:
                    enumC40077Izr = EnumC40077Izr.A0E;
                    break;
                case 100912:
                    enumC40077Izr = EnumC40077Izr.A0F;
                    break;
                case 3168654:
                    enumC40077Izr = EnumC40077Izr.A0I;
                    break;
                case 3444123:
                    enumC40077Izr = EnumC40077Izr.A0N;
                    break;
                case 28903347:
                    enumC40077Izr = EnumC40077Izr.A0J;
                    break;
                case 64549662:
                    enumC40077Izr = EnumC40077Izr.A0C;
                    break;
                case 69208187:
                    enumC40077Izr = EnumC40077Izr.A0A;
                    break;
                case 200189046:
                    enumC40077Izr = EnumC40077Izr.A0D;
                    break;
                case 385370471:
                    enumC40077Izr = EnumC40077Izr.A07;
                    break;
                case 1497395016:
                    enumC40077Izr = EnumC40077Izr.A0O;
                    break;
                case 1634908210:
                    enumC40077Izr = EnumC40077Izr.A04;
                    break;
                default:
                    enumC40077Izr = null;
                    break;
            }
            AbstractC36438HSt.A1K(c41797Jnk, enumC40077Izr, "fbicon_resolve_icon_name", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "fbicon_resolve_icon_name");
            throw th;
        }
    }
}
