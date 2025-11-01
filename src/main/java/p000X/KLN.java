package p000X;

/* loaded from: classes8.dex */
public final class KLN implements InterfaceC44564Kyk {
    public final /* synthetic */ C41769JnE A00;
    public final /* synthetic */ C37307Hn3 A01;

    public KLN(C41769JnE c41769JnE, C37307Hn3 c37307Hn3) {
        this.A00 = c41769JnE;
        this.A01 = c37307Hn3;
    }

    @Override // p000X.InterfaceC44564Kyk
    public void C6E(EnumC39810IvH enumC39810IvH) {
        C24750yX.A0G(enumC39810IvH, 0);
        C37307Hn3 c37307Hn3 = this.A01;
        if (this.A00.A05) {
            DB2.A06(c37307Hn3.A01, c37307Hn3.A06, C43751KkZ.A00(enumC39810IvH, c37307Hn3, 19));
        } else {
            c37307Hn3.post(new RunnableC42989KTp(c37307Hn3));
            c37307Hn3.A0B.invoke(enumC39810IvH);
        }
    }

    @Override // p000X.InterfaceC44564Kyk
    public void CdZ() {
        this.A01.A08.invoke();
    }

    @Override // p000X.InterfaceC44564Kyk
    public void Cdj() {
        if (this.A00.A04) {
            C37307Hn3.A03(this.A01);
        }
    }

    @Override // p000X.InterfaceC44564Kyk
    public void Cdv() {
        this.A01.A09.invoke();
    }
}
