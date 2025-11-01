package p000X;

import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: X.8mL */
/* loaded from: classes5.dex */
public final class C184658mL {
    public long A00;
    public final String A01;
    public final List A02;
    public final List A03;
    public final List A04;
    public final List A05;
    public final List A06;
    public final List A07;

    /* JADX WARN: Illegal instructions before constructor call */
    public C184658mL(C184658mL c184658mL) {
        String str = c184658mL.A01;
        List list = c184658mL.A07;
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            A00(arrayListA1S, it);
        }
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(arrayListA1S);
        List list2 = c184658mL.A02;
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(list2);
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            A00(arrayListA1S2, it2);
        }
        ArrayList arrayListA0g2 = AbstractC12100Xa.A0g(arrayListA1S2);
        List list3 = c184658mL.A06;
        ArrayList arrayListA1S3 = AnonymousClass177.A1S(list3);
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            A00(arrayListA1S3, it3);
        }
        ArrayList arrayListA0g3 = AbstractC12100Xa.A0g(arrayListA1S3);
        List list4 = c184658mL.A04;
        ArrayList arrayListA1S4 = AnonymousClass177.A1S(list4);
        Iterator it4 = list4.iterator();
        while (it4.hasNext()) {
            A00(arrayListA1S4, it4);
        }
        ArrayList arrayListA0g4 = AbstractC12100Xa.A0g(arrayListA1S4);
        List list5 = c184658mL.A03;
        ArrayList arrayListA1S5 = AnonymousClass177.A1S(list5);
        Iterator it5 = list5.iterator();
        while (it5.hasNext()) {
            A00(arrayListA1S5, it5);
        }
        ArrayList arrayListA0g5 = AbstractC12100Xa.A0g(arrayListA1S5);
        List list6 = c184658mL.A05;
        ArrayList arrayListA1S6 = AnonymousClass177.A1S(list6);
        Iterator it6 = list6.iterator();
        while (it6.hasNext()) {
            A00(arrayListA1S6, it6);
        }
        this(str, arrayListA0g, arrayListA0g2, arrayListA0g3, arrayListA0g4, arrayListA0g5, AbstractC12100Xa.A0g(arrayListA1S6), c184658mL.A00);
    }

    public static void A00(AbstractCollection abstractCollection, Iterator it) {
        C184678mN c184678mN = (C184678mN) it.next();
        C24750yX.A0G(c184678mN, 0);
        abstractCollection.add(new C184678mN(c184678mN.A01, c184678mN.A00));
    }

    public final boolean A01() {
        return this.A07.isEmpty() && this.A02.isEmpty() && this.A06.isEmpty() && this.A04.isEmpty() && this.A03.isEmpty() && this.A05.isEmpty() && this.A00 == -1;
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String str2 = this.A01;
        AbstractC93764aE.A17("Entry id: ", C24750yX.A05(str2, 0, Math.min(str2.length(), 10)), sbA0k);
        sbA0k.append('\n');
        sbA0k.append("t_0:");
        sbA0k.append('\n');
        sbA0k.append(AbstractC184648mK.A01(this.A07));
        sbA0k.append('\n');
        sbA0k.append("t_50:");
        sbA0k.append('\n');
        sbA0k.append(AbstractC184648mK.A01(this.A02));
        sbA0k.append('\n');
        sbA0k.append("t_100:");
        sbA0k.append('\n');
        sbA0k.append(AbstractC184648mK.A01(this.A04));
        sbA0k.append('\n');
        sbA0k.append("t_50c:");
        sbA0k.append('\n');
        sbA0k.append(AbstractC184648mK.A01(this.A03));
        sbA0k.append('\n');
        sbA0k.append("t_100c:");
        sbA0k.append('\n');
        sbA0k.append(AbstractC184648mK.A01(this.A05));
        sbA0k.append('\n');
        long j = this.A00;
        if (j == -1) {
            str = "N/A";
        } else {
            str = new SimpleDateFormat("mm:ss.SSS", Locale.ENGLISH).format(new Date(j));
            C24750yX.A0C(str);
        }
        AbstractC93764aE.A17("full impression: ", str, sbA0k);
        sbA0k.append('\n');
        return C24750yX.A03(sbA0k);
    }

    public C184658mL(String str, List list, List list2, List list3, List list4, List list5, List list6, long j) {
        this.A01 = str;
        this.A07 = list;
        this.A02 = list2;
        this.A06 = list3;
        this.A04 = list4;
        this.A03 = list5;
        this.A05 = list6;
        this.A00 = j;
    }
}
