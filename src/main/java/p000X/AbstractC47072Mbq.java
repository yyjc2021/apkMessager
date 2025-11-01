package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mbq */
/* loaded from: classes9.dex */
public abstract class AbstractC47072Mbq {
    public static final InterfaceC50569OZe A00() {
        InterfaceC50569OZe interfaceC50569OZe;
        InterfaceC50569OZe interfaceC50569OZe2;
        C273418w c273418w = AbstractC47559MkP.A01;
        if (C18N.A1X(AbstractC93744aC.A0L(c273418w), 36320962171978776L)) {
            C47073Mbr c47073Mbr = Nh5.A08;
            InterfaceC50569OZe interfaceC50569OZe3 = Nh5.A06;
            interfaceC50569OZe2 = interfaceC50569OZe3;
            if (interfaceC50569OZe3 == null) {
                synchronized (c47073Mbr) {
                    OY0 oy0 = Nh5.A07;
                    AbstractC48721NNh.A00(oy0, "IABTabs.initializeStack_start");
                    AbstractC48721NNh.A00(oy0, "IABTabs.initializeStack.initializeDuringLinkClick");
                    Context context = AbstractC47483Mis.A00;
                    Nh5 nh5 = new Nh5(new NM0(AnonymousClass001.A09(), AbstractC47074Mbs.A00()));
                    Nh7 nh7 = Nh7.A00;
                    C24750yX.A0G(nh7, 0);
                    ((C49020Nf8) C272118f.A01(131501)).A00.add(nh7);
                    AbstractC48721NNh.A00(oy0, "IABTabs.initializeStack_end");
                    Nh5.A06 = nh5;
                    interfaceC50569OZe2 = nh5;
                }
            }
        } else {
            synchronized (C49124Nh4.class) {
                if (C49124Nh4.A08 == null) {
                    OY0 oy02 = C49124Nh4.A09;
                    AbstractC48721NNh.A00(oy02, "IABTabs.initializeStack_start");
                    AbstractC48721NNh.A00(oy02, "IABTabs.initializeStack.initializeDuringLinkClick");
                    NNK nnk = new NNK();
                    Context context2 = AbstractC47483Mis.A00;
                    MOP mopA00 = AbstractC47074Mbs.A00();
                    MQ4 mq4 = new MQ4();
                    mq4.A00 = mopA00;
                    mq4.A01 = AnonymousClass016.A00(C0RG.A0C, new C55321RfK(mq4, 0));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    NM0 nm0 = new NM0(AnonymousClass001.A09(), AbstractC47074Mbs.A00());
                    C49124Nh4 c49124Nh4 = new C49124Nh4();
                    c49124Nh4.A07 = AnonymousClass001.A0w();
                    c49124Nh4.A06 = null;
                    c49124Nh4.A01 = new C45000LIv(C18N.A08(AbstractC93744aC.A0L(c273418w), 36602437146253546L), 0, c49124Nh4);
                    c49124Nh4.A03 = C49124Nh4.A0A;
                    c49124Nh4.A05 = nnk;
                    c49124Nh4.A02 = mq4;
                    c49124Nh4.A04 = nm0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C49124Nh4.A08 = c49124Nh4;
                    ((C49020Nf8) C272118f.A01(131501)).A00.add(new OTJ() { // from class: X.Nh6
                        @Override // p000X.OTJ
                        public final void AG0() {
                            if (C49124Nh4.A08 != null) {
                                C49124Nh4.A08 = null;
                            }
                        }
                    });
                }
                interfaceC50569OZe = C49124Nh4.A08;
            }
            C24750yX.A0F(interfaceC50569OZe);
            interfaceC50569OZe2 = interfaceC50569OZe;
        }
        return interfaceC50569OZe2;
    }
}
