package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* renamed from: X.Gpu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35312Gpu implements HNX {
    public static final EMV A0F;
    public static final EMV A0G;
    public BTQ A00;
    public EMV A01;
    public EMV A02;
    public HQD A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final F3U A09;
    public final C35325Gq7 A0A;
    public final Set A0B = AbstractC165607oQ.A1B();
    public final C0WC A0C;
    public final Context A0D;
    public final C4D0 A0E;

    static {
        EMV emv = EMV.A03;
        A0F = ECI.A0U();
        A0G = new EMV(ImmutableList.m410of(), C0RG.A00);
    }

    public C35312Gpu(FbUserSession fbUserSession) {
        this.A04 = fbUserSession;
        C17700kr c17700kr = C17700kr.A00;
        this.A0C = new C0VW(new BTQ(new G65(), (List) c17700kr, (List) c17700kr));
        this.A06 = ECG.A0H();
        Context contextA0D = C18N.A0D();
        this.A0D = contextA0D;
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 99159);
        C273418w c273418wA00 = C273318u.A00(99175);
        this.A05 = c273418wA00;
        this.A08 = C273318u.A00(99216);
        C273418w.A0G(c273418wA00);
        C2B8 c2b8 = C2B8.A0S;
        F3U f3uA00 = C34263GFh.A00(contextA0D, fbUserSession, c2b8);
        this.A09 = f3uA00;
        C273418w.A0G(this.A08);
        ImmutableSet immutableSet = GK7.A03;
        C24750yX.A0G(immutableSet, 0);
        C35325Gq7 c35325Gq7A00 = C34264GFi.A00(contextA0D, fbUserSession, c2b8, new GK7(immutableSet, "DOUBLE_SERVER_QUERY_PRIMARY"));
        this.A0A = c35325Gq7A00;
        this.A0E = AbstractC43061un.A02(AbstractC43031uk.A02(C0RG.A0N));
        EMV emv = A0F;
        this.A01 = emv;
        this.A02 = emv;
        f3uA00.A5S(this);
        c35325Gq7A00.A5S(this);
        if (ECH.A0R(this.A06).A04()) {
            f3uA00.A0B = (C32826Fct) C1C7.A05(fbUserSession, 99457);
        }
        if (C18N.A1X(AbstractC165617oR.A0Q(this.A06), 72341444132936609L)) {
            f3uA00.A0A = (C122825qL) C1C7.A05(fbUserSession, 98541);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.HNX
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public void BzG(EMV emv, InterfaceC36393HQs interfaceC36393HQs, G65 g65, String str) {
        boolean z;
        Integer num;
        Integer num2;
        AbstractC93754aD.A1K(interfaceC36393HQs, emv);
        if (str == null || g65 == null) {
            return;
        }
        G8Y g8y = g65.A01;
        if (g8y == null || !g8y.A00(str)) {
            if (interfaceC36393HQs.equals(this.A09)) {
                Integer num3 = emv.A02;
                if ((num3 == C0RG.A00 || num3 == C0RG.A0j) && emv.A00 == 0) {
                    return;
                }
                ((C30233EEf) C273418w.A0D(((FY0) C273418w.A0D(this.A07)).A01)).A07(str, emv.A01.size());
                this.A01 = emv;
                z = true;
            } else {
                z = false;
            }
            if (interfaceC36393HQs.equals(this.A0A)) {
                g65.A0E = C18O.A1W(emv.A02, C0RG.A0N);
                FY0 fy0 = (FY0) C273418w.A0D(this.A07);
                emv.A01.size();
                C273418w.A0G(fy0.A01);
                this.A02 = emv;
                z = false;
            }
            EMV emv2 = this.A01;
            Integer num4 = emv2.A02;
            Integer num5 = C0RG.A00;
            g65.A0A = (num4 == num5 || num4 == (num = C0RG.A0j) || (num2 = this.A02.A02) == num5 || num2 == num) ? false : true;
            ImmutableList immutableList = emv2.A01;
            C24750yX.A0B(immutableList);
            ImmutableList immutableList2 = this.A02.A01;
            C24750yX.A0B(immutableList2);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) AbstractC12100Xa.A0e(immutableList2, immutableList));
            F3L f3l = F3L.A01;
            C24750yX.A0F(immutableListCopyOf);
            ImmutableList immutableListBkr = f3l.Bkr(immutableListCopyOf);
            C17700kr c17700kr = C17700kr.A00;
            List listCit = c17700kr;
            if (!immutableListBkr.isEmpty()) {
                C0M4 c0m4 = this.A07.A00;
                ((C30233EEf) C273418w.A0D(((FY0) c0m4.get()).A01)).A0A(str, z ? "local_fetch" : "remote_fetch");
                HQD hqd = this.A03;
                if (hqd == null || (listCit = hqd.Cit(g65, immutableListBkr)) == null) {
                    listCit = c17700kr;
                }
                ((C30233EEf) C273418w.A0D(((FY0) c0m4.get()).A01)).A09(str, z ? "local_fetch" : "remote_fetch");
            }
            BTQ btq = new BTQ(g65, (List) immutableListBkr, listCit);
            this.A00 = btq;
            AbstractC42681u7.A02(null, null, new C22556Anb(btq, this, (InterfaceC09350Kg) null, 16), AbstractC43061un.A02(AbstractC43031uk.A01()), 3);
            C0WC c0wc = this.A0C;
            while (!c0wc.AH4(c0wc.getValue(), btq)) {
            }
        }
    }

    public static final void A01(G65 g65, C35312Gpu c35312Gpu, Integer num) {
        F3U f3u;
        EMV emvD02;
        InterfaceC36393HQs interfaceC36393HQs;
        EMV emvD022;
        Integer num2 = C0RG.A00;
        g65.A0B = C18O.A1W(num, num2);
        String str = g65.A05;
        if (str != null) {
            ((C30233EEf) C273418w.A0D(((FY0) C273418w.A0D(c35312Gpu.A07)).A01)).A06(str);
            if (g65.A08 == null || !(!r0.isEmpty())) {
                if (num == num2) {
                    interfaceC36393HQs = c35312Gpu.A09;
                    emvD022 = interfaceC36393HQs.D02(g65, str);
                    c35312Gpu.BzG(emvD022, interfaceC36393HQs, g65, str);
                } else {
                    if (num != C0RG.A01) {
                        f3u = c35312Gpu.A09;
                        emvD02 = f3u.D02(g65, str);
                    }
                    interfaceC36393HQs = c35312Gpu.A0A;
                    emvD022 = interfaceC36393HQs.D02(g65, str);
                    c35312Gpu.BzG(emvD022, interfaceC36393HQs, g65, str);
                }
            }
            f3u = c35312Gpu.A09;
            emvD02 = A0F;
            c35312Gpu.BzG(emvD02, f3u, g65, str);
            interfaceC36393HQs = c35312Gpu.A0A;
            emvD022 = interfaceC36393HQs.D02(g65, str);
            c35312Gpu.BzG(emvD022, interfaceC36393HQs, g65, str);
        }
    }
}
