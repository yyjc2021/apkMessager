package p000X;

import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.JZq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40961JZq {
    public InterfaceC44177KsL A00;
    public final AnonymousClass473 A01;
    public final MEmuDataRepository A02;
    public final C0K4 A03;
    public final C0K4 A04;
    public final C0WF A05;
    public final C0WF A06;
    public final InterfaceC44177KsL A07;
    public final ImagineMEmuParams A08;
    public final C0WC A09;
    public final C0WC A0A;

    /* JADX WARN: Multi-variable type inference failed */
    public C40961JZq(AnonymousClass473 anonymousClass473, MEmuDataRepository mEmuDataRepository, ImagineMEmuParams imagineMEmuParams) {
        InterfaceC44177KsL knv;
        KNU knu;
        C24750yX.A0G(anonymousClass473, 2);
        this.A08 = imagineMEmuParams;
        this.A01 = anonymousClass473;
        this.A02 = mEmuDataRepository;
        Integer num = C0RG.A0C;
        this.A04 = AnonymousClass016.A00(num, C43746KkU.A00(this, 33));
        this.A03 = AnonymousClass016.A00(num, C43746KkU.A00(this, 32));
        int iIntValue = imagineMEmuParams.A03.intValue();
        if (iIntValue == 2) {
            knv = new KNV(KNH.A00, C42836KNh.A00, false, true);
        } else if (iIntValue != 3) {
            if (iIntValue != 4) {
                KNT knt = new KNT();
                knt.A00 = false;
                knu = knt;
            } else {
                KNU knu2 = new KNU();
                knu2.A00 = false;
                knu = knu2;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            knv = knu;
        } else {
            knv = KNW.A00;
        }
        InterfaceC44177KsL interfaceC44177KsL = knv;
        this.A07 = interfaceC44177KsL;
        C0VW c0vwA00 = AbstractC07270Ab.A00(interfaceC44177KsL);
        this.A0A = c0vwA00;
        this.A06 = AbstractC22352AkD.A0z(c0vwA00);
        C0VW c0vwA002 = AbstractC07270Ab.A00(interfaceC44177KsL);
        this.A09 = c0vwA002;
        this.A05 = AbstractC22352AkD.A0z(c0vwA002);
        this.A00 = interfaceC44177KsL;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e8, code lost:
    
        if ((r4 instanceof p000X.KND) == false) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ed  */
    /* JADX WARN: Type inference failed for: r3v22, types: [X.KNU, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6, types: [X.KsJ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00() {
        InterfaceC44177KsL c42829KNa;
        InterfaceC44175KsJ interfaceC44175KsJ;
        KND knd;
        InterfaceC44177KsL knv;
        InterfaceC44175KsJ interfaceC44175KsJ2;
        InterfaceC44177KsL c42830KNb;
        KNT knt;
        InterfaceC44177KsL interfaceC44177KsL = this.A00;
        if (interfaceC44177KsL instanceof KNY) {
            if (this.A08.A03 == C0RG.A0Y) {
                ?? knu = new KNU();
                knu.A00 = false;
                knt = knu;
            } else {
                KNT knt2 = new KNT();
                knt2.A00 = false;
                knt = knt2;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42830KNb = knt;
        } else {
            if (interfaceC44177KsL instanceof KNT) {
                interfaceC44175KsJ2 = ((KNT) interfaceC44177KsL).A00 ? !C18P.A1Z(this.A03) ? KNE.A00 : KNI.A00 : KNH.A00;
            } else {
                if (!(interfaceC44177KsL instanceof KNU)) {
                    if (interfaceC44177KsL instanceof KNV) {
                        KNV knv2 = (KNV) interfaceC44177KsL;
                        InterfaceC44175KsJ interfaceC44175KsJ3 = knv2.A00;
                        if (C24750yX.areEqual(interfaceC44175KsJ3, KNH.A00)) {
                            interfaceC44175KsJ = C18P.A1Z(this.A03) ? KNI.A00 : KNE.A00;
                        } else if (!C24750yX.areEqual(interfaceC44175KsJ3, KNF.A00)) {
                            if (!C24750yX.areEqual(interfaceC44175KsJ3, KNE.A00)) {
                                if (C24750yX.areEqual(interfaceC44175KsJ3, KNI.A00)) {
                                    if (C18P.A1Z(this.A03)) {
                                        interfaceC44175KsJ = KNJ.A00;
                                    } else {
                                        C1BN.A0A();
                                        if (!C18N.A1X(C1CO.A08(), 36324071727912122L)) {
                                            KND knd2 = new KND();
                                            knd2.A00 = false;
                                            knd2.A01 = false;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            knd = knd2;
                                            knv = new KNV(knd, !(interfaceC44175KsJ3 instanceof KNF) ? C42838KNj.A00 : knv2.A01, knv2.A02, knv2.A03);
                                            c42829KNa = knv;
                                        }
                                    }
                                } else if (!C24750yX.areEqual(interfaceC44175KsJ3, KNJ.A00)) {
                                }
                                interfaceC44175KsJ = KNG.A00;
                            }
                        }
                        InterfaceC44175KsJ interfaceC44175KsJ4 = interfaceC44175KsJ;
                        knd = interfaceC44175KsJ4;
                        if (interfaceC44175KsJ4 == 0) {
                            knv = C18P.A1Z(this.A04) ? new C42829KNa(this.A02.A06()) : KNW.A00;
                        } else {
                            knv = new KNV(knd, !(interfaceC44175KsJ3 instanceof KNF) ? C42838KNj.A00 : knv2.A01, knv2.A02, knv2.A03);
                        }
                        c42829KNa = knv;
                    } else if (interfaceC44177KsL instanceof KNW) {
                        c42829KNa = C18P.A1Z(this.A04) ? new C42829KNa(this.A02.A06()) : new C42830KNb(C42844KNp.A00);
                    } else {
                        c42830KNb = interfaceC44177KsL instanceof C42829KNa ? new C42830KNb(C42844KNp.A00) : interfaceC44177KsL instanceof C42830KNb ? KNZ.A00 : KNX.A00;
                    }
                    A02(c42829KNa);
                }
                if (((KNU) interfaceC44177KsL).A00) {
                }
            }
            c42830KNb = new KNV(interfaceC44175KsJ2, C42836KNh.A00, false, false);
        }
        c42829KNa = c42830KNb;
        A02(c42829KNa);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
    
        if ((((p000X.KNV) r1).A00 instanceof p000X.KNJ) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01() {
        InterfaceC44175KsJ interfaceC44175KsJ;
        InterfaceC44177KsL c42829KNa;
        InterfaceC44177KsL interfaceC44177KsL = this.A00;
        if (!(interfaceC44177KsL instanceof KNV)) {
            if (interfaceC44177KsL instanceof KNW) {
                if (C18P.A1Z(this.A03)) {
                    interfaceC44175KsJ = KNI.A00;
                } else if (C18P.A1Z(this.A04)) {
                    c42829KNa = new C42829KNa(this.A02.A02);
                } else {
                    interfaceC44175KsJ = KNE.A00;
                }
                c42829KNa = new KNV(interfaceC44175KsJ, C42836KNh.A00, false, false);
            } else {
                c42829KNa = KNY.A00;
            }
        }
        A02(c42829KNa);
    }

    public final void A02(InterfaceC44177KsL interfaceC44177KsL) {
        C24750yX.A0G(interfaceC44177KsL, 0);
        if (this.A00.getClass() != interfaceC44177KsL.getClass()) {
            while (!AbstractC22355AkG.A1a(interfaceC44177KsL, this.A09)) {
            }
        }
        this.A00 = interfaceC44177KsL;
        while (!AbstractC22355AkG.A1a(interfaceC44177KsL, this.A0A)) {
        }
    }
}
