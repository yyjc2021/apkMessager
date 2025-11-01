package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class GmH implements HPB {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ AbstractC36523HXa A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C36624HaZ A03;
    public final /* synthetic */ InterfaceC44543KyP A04;
    public final /* synthetic */ InterfaceC44543KyP A05;
    public final /* synthetic */ Integer A06;

    public GmH(FbUserSession fbUserSession, AbstractC36523HXa abstractC36523HXa, C273418w c273418w, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, Integer num) {
        this.A06 = num;
        this.A05 = interfaceC44543KyP;
        this.A03 = c36624HaZ;
        this.A02 = c273418w;
        this.A00 = fbUserSession;
        this.A01 = abstractC36523HXa;
        this.A04 = interfaceC44543KyP2;
    }

    @Override // p000X.HPB
    public void Bpv() {
        InterfaceC44543KyP interfaceC44543KyP = this.A04;
        AbstractC36680HbT.A00(this.A03, C44871L9k.A01, interfaceC44543KyP);
    }

    @Override // p000X.HPB
    public void Bpw(EnumC32498FMq enumC32498FMq) {
        Integer num = C0RG.A01;
        Integer num2 = this.A06;
        if (num == num2) {
            InterfaceC44543KyP interfaceC44543KyP = this.A05;
            AbstractC36680HbT.A00(this.A03, C44871L9k.A01, interfaceC44543KyP);
        }
        C32996Fgv c32996Fgv = (C32996Fgv) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A00;
        c32996Fgv.A00(this.A01.A00, fbUserSession, new C35190Gmb(this.A03, this.A05), num2);
    }
}
