package p000X;

import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Brz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25194Brz extends C1H4 {
    public C2ON A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public CZN A05;
    public BRN A06;
    public C27213Cqi A07;
    public MigColorScheme A08;
    public Function0 A09;
    public boolean A0A;

    private final long A05(EnumC25988CMi enumC25988CMi, int i) {
        float fA01;
        float fA00;
        float fA002;
        double d;
        int iOrdinal = enumC25988CMi.ordinal();
        if (iOrdinal == 7) {
            fA01 = AbstractC22353AkE.A01();
            fA00 = 240.0f;
        } else {
            if (iOrdinal == 9) {
                fA002 = (AbstractC26246CaH.A00(this.A06.A0B) + AbstractC165607oQ.A00()) * i;
                d = fA002;
                return Double.doubleToRawLongBits(d);
            }
            if (iOrdinal == 6) {
                fA00 = 150.0f;
                fA01 = 16.0f;
            } else {
                if (iOrdinal != 4) {
                    d = 0.0d;
                    return Double.doubleToRawLongBits(d);
                }
                fA01 = AbstractC22353AkE.A01() + 70.0f;
                fA00 = AbstractC22353AkE.A00() * 2;
            }
        }
        fA002 = fA01 + fA00;
        d = fA002;
        return Double.doubleToRawLongBits(d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C26T A06(FbUserSession fbUserSession, BTS bts, InterfaceC881248q interfaceC881248q, C25194Brz c25194Brz) {
        boolean z;
        C29X c29xA00;
        C23198Ayq c23198AyqA00;
        long jA04;
        C4FK c4fk;
        C41681s6 c41681s6;
        C77983jn c77983jn;
        boolean z2;
        AnonymousClass655 anonymousClass655A0Y;
        Iterable iterable;
        Function1 function1;
        E49 e49;
        C120995n2 c120995n2;
        float f;
        C0CN c0cn = new C0CN();
        C0CN c0cn2 = new C0CN();
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = c25194Brz.A08;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2)), num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61672qw.A00(c29xA002, num2, 100.0f, 0), num, C29967E3i.A00(fbUserSession, 2));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        BSV bsv = (BSV) bts.A01;
        EnumC25988CMi enumC25988CMi = (EnumC25988CMi) bsv.A00;
        int iOrdinal = enumC25988CMi.ordinal();
        if (iOrdinal != 7) {
            if (iOrdinal != 9) {
                if (iOrdinal != 6) {
                    if (iOrdinal != 4) {
                        new C479929i();
                    } else {
                        CZN czn = c25194Brz.A05;
                        C2ON c2on = c25194Brz.A00;
                        C27213Cqi c27213Cqi = c25194Brz.A07;
                        AbstractC22360AkL.A1N(fbUserSession, czn);
                        C24572Bhx c24572Bhx = new C24572Bhx();
                        c24572Bhx.A01 = fbUserSession;
                        c24572Bhx.A05 = migColorScheme;
                        c24572Bhx.A02 = bsv;
                        c24572Bhx.A03 = czn;
                        c24572Bhx.A00 = c2on;
                        c24572Bhx.A04 = c27213Cqi;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c2h4A0V.A00(c24572Bhx);
                        z = true;
                        C29X c29xA01 = C61692qy.A01(null, num, C28u.CENTER, 1);
                        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                        c29xA00 = C61682qx.A00(AbstractC22363AkO.A0I(c29xA01, enumC45451zD, 0), C0RG.A0C, 0, c25194Brz.A05(enumC25988CMi, AbstractC22352AkD.A02(bts.A00)));
                        long jA05 = C18O.A05(enumC45451zD);
                        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
                        c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(C18O.A05(enumC45451zD2)), AbstractC22352AkD.A0f(jA05), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD2)));
                        jA04 = AbstractC165617oR.A04();
                        c4fk = C120885mr.A0S;
                        c41681s6 = c2h4A0V.A00;
                        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
                        c77983jn = anonymousClass050.A02;
                        z2 = anonymousClass050.A0Y;
                        anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
                        iterable = (Iterable) bts.A00;
                        function1 = C29762Dxv.A00;
                        e49 = new E49(6, fbUserSession, bts, c25194Brz, c0cn2);
                    }
                } else if (c25194Brz.A06.A07) {
                    CZN czn2 = c25194Brz.A05;
                    C2ON c2on2 = c25194Brz.A00;
                    C27213Cqi c27213Cqi2 = c25194Brz.A07;
                    AbstractC22360AkL.A1N(fbUserSession, czn2);
                    C24572Bhx c24572Bhx2 = new C24572Bhx();
                    c24572Bhx2.A01 = fbUserSession;
                    c24572Bhx2.A05 = migColorScheme;
                    c24572Bhx2.A02 = bsv;
                    c24572Bhx2.A03 = czn2;
                    c24572Bhx2.A00 = c2on2;
                    c24572Bhx2.A04 = c27213Cqi2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V.A00(c24572Bhx2);
                    List<C23940BRr> list = (List) bts.A00;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (C23940BRr c23940BRr : list) {
                        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c23940BRr);
                        C24750yX.A0G(czn2, 2);
                        String str = c23940BRr.A06;
                        if (str != null) {
                            String strValueOf = String.valueOf(c23940BRr.A00);
                            String str2 = c23940BRr.A07;
                            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A70;
                            String strValueOf2 = String.valueOf(c23940BRr.A01);
                            int length = str.length();
                            C0M4 c0m4 = C27830D8m.A00.A00;
                            if (length < C18N.A08(AbstractC22361AkM.A0Z(c0m4), 72621686453961513L)) {
                                f = 0.8f;
                            } else {
                                f = 0.6f;
                                if (length < C18N.A08(AbstractC22361AkM.A0Z(c0m4), 72621686454027050L)) {
                                    f = 0.7f;
                                }
                            }
                            int iA05 = AbstractC18130li.A05(C24750yX.A05(str, 0, (int) (f * length)), ' ', r5.length() - 1);
                            if (iA05 == -1) {
                                iA05 = AbstractC18130li.A05(str, ' ', length - 1);
                            }
                            arrayListA0t.add(new C22795Arn(enumC34131dQ, null, null, strValueOf, str2, "", strValueOf2, AbstractC10760Rg.A0b(C24750yX.A05(str, 0, iA05), AbstractC93734aB.A18(str, iA05 + 1), '\n'), new HK8(c23940BRr, czn2, str, zA0Q ? 1 : 0), C29780DyN.A00, 0, 0));
                        }
                    }
                    C1086858p c1086858p = new C1086858p(arrayListA0t);
                    C24750yX.A0G(fbUserSession, 1);
                    Bt4 bt4 = new Bt4();
                    bt4.A00 = fbUserSession;
                    bt4.A01 = c1086858p;
                    bt4.A02 = migColorScheme;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c120995n2 = bt4;
                }
                return C2H5.A0F(c41681s6AgU, c2h4A0V, c29xA0Y);
            }
            CZN czn3 = c25194Brz.A05;
            C2ON c2on3 = c25194Brz.A00;
            C27213Cqi c27213Cqi3 = c25194Brz.A07;
            AbstractC22360AkL.A1N(fbUserSession, czn3);
            C24572Bhx c24572Bhx3 = new C24572Bhx();
            c24572Bhx3.A01 = fbUserSession;
            c24572Bhx3.A05 = migColorScheme;
            c24572Bhx3.A02 = bsv;
            c24572Bhx3.A03 = czn3;
            c24572Bhx3.A00 = c2on3;
            c24572Bhx3.A04 = c27213Cqi3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c24572Bhx3);
            C29X c29xA003 = C61672qw.A00(C61682qx.A00(null, C0RG.A0C, 0, c25194Brz.A05(enumC25988CMi, AbstractC22352AkD.A02(bts.A00))), num2, 1.0f, 1);
            EnumC45451zD enumC45451zD3 = EnumC45451zD.A05;
            C23198Ayq c23198AyqA002 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(C18O.A05(enumC45451zD3)), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD3)), null);
            long jA042 = AbstractC165617oR.A04();
            C4FK c4fk2 = C120885mr.A0S;
            C41681s6 c41681s62 = c2h4A0V.A00;
            AnonymousClass050 anonymousClass0502 = c41681s62.A03.A01;
            C77983jn c77983jn2 = anonymousClass0502.A02;
            boolean z3 = anonymousClass0502.A0Y;
            AnonymousClass655 anonymousClass655A0Y2 = AbstractC22352AkD.A0Y(c41681s62);
            AnonymousClass655.A02(anonymousClass655A0Y2, (Iterable) bts.A00, C29761Dxu.A00, new E49(5, fbUserSession, bts, c25194Brz, c0cn));
            c120995n2 = new C120995n2(c4fk2, c23198AyqA002, null, null, null, c29xA003, null, AnonymousClass657.A06(c41681s62, c77983jn2, AbstractC165617oR.A02(c2h4A0V, jA042), z3), anonymousClass655A0Y2.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
            c2h4A0V.A00(c120995n2);
            return C2H5.A0F(c41681s6AgU, c2h4A0V, c29xA0Y);
        }
        z = true;
        c29xA00 = C61672qw.A00(C61682qx.A00(null, C0RG.A0C, 0, c25194Brz.A05(enumC25988CMi, AbstractC22352AkD.A02(bts.A00))), num2, 1.0f, 1);
        EnumC45451zD enumC45451zD4 = EnumC45451zD.A03;
        c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(C18O.A05(enumC45451zD4)), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD4)), AbstractC22352AkD.A0f(C18O.A05(enumC45451zD4)));
        jA04 = AbstractC165617oR.A04();
        c4fk = C120885mr.A0S;
        c41681s6 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass0503 = c41681s6.A03.A01;
        c77983jn = anonymousClass0503.A02;
        z2 = anonymousClass0503.A0Y;
        anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        iterable = (Iterable) bts.A00;
        function1 = C29760Dxt.A00;
        e49 = new E49(4, fbUserSession, bts, c25194Brz, c0cn2);
        AnonymousClass655.A02(anonymousClass655A0Y, iterable, function1, e49);
        c120995n2 = new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA00, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z2), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, z, z, z, z, z, false, false);
        c2h4A0V.A00(c120995n2);
        return C2H5.A0F(c41681s6AgU, c2h4A0V, c29xA0Y);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x022f  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        BRN brn;
        C41681s6 c41681s6;
        C1GB c1gbA0c;
        C1GB c1gbA2N;
        C2H9 c2h9A2N;
        C22877At9 c22877At9A2N;
        EnumC34121dP enumC34121dP;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A08;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2)), num, 100.0f, zA1b ? 1 : 0);
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(c29xA00, num2, 100.0f, zA1b ? 1 : 0), C0RG.A08, "ai_studio_list", 2);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C2ON c2on = this.A00;
        C22986Aux c22986AuxA2N = null;
        AbstractC93944aY abstractC93944aYA03 = null;
        if ((c2on == C2ON.A0B || c2on == C2ON.A0e || c2on == C2ON.A0Z) && AbstractC22358AkJ.A1Y()) {
            C0M4 c0m4 = this.A02.A00;
            C34801ek c34801ek = (C34801ek) c0m4.get();
            FbUserSession fbUserSession = this.A01;
            if (c34801ek.A02(fbUserSession)) {
                brn = this.A06;
                if (brn.A0A) {
                    C22987Auy c22987Auy = new C22987Auy(c2h4A0V.A00, new C22986Aux());
                    String strA08 = AbstractC480029j.A08(c2h4A0V, 2132018428);
                    C22986Aux c22986Aux = c22987Auy.A01;
                    c22986Aux.A03 = strA08;
                    BitSet bitSet = c22987Auy.A02;
                    bitSet.set(1);
                    AbstractC22353AkE.A1H(c22987Auy, c2h4A0V, 2132018428);
                    c22986Aux.A01 = migColorScheme;
                    bitSet.set(zA1b ? 1 : 0);
                    c22986Aux.A00 = DSI.A01(this, zA1b ? 1 : 0);
                    AbstractC22355AkG.A1H(c22987Auy, C29967E3i.A00(this, 3));
                    c22986AuxA2N = c22987Auy.A2N();
                }
                C29X c29xA002 = C61682qx.A00(AbstractC165637oT.A0J(null, 54.0d, zA1b ? 1 : 0), C0RG.A1G, zA1b ? 1 : 0, AbstractC165627oS.A0E());
                c41681s6 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                AnonymousClass207 anonymousClass207A05 = AnonymousClass206.A05(c2h4A0V2.A00);
                anonymousClass207A05.A2P(fbUserSession);
                anonymousClass207A05.A2R(migColorScheme);
                anonymousClass207A05.A2S(AbstractC480029j.A08(c2h4A0V2, ((C34801ek) c0m4.get()).A02(fbUserSession) ? 2132018280 : 2132018497));
                anonymousClass207A05.A2Q(DPN.A00);
                c2h4A0V2.A00(anonymousClass207A05.A2N());
                c1gbA0c = AbstractC165607oQ.A0c(c22986AuxA2N, c41681s6, c2h4A0V2, c29xA002);
            } else {
                brn = this.A06;
                boolean z = brn.A0A;
                if (z) {
                    int i = AbstractC93944aY.A00;
                    DBA dbaA01 = DBA.A01(c2h4A0V, 2132018428);
                    dbaA01.A02 = migColorScheme;
                    abstractC93944aYA03 = DBA.A03(dbaA01, this, 1);
                }
                if (c2on == null) {
                    enumC34121dP = EnumC34121dP.A02;
                    c41681s6 = c2h4A0V.A00;
                    C93934aX c93934aXA0l = AbstractC22354AkF.A0l(c41681s6, migColorScheme);
                    c93934aXA0l.A2a(zA1b);
                    c93934aXA0l.A2U(enumC34121dP);
                    c93934aXA0l.A2c(zA1b);
                    c93934aXA0l.A2b(zA1b);
                    c93934aXA0l.A2X(brn.A02);
                    c93934aXA0l.A2V(new C28262DSi(this.A05, zA1b ? 1 : 0));
                    c93934aXA0l.A2W(abstractC93944aYA03);
                    c93934aXA0l.A1l(z ? AbstractC165607oQ.A0b(C29967E3i.A00(this, 1)) : AbstractC165607oQ.A0b(C29764Dxx.A00));
                    c1gbA0c = c93934aXA0l.A2N();
                } else {
                    int iOrdinal = c2on.ordinal();
                    if (iOrdinal == 62) {
                        enumC34121dP = EnumC34121dP.A05;
                        c41681s6 = c2h4A0V.A00;
                        C93934aX c93934aXA0l2 = AbstractC22354AkF.A0l(c41681s6, migColorScheme);
                        c93934aXA0l2.A2a(zA1b);
                        c93934aXA0l2.A2U(enumC34121dP);
                        c93934aXA0l2.A2c(zA1b);
                        c93934aXA0l2.A2b(zA1b);
                        c93934aXA0l2.A2X(brn.A02);
                        c93934aXA0l2.A2V(new C28262DSi(this.A05, zA1b ? 1 : 0));
                        c93934aXA0l2.A2W(abstractC93944aYA03);
                        c93934aXA0l2.A1l(z ? AbstractC165607oQ.A0b(C29967E3i.A00(this, 1)) : AbstractC165607oQ.A0b(C29764Dxx.A00));
                        c1gbA0c = c93934aXA0l2.A2N();
                    } else {
                        if (iOrdinal == 115) {
                            if (!((C34801ek) C273418w.A0D(this.A02)).A02(this.A01)) {
                                enumC34121dP = EnumC34121dP.A03;
                            }
                        }
                        c41681s6 = c2h4A0V.A00;
                        C93934aX c93934aXA0l22 = AbstractC22354AkF.A0l(c41681s6, migColorScheme);
                        c93934aXA0l22.A2a(zA1b);
                        c93934aXA0l22.A2U(enumC34121dP);
                        c93934aXA0l22.A2c(zA1b);
                        c93934aXA0l22.A2b(zA1b);
                        c93934aXA0l22.A2X(brn.A02);
                        c93934aXA0l22.A2V(new C28262DSi(this.A05, zA1b ? 1 : 0));
                        c93934aXA0l22.A2W(abstractC93944aYA03);
                        c93934aXA0l22.A1l(z ? AbstractC165607oQ.A0b(C29967E3i.A00(this, 1)) : AbstractC165607oQ.A0b(C29764Dxx.A00));
                        c1gbA0c = c93934aXA0l22.A2N();
                    }
                }
            }
        }
        c2h4A0V.A00(c1gbA0c);
        if (brn.A08) {
            C480129k c480129kA05 = C29h.A05(c41681s6);
            c480129kA05.A2P(this.A01);
            AbstractC22356AkH.A1I(c480129kA05, migColorScheme);
            AbstractC22353AkE.A1G(c480129kA05, migColorScheme);
            c480129kA05.A2H(true);
            c480129kA05.A2Q(new DQ2(this, zA1b ? 1 : 0));
            c480129kA05.A01.A07 = new DQB(this);
            c480129kA05.A0L();
            c1gbA2N = c480129kA05.A2N();
        } else {
            c1gbA2N = null;
        }
        c2h4A0V.A00(c1gbA2N);
        FbUserSession fbUserSession2 = this.A01;
        C29X c29xA003 = C61672qw.A00(null, num2, 100.0f, zA1b ? 1 : 0);
        C27096Con c27096Con = new C27096Con(new C22424AlO(this, 15), zA1b ? 1 : 0);
        long jA04 = AbstractC165617oR.A04();
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        SpannableString spannableString = brn.A00;
        if (spannableString == null || spannableString.length() == 0) {
            c2h9A2N = null;
        } else {
            C2HE c2heA0n = AbstractC165607oQ.A0n(anonymousClass655A0Y.A00, migColorScheme, zA1b ? 1 : 0);
            c2heA0n.A0q(100.0f);
            AbstractC165617oR.A1C(c2heA0n, EnumC45451zD.A05);
            AbstractC93744aC.A1D(c2heA0n, EnumC45451zD.A04);
            c2heA0n.A2q(spannableString);
            c2heA0n.A2Z();
            c2heA0n.A2R();
            c2heA0n.A2V();
            c2h9A2N = c2heA0n.A2N();
        }
        AnonymousClass655.A00(c2h9A2N, anonymousClass655A0Y, null, zA1b);
        if (brn.A09) {
            CZN czn = this.A05;
            AbstractC22360AkL.A0x(1, 2, fbUserSession2, czn, migColorScheme);
            C24169BbS c24169BbS = new C24169BbS();
            c24169BbS.A00 = fbUserSession2;
            c24169BbS.A01 = czn;
            c24169BbS.A02 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(c24169BbS, anonymousClass655A0Y, null, zA1b);
        }
        List list = brn.A03;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (!AbstractC22353AkE.A1a(((BTS) obj).A00)) {
                arrayListA0t.add(obj);
            }
        }
        AnonymousClass655.A02(anonymousClass655A0Y, arrayListA0t, C29763Dxw.A00, new C22476AmG(18, this, fbUserSession2));
        c2h4A0V.A00(new C120995n2(null, null, null, null, null, c29xA003, null, AnonymousClass657.A06(c41681s6, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z2), anonymousClass655A0Y.A01, null, c27096Con, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b));
        if (brn.A05) {
            C22876At8 c22876At8A05 = C22877At9.A05(c41681s6);
            c22876At8A05.A0G();
            c22876At8A05.A2Q(migColorScheme);
            if (brn.A03.isEmpty()) {
                int i2 = AbstractC22358AkJ.A0J(c41681s6).heightPixels;
                c22876At8A05.A0R();
                c22876At8A05.A22(AnonymousClass277.TOP, i2 / 2);
            } else {
                c22876At8A05.A25(C2GD.RELATIVE);
                c22876At8A05.A2P(36.0f);
                c22876At8A05.A0s(6.0f);
            }
            c22877At9A2N = c22876At8A05.A2N();
        } else {
            c22877At9A2N = null;
        }
        return AbstractC165607oQ.A0Y(c22877At9A2N, c41681s62, c2h4A0V, c29xA01);
    }
}
