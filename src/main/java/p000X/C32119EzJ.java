package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.EzJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32119EzJ extends AbstractC874845h {
    public static final InterfaceC163557ke A0K = new C52P(48, 56);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC875145m A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C32731FaG A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5TV A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public G65 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public G8Z A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C33893Fxi A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C33894Fxj A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36305HNg A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A09;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A0A;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0I;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0J;

    public C32119EzJ() {
        super("SearchListItemFragmentSection");
    }

    @Override // p000X.AbstractC90174Ip
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        String str;
        ImmutableList immutableList = this.A0B;
        ImmutableList immutableList2 = this.A0A;
        G65 g65 = this.A04;
        C33893Fxi c33893Fxi = this.A06;
        C24750yX.A0G(immutableList, 8);
        if (c33893Fxi != null) {
            C30230EEb c30230EEb = c33893Fxi.A00;
            C30233EEf c30233EEf = c30230EEb.A07;
            if (c30233EEf != null && g65 != null && (str = g65.A05) != null) {
                boolean z3 = g65.A0D && !g65.A0C;
                int i4 = c30233EEf.A09;
                int iHashCode = str.hashCode();
                if (i4 == iHashCode) {
                    C273418w.A0C(c30233EEf.A02).markerAnnotate(C30233EEf.A00(c30233EEf), c30233EEf.A09, "secondary_result_shown_first", z3);
                }
                int size = immutableList.size();
                boolean z4 = g65.A0A;
                if (c30233EEf.A09 != iHashCode) {
                    C30233EEf.A02(c30233EEf);
                } else if (size >= 10 || z4) {
                    int iA00 = C30233EEf.A00(c30233EEf);
                    C273418w.A0C(c30233EEf.A02).markerAnnotate(iA00, c30233EEf.A09, "total_fetch_count", size);
                    C273418w.A0C(c30233EEf.A02).markerPoint(iA00, c30233EEf.A09, "render_end");
                    C30233EEf.A03(c30233EEf, (short) 2);
                }
            }
            C5TV c5tv = c30230EEb.A08;
            if (c5tv == null || !C18N.A1X(C41321rL.A01(ECH.A0R(c30230EEb.A0Q)), 36324393848296985L) || immutableList2 == null) {
                return;
            }
            C4GG c4ggA0e = C18N.A0e(immutableList2);
            while (c4ggA0e.hasNext()) {
                Object next = c4ggA0e.next();
                if (next instanceof C31768EsK) {
                    c5tv.A0M(next, immutableList.size());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006e  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) {
        boolean z;
        C2Pu c2PuA01;
        Ev1 ev1A07;
        int i;
        C51502Pv c51502Pv;
        C51502Pv c51502Pv2;
        C32060EyK c32060EyKA06;
        C51502Pv c51502Pv3;
        C32060EyK c32060EyK;
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A0B;
        boolean z2 = this.A0J;
        boolean z3 = this.A0D;
        G8Z g8z = this.A05;
        boolean z4 = this.A0F;
        C5TV c5tv = this.A03;
        InterfaceC36305HNg interfaceC36305HNg = this.A08;
        C33894Fxj c33894Fxj = this.A07;
        boolean z5 = this.A0E;
        boolean z6 = this.A0H;
        boolean z7 = this.A0G;
        boolean z8 = this.A0I;
        C32731FaG c32731FaG = this.A02;
        String str = this.A0C;
        MigColorScheme migColorScheme = this.A09;
        C51502Pv c51502Pv4 = null;
        boolean zA1a = AbstractC22361AkM.A1a(c44101wk, fbUserSession, immutableList);
        C24750yX.A0G(g8z, 5);
        C24750yX.A0G(str, 21);
        C24750yX.A0G(migColorScheme, 22);
        Boolean boolValueOf = !z4 ? Boolean.valueOf(g8z.A00()) : null;
        C41321rL c41321rL = (C41321rL) C272118f.A01(66086);
        int size = immutableList.size();
        if (size != zA1a) {
            z = size == 0;
        }
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        EGQ egqA05 = EGP.A05(c44101wk);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        egqA05.A2P(AbstractC165607oQ.A02(enumC45451zD));
        egqA05.A15(0);
        c51502PvA00.A04(egqA05);
        AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA00);
        if (!z) {
            C22600AoJ c22600AoJ = new C22600AoJ();
            BitSet bitSetA16 = ECG.A16(zA1a ? 1 : 0);
            c22600AoJ.A00 = fbUserSession;
            bitSetA16.set(0);
            c22600AoJ.A07 = "results";
            ECJ.A0n(c22600AoJ).add(immutableList);
            c22600AoJ.A02 = zA1a;
            List list = c45131yYA0W.A00.A00;
            C4DK.A00(bitSetA16, new String[]{"fbUserSession"}, zA1a ? 1 : 0);
            list.add(c22600AoJ);
            if (z7) {
                C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
                C2HE c2heA05 = C2H9.A05(c44101wk, 0);
                C0DK c0dkA0H = AbstractC165637oT.A0H(c44101wk.A0C);
                c0dkA0H.A03(c44101wk.A0P(2132032662));
                c0dkA0H.A06(new C22580Anz(migColorScheme, c44101wk, 19), "[[link_placeholder]]", c44101wk.A0P(2132032673), 33);
                AbstractC165627oS.A1O(c2heA05, c0dkA0H.A00());
                c2heA05.A2p(migColorScheme);
                AbstractC93744aC.A1D(c2heA05, EnumC45451zD.A03);
                AbstractC165617oR.A1C(c2heA05, enumC45451zD);
                c51502PvA002.A05(c2heA05.A2N());
                c2PuA01 = c51502PvA002.A01();
            } else {
                c2PuA01 = null;
            }
        }
        c45131yYA0W.A01(c2PuA01);
        if (z2 && (g8z.A00() || !C18N.A1X(C41321rL.A01(c41321rL), 36324149036471560L))) {
            C22600AoJ c22600AoJ2 = new C22600AoJ();
            String[] strArr = {"fbUserSession"};
            BitSet bitSetA162 = ECG.A16(zA1a ? 1 : 0);
            c22600AoJ2.A00 = fbUserSession;
            bitSetA162.set(0);
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) A0K);
            if (immutableListM411of != null) {
                ECJ.A0n(c22600AoJ2).add(immutableListM411of);
            }
            c22600AoJ2.A07 = "loading";
            List list2 = c45131yYA0W.A00.A00;
            C4DK.A00(bitSetA162, strArr, zA1a ? 1 : 0);
            list2.add(c22600AoJ2);
        }
        if (z8 || z6 || ((!g8z.A00() && !z) || ((z3 && z) || ((z5 && z3) || c32731FaG != null)))) {
            if (C18N.A1X(C41321rL.A01(c41321rL), 36324149036471560L)) {
                boolean z9 = z ? false : true;
                boolean zA1X = C18N.A1X(C41321rL.A01(c41321rL), 36324149037651216L);
                if (z9) {
                    if (g8z.A00()) {
                        if (z5) {
                            if (c5tv != null) {
                                c5tv.A09(FO9.GENERAL_ERROR, str, null);
                            }
                            C51502Pv c51502PvA003 = C2Pu.A00(c44101wk);
                            C31924Evq c31924Evq = new C31924Evq();
                            c31924Evq.A01 = fbUserSession;
                            c31924Evq.A03 = migColorScheme;
                            c31924Evq.A00 = 2132032669;
                            c31924Evq.A02 = interfaceC36305HNg;
                            c31924Evq.A04 = zA1a;
                            c32060EyK = c31924Evq;
                            c51502Pv3 = c51502PvA003;
                        }
                        if (z6) {
                            if (z4) {
                                if ((!z4 || boolValueOf == null) ? g8z.A00() : boolValueOf.booleanValue()) {
                                }
                                ev1A07.A2O(i);
                                ev1A07.A01.A0A = str;
                                c51502Pv2 = c51502Pv;
                                ev1A07.A01.A05 = c5tv;
                                c32060EyKA06 = Ev1.A06(ev1A07);
                                c51502Pv4 = c51502Pv2;
                                c51502Pv4.A05(c32060EyKA06);
                            }
                        }
                    } else {
                        if (c5tv != null) {
                            c5tv.A09(FO9.NO_INTERNET, str, null);
                        }
                        C51502Pv c51502PvA004 = C2Pu.A00(c44101wk);
                        C31924Evq c31924Evq2 = new C31924Evq();
                        c31924Evq2.A01 = fbUserSession;
                        c31924Evq2.A03 = migColorScheme;
                        c31924Evq2.A00 = 2132032682;
                        c31924Evq2.A02 = interfaceC36305HNg;
                        c31924Evq2.A04 = zA1X;
                        c32060EyK = c31924Evq2;
                        c51502Pv3 = c51502PvA004;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c32060EyKA06 = c32060EyK;
                    c51502Pv4 = c51502Pv3;
                    c51502Pv4.A05(c32060EyKA06);
                } else {
                    if (z6 || str.length() != 0) {
                        if ((!z4 || boolValueOf == null) ? g8z.A00() : boolValueOf.booleanValue()) {
                            C51502Pv c51502PvA005 = C2Pu.A00(c44101wk);
                            ev1A07 = C32060EyK.A07(c44101wk);
                            ev1A07.A2P(fbUserSession);
                            ev1A07.A2Q(migColorScheme);
                            ev1A07.A2R(zA1a);
                            ev1A07.A01.A08 = interfaceC36305HNg;
                            i = 2132032681;
                            c51502Pv = c51502PvA005;
                        } else if (c32731FaG == null || !z3) {
                            C51502Pv c51502PvA006 = C2Pu.A00(c44101wk);
                            ev1A07 = C32060EyK.A07(c44101wk);
                            ev1A07.A2P(fbUserSession);
                            if (z5) {
                                ev1A07.A2Q(migColorScheme);
                                ev1A07.A2R(zA1a);
                                ev1A07.A01.A08 = interfaceC36305HNg;
                                i = 2132032668;
                                c51502Pv = c51502PvA006;
                            } else {
                                ev1A07.A2Q(migColorScheme);
                                ev1A07.A2R(false);
                                i = 2132032709;
                                c51502Pv = c51502PvA006;
                            }
                        } else {
                            C51502Pv c51502PvA007 = C2Pu.A00(c44101wk);
                            ev1A07 = C32060EyK.A07(c44101wk);
                            ev1A07.A2P(fbUserSession);
                            ev1A07.A2Q(migColorScheme);
                            ev1A07.A2R(false);
                            ev1A07.A2O(2132032709);
                            C32060EyK c32060EyK2 = ev1A07.A01;
                            c32060EyK2.A07 = c33894Fxj;
                            c32060EyK2.A0A = str;
                            c32060EyK2.A03 = c32731FaG;
                            c51502Pv2 = c51502PvA007;
                        }
                        ev1A07.A2O(i);
                        ev1A07.A01.A0A = str;
                        c51502Pv2 = c51502Pv;
                    } else {
                        C51502Pv c51502PvA008 = C2Pu.A00(c44101wk);
                        ev1A07 = C32060EyK.A07(c44101wk);
                        ev1A07.A2P(fbUserSession);
                        ev1A07.A2Q(migColorScheme);
                        ev1A07.A2R(false);
                        ev1A07.A2O(2132032664);
                        ev1A07.A01.A01 = new C22580Anz(migColorScheme, c44101wk, 19);
                        c51502Pv2 = c51502PvA008;
                    }
                    ev1A07.A01.A05 = c5tv;
                    c32060EyKA06 = Ev1.A06(ev1A07);
                    c51502Pv4 = c51502Pv2;
                    c51502Pv4.A05(c32060EyKA06);
                }
            }
        }
        c45131yYA0W.A00(c51502Pv4);
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C32119EzJ c32119EzJ = (C32119EzJ) abstractC874845h;
                G8Z g8z = this.A05;
                G8Z g8z2 = c32119EzJ.A05;
                if (g8z != null) {
                    if (g8z.equals(g8z2)) {
                    }
                } else if (g8z2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A09;
                MigColorScheme migColorScheme2 = c32119EzJ.A09;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                InterfaceC875145m interfaceC875145m = this.A01;
                InterfaceC875145m interfaceC875145m2 = c32119EzJ.A01;
                if (interfaceC875145m != null) {
                    if (!interfaceC875145m.equals(interfaceC875145m2)) {
                        return false;
                    }
                } else if (interfaceC875145m2 != null) {
                    return false;
                }
                C32731FaG c32731FaG = this.A02;
                C32731FaG c32731FaG2 = c32119EzJ.A02;
                if (c32731FaG != null) {
                    if (!c32731FaG.equals(c32731FaG2)) {
                        return false;
                    }
                } else if (c32731FaG2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32119EzJ.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A0D == c32119EzJ.A0D) {
                    G65 g65 = this.A04;
                    G65 g652 = c32119EzJ.A04;
                    if (g65 != null) {
                        if (!g65.equals(g652)) {
                            return false;
                        }
                    } else if (g652 != null) {
                        return false;
                    }
                    if (this.A0E == c32119EzJ.A0E) {
                        ImmutableList immutableList = this.A0A;
                        ImmutableList immutableList2 = c32119EzJ.A0A;
                        if (immutableList != null) {
                            if (!immutableList.equals(immutableList2)) {
                                return false;
                            }
                        } else if (immutableList2 != null) {
                            return false;
                        }
                        ImmutableList immutableList3 = this.A0B;
                        ImmutableList immutableList4 = c32119EzJ.A0B;
                        if (immutableList3 != null) {
                            if (!immutableList3.equals(immutableList4)) {
                                return false;
                            }
                        } else if (immutableList4 != null) {
                            return false;
                        }
                        C33893Fxi c33893Fxi = this.A06;
                        C33893Fxi c33893Fxi2 = c32119EzJ.A06;
                        if (c33893Fxi != null) {
                            if (!c33893Fxi.equals(c33893Fxi2)) {
                                return false;
                            }
                        } else if (c33893Fxi2 != null) {
                            return false;
                        }
                        String str = this.A0C;
                        String str2 = c32119EzJ.A0C;
                        if (str != null) {
                            if (!str.equals(str2)) {
                                return false;
                            }
                        } else if (str2 != null) {
                            return false;
                        }
                        if (this.A0F == c32119EzJ.A0F) {
                            C5TV c5tv = this.A03;
                            C5TV c5tv2 = c32119EzJ.A03;
                            if (c5tv != null) {
                                if (!c5tv.equals(c5tv2)) {
                                    return false;
                                }
                            } else if (c5tv2 != null) {
                                return false;
                            }
                            C33894Fxj c33894Fxj = this.A07;
                            C33894Fxj c33894Fxj2 = c32119EzJ.A07;
                            if (c33894Fxj != null) {
                                if (!c33894Fxj.equals(c33894Fxj2)) {
                                    return false;
                                }
                            } else if (c33894Fxj2 != null) {
                                return false;
                            }
                            if (this.A0G == c32119EzJ.A0G && this.A0H == c32119EzJ.A0H && this.A0I == c32119EzJ.A0I && this.A0J == c32119EzJ.A0J) {
                                InterfaceC36305HNg interfaceC36305HNg = this.A08;
                                InterfaceC36305HNg interfaceC36305HNg2 = c32119EzJ.A08;
                                if (interfaceC36305HNg != null) {
                                    if (!interfaceC36305HNg.equals(interfaceC36305HNg2)) {
                                        return false;
                                    }
                                } else if (interfaceC36305HNg2 != null) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
