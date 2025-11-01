package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.NEq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48652NEq {
    public final InterfaceC50563OYt A00;
    public final C48040Msa A01;

    public C48652NEq(InterfaceC50563OYt interfaceC50563OYt) {
        this.A00 = interfaceC50563OYt;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (interfaceC50563OYt.All()) {
            arrayListA0t.add(new NtN());
        }
        if (interfaceC50563OYt.AzU() > 0) {
            long jAzU = interfaceC50563OYt.AzU();
            NtL ntL = new NtL();
            ntL.A00 = jAzU;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(ntL);
        }
        long jAzD = interfaceC50563OYt.AzD();
        Long lValueOf = jAzD <= 0 ? null : Long.valueOf(jAzD);
        List listA0w = C18O.A0w(interfaceC50563OYt.BOr(), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        ArrayList arrayListA1S = AnonymousClass177.A1S(listA0w);
        Iterator it = listA0w.iterator();
        while (it.hasNext()) {
            AbstractC165637oT.A1T(arrayListA1S, it);
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it2 = arrayListA1S.iterator();
        while (it2.hasNext()) {
            A00(arrayListA0t2, it2);
        }
        Set setA0x = AbstractC12100Xa.A0x(arrayListA0t2);
        if (!setA0x.isEmpty()) {
            arrayListA0t.add(new NtP(setA0x, false));
        }
        List listA0w2 = C18O.A0w(this.A00.AeO(), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA0w2);
        Iterator it3 = listA0w2.iterator();
        while (it3.hasNext()) {
            AbstractC165637oT.A1T(arrayListA1S2, it3);
        }
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        Iterator it4 = arrayListA1S2.iterator();
        while (it4.hasNext()) {
            A00(arrayListA0t3, it4);
        }
        Set setA0x2 = AbstractC12100Xa.A0x(arrayListA0t3);
        if (!setA0x2.isEmpty()) {
            Iterator it5 = setA0x2.iterator();
            while (it5.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it5);
                if (strA0h.length() == 1) {
                    NtK ntK = new NtK();
                    ntK.A00 = strA0h;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(ntK);
                }
            }
        }
        if (this.A00.Alk()) {
            arrayListA0t.add(new NtO());
        }
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        if (this.A00.Alm()) {
            arrayListA0t4.add(new C42623KEs());
        }
        List listA0w3 = C18O.A0w(this.A00.BOs(), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        ArrayList arrayListA1S3 = AnonymousClass177.A1S(listA0w3);
        Iterator it6 = listA0w3.iterator();
        while (it6.hasNext()) {
            AbstractC165637oT.A1T(arrayListA1S3, it6);
        }
        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
        Iterator it7 = arrayListA1S3.iterator();
        while (it7.hasNext()) {
            A00(arrayListA0t5, it7);
        }
        Set setA0x3 = AbstractC12100Xa.A0x(arrayListA0t5);
        if (!setA0x3.isEmpty()) {
            arrayListA0t4.add(new NtP(setA0x3, true));
        }
        List listA0w4 = C18O.A0w(this.A00.Azw(), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        ArrayList arrayListA1S4 = AnonymousClass177.A1S(listA0w4);
        Iterator it8 = listA0w4.iterator();
        while (it8.hasNext()) {
            arrayListA1S4.add(C24750yX.A04(AbstractC93744aC.A0r(AnonymousClass001.A0h(it8))));
        }
        ArrayList arrayListA0t6 = AnonymousClass001.A0t();
        Iterator it9 = arrayListA1S4.iterator();
        while (it9.hasNext()) {
            A00(arrayListA0t6, it9);
        }
        Set setA0x4 = AbstractC12100Xa.A0x(arrayListA0t6);
        if (!setA0x4.isEmpty()) {
            NtM ntM = new NtM();
            ntM.A00 = setA0x4;
            ntM.A01 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t4.add(ntM);
        }
        C48040Msa c48040Msa = new C48040Msa();
        c48040Msa.A02 = arrayListA0t;
        c48040Msa.A01 = arrayListA0t4;
        c48040Msa.A00 = lValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c48040Msa;
    }

    public static void A00(AbstractCollection abstractCollection, Iterator it) {
        Object next = it.next();
        if (AbstractC18130li.A0Q((String) next)) {
            return;
        }
        abstractCollection.add(next);
    }

    public final boolean A01(List list) {
        C48040Msa c48040Msa = this.A01;
        if (list.isEmpty()) {
            return false;
        }
        Long l = c48040Msa.A00;
        if (l != null && list.size() >= l.longValue()) {
            return true;
        }
        for (OWY owy : c48040Msa.A01) {
            ArrayList arrayListA1S = AnonymousClass177.A1S(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA1S.add(((C33985FzO) it.next()).A00);
            }
            if (!owy.ASF(arrayListA1S)) {
                return false;
            }
        }
        List<OWY> list2 = c48040Msa.A02;
        if (list2.isEmpty()) {
            return true;
        }
        for (OWY owy2 : list2) {
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(list);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayListA1S2.add(((C33985FzO) it2.next()).A00);
            }
            if (owy2.ASF(arrayListA1S2)) {
                return true;
            }
        }
        return false;
    }
}
