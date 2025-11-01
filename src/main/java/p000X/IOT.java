package p000X;

/* loaded from: classes8.dex */
public final class IOT extends C1H4 {
    public final C1GB A00;
    public final C1GB A01;

    public IOT(C1GB c1gb, C1GB c1gb2) {
        this.A01 = c1gb;
        this.A00 = c1gb2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0I);
        C29X c29xA00 = AbstractC120875mq.A00(C29X.A02, 0.0f);
        C41681s6 c41681s6 = c2h4A0V.A00;
        AbstractC165627oS.A1I(this.A01, c41681s6, AbstractC165627oS.A0V(c41681s6), c2h4A0V, c29xA00);
        return AbstractC165617oR.A0H(this.A00, c41681s6A0I, c2h4A0V);
    }
}
