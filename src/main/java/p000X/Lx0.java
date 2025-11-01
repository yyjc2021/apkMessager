package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Lx0 extends AbstractC49313Nls {
    public C5RA A00;
    public NpZ A01;
    public C49511Npk A02;
    public C49495NpO A03;
    public C49459Nof A04;
    public C49460Nog A05;
    public C49496NpP A06;

    public static final Lx0 A00() {
        Lx0 lx0 = new Lx0();
        ((AbstractC49313Nls) lx0).A00 = "PaymentPinWebServiceHandler";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5RA c5raA0S = AbstractC44812L6r.A0S();
        C49459Nof c49459Nof = (C49459Nof) C272118f.A01(131829);
        C49511Npk c49511Npk = (C49511Npk) AbstractC272018e.A06(101337);
        C49460Nog c49460Nog = (C49460Nog) C272118f.A01(101303);
        NpZ npZ = (NpZ) AbstractC272018e.A06(100961);
        C49496NpP c49496NpP = (C49496NpP) AbstractC272018e.A06(100884);
        C49495NpO c49495NpO = (C49495NpO) AbstractC272018e.A06(100883);
        lx0.A00 = c5raA0S;
        lx0.A04 = c49459Nof;
        lx0.A02 = c49511Npk;
        lx0.A05 = c49460Nog;
        lx0.A01 = npZ;
        lx0.A06 = c49496NpP;
        lx0.A03 = c49495NpO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lx0;
    }
}
