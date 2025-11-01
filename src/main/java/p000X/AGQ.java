package p000X;

/* loaded from: classes5.dex */
public final class AGQ implements InterfaceC22124Ag8 {
    public C185738oN A00;

    @Override // p000X.InterfaceC22124Ag8
    public InterfaceC22335Ajw B1R(Long l) {
        C185738oN c185738oN = this.A00;
        long jA09 = AbstractC93754aD.A09(l);
        C273418w.A0G(c185738oN.A00);
        C4D5 c4d5A00 = C94794cD.A05.A00().A00(jA09);
        return c4d5A00 == null ? new C197689Ub() : new C197699Uc(c4d5A00);
    }

    @Override // p000X.InterfaceC22124Ag8
    public InterfaceC22335Ajw DCe() {
        C125245uy c125245uyA03 = ((C125205uu) C273418w.A0D(this.A00.A00)).A03(816069368);
        c125245uyA03.A7e("remote_mute_requested");
        c125245uyA03.A7e("remote_mute_request_sent");
        c125245uyA03.A7e("mute_complete");
        return new C197699Uc(c125245uyA03);
    }
}
