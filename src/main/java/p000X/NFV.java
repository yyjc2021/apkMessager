package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NFV {
    public Context A00;
    public C273418w A01;
    public OV4 A02;
    public C0K4 A03;
    public C0K4 A04;
    public C0K4 A05;
    public C0K4 A06;
    public C0K4 A07;
    public C0K4 A08;
    public C0K4 A09;
    public C0K4 A0A;
    public C0K4 A0B;
    public C0K4 A0C;
    public C0K4 A0D;

    /* JADX WARN: Multi-variable type inference failed */
    public static final OV5 A00(NFV nfv) {
        O18 o18;
        nfv.A0D.getValue();
        if (C18N.A0B(C1CO.A08(), 36604301162257547L) == 1) {
            A2L a2l = (A2L) C272118f.A01(69194);
            C24750yX.A0G(a2l, 1);
            AO3 ao3 = new AO3();
            ao3.A00 = a2l;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            o18 = ao3;
        } else {
            o18 = new O18();
        }
        return o18;
    }

    public static void A01(Context context, NFV nfv) {
        nfv.A00 = context;
        Integer num = C0RG.A01;
        nfv.A0D = AnonymousClass016.A00(num, OOJ.A00);
        nfv.A01 = C273518x.A00(131140);
        nfv.A09 = AnonymousClass016.A00(num, new C187658sI(nfv, 39));
        nfv.A08 = AnonymousClass016.A00(num, OOH.A00);
        nfv.A04 = AnonymousClass016.A00(num, new C187658sI(nfv, 36));
        nfv.A0A = AnonymousClass016.A00(num, new C187658sI(nfv, 40));
        nfv.A07 = AnonymousClass016.A00(num, new C187658sI(nfv, 38));
        nfv.A03 = AnonymousClass016.A00(num, new C187658sI(nfv, 35));
        nfv.A05 = AnonymousClass016.A00(num, OOG.A00);
        nfv.A06 = AnonymousClass016.A00(num, new C187658sI(nfv, 37));
        nfv.A0B = AnonymousClass016.A00(num, OOI.A00);
        nfv.A0C = AnonymousClass016.A00(num, new C187658sI(nfv, 41));
    }

    public void A02() {
        NF2 nf2;
        C0K4 c0k4 = this.A0A;
        if (!c0k4.isInitialized() || (nf2 = (NF2) c0k4.getValue()) == null) {
            return;
        }
        nf2.A00.close();
    }
}
