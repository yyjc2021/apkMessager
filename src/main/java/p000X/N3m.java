package p000X;

import android.os.Handler;
import android.text.TextUtils;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class N3m {
    public boolean A00;
    public Long A01;
    public final C104524v2 A02;
    public final OYR A03;
    public final NGU A04;
    public final Object A05;

    public N3m(OYR oyr, NGU ngu, Object obj) {
        C24750yX.A0G(ngu, 2);
        this.A05 = obj;
        this.A04 = ngu;
        this.A03 = oyr;
        this.A00 = true;
        this.A02 = ngu.A02;
    }

    private EnumC46653MKf A00() {
        return this instanceof LxR ? ((LxR) this).A00 : this instanceof LxN ? ((LxN) this).A00 : this instanceof LxS ? ((LxS) this).A00 : this instanceof LxQ ? ((LxQ) this).A00 : this instanceof LxP ? ((LxP) this).A00 : this instanceof LxT ? ((LxT) this).A00 : this instanceof LxO ? ((LxO) this).A00 : ((LxM) this).A00;
    }

    private String A01() {
        if (this instanceof LxS) {
            return ((LxS) this).A01;
        }
        if (this instanceof LxP) {
            return ((LxP) this).A01;
        }
        if (this instanceof LxT) {
            return ((LxT) this).A01;
        }
        return null;
    }

    public final void A02() {
        this.A01 = AnonymousClass002.A06();
        C104524v2 c104524v2 = this.A02;
        EnumC46653MKf enumC46653MKfA00 = A00();
        String str = this instanceof LxN ? ((LxN) this).A01 : "";
        String strA01 = A01();
        OYR oyr = this.A03;
        c104524v2.A0L(enumC46653MKfA00, str, strA01, oyr.Ax8());
        if (this.A00) {
            NGU ngu = this.A04;
            if (!ngu.A01.A08()) {
                LxN lxN = new LxN(new C48932Ndc(this), oyr.AIb(), ngu, str);
                ((N3m) lxN).A00 = false;
                lxN.A02();
                return;
            }
        }
        A04(this);
    }

    public final void A03(InterfaceC50513OWf interfaceC50513OWf, Function1 function1) {
        String str;
        OYR oyr;
        MGn mGnBAn = interfaceC50513OWf.BAn();
        if (mGnBAn == MGn.A0A) {
            C104524v2 c104524v2 = this.A02;
            EnumC46653MKf enumC46653MKfA00 = A00();
            Long l = this.A01;
            str = this instanceof LxN ? ((LxN) this).A01 : "";
            String strA01 = A01();
            oyr = this.A03;
            c104524v2.A0K(enumC46653MKfA00, l, str, strA01, oyr.Ax8());
        } else {
            C104524v2 c104524v22 = this.A02;
            EnumC46653MKf enumC46653MKfA002 = A00();
            Long l2 = this.A01;
            str = this instanceof LxN ? ((LxN) this).A01 : "";
            String strA012 = A01();
            oyr = this.A03;
            c104524v22.A0J(enumC46653MKfA002, interfaceC50513OWf, l2, str, strA012, oyr.Ax8());
        }
        if (NGU.A06.contains(mGnBAn) && oyr.AIG()) {
            long jAn9 = oyr.An9();
            oyr.ClO();
            if (jAn9 > 0) {
                this.A04.A00.postDelayed(new O8Z(this), jAn9);
                return;
            } else {
                A02();
                return;
            }
        }
        if (!this.A00 || mGnBAn != MGn.A0B || !oyr.AIG()) {
            function1.invoke(this.A05);
            return;
        }
        long jAn92 = oyr.An9();
        oyr.ClO();
        this.A00 = false;
        NGU ngu = this.A04;
        ngu.A05.add(this);
        OGM ogm = ngu.A03;
        ogm.A03 = str;
        Handler handler = ngu.A00;
        if (jAn92 > 0) {
            handler.postDelayed(ogm, jAn92);
        } else {
            handler.post(ogm);
        }
    }

    public void A04(Object obj) {
        NEj nEjA00;
        int i;
        NEj nEjA002;
        int i2;
        NEj nEjA003;
        int i3;
        NEj nEjA004;
        int i4;
        NEj nEjA005;
        int i5;
        NEj nEjA006;
        int i6;
        if (this instanceof LxR) {
            LxR lxR = (LxR) this;
            InterfaceC50435OSo interfaceC50435OSo = (InterfaceC50435OSo) obj;
            C24750yX.A0G(interfaceC50435OSo, 0);
            C48736NPk c48736NPk = lxR.A02.A01;
            String str = lxR.A01.A00;
            if (!c48736NPk.A08()) {
                i6 = 2;
                nEjA006 = AbstractC47632Mlb.A0E;
            } else if (TextUtils.isEmpty(str)) {
                NQ8.A0A("BillingClient", "Please provide a valid product type.");
                i6 = 50;
                nEjA006 = AbstractC47632Mlb.A09;
            } else {
                OH5 oh5 = new OH5(c48736NPk, interfaceC50435OSo, str);
                O6U o6u = new O6U();
                o6u.A00 = c48736NPk;
                o6u.A01 = interfaceC50435OSo;
                if (C48736NPk.A02(c48736NPk, o6u, oh5) != null) {
                    return;
                }
                nEjA006 = C48736NPk.A00(c48736NPk);
                i6 = 25;
            }
            c48736NPk.A04.DNo(NH8.A00(nEjA006, i6, 9), c48736NPk.A00);
            interfaceC50435OSo.CNZ(nEjA006, MD9.A00());
            return;
        }
        if (this instanceof LxN) {
            LxN lxN = (LxN) this;
            NGU ngu = lxN.A02;
            String str2 = lxN.A03;
            ngu.A05.add(lxN);
            OGM ogm = ngu.A03;
            ogm.A03 = str2;
            ngu.A00.post(ogm);
            return;
        }
        if (this instanceof LxS) {
            LxS lxS = (LxS) this;
            InterfaceC50437OSq interfaceC50437OSq = (InterfaceC50437OSq) obj;
            C24750yX.A0G(interfaceC50437OSq, 0);
            C48736NPk c48736NPk2 = lxS.A03.A01;
            C47886Mpw c47886Mpw = lxS.A02;
            if (c48736NPk2.A08()) {
                String str3 = c47886Mpw.A00;
                List list = c47886Mpw.A01;
                if (TextUtils.isEmpty(str3)) {
                    NQ8.A0A("BillingClient", "Please fix the input params. SKU type can't be empty.");
                    i5 = 49;
                    nEjA005 = AbstractC47632Mlb.A08;
                } else if (list == null) {
                    NQ8.A0A("BillingClient", "Please fix the input params. The list of SKUs can't be empty.");
                    i5 = 48;
                    nEjA005 = AbstractC47632Mlb.A07;
                } else {
                    CallableC50214OGz callableC50214OGz = new CallableC50214OGz();
                    callableC50214OGz.A00 = c48736NPk2;
                    callableC50214OGz.A02 = str3;
                    callableC50214OGz.A03 = list;
                    callableC50214OGz.A01 = interfaceC50437OSq;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    O6T o6t = new O6T();
                    o6t.A00 = c48736NPk2;
                    o6t.A01 = interfaceC50437OSq;
                    if (C48736NPk.A02(c48736NPk2, o6t, callableC50214OGz) != null) {
                        return;
                    }
                    nEjA005 = C48736NPk.A00(c48736NPk2);
                    i5 = 25;
                }
            } else {
                i5 = 2;
                nEjA005 = AbstractC47632Mlb.A0E;
            }
            C48736NPk.A06(c48736NPk2, nEjA005, i5, 8);
            interfaceC50437OSq.CUr(nEjA005, null);
            return;
        }
        if (this instanceof LxQ) {
            LxQ lxQ = (LxQ) this;
            InterfaceC50434OSn interfaceC50434OSn = (InterfaceC50434OSn) obj;
            C24750yX.A0G(interfaceC50434OSn, 0);
            C48736NPk c48736NPk3 = lxQ.A01.A01;
            String strA00 = AbstractC47314Mg2.A00(lxQ.A02);
            if (c48736NPk3.A08()) {
                OH6 oh6 = new OH6(c48736NPk3, interfaceC50434OSn, strA00);
                O6V o6v = new O6V();
                o6v.A00 = c48736NPk3;
                o6v.A01 = interfaceC50434OSn;
                if (C48736NPk.A02(c48736NPk3, o6v, oh6) != null) {
                    return;
                }
                nEjA004 = C48736NPk.A00(c48736NPk3);
                i4 = 25;
            } else {
                i4 = 2;
                nEjA004 = AbstractC47632Mlb.A0E;
            }
            C48736NPk.A06(c48736NPk3, nEjA004, i4, 11);
            interfaceC50434OSn.CNQ(nEjA004, null);
            return;
        }
        if (this instanceof LxP) {
            LxP lxP = (LxP) this;
            InterfaceC50433OSm interfaceC50433OSm = (InterfaceC50433OSm) obj;
            C24750yX.A0G(interfaceC50433OSm, 0);
            C48736NPk c48736NPk4 = lxP.A03.A01;
            MOG mog = lxP.A02;
            if (!c48736NPk4.A08()) {
                i3 = 2;
                nEjA003 = AbstractC47632Mlb.A0E;
            } else if (c48736NPk4.A0E) {
                CallableC50212OGv callableC50212OGv = new CallableC50212OGv();
                callableC50212OGv.A00 = c48736NPk4;
                callableC50212OGv.A02 = mog;
                callableC50212OGv.A01 = interfaceC50433OSm;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                O6W o6w = new O6W();
                o6w.A00 = c48736NPk4;
                o6w.A01 = interfaceC50433OSm;
                if (C48736NPk.A02(c48736NPk4, o6w, callableC50212OGv) != null) {
                    return;
                }
                nEjA003 = C48736NPk.A00(c48736NPk4);
                i3 = 25;
            } else {
                NQ8.A0A("BillingClient", "Querying product details is not supported.");
                i3 = 20;
                nEjA003 = AbstractC47632Mlb.A0K;
            }
            c48736NPk4.A04.DNo(NH8.A00(nEjA003, i3, 7), c48736NPk4.A00);
            interfaceC50433OSm.CMj(nEjA003, AnonymousClass001.A0t());
            return;
        }
        if (this instanceof LxO) {
            LxO lxO = (LxO) this;
            InterfaceC50432OSl interfaceC50432OSl = (InterfaceC50432OSl) obj;
            C24750yX.A0G(interfaceC50432OSl, 0);
            String str4 = lxO.A02;
            C47641Mlk c47641Mlk = new C47641Mlk();
            c47641Mlk.A00 = str4;
            C48736NPk c48736NPk5 = lxO.A01.A01;
            if (c48736NPk5.A08()) {
                CallableC50211OGu callableC50211OGu = new CallableC50211OGu();
                callableC50211OGu.A00 = c48736NPk5;
                callableC50211OGu.A01 = c47641Mlk;
                callableC50211OGu.A02 = interfaceC50432OSl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                RunnableC49970O6h runnableC49970O6h = new RunnableC49970O6h();
                runnableC49970O6h.A00 = c48736NPk5;
                runnableC49970O6h.A02 = interfaceC50432OSl;
                runnableC49970O6h.A01 = c47641Mlk;
                if (C48736NPk.A02(c48736NPk5, runnableC49970O6h, callableC50211OGu) != null) {
                    return;
                }
                nEjA002 = C48736NPk.A00(c48736NPk5);
                i2 = 25;
            } else {
                i2 = 2;
                nEjA002 = AbstractC47632Mlb.A0E;
            }
            C48736NPk.A06(c48736NPk5, nEjA002, i2, 4);
            interfaceC50432OSl.Bxn(nEjA002, c47641Mlk.A00);
            return;
        }
        LxM lxM = (LxM) this;
        InterfaceC50431OSk interfaceC50431OSk = (InterfaceC50431OSk) obj;
        C24750yX.A0G(interfaceC50431OSk, 0);
        String str5 = lxM.A02;
        C47640Mlj c47640Mlj = new C47640Mlj();
        c47640Mlj.A00 = str5;
        C48736NPk c48736NPk6 = lxM.A01.A01;
        if (!c48736NPk6.A08()) {
            i = 2;
            nEjA00 = AbstractC47632Mlb.A0E;
        } else if (TextUtils.isEmpty(c47640Mlj.A00)) {
            NQ8.A0A("BillingClient", "Please provide a valid purchase token.");
            i = 26;
            nEjA00 = AbstractC47632Mlb.A0B;
        } else if (c48736NPk6.A09) {
            OGx oGx = new OGx();
            oGx.A02 = c48736NPk6;
            oGx.A00 = c47640Mlj;
            oGx.A01 = interfaceC50431OSk;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            O6Y o6y = new O6Y();
            o6y.A01 = c48736NPk6;
            o6y.A00 = interfaceC50431OSk;
            if (C48736NPk.A02(c48736NPk6, o6y, oGx) != null) {
                return;
            }
            nEjA00 = C48736NPk.A00(c48736NPk6);
            i = 25;
        } else {
            i = 27;
            nEjA00 = AbstractC47632Mlb.A04;
        }
        C48736NPk.A06(c48736NPk6, nEjA00, i, 3);
        interfaceC50431OSk.BnP(nEjA00);
    }
}
