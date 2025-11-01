package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1Q3 */
/* loaded from: classes2.dex */
public final class C1Q3 {
    public final InterfaceC12750aj A00;

    public C1Q3(InterfaceC12750aj interfaceC12750aj) {
        this.A00 = interfaceC12750aj;
    }

    public void A00(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AnonymousClass554 anonymousClass554 = (AnonymousClass554) it.next();
            List<C5PZ> list2 = anonymousClass554.A01;
            if (!list2.isEmpty()) {
                C0Ma c0Ma = (C0Ma) this.A00.get();
                if (C0JZ.A00(c0Ma)) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (C5PZ c5pz : list2) {
                        C112505Pb c112505Pb = new C112505Pb();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        String[] strArr = c5pz.A09;
                        String[] strArr2 = c5pz.A08;
                        for (int i = 0; i < strArr.length; i++) {
                            C112515Pc c112515Pc = new C112515Pc();
                            c112515Pc.A07("name", strArr[i]);
                            String str = strArr2[i];
                            C112545Pg c112545Pg = new C112545Pg();
                            c112545Pg.A07("string_value", str);
                            c112515Pc.A02(c112545Pg, "value");
                            arrayListA0t2.add(c112515Pc);
                        }
                        String[] strArr3 = c5pz.A06;
                        long[] jArr = c5pz.A02;
                        for (int i2 = 0; i2 < strArr3.length; i2++) {
                            C112515Pc c112515Pc2 = new C112515Pc();
                            c112515Pc2.A07("name", strArr3[i2]);
                            long j = jArr[i2];
                            C112545Pg c112545Pg2 = new C112545Pg();
                            c112545Pg2.A06("int_value", Long.valueOf(j));
                            c112515Pc2.A02(c112545Pg2, "value");
                            arrayListA0t2.add(c112515Pc2);
                        }
                        c112505Pb.A08("dimensions", arrayListA0t2);
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        String[] strArr4 = c5pz.A07;
                        String[] strArr5 = c5pz.A0A;
                        for (int i3 = 0; i3 < strArr4.length; i3++) {
                            C112555Ph c112555Ph = new C112555Ph();
                            c112555Ph.A07("metric", strArr4[i3]);
                            String str2 = strArr5[i3];
                            C112565Pi c112565Pi = new C112565Pi();
                            c112565Pi.A07("string_value", str2);
                            c112555Ph.A02(c112565Pi, "value");
                            arrayListA0t3.add(c112555Ph);
                        }
                        String[] strArr6 = c5pz.A05;
                        long[] jArr2 = c5pz.A03;
                        for (int i4 = 0; i4 < strArr6.length; i4++) {
                            C112555Ph c112555Ph2 = new C112555Ph();
                            c112555Ph2.A07("metric", strArr6[i4]);
                            long j2 = jArr2[i4];
                            C112565Pi c112565Pi2 = new C112565Pi();
                            c112565Pi2.A06("int_value", Long.valueOf(j2));
                            c112555Ph2.A02(c112565Pi2, "value");
                            arrayListA0t3.add(c112555Ph2);
                        }
                        String[] strArr7 = c5pz.A04;
                        double[] dArr = c5pz.A01;
                        for (int i5 = 0; i5 < strArr7.length; i5++) {
                            C112555Ph c112555Ph3 = new C112555Ph();
                            c112555Ph3.A07("metric", strArr7[i5]);
                            double d = dArr[i5];
                            C112565Pi c112565Pi3 = new C112565Pi();
                            c112565Pi3.A04("double_value", Double.valueOf(d));
                            c112555Ph3.A02(c112565Pi3, "value");
                            arrayListA0t3.add(c112555Ph3);
                        }
                        c112505Pb.A08("aggregations", arrayListA0t3);
                        c112505Pb.A06("count", C18N.A0l(c5pz.A00));
                        arrayListA0t.add(c112505Pb);
                    }
                    c0Ma.A0C("scenario", anonymousClass554.A00);
                    c0Ma.A0D("summaries", arrayListA0t);
                    c0Ma.Beo();
                }
            }
        }
    }
}
