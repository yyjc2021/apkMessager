package p000X;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qo6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54079Qo6 {
    public final C273418w A00 = C273318u.A00(148329);
    public final List A04 = AnonymousClass001.A0t();
    public final HashMap A01 = AnonymousClass001.A0w();
    public final HashMap A02 = AnonymousClass001.A0w();
    public final HashMap A03 = AnonymousClass001.A0w();

    public static int A00(QWP qwp) {
        return QWP.A00(qwp).A08();
    }

    public static int A01(QWP qwp) {
        return C54058QnI.A02(QWP.A00(qwp)).A07();
    }

    public static C125605vf A02(int i, int i2, int i3, int i4) {
        C125605vf c125605vf = new C125605vf(i, i2);
        c125605vf.A0u = i3;
        c125605vf.A0F = i4;
        return c125605vf;
    }

    public static final List A03(Pg8 pg8, C54079Qo6 c54079Qo6) {
        HashMap map = c54079Qo6.A01;
        if (map.get(pg8) == null) {
            c54079Qo6.A0B(pg8);
        }
        Object obj = map.get(pg8);
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        List list = (List) obj;
        if (AbstractC165607oQ.A1b(list)) {
            return list;
        }
        throw AnonymousClass001.A0P(null);
    }

    public static void A04(C125605vf c125605vf, C125605vf c125605vf2) {
        c125605vf.A0q = 0;
        c125605vf.A0X = -1;
        c125605vf2.A0q = -1;
        c125605vf2.A0X = 0;
    }

    public static void A05(C125605vf c125605vf, C125605vf c125605vf2) {
        c125605vf.A0X = 0;
        c125605vf.A0q = -1;
        c125605vf2.A0X = -1;
        c125605vf2.A0q = 0;
    }

    public static void A06(C125605vf c125605vf, AbstractCollection abstractCollection) {
        c125605vf.A0u = 0;
        c125605vf.A0F = 0;
        c125605vf.A0s = 0;
        c125605vf.A0L = 0;
        abstractCollection.add(c125605vf);
    }

    public static void A07(AbstractCollection abstractCollection, int i) {
        C125605vf c125605vf = new C125605vf(0, i);
        c125605vf.A0u = 0;
        c125605vf.A0F = 0;
        c125605vf.A0s = 0;
        c125605vf.A0L = 0;
        c125605vf.A09 = 0.33333334f;
        abstractCollection.add(c125605vf);
        C125605vf c125605vf2 = new C125605vf(0, i);
        c125605vf2.A0u = 0;
        c125605vf2.A0F = 0;
        c125605vf2.A0s = 0;
        c125605vf2.A0L = 0;
        c125605vf2.A09 = 0.6666667f;
        abstractCollection.add(c125605vf2);
    }

    public static void A08(AbstractCollection abstractCollection, int i, int i2) {
        abstractCollection.add(new QJY(i, i2, 0, 0));
    }

    public static void A09(AbstractCollection abstractCollection, int i, int i2, int i3) {
        abstractCollection.add(new QJY(i, i2, i, i3));
    }

    public final void A0A() {
        this.A04.clear();
        this.A01.clear();
        this.A02.clear();
        this.A03.clear();
    }

    public final void A0B(Pg8 pg8) {
        ArrayList arrayListA0t;
        Pg8 pg82;
        List list;
        C52590Ppx c52590Ppx;
        ArrayList arrayListA0t2;
        ArrayList arrayListA0t3;
        Pg8 pg83;
        List list2;
        QWP qwp = (QWP) C273418w.A0D(this.A00);
        switch (pg8.ordinal()) {
            case 0:
                arrayListA0t2 = AnonymousClass001.A0t();
                int iA00 = (int) (A00(qwp) / 2.0f);
                int iA01 = (int) (A01(qwp) / 2.0f);
                A08(arrayListA0t2, iA01, iA00);
                A09(arrayListA0t2, iA01, iA00, 0);
                arrayListA0t2.add(new QJY(iA01, iA00, 0, iA00));
                arrayListA0t2.add(new QJY(iA01, iA00, iA01, iA00));
                arrayListA0t3 = AnonymousClass001.A0t();
                int i = QBT.A00;
                A06(new C125605vf(0, i), arrayListA0t3);
                A06(new C125605vf(i, 0), arrayListA0t3);
                C125605vf c125605vf = new C125605vf(iA01, iA00);
                c125605vf.A0u = 0;
                c125605vf.A0F = -1;
                C125605vf c125605vfA02 = A02(iA01, iA00, 0, -1);
                C125605vf c125605vfA022 = A02(iA01, iA00, -1, 0);
                C125605vf c125605vfA023 = A02(iA01, iA00, -1, 0);
                if (((C53532a3) C273418w.A0D(qwp.A00)).A01()) {
                    A04(c125605vf, c125605vfA02);
                    A04(c125605vfA022, c125605vfA023);
                } else {
                    A05(c125605vf, c125605vfA02);
                    A05(c125605vfA022, c125605vfA023);
                }
                List listA1H = AbstractC16250gj.A1H(c125605vf, c125605vfA02, c125605vfA022, c125605vfA023);
                pg83 = Pg8.A0A;
                list2 = listA1H;
                c52590Ppx = new C52590Ppx();
                c52590Ppx.A00 = pg83;
                c52590Ppx.A01 = arrayListA0t2;
                c52590Ppx.A02 = arrayListA0t3;
                list = list2;
                c52590Ppx.A03 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Pg8 pg84 = c52590Ppx.A00;
                this.A01.put(pg84, c52590Ppx.A01);
                this.A02.put(pg84, c52590Ppx.A02);
                this.A03.put(pg84, c52590Ppx.A03);
                this.A04.add(pg84);
                return;
            case 1:
                arrayListA0t2 = AnonymousClass001.A0t();
                int iA012 = (int) AbstractC36435HSq.A01(A00(qwp));
                int iA013 = A01(qwp);
                A08(arrayListA0t2, iA013, iA012);
                arrayListA0t2.add(new QJY(iA013, iA012, 0, iA012));
                arrayListA0t3 = AnonymousClass001.A0t();
                A06(new C125605vf(0, QBT.A00), arrayListA0t3);
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                C125605vf c125605vf2 = new C125605vf(iA013, iA012);
                c125605vf2.A0u = 0;
                c125605vf2.A0F = -1;
                c125605vf2.A0s = 0;
                c125605vf2.A0L = 0;
                arrayListA0t4.add(c125605vf2);
                C125605vf c125605vfA024 = A02(iA013, iA012, -1, 0);
                c125605vfA024.A0s = 0;
                c125605vfA024.A0L = 0;
                arrayListA0t4.add(c125605vfA024);
                pg83 = Pg8.A06;
                list2 = arrayListA0t4;
                c52590Ppx = new C52590Ppx();
                c52590Ppx.A00 = pg83;
                c52590Ppx.A01 = arrayListA0t2;
                c52590Ppx.A02 = arrayListA0t3;
                list = list2;
                c52590Ppx.A03 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Pg8 pg842 = c52590Ppx.A00;
                this.A01.put(pg842, c52590Ppx.A01);
                this.A02.put(pg842, c52590Ppx.A02);
                this.A03.put(pg842, c52590Ppx.A03);
                this.A04.add(pg842);
                return;
            case 2:
                arrayListA0t2 = AnonymousClass001.A0t();
                int iA002 = (int) (A00(qwp) / 3.0f);
                int iA014 = A01(qwp);
                A08(arrayListA0t2, iA014, iA002);
                arrayListA0t2.add(new QJY(iA014, iA002, 0, iA002));
                arrayListA0t2.add(new QJY(iA014, iA002, 0, iA002 * 2));
                arrayListA0t3 = AnonymousClass001.A0t();
                A07(arrayListA0t3, QBT.A00);
                ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                C125605vf c125605vf3 = new C125605vf(iA014, iA002);
                c125605vf3.A0u = 0;
                c125605vf3.A0F = -1;
                c125605vf3.A0s = 0;
                c125605vf3.A0L = 0;
                arrayListA0t5.add(c125605vf3);
                A06(new C125605vf(iA014, iA002), arrayListA0t5);
                C125605vf c125605vfA025 = A02(iA014, iA002, -1, 0);
                c125605vfA025.A0s = 0;
                c125605vfA025.A0L = 0;
                arrayListA0t5.add(c125605vfA025);
                pg83 = Pg8.A05;
                list2 = arrayListA0t5;
                c52590Ppx = new C52590Ppx();
                c52590Ppx.A00 = pg83;
                c52590Ppx.A01 = arrayListA0t2;
                c52590Ppx.A02 = arrayListA0t3;
                list = list2;
                c52590Ppx.A03 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Pg8 pg8422 = c52590Ppx.A00;
                this.A01.put(pg8422, c52590Ppx.A01);
                this.A02.put(pg8422, c52590Ppx.A02);
                this.A03.put(pg8422, c52590Ppx.A03);
                this.A04.add(pg8422);
                return;
            case 3:
                arrayListA0t2 = AnonymousClass001.A0t();
                int iA003 = A00(qwp);
                int iA015 = (int) AbstractC36435HSq.A01(A01(qwp));
                A08(arrayListA0t2, iA015, iA003);
                A09(arrayListA0t2, iA015, iA003, 0);
                arrayListA0t3 = AnonymousClass001.A0t();
                A06(new C125605vf(QBT.A00, 0), arrayListA0t3);
                C125605vf c125605vf4 = new C125605vf(iA015, iA003);
                c125605vf4.A0u = 0;
                c125605vf4.A0F = 0;
                C125605vf c125605vf5 = new C125605vf(iA015, iA003);
                c125605vf5.A0u = 0;
                c125605vf5.A0F = 0;
                if (((C53532a3) C273418w.A0D(qwp.A00)).A01()) {
                    A04(c125605vf4, c125605vf5);
                } else {
                    A05(c125605vf4, c125605vf5);
                }
                List listA1H2 = AbstractC16250gj.A1H(c125605vf4, c125605vf5);
                pg83 = Pg8.A08;
                list2 = listA1H2;
                c52590Ppx = new C52590Ppx();
                c52590Ppx.A00 = pg83;
                c52590Ppx.A01 = arrayListA0t2;
                c52590Ppx.A02 = arrayListA0t3;
                list = list2;
                c52590Ppx.A03 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Pg8 pg84222 = c52590Ppx.A00;
                this.A01.put(pg84222, c52590Ppx.A01);
                this.A02.put(pg84222, c52590Ppx.A02);
                this.A03.put(pg84222, c52590Ppx.A03);
                this.A04.add(pg84222);
                return;
            case 4:
                arrayListA0t2 = AnonymousClass001.A0t();
                int iA004 = (int) (A00(qwp) / 3.0f);
                int iA016 = (int) AbstractC36435HSq.A01(A01(qwp));
                A08(arrayListA0t2, iA016, iA004);
                A09(arrayListA0t2, iA016, iA004, 0);
                arrayListA0t2.add(new QJY(iA016, iA004, 0, iA004));
                arrayListA0t2.add(new QJY(iA016, iA004, iA016, iA004));
                int i2 = iA004 * 2;
                arrayListA0t2.add(new QJY(iA016, iA004, 0, i2));
                A09(arrayListA0t2, iA016, iA004, i2);
                arrayListA0t3 = AnonymousClass001.A0t();
                int i3 = QBT.A00;
                A07(arrayListA0t3, i3);
                A06(new C125605vf(i3, 0), arrayListA0t3);
                C125605vf c125605vf6 = new C125605vf(iA016, iA004);
                c125605vf6.A0u = 0;
                c125605vf6.A0F = -1;
                C125605vf c125605vfA026 = A02(iA016, iA004, 0, -1);
                C125605vf c125605vf7 = new C125605vf(iA016, iA004);
                c125605vf7.A0u = 0;
                c125605vf7.A0F = 0;
                C125605vf c125605vf8 = new C125605vf(iA016, iA004);
                c125605vf8.A0u = 0;
                c125605vf8.A0F = 0;
                C125605vf c125605vfA027 = A02(iA016, iA004, -1, 0);
                C125605vf c125605vfA028 = A02(iA016, iA004, -1, 0);
                if (((C53532a3) C273418w.A0D(qwp.A00)).A01()) {
                    A04(c125605vf6, c125605vfA026);
                    A04(c125605vf7, c125605vf8);
                    A04(c125605vfA027, c125605vfA028);
                } else {
                    A05(c125605vf6, c125605vfA026);
                    A05(c125605vf7, c125605vf8);
                    A05(c125605vfA027, c125605vfA028);
                }
                List listA1H3 = AbstractC16250gj.A1H(c125605vf6, c125605vfA026, c125605vf7, c125605vf8, c125605vfA027, c125605vfA028);
                pg83 = Pg8.A09;
                list2 = listA1H3;
                c52590Ppx = new C52590Ppx();
                c52590Ppx.A00 = pg83;
                c52590Ppx.A01 = arrayListA0t2;
                c52590Ppx.A02 = arrayListA0t3;
                list = list2;
                c52590Ppx.A03 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Pg8 pg842222 = c52590Ppx.A00;
                this.A01.put(pg842222, c52590Ppx.A01);
                this.A02.put(pg842222, c52590Ppx.A02);
                this.A03.put(pg842222, c52590Ppx.A03);
                this.A04.add(pg842222);
                return;
            case 5:
                arrayListA0t2 = AnonymousClass001.A0t();
                int iA005 = (int) (A00(qwp) / 2.0f);
                int iA017 = A01(qwp);
                int iA018 = (int) (A01(qwp) / 2.0f);
                A08(arrayListA0t2, iA017, iA005);
                arrayListA0t2.add(new QJY(iA018, iA005, 0, iA005));
                arrayListA0t2.add(new QJY(iA018, iA005, iA018, iA005));
                arrayListA0t3 = AnonymousClass001.A0t();
                int i4 = QBT.A00;
                A06(new C125605vf(0, i4), arrayListA0t3);
                C125605vf c125605vf9 = new C125605vf(i4, 0);
                c125605vf9.A0u = -1;
                c125605vf9.A0F = 0;
                c125605vf9.A0s = 0;
                c125605vf9.A0L = 0;
                c125605vf9.A07 = 0.5f;
                arrayListA0t3.add(c125605vf9);
                C125605vf c125605vfA029 = A02(iA017, iA005, 0, -1);
                c125605vfA029.A0s = 0;
                c125605vfA029.A0L = 0;
                C125605vf c125605vfA0210 = A02(iA018, iA005, -1, 0);
                C125605vf c125605vfA0211 = A02(iA018, iA005, -1, 0);
                if (((C53532a3) C273418w.A0D(qwp.A00)).A01()) {
                    A04(c125605vfA0210, c125605vfA0211);
                } else {
                    A05(c125605vfA0210, c125605vfA0211);
                }
                List listA1H4 = AbstractC16250gj.A1H(c125605vfA029, c125605vfA0210, c125605vfA0211);
                pg83 = Pg8.A04;
                list2 = listA1H4;
                c52590Ppx = new C52590Ppx();
                c52590Ppx.A00 = pg83;
                c52590Ppx.A01 = arrayListA0t2;
                c52590Ppx.A02 = arrayListA0t3;
                list = list2;
                c52590Ppx.A03 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Pg8 pg8422222 = c52590Ppx.A00;
                this.A01.put(pg8422222, c52590Ppx.A01);
                this.A02.put(pg8422222, c52590Ppx.A02);
                this.A03.put(pg8422222, c52590Ppx.A03);
                this.A04.add(pg8422222);
                return;
            case 6:
                arrayListA0t = AnonymousClass001.A0t();
                int iA019 = (int) (A01(qwp) / 2.0f);
                int i5 = (int) (iA019 / 0.5625f);
                int iA006 = (int) ((A00(qwp) - i5) / 2.0f);
                arrayListA0t.add(new QJY(iA019, i5, 0, iA006));
                A09(arrayListA0t, iA019, i5, iA006);
                A08(arrayListA0t, iA019, A00(qwp));
                A09(arrayListA0t, iA019, A00(qwp), 0);
                pg82 = Pg8.A03;
                list = null;
                c52590Ppx = new C52590Ppx();
                c52590Ppx.A00 = pg82;
                c52590Ppx.A01 = arrayListA0t;
                c52590Ppx.A02 = null;
                c52590Ppx.A03 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Pg8 pg84222222 = c52590Ppx.A00;
                this.A01.put(pg84222222, c52590Ppx.A01);
                this.A02.put(pg84222222, c52590Ppx.A02);
                this.A03.put(pg84222222, c52590Ppx.A03);
                this.A04.add(pg84222222);
                return;
            case 7:
                arrayListA0t = AnonymousClass001.A0t();
                int iA0110 = (int) (A01(qwp) / 2.0f);
                int i6 = (int) (iA0110 / 0.5625f);
                int iA007 = (int) ((A00(qwp) - i6) / 2.0f);
                A09(arrayListA0t, iA0110, i6, iA007);
                arrayListA0t.add(new QJY(iA0110, i6, 0, iA007));
                A09(arrayListA0t, iA0110, A00(qwp), 0);
                A08(arrayListA0t, iA0110, A00(qwp));
                pg82 = Pg8.A07;
                list = null;
                c52590Ppx = new C52590Ppx();
                c52590Ppx.A00 = pg82;
                c52590Ppx.A01 = arrayListA0t;
                c52590Ppx.A02 = null;
                c52590Ppx.A03 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Pg8 pg842222222 = c52590Ppx.A00;
                this.A01.put(pg842222222, c52590Ppx.A01);
                this.A02.put(pg842222222, c52590Ppx.A02);
                this.A03.put(pg842222222, c52590Ppx.A03);
                this.A04.add(pg842222222);
                return;
            case 8:
                arrayListA0t = AnonymousClass001.A0t();
                A08(arrayListA0t, A01(qwp), QWP.A00(qwp).A0A());
                pg82 = Pg8.A02;
                list = null;
                c52590Ppx = new C52590Ppx();
                c52590Ppx.A00 = pg82;
                c52590Ppx.A01 = arrayListA0t;
                c52590Ppx.A02 = null;
                c52590Ppx.A03 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Pg8 pg8422222222 = c52590Ppx.A00;
                this.A01.put(pg8422222222, c52590Ppx.A01);
                this.A02.put(pg8422222222, c52590Ppx.A02);
                this.A03.put(pg8422222222, c52590Ppx.A03);
                this.A04.add(pg8422222222);
                return;
            case 9:
                throw AnonymousClass001.A0L("Do not need to build UNSET layout configuration.");
            default:
                throw C18N.A16();
        }
    }
}
