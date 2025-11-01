package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QZ0 {
    public int A00;
    public long A01;
    public long A02;
    public String A03;
    public C53597QQu A04;
    public QQW A05;
    public PhG A06;
    public QON A07;
    public RJO A08;
    public RJO A09;
    public RJO A0A;
    public RJM A0B;
    public QOG A0C;

    public QZ0(RJO rjo) {
        this.A00 = -1;
        this.A07 = rjo.A07;
        this.A06 = rjo.A06;
        this.A00 = rjo.A00;
        this.A03 = rjo.A03;
        this.A04 = rjo.A04;
        this.A05 = Qm5.A00(rjo.A05);
        this.A0B = rjo.A0B;
        this.A09 = rjo.A09;
        this.A08 = rjo.A08;
        this.A0A = rjo.A0A;
        this.A02 = rjo.A02;
        this.A01 = rjo.A01;
        this.A0C = rjo.A0C;
    }

    public RJO A00() {
        QON qon = this.A07;
        if (qon == null) {
            throw AnonymousClass001.A0P(AbstractC44809L6o.A00(536));
        }
        PhG phG = this.A06;
        if (phG == null) {
            throw AnonymousClass001.A0P("protocol == null");
        }
        int i = this.A00;
        if (i < 0) {
            throw C18O.A0V("code < 0: ", i);
        }
        String str = this.A03;
        if (str == null) {
            throw AnonymousClass001.A0P("message == null");
        }
        RJO rjo = new RJO();
        rjo.A07 = qon;
        rjo.A06 = phG;
        rjo.A00 = i;
        rjo.A03 = str;
        rjo.A04 = this.A04;
        rjo.A05 = new Qm5(this.A05);
        rjo.A0B = this.A0B;
        rjo.A09 = this.A09;
        rjo.A08 = this.A08;
        rjo.A0A = this.A0A;
        rjo.A02 = this.A02;
        rjo.A01 = this.A01;
        rjo.A0C = this.A0C;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rjo;
    }

    public QZ0() {
        this.A00 = -1;
        this.A05 = new QQW();
    }
}
