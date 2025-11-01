package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Jrn */
/* loaded from: classes8.dex */
public final class C41922Jrn {
    public static final C41966Jsb A05 = new C41966Jsb();
    public final C40122J1l A00;
    public final List A01;
    public final C41829JpK A02;
    public final IFY A03;
    public final List A04;

    public C41922Jrn(C40122J1l c40122J1l, C41829JpK c41829JpK) {
        this.A00 = c40122J1l;
        this.A02 = c41829JpK;
        IFY ify = c40122J1l != null ? new IFY(c40122J1l.A00) : null;
        this.A03 = ify;
        ArrayList arrayListA0e = AbstractC12100Xa.A0e(AbstractC84953xB.A00(), C24750yX.A07(JCV.A00(ify)));
        this.A04 = arrayListA0e;
        C41989JtK c41989JtK = C41989JtK.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = arrayListA0e.iterator();
        while (it.hasNext()) {
            arrayListA0t.addAll(C41989JtK.A02(c41989JtK, (EnumC84963xC) it.next()));
        }
        this.A01 = arrayListA0t;
    }

    public static Iterator A00(C41922Jrn c41922Jrn, Object obj) {
        C24750yX.A0G(obj, 0);
        List list = c41922Jrn.A01;
        C24750yX.A0G(list, 0);
        return list.iterator();
    }

    public final float A01(EnumC40027Iyr enumC40027Iyr) {
        Float fDAy;
        Iterator itA00 = A00(this, enumC40027Iyr);
        while (true) {
            if (!itA00.hasNext()) {
                fDAy = C42398K6a.A00.DAy(enumC40027Iyr);
                break;
            }
            fDAy = AbstractC36438HSt.A0c(itA00).DAy(enumC40027Iyr);
            if (fDAy != null) {
                break;
            }
        }
        return fDAy.floatValue();
    }

    public final float A02(EnumC40031Iyv enumC40031Iyv) {
        Float fDBX;
        Iterator itA00 = A00(this, enumC40031Iyv);
        while (true) {
            if (!itA00.hasNext()) {
                fDBX = C42398K6a.A00.DBX(enumC40031Iyv);
                break;
            }
            fDBX = AbstractC36438HSt.A0c(itA00).DBX(enumC40031Iyv);
            if (fDBX != null) {
                break;
            }
        }
        return fDBX.floatValue();
    }

    public final float A03(EnumC39850Ivv enumC39850Ivv) {
        C24750yX.A0G(enumC39850Ivv, 0);
        return C41989JtK.A01(enumC39850Ivv, this.A01).A00;
    }

    public final float A04(EnumC39850Ivv enumC39850Ivv) {
        C24750yX.A0G(enumC39850Ivv, 0);
        C2I2 c2i2A01 = C41989JtK.A01(enumC39850Ivv, this.A01);
        C4J2 c4j2 = c2i2A01.A02;
        if (c4j2 instanceof C49932Hw) {
            return ((C49932Hw) c4j2).A00;
        }
        if (!(c4j2 instanceof C36996Hgl)) {
            throw C18N.A16();
        }
        return c2i2A01.A00 * ((C36996Hgl) c4j2).A00;
    }

    public final int A05(EnumC40026Iyq enumC40026Iyq) {
        C24750yX.A0G(enumC40026Iyq, 0);
        return C41989JtK.A00(enumC40026Iyq, this.A01);
    }

    public final int A06(EnumC40026Iyq enumC40026Iyq, C41681s6 c41681s6) {
        C24750yX.A0I(c41681s6, enumC40026Iyq);
        return C0CS.A00(C41681s6.A00(c41681s6), C41989JtK.A00(enumC40026Iyq, this.A01));
    }

    public final int A07(Integer num) {
        Integer numA8P;
        Iterator itA00 = A00(this, num);
        while (true) {
            if (!itA00.hasNext()) {
                numA8P = C42398K6a.A00.A8P(num);
                break;
            }
            numA8P = AbstractC36438HSt.A0c(itA00).A8P(num);
            if (numA8P != null) {
                break;
            }
        }
        return numA8P.intValue();
    }

    public final IF3 A08(Integer num) {
        Iterator itA00 = A00(this, num);
        while (itA00.hasNext()) {
            IF3 if3D7B = AbstractC36438HSt.A0c(itA00).D7B(num);
            if (if3D7B != null) {
                return if3D7B;
            }
        }
        return C42398K6a.A00.D7B(num);
    }

    public final C36995Hgk A09(Integer num) {
        Iterator itA00 = A00(this, num);
        while (itA00.hasNext()) {
            C36995Hgk c36995HgkACA = AbstractC36438HSt.A0c(itA00).ACA(num);
            if (c36995HgkACA != null) {
                return c36995HgkACA;
            }
        }
        return C42398K6a.A00.ACA(num);
    }
}
