package p000X;

/* renamed from: X.RzP */
/* loaded from: classes11.dex */
public final class C56273RzP implements U8Z {

    /* renamed from: $t */
    public final int f3284$t;
    public final Object A00;

    public C56273RzP(Object obj, int i) {
        this.f3284$t = i;
        this.A00 = obj;
    }

    @Override // p000X.U8Z
    public /* bridge */ /* synthetic */ TC9 AIH(Object obj) {
        Object obj2;
        Object objA00;
        int i;
        AbstractC59278TlN abstractC59278TlN;
        switch (this.f3284$t) {
            case 1:
                obj2 = this;
                Integer num = C0RG.A01;
                SNC snc = new SNC();
                snc.A00 = num;
                objA00 = C59331TmP.A00(snc);
                i = 0;
                break;
            case 2:
            case 5:
            default:
                abstractC59278TlN = (AbstractC59278TlN) ((C56273RzP) this.A00).A00;
                return abstractC59278TlN.A00();
            case 3:
                obj2 = this;
                objA00 = new C59331TmP(new C56643SNa());
                i = 2;
                break;
            case 4:
                obj2 = this.A00;
                objA00 = new C59328TmL(new C59305Tlt());
                i = 6;
                break;
            case 6:
                obj2 = this;
                SNK snk = new SNK();
                snk.A00 = (TL3) obj;
                objA00 = C59331TmP.A00(snk);
                i = 5;
                break;
            case 7:
                SOZ soz = (SOZ) this.A00;
                long j = ((AbstractC57240SjS) obj).A00;
                return new TC9(new Tm1(soz, j), new C59328TmL(new C59305Tlt()));
            case 8:
                abstractC59278TlN = ((Tm1) this.A00).A01;
                return abstractC59278TlN.A00();
        }
        return new TC9(new C56273RzP(obj2, i), objA00);
    }
}
