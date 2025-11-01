package p000X;

/* renamed from: X.D4i */
/* loaded from: classes6.dex */
public final class C27790D4i {
    public final C0WC A00;
    public final C0WC A01;
    public final C0WC A02;
    public final C0WC A03;
    public final C0WC A04;
    public final C0WC A05;
    public final C0WC A06;
    public final C0WC A07;
    public final C0WC A08;
    public final C0WC A09;

    public C27790D4i() {
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A00 = c0vwA00;
        C0VW c0vwA002 = AbstractC07270Ab.A00(null);
        this.A01 = c0vwA002;
        C0VW c0vwA003 = AbstractC07270Ab.A00(C18170lm.A00);
        this.A03 = c0vwA003;
        C0VW c0vwA004 = AbstractC07270Ab.A00(null);
        this.A02 = c0vwA004;
        C0VW c0vwA005 = AbstractC07270Ab.A00(null);
        this.A04 = c0vwA005;
        this.A05 = c0vwA00;
        this.A06 = c0vwA002;
        this.A08 = c0vwA003;
        this.A07 = c0vwA004;
        this.A09 = c0vwA005;
    }

    public static Object A00(C273418w c273418w) {
        return ((C27790D4i) c273418w.A00.get()).A05.getValue();
    }

    public final void A01() {
        C2D2 c2d2;
        this.A04.D60(null);
        this.A00.D60(null);
        this.A01.D60(null);
        C0WC c0wc = this.A02;
        BTS bts = (BTS) c0wc.getValue();
        if (bts != null && (c2d2 = (C2D2) bts.A00) != null) {
            c2d2.close();
        }
        c0wc.D60(null);
        this.A03.D60(C18170lm.A00);
    }
}
