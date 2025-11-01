package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.mapbox.mapboxsdk.C0424R;
import java.io.IOException;
import java.util.Iterator;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.TlO */
/* loaded from: classes11.dex */
public abstract class AbstractC59279TlO implements InterfaceC60127U9r {
    public int A00 = 0;
    public Object A01;
    public Object A02;
    public boolean A03;
    public boolean A04;

    public static void A04(AbstractC59279TlO abstractC59279TlO, U8X u8x, int i) {
        abstractC59279TlO.A08(i, new C59328TmL(u8x));
    }

    public static void A05(C59330TmN c59330TmN, Class cls, int i) {
        c59330TmN.A00(new TmQ(cls), i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:884:0x0a2e, code lost:
    
        if (r0.A01 != false) goto L885;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:730:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:869:0x09d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06() {
        Object tmQ;
        int i;
        int i2;
        int i3;
        C59331TmP c59331TmP;
        Object tmQ2;
        C59328TmL c59328TmL;
        Number number;
        boolean zA05;
        SNA sna;
        Object objA00;
        int i4;
        int i5;
        int i6;
        int i7;
        Object objA01;
        Object objA002;
        SOD sod;
        int i8;
        int i9;
        C57192SiO c57192SiO;
        Sfh sfh;
        C57192SiO c57192SiO2;
        InterfaceC60129U9t interfaceC60129U9tA09;
        Object c59331TmP2;
        int i10;
        int i11;
        SOB sob;
        Object tmQ3;
        SOB sob2;
        Object c59328TmL2;
        SOH soh;
        SOH soh2;
        if (this instanceof SO9) {
            SO9 so9 = (SO9) this;
            int i12 = ((AbstractC59279TlO) so9).A00;
            if (i12 == 0) {
                A04(so9, new C59304Tls(), 1);
                return;
            }
            if (i12 != 1) {
                i5 = 3;
                if (i12 != 3) {
                    if (i12 == 4) {
                        A04(so9, new C59304Tls(), 5);
                        return;
                    }
                    i6 = 9;
                    soh2 = so9;
                    soh2 = so9;
                    if (i12 != 5) {
                        if (i12 != 8 && i12 != 9) {
                            return;
                        }
                        soh2.A07(i5);
                        return;
                    }
                    TLR tlr = (TLR) ((AbstractC59279TlO) so9).A01;
                    so9.A00 = tlr;
                    TLR tlr2 = so9.A01;
                    soh = so9;
                    if (tlr != tlr2) {
                        so9.A01 = tlr;
                        SNF snf = new SNF();
                        snf.A00 = tlr;
                        so9.A08(8, C59331TmP.A00(snf));
                        return;
                    }
                    soh.A07(i6);
                    return;
                }
            } else {
                so9.A01 = (TLR) ((AbstractC59279TlO) so9).A01;
            }
            so9.A08(4, new TmQ());
            return;
        }
        if (this instanceof SOA) {
            SOA soa = (SOA) this;
            int i13 = ((AbstractC59279TlO) soa).A00;
            int i14 = 1;
            if (i13 == 0) {
                c59328TmL2 = new C59328TmL(new C59295Tlj());
            } else {
                if (i13 != 1) {
                    return;
                }
                C58412TDu c58412TDu = (C58412TDu) ((AbstractC59279TlO) soa).A01;
                soa.A00 = c58412TDu;
                if (c58412TDu.A0A) {
                    C1O0 c1o0 = c58412TDu.A04;
                    soa.A02 = c1o0;
                    C72403Ug c72403Ug = (C72403Ug) c1o0.A03.A00.get(c1o0.A00(c1o0.A01));
                    soa.A01 = c72403Ug;
                    if (c72403Ug == null) {
                        c72403Ug = soa.A02.A02.A00;
                        if (c72403Ug == null) {
                            c72403Ug = C72403Ug.A0K;
                        }
                        soa.A01 = c72403Ug;
                    }
                    C59351Tmn c59351Tmn = c72403Ug.A07;
                    C30441Nv c30441Nv = c72403Ug.A05;
                    C30441Nv c30441Nv2 = c72403Ug.A04;
                    SO1 so1 = new SO1();
                    so1.A02 = c59351Tmn;
                    so1.A01 = c30441Nv;
                    so1.A00 = c30441Nv2;
                    c59328TmL2 = C59331TmP.A00(so1);
                    i14 = 13;
                } else {
                    i = 14;
                    sob2 = soa;
                }
            }
            soa.A08(i14, c59328TmL2);
            return;
        }
        if (this instanceof SOC) {
            SOC soc = (SOC) this;
            int i15 = ((AbstractC59279TlO) soc).A00;
            int i16 = 2;
            if (i15 != 0) {
                i = 1;
                if (i15 == 1) {
                    tmQ3 = new TmQ(C56644SNb.class);
                } else {
                    if (i15 == 2) {
                        C56644SNb c56644SNb = (C56644SNb) ((AbstractC59279TlO) soc).A01;
                        soc.A02 = c56644SNb;
                        soc.A00 = c56644SNb.A00;
                        A04(soc, new C59300Tlo(), 5);
                        return;
                    }
                    i16 = 18;
                    sob2 = soc;
                    if (i15 == 5) {
                        TLF tlf = (TLF) ((AbstractC59279TlO) soc).A01;
                        soc.A04 = tlf;
                        C1O1 c1o1 = tlf.A03;
                        soc.A06 = c1o1;
                        soc.A01 = new TmO();
                        soc.A07 = C59351Tmn.A00(c1o1);
                        while (soc.A07.hasNext()) {
                            Sfj sfj = (Sfj) soc.A07.next();
                            soc.A05 = sfj;
                            C58380TCg c58380TCg = (C58380TCg) sfj.A01;
                            soc.A03 = c58380TCg;
                            if (c58380TCg.A00 <= soc.A00) {
                                TmO tmO = soc.A01;
                                String str = (String) sfj.A00;
                                SNE sne = new SNE();
                                sne.A00 = str;
                                tmO.A00(C59331TmP.A00(sne));
                                tmO.A00(new C59331TmP(new C56657SNo(c58380TCg.A01)));
                            }
                        }
                        tmQ3 = soc.A01;
                    } else if (i15 != 18) {
                        return;
                    }
                }
            }
            soc.A08(i16, tmQ3);
            return;
        }
        if (this instanceof SO6) {
            SO6 so6 = (SO6) this;
            int i17 = ((AbstractC59279TlO) so6).A00;
            if (i17 != 0) {
                i = 1;
                if (i17 != 1) {
                    if (i17 == 2) {
                        so6.A08(3, new C59329TmM(new SOT(), C56659SNq.class));
                        return;
                    }
                    i2 = 6;
                    sob2 = so6;
                    sob2 = so6;
                    if (i17 == 3) {
                        C56659SNq c56659SNq = (C56659SNq) so6.A01;
                        so6.A00 = c56659SNq;
                        sob = so6;
                        if (c56659SNq.A00) {
                            so6.A08(5, new C59331TmP(new SO2(false, "periodic_ping")));
                            return;
                        }
                        sob.A07(i2);
                        return;
                    }
                    if (i17 != 5 && i17 != 6) {
                        return;
                    }
                }
            }
            SOM som = new SOM();
            som.A01 = "HEADERS_PERIODIC_PING";
            som.A00 = 900000L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            so6.A08(2, new C59329TmM(som, C56657SNo.class));
            return;
        }
        if (!(this instanceof SO5)) {
            if (this instanceof SOD) {
                SOD sod2 = (SOD) this;
                int i18 = ((AbstractC59279TlO) sod2).A00;
                i4 = 1;
                sod = sod2;
                switch (i18) {
                    case 0:
                    case 1:
                        C59330TmN c59330TmN = new C59330TmN();
                        A05(c59330TmN, SO4.class, 0);
                        A05(c59330TmN, C56668SNz.class, 1);
                        i8 = 2;
                        interfaceC60129U9tA09 = c59330TmN;
                        sod2.A08(i8, interfaceC60129U9tA09);
                        return;
                    case 2:
                        Sfg sfg = (Sfg) ((AbstractC59279TlO) sod2).A01;
                        sod2.A04 = sfg;
                        sod2.A05 = (AbstractC57240SjS) sfg.A01;
                        if (sfg.A00 != 1) {
                            i9 = 16;
                        } else {
                            C57192SiO c57192SiO3 = sod2.A02;
                            if (c57192SiO3 != null && (!c57192SiO3.A06)) {
                                C59325TmI c59325TmI = new C59325TmI();
                                c59325TmI.A00 = c57192SiO3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                i8 = 5;
                                interfaceC60129U9tA09 = c59325TmI;
                                sod2.A08(i8, interfaceC60129U9tA09);
                                return;
                            }
                            i9 = 7;
                        }
                        sod2.A07(i9);
                        return;
                    case 3:
                    case 4:
                    case 6:
                    case 9:
                    case 11:
                    case 12:
                    case 17:
                    case 18:
                    case 20:
                    case 21:
                    case 23:
                    case 24:
                    case 26:
                    case 31:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    case 36:
                    default:
                        return;
                    case 5:
                        sod2.A02 = null;
                        c57192SiO2 = sod2.A01;
                        if (c57192SiO2 != null || !(!c57192SiO2.A06)) {
                            i9 = 10;
                            sod2.A07(i9);
                            return;
                        }
                        C59325TmI c59325TmI2 = new C59325TmI();
                        c59325TmI2.A00 = c57192SiO2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        i8 = 8;
                        interfaceC60129U9tA09 = c59325TmI2;
                        sod2.A08(i8, interfaceC60129U9tA09);
                        return;
                    case 7:
                        c57192SiO2 = sod2.A01;
                        if (c57192SiO2 != null) {
                            break;
                        }
                        i9 = 10;
                        sod2.A07(i9);
                        return;
                    case 8:
                        sod2.A01 = null;
                        C56668SNz c56668SNz = (C56668SNz) sod2.A04.A01;
                        sod2.A09 = c56668SNz;
                        sfh = c56668SNz.A00;
                        sod2.A07 = sfh;
                        if (sfh != null) {
                            i9 = 15;
                            sod2.A07(i9);
                            return;
                        } else {
                            i8 = 13;
                            interfaceC60129U9tA09 = sod2.A0B(sfh, "cancelled");
                            sod2.A08(i8, interfaceC60129U9tA09);
                            return;
                        }
                    case 10:
                        C56668SNz c56668SNz2 = (C56668SNz) sod2.A04.A01;
                        sod2.A09 = c56668SNz2;
                        sfh = c56668SNz2.A00;
                        sod2.A07 = sfh;
                        if (sfh != null) {
                        }
                        break;
                    case 13:
                        i8 = 14;
                        interfaceC60129U9tA09 = sod2.A09(sod2.A07);
                        sod2.A08(i8, interfaceC60129U9tA09);
                        return;
                    case 14:
                    case 15:
                        i9 = 38;
                        sod2.A07(i9);
                        return;
                    case 16:
                        if (sod2.A04.A00 != 0) {
                            i9 = 37;
                        } else {
                            SO4 so4 = (SO4) sod2.A05;
                            sod2.A0A = so4;
                            Sfh sfh2 = so4.A00;
                            sod2.A08 = sfh2;
                            if (sfh2 == null) {
                                Integer num = C0RG.A01;
                                SOK sok = new SOK();
                                sok.A00 = num;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                i8 = 19;
                                interfaceC60129U9tA09 = new C59329TmM(sok, C56658SNp.class);
                                sod2.A08(i8, interfaceC60129U9tA09);
                                return;
                            }
                            i9 = 22;
                        }
                        sod2.A07(i9);
                        return;
                    case 19:
                        C56658SNp c56658SNp = (C56658SNp) ((AbstractC59279TlO) sod2).A01;
                        sod2.A06 = c56658SNp;
                        sod2.A08 = c56658SNp.A00;
                        c57192SiO = sod2.A0A.A01 != C1O2.NORMAL ? sod2.A02 : sod2.A01;
                        sod2.A00 = c57192SiO;
                        if (c57192SiO == null) {
                            i9 = 28;
                            if (!(!c57192SiO.A06)) {
                                i9 = 33;
                            }
                        }
                        sod2.A07(i9);
                        return;
                    case 22:
                        if (sod2.A0A.A01 != C1O2.NORMAL) {
                        }
                        sod2.A00 = c57192SiO;
                        if (c57192SiO == null) {
                        }
                        sod2.A07(i9);
                        return;
                    case 25:
                        if (sod2.A0A.A01 == C1O2.NORMAL) {
                            sod2.A02 = null;
                        } else {
                            sod2.A01 = null;
                        }
                        i8 = 27;
                        interfaceC60129U9tA09 = sod2.A0B(sod2.A08, "canceling_previous_with_force_fetch");
                        sod2.A08(i8, interfaceC60129U9tA09);
                        return;
                    case 27:
                        i9 = 32;
                        sod2.A07(i9);
                        return;
                    case 28:
                        i8 = 29;
                        interfaceC60129U9tA09 = sod2.A0B(sod2.A08, "cancel_already_ongoing");
                        sod2.A08(i8, interfaceC60129U9tA09);
                        return;
                    case 29:
                        i8 = 30;
                        interfaceC60129U9tA09 = sod2.A09(sod2.A08);
                        sod2.A08(i8, interfaceC60129U9tA09);
                        return;
                    case 30:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                        break;
                    case 32:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                        SO4 so42 = sod2.A0A;
                        C1O2 c1o2 = so42.A01;
                        String str2 = so42.A02;
                        Sfh sfh3 = sod2.A08;
                        SO5 so5 = new SO5();
                        so5.A04 = c1o2;
                        so5.A07 = str2;
                        so5.A02 = sfh3;
                        C59326TmJ c59326TmJ = new C59326TmJ();
                        c59326TmJ.A00 = so5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        i8 = 34;
                        interfaceC60129U9tA09 = c59326TmJ;
                        sod2.A08(i8, interfaceC60129U9tA09);
                        return;
                    case 34:
                        C57192SiO c57192SiO4 = (C57192SiO) ((AbstractC59279TlO) sod2).A01;
                        sod2.A03 = c57192SiO4;
                        if (sod2.A0A.A01 != C1O2.NORMAL) {
                            sod2.A01 = c57192SiO4;
                            sod = sod2;
                            break;
                        } else {
                            sod2.A02 = c57192SiO4;
                            sod = sod2;
                            break;
                        }
                }
            } else {
                if (this instanceof SO7) {
                    SO7 so7 = (SO7) this;
                    int i19 = ((AbstractC59279TlO) so7).A00;
                    int i20 = 2;
                    if (i19 == 0 || i19 == 1) {
                        C59330TmN c59330TmN2 = new C59330TmN();
                        c59330TmN2.A00(new TmQ(C56648SNf.class), 0);
                        A05(c59330TmN2, C56653SNk.class, 1);
                        objA002 = c59330TmN2;
                    } else {
                        if (i19 == 2) {
                            A04(so7, new C59295Tlj(), 3);
                            return;
                        }
                        i20 = 5;
                        if (i19 != 3) {
                            if (i19 == 5) {
                                so7.A07(1);
                                return;
                            }
                            return;
                        } else {
                            C58412TDu c58412TDu2 = (C58412TDu) so7.A01;
                            so7.A00 = c58412TDu2;
                            C1O0 c1o02 = c58412TDu2.A04;
                            SNP snp = new SNP();
                            snp.A00 = c1o02;
                            objA002 = C59331TmP.A00(snp);
                        }
                    }
                    so7.A08(i20, objA002);
                    return;
                }
                if (!(this instanceof SOH)) {
                    if (this instanceof SO8) {
                        SO8 so8 = (SO8) this;
                        int i21 = ((AbstractC59279TlO) so8).A00;
                        int i22 = 2;
                        if (i21 != 0 && i21 != 1) {
                            if (i21 == 2) {
                                A04(so8, so8.A01, 3);
                                return;
                            }
                            i = 7;
                            int i23 = 5;
                            if (i21 != 3) {
                                i2 = 14;
                                sob = so8;
                                if (i21 != 5) {
                                    i23 = 12;
                                    i4 = 10;
                                    if (i21 != 10) {
                                        sob = so8;
                                        if (i21 == 7) {
                                            boolean zIsEmpty = new C30441Nv(so8.A00.A00.A00).A00.isEmpty();
                                            sod = so8;
                                            if (zIsEmpty) {
                                                SNA sna2 = new SNA();
                                                sna2.A00 = false;
                                                so8.A08(8, C59331TmP.A00(sna2));
                                                return;
                                            }
                                        } else if (i21 != 8) {
                                            i22 = 13;
                                            if (i21 != 12) {
                                                if (i21 == 13) {
                                                    so8.A07(1);
                                                    return;
                                                }
                                                return;
                                            } else {
                                                Integer num2 = C0RG.A00;
                                                SNC snc = new SNC();
                                                snc.A00 = num2;
                                                sna = snc;
                                            }
                                        }
                                    } else {
                                        Iterator it = new C30441Nv(so8.A00.A00.A00).iterator();
                                        long jMin = Long.MAX_VALUE;
                                        while (it.hasNext()) {
                                            jMin = Math.min(((Sh0) it.next()).A00, jMin);
                                        }
                                        long jMax = Math.max(jMin, 600000L);
                                        SOM som2 = new SOM();
                                        som2.A01 = "cs_periodic_ping";
                                        som2.A00 = jMax;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        objA00 = new C59329TmM(som2, C56657SNo.class);
                                    }
                                }
                                sob.A07(i2);
                                return;
                            }
                            TD6 td6 = (TD6) ((AbstractC59279TlO) so8).A01;
                            so8.A00 = td6;
                            sob2 = so8;
                            if (!td6.A02) {
                                SNA sna3 = new SNA();
                                sna3.A00 = false;
                                objA00 = C59331TmP.A00(sna3);
                            }
                            so8.A08(i23, objA00);
                            return;
                        }
                        SNA sna4 = new SNA();
                        sna4.A00 = true;
                        sna = sna4;
                        so8.A08(i22, C59331TmP.A00(sna));
                        return;
                    }
                    if (!(this instanceof SOE)) {
                        SOB sob3 = (SOB) this;
                        int i24 = ((AbstractC59279TlO) sob3).A00;
                        int i25 = 2;
                        if (i24 != 0) {
                            i = 1;
                            if (i24 == 1) {
                                tmQ = new TmQ(C56643SNa.class);
                            } else {
                                if (i24 == 2) {
                                    A04(sob3, new C59296Tlk(), 3);
                                    return;
                                }
                                i25 = 8;
                                if (i24 != 3) {
                                    i2 = 16;
                                    if (i24 == 8) {
                                        C56660SNr c56660SNr = (C56660SNr) ((AbstractC59279TlO) sob3).A01;
                                        sob3.A00 = c56660SNr;
                                        if (c56660SNr != null) {
                                            sob = sob3;
                                        }
                                        A04(sob3, new C59308Tlw(), 10);
                                        return;
                                    }
                                    i25 = 14;
                                    sob2 = sob3;
                                    if (i24 == 10) {
                                        C72403Ug c72403Ug2 = (C72403Ug) ((AbstractC59279TlO) sob3).A01;
                                        sob3.A04 = c72403Ug2;
                                        String str3 = c72403Ug2.A09;
                                        Integer num3 = C0RG.A00;
                                        SNY sny = new SNY();
                                        sny.A02 = 0;
                                        sny.A00 = 0;
                                        sny.A04 = 0;
                                        sny.A03 = 0;
                                        sny.A01 = 0;
                                        sny.A06 = str3;
                                        sny.A05 = num3;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        sob3.A01 = sny;
                                        tmQ = new C59331TmP(sny);
                                    } else if (i24 != 14) {
                                        i25 = 17;
                                        sob2 = sob3;
                                        if (i24 != 16) {
                                            if (i24 != 17) {
                                                switch (i24) {
                                                    case 19:
                                                        TD6 td62 = sob3.A02;
                                                        SNB snb = new SNB();
                                                        snb.A00 = td62;
                                                        C59331TmP c59331TmPA00 = C59331TmP.A00(snb);
                                                        i3 = 20;
                                                        c59331TmP = c59331TmPA00;
                                                        break;
                                                    case 20:
                                                        if (!sob3.A02.A03) {
                                                            SO8 so82 = new SO8();
                                                            C59326TmJ c59326TmJ2 = new C59326TmJ();
                                                            c59326TmJ2.A00 = so82;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            i3 = 21;
                                                            c59331TmP = c59326TmJ2;
                                                            break;
                                                        } else {
                                                            sob3.A07(22);
                                                            return;
                                                        }
                                                    case 21:
                                                    case 22:
                                                        break;
                                                    default:
                                                        return;
                                                }
                                            } else {
                                                sob3.A02 = (TD6) ((AbstractC59279TlO) sob3).A01;
                                                Integer num4 = C0RG.A00;
                                                SNC snc2 = new SNC();
                                                snc2.A00 = num4;
                                                C59331TmP c59331TmPA002 = C59331TmP.A00(snc2);
                                                i3 = 19;
                                                c59331TmP = c59331TmPA002;
                                            }
                                            sob3.A08(i3, c59331TmP);
                                            return;
                                        }
                                        tmQ = new C59328TmL(new C59296Tlk());
                                    }
                                } else {
                                    TD6 td63 = (TD6) ((AbstractC59279TlO) sob3).A01;
                                    sob3.A03 = td63;
                                    sob2 = sob3;
                                    if (td63.A02) {
                                        tmQ = new C59329TmM(new SOS(), C56660SNr.class);
                                    }
                                }
                            }
                        }
                        sob3.A08(i25, tmQ);
                        return;
                    }
                    SOE soe = (SOE) this;
                    int i26 = ((AbstractC59279TlO) soe).A00;
                    int i27 = 2;
                    if (i26 != 0) {
                        i = 1;
                        if (i26 != 1) {
                            int i28 = 4;
                            if (i26 != 2) {
                                i27 = 32;
                                if (i26 != 4) {
                                    i28 = 82;
                                    sob2 = soe;
                                    if (i26 == 35) {
                                        C72403Ug c72403Ug3 = (C72403Ug) ((AbstractC59279TlO) soe).A01;
                                        soe.A0G = c72403Ug3;
                                        soe.A03 = 0;
                                        soe.A04 = 0;
                                        soe.A00 = 0;
                                        TmO tmO2 = new TmO();
                                        soe.A06 = tmO2;
                                        soe.A01 = 0;
                                        int i29 = 0;
                                        TmO tmO3 = tmO2;
                                        while (true) {
                                            C30441Nv c30441Nv3 = soe.A0I;
                                            if (i29 >= c30441Nv3.A00.size()) {
                                                break;
                                            }
                                            C46465M2x c46465M2x = (C46465M2x) c30441Nv3.A00.get(i29);
                                            soe.A0B = c46465M2x;
                                            soe.A09 = (SOR) ((AbstractC56666SNx) c46465M2x).A00;
                                            if (c46465M2x.A03) {
                                                soe.A04++;
                                            } else {
                                                soe.A00++;
                                            }
                                            String strSubstring = c46465M2x.A02;
                                            if (strSubstring != null) {
                                                if (strSubstring.startsWith("for (;;);")) {
                                                    strSubstring = strSubstring.substring(9);
                                                }
                                                try {
                                                    zA05 = C3LH.A01.A00(strSubstring).A05(AbstractC93724aA.A00(471));
                                                } catch (IOException unused) {
                                                }
                                            } else {
                                                zA05 = false;
                                            }
                                            if (zA05) {
                                                soe.A03++;
                                            }
                                            C46465M2x c46465M2x2 = soe.A0B;
                                            String str4 = c46465M2x2.A01;
                                            if (str4 == null) {
                                                str4 = null;
                                            }
                                            String str5 = soe.A09.A01.A01;
                                            c72403Ug3 = soe.A0G;
                                            String str6 = c72403Ug3.A09;
                                            int i30 = c46465M2x2.A00;
                                            boolean z = c46465M2x2.A03;
                                            TmO tmO4 = soe.A06;
                                            SNZ snz = new SNZ();
                                            snz.A06 = z;
                                            snz.A03 = str5;
                                            snz.A04 = str5;
                                            snz.A01 = str6;
                                            snz.A02 = str4;
                                            snz.A00 = i30;
                                            snz.A05 = zA05;
                                            tmO4.A00(C59331TmP.A00(snz));
                                            i29 = soe.A01 + 1;
                                            soe.A01 = i29;
                                            tmO3 = tmO4;
                                        }
                                        int i31 = soe.A00;
                                        int i32 = soe.A04;
                                        int i33 = soe.A02;
                                        int i34 = soe.A03;
                                        String str7 = c72403Ug3.A09;
                                        Integer num5 = C0RG.A01;
                                        SNY sny2 = new SNY();
                                        sny2.A02 = i32 + i31 + i33;
                                        sny2.A00 = i31;
                                        sny2.A04 = i32;
                                        sny2.A03 = i34;
                                        sny2.A01 = i33;
                                        sny2.A06 = str7;
                                        sny2.A05 = num5;
                                        tmO3.A00(C59331TmP.A00(sny2));
                                        c59328TmL = tmO3;
                                        if (i34 > 0) {
                                            tmO3.A00(new C59331TmP(new C56649SNg()));
                                            c59328TmL = tmO3;
                                        }
                                    } else if (i26 != 82) {
                                        if (i26 == 32) {
                                            soe.A08(33, soe.A08);
                                            return;
                                        } else {
                                            if (i26 == 33) {
                                                soe.A0I = (C30441Nv) ((AbstractC59279TlO) soe).A01;
                                                A04(soe, new C59308Tlw(), 35);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                } else {
                                    TD6 td64 = (TD6) ((AbstractC59279TlO) soe).A01;
                                    soe.A0E = td64;
                                    sob2 = soe;
                                    if (td64.A02) {
                                        TBI tbi = td64.A00;
                                        soe.A0D = tbi;
                                        sob2 = soe;
                                        if (tbi != null) {
                                            soe.A02 = 0;
                                            soe.A05 = ((AbstractC57240SjS) soe.A0C).A00;
                                            soe.A07 = new TmO();
                                            soe.A08 = new TmO();
                                            soe.A0H = new C30441Nv(tbi.A00);
                                            soe.A0J = C24750yX.A03(UUID.randomUUID());
                                            soe.A01 = 0;
                                            int i35 = 0;
                                            while (true) {
                                                C30441Nv c30441Nv4 = soe.A0H;
                                                if (i35 >= c30441Nv4.A00.size()) {
                                                    break;
                                                }
                                                soe.A0F = (Sh0) c30441Nv4.A00.get(i35);
                                                soe.A0K = C24750yX.A03(UUID.randomUUID());
                                                Sh0 sh0 = soe.A0F;
                                                TD6 td65 = soe.A0E;
                                                long j = soe.A05;
                                                if (soe.A0C.A00 == C0RG.A0N || (number = (Number) AbstractC50863Ofy.A12(td65.A01.A00).get(sh0.A01)) == null || j - number.longValue() > sh0.A00 * 1000) {
                                                    Sh0 sh02 = soe.A0F;
                                                    long j2 = soe.A05;
                                                    String str8 = soe.A0J;
                                                    String str9 = soe.A0K;
                                                    SOR sor = new SOR();
                                                    sor.A01 = sh02;
                                                    sor.A00 = j2;
                                                    sor.A02 = str8;
                                                    sor.A03 = str9;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    soe.A0A = sor;
                                                    soe.A07.A00(new C59331TmP(sor));
                                                    TmO tmO5 = soe.A08;
                                                    C59335TmX c59335TmX = new C59335TmX(soe, sor, 2);
                                                    TmQ tmQ4 = new TmQ();
                                                    tmQ4.A01 = c59335TmX;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    tmO5.A00(tmQ4);
                                                } else {
                                                    soe.A02++;
                                                }
                                                i35 = soe.A01 + 1;
                                                soe.A01 = i35;
                                            }
                                            tmQ2 = soe.A07;
                                        }
                                    }
                                }
                            } else {
                                soe.A0C = (SNC) ((AbstractC59279TlO) soe).A01;
                                c59328TmL = new C59328TmL(soe.A0L);
                            }
                            soe.A08(i28, c59328TmL);
                            return;
                        }
                        tmQ2 = new TmQ(SNC.class);
                    }
                    soe.A08(i27, tmQ2);
                    return;
                }
                SOH soh3 = (SOH) this;
                int i36 = ((AbstractC59279TlO) soh3).A00;
                i5 = 1;
                soh2 = soh3;
                switch (i36) {
                    case 0:
                    case 1:
                        C59330TmN c59330TmN3 = new C59330TmN();
                        A05(c59330TmN3, SN9.class, 0);
                        A05(c59330TmN3, C5Ha.class, 1);
                        A05(c59330TmN3, C56646SNd.class, 2);
                        A05(c59330TmN3, SNM.class, 3);
                        A05(c59330TmN3, C56664SNv.class, 4);
                        i7 = 2;
                        objA01 = c59330TmN3;
                        soh3.A08(i7, objA01);
                        return;
                    case 2:
                        soh3.A00 = (Sfg) ((AbstractC59279TlO) soh3).A01;
                        A04(soh3, new C59295Tlj(), 4);
                        return;
                    case 3:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                    case 14:
                    case 18:
                    case 20:
                    case 28:
                    case 32:
                    default:
                        return;
                    case 4:
                        C58412TDu c58412TDu3 = (C58412TDu) ((AbstractC59279TlO) soh3).A01;
                        soh3.A01 = c58412TDu3;
                        soh3.A04 = c58412TDu3.A04.A01;
                        if (soh3.A00.A00 != 1) {
                            i6 = 13;
                            soh = soh3;
                        } else {
                            if (c58412TDu3.A01.A06) {
                                i7 = 7;
                                objA01 = SOH.A01("SDK - Network changed in foreground", true);
                                soh3.A08(i7, objA01);
                                return;
                            }
                            i6 = 8;
                            soh = soh3;
                        }
                        soh.A07(i6);
                        return;
                    case 7:
                        i6 = 12;
                        soh = soh3;
                        soh.A07(i6);
                        return;
                    case 8:
                        soh3.A06 = true;
                    case 12:
                        i6 = 40;
                        soh = soh3;
                        soh.A07(i6);
                        return;
                    case 13:
                        if (soh3.A00.A00 != 2) {
                            i6 = 17;
                            soh = soh3;
                        } else {
                            if (soh3.A06) {
                                soh3.A06 = false;
                                i7 = 15;
                                objA01 = SOH.A01("SDK - Enter app with pending token fetch", true);
                                soh3.A08(i7, objA01);
                                return;
                            }
                            i6 = 16;
                            soh = soh3;
                        }
                        soh.A07(i6);
                        return;
                    case 15:
                    case 16:
                        i6 = 39;
                        soh = soh3;
                        soh.A07(i6);
                        return;
                    case 17:
                        Sfg sfg2 = soh3.A00;
                        if (sfg2.A00 != 3) {
                            i6 = 27;
                            soh = soh3;
                            soh.A07(i6);
                            return;
                        } else {
                            soh3.A03 = (SNM) sfg2.A01;
                            i7 = 19;
                            objA01 = new C59328TmL(new C59308Tlw());
                            soh3.A08(i7, objA01);
                            return;
                        }
                    case 19:
                        soh3.A05 = (C72403Ug) ((AbstractC59279TlO) soh3).A01;
                        C1O1 c1o12 = soh3.A03.A00;
                        String strA00 = AbstractC76793hO.A00(353);
                        if (c1o12.A00.containsKey(strA00) && Boolean.parseBoolean((String) soh3.A03.A00.A00.get(strA00))) {
                            i7 = 21;
                            objA01 = SOH.A01("SDK - http header response - invalid carrier param", false);
                            soh3.A08(i7, objA01);
                            return;
                        } else {
                            i6 = 23;
                            soh = soh3;
                            soh.A07(i6);
                            return;
                        }
                    case 21:
                        C1O2 c1o22 = soh3.A04;
                        SNS sns = new SNS();
                        sns.A01 = "disabled";
                        sns.A00 = c1o22;
                        C59331TmP c59331TmP3 = new C59331TmP(sns);
                        i7 = 22;
                        objA01 = c59331TmP3;
                        soh3.A08(i7, objA01);
                        return;
                    case 22:
                        i6 = 26;
                        soh = soh3;
                        soh.A07(i6);
                        return;
                    case 23:
                        if (AbstractC57706Stg.A00(soh3.A05, soh3.A03.A00) != null) {
                            i6 = 25;
                            soh = soh3;
                            soh.A07(i6);
                            return;
                        } else {
                            i7 = 24;
                            objA01 = SOH.A01("SDK - valid http header response", false);
                            soh3.A08(i7, objA01);
                            return;
                        }
                    case 24:
                    case 25:
                    case 26:
                        i6 = 38;
                        soh = soh3;
                        soh.A07(i6);
                        return;
                    case 27:
                        Sfg sfg3 = soh3.A00;
                        if (sfg3.A00 != 4) {
                            i6 = 31;
                            soh = soh3;
                        } else {
                            C56664SNv c56664SNv = (C56664SNv) sfg3.A01;
                            soh3.A02 = c56664SNv;
                            if (c56664SNv.A01 && soh3.A04 == ((SOQ) ((AbstractC56666SNx) c56664SNv).A00).A00) {
                                i7 = 29;
                                objA01 = SOH.A01("SDK - fetch token success", false);
                                soh3.A08(i7, objA01);
                                return;
                            }
                            i6 = 30;
                            soh = soh3;
                        }
                        soh.A07(i6);
                        return;
                    case 29:
                    case 30:
                        i6 = 37;
                        soh = soh3;
                        soh.A07(i6);
                        return;
                    case 31:
                        if (soh3.A00.A00 == 0) {
                            throw AnonymousClass001.A0R("isInUnknownState");
                        }
                        i6 = 36;
                        soh = soh3;
                        soh.A07(i6);
                        return;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                        throw AnonymousClass001.A0R("isInUnknownState");
                    case 34:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    case 36:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                        soh2.A07(i5);
                        return;
                }
            }
            sod.A07(i4);
            return;
        }
        SO5 so52 = (SO5) this;
        int i37 = ((AbstractC59279TlO) so52).A00;
        String strA002 = AbstractC44809L6o.A00(421);
        switch (i37) {
            case 0:
                C1O2 c1o23 = so52.A04;
                C59308Tlw c59308Tlw = new C59308Tlw();
                c59308Tlw.A00 = c1o23;
                c59331TmP2 = new C59328TmL(c59308Tlw);
                i10 = 1;
                so52.A08(i10, c59331TmP2);
                return;
            case 1:
                so52.A05 = (C72403Ug) ((AbstractC59279TlO) so52).A01;
                C1O2 c1o24 = so52.A04;
                String str10 = so52.A07;
                String strA003 = C18M.A00(1301);
                SNX snx = new SNX();
                snx.A02 = strA003;
                snx.A03 = str10;
                snx.A00 = c1o24;
                snx.A01 = null;
                c59331TmP2 = C59331TmP.A00(snx);
                i10 = 3;
                so52.A08(i10, c59331TmP2);
                return;
            case 2:
            case 4:
            case 5:
            case 6:
            case 9:
            case 15:
            default:
                return;
            case 3:
                C1O1 c1o13 = new C1O1();
                so52.A06 = c1o13;
                AbstractC56224RyX.A1F(c1o13, "reason", so52.A07);
                AbstractC56224RyX.A1F(so52.A06, "type", so52.A04);
                c59331TmP2 = so52.A0A(so52.A02, so52.A06, "fetching_token");
                i10 = 7;
                so52.A08(i10, c59331TmP2);
                return;
            case 7:
                C1O2 c1o25 = so52.A04;
                String str11 = so52.A07;
                String str12 = so52.A05.A0I;
                SOQ soq = new SOQ();
                soq.A00 = c1o25;
                soq.A01 = str11;
                soq.A02 = str12;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c59331TmP2 = new C59329TmM(soq, C56664SNv.class);
                i10 = 8;
                so52.A08(i10, c59331TmP2);
                return;
            case 8:
                C56664SNv c56664SNv2 = (C56664SNv) ((AbstractC59279TlO) so52).A01;
                so52.A03 = c56664SNv2;
                String strA004 = C18M.A00(c56664SNv2.A01 ? 90 : 422);
                C1O2 c1o26 = so52.A04;
                String str13 = so52.A07;
                C72403Ug c72403Ug4 = c56664SNv2.A00;
                SNX snx2 = new SNX();
                snx2.A02 = strA004;
                snx2.A03 = str13;
                snx2.A00 = c1o26;
                snx2.A01 = c72403Ug4;
                c59331TmP2 = C59331TmP.A00(snx2);
                i10 = 10;
                so52.A08(i10, c59331TmP2);
                return;
            case 10:
                if (!so52.A03.A01) {
                    i = 22;
                    sob2 = so52;
                    break;
                } else {
                    c59331TmP2 = so52.A0B(so52.A02, "fetch_succeeded");
                    i10 = 11;
                    so52.A08(i10, c59331TmP2);
                    return;
                }
            case 11:
                if (!so52.A03.A00.equals(C72403Ug.A0K)) {
                    C72403Ug c72403Ug5 = so52.A03.A00;
                    C1O2 c1o27 = so52.A04;
                    SNT snt = new SNT();
                    snt.A01 = c72403Ug5;
                    snt.A00 = c1o27;
                    c59331TmP2 = C59331TmP.A00(snt);
                    i10 = 12;
                    so52.A08(i10, c59331TmP2);
                    return;
                }
                i = 18;
                sob2 = so52;
                break;
            case 12:
                c59331TmP2 = so52.A0B(so52.A02, "updating_token");
                i10 = 13;
                so52.A08(i10, c59331TmP2);
                return;
            case 13:
                i11 = 14;
                A04(so52, new C59295Tlj(), i11);
                return;
            case 14:
                C58412TDu c58412TDu4 = (C58412TDu) ((AbstractC59279TlO) so52).A01;
                so52.A00 = c58412TDu4;
                if (c58412TDu4.A04.A01 == so52.A04) {
                    C72403Ug c72403Ug6 = so52.A03.A00;
                    C59351Tmn c59351Tmn2 = c72403Ug6.A07;
                    C30441Nv c30441Nv5 = c72403Ug6.A05;
                    C30441Nv c30441Nv6 = c72403Ug6.A04;
                    SO0 so0 = new SO0();
                    so0.A02 = c59351Tmn2;
                    so0.A01 = c30441Nv5;
                    so0.A00 = c30441Nv6;
                    c59331TmP2 = C59331TmP.A00(so0);
                    i10 = 16;
                    so52.A08(i10, c59331TmP2);
                    return;
                }
                i = 17;
                sob2 = so52;
                break;
            case 16:
            case 17:
                i = 20;
                sob2 = so52;
                break;
            case 18:
                c59331TmP2 = so52.A0B(so52.A02, "null_token_not_updating");
                i10 = 19;
                so52.A08(i10, c59331TmP2);
                return;
            case 19:
            case 20:
                c59331TmP2 = so52.A09(so52.A02);
                i10 = 21;
                so52.A08(i10, c59331TmP2);
                return;
            case 21:
                i = 26;
                sob2 = so52;
                break;
            case 22:
                C1O2 c1o28 = so52.A04;
                SNS sns2 = new SNS();
                sns2.A01 = XplatRemoteAsset.UNKNOWN;
                sns2.A00 = c1o28;
                c59331TmP2 = new C59331TmP(sns2);
                i10 = 23;
                so52.A08(i10, c59331TmP2);
                return;
            case 23:
                c59331TmP2 = so52.A0B(so52.A02, strA002);
                i10 = 24;
                so52.A08(i10, c59331TmP2);
                return;
            case 24:
                c59331TmP2 = so52.A0C(so52.A02, strA002);
                i10 = 25;
                so52.A08(i10, c59331TmP2);
                return;
            case 25:
            case 26:
                C1O2 c1o29 = so52.A04;
                C56664SNv c56664SNv3 = so52.A03;
                long j3 = ((AbstractC57240SjS) c56664SNv3).A00;
                boolean z2 = c56664SNv3.A01;
                SNW snw = new SNW();
                snw.A01 = c1o29;
                snw.A00 = j3;
                snw.A02 = z2;
                c59331TmP2 = new C59331TmP(snw);
                i10 = 27;
                so52.A08(i10, c59331TmP2);
                return;
            case 27:
                i11 = 28;
                A04(so52, new C59295Tlj(), i11);
                return;
            case 28:
                C58412TDu c58412TDu5 = (C58412TDu) ((AbstractC59279TlO) so52).A01;
                so52.A01 = c58412TDu5;
                C1O0 c1o03 = c58412TDu5.A04;
                SNP snp2 = new SNP();
                snp2.A00 = c1o03;
                c59331TmP2 = C59331TmP.A00(snp2);
                i10 = 30;
                so52.A08(i10, c59331TmP2);
                return;
        }
        sob2.A07(i);
    }

    public void A07(int i) {
        this.A03 = false;
        this.A00 = i;
        this.A04 = true;
    }

    public void A08(int i, Object obj) {
        this.A03 = false;
        this.A00 = i;
        this.A02 = obj;
    }

    @Override // p000X.InterfaceC60127U9r
    public TGY BlQ(Object obj) {
        boolean z = true;
        Object obj2 = null;
        if (!this.A03) {
            this.A01 = obj;
            this.A02 = null;
            this.A03 = true;
            do {
                this.A04 = false;
                A06();
            } while (this.A04);
            z = this.A03;
            obj2 = this.A02;
        }
        return new TGY(z, obj2);
    }

    @Override // p000X.InterfaceC60127U9r
    public TGY Csl() {
        this.A03 = true;
        return BlQ(null);
    }
}
