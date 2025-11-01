package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LxL extends Nv3 {
    public C46987MZi A00;
    public BTO A01;
    public String A02;

    private final C48155Mup A00() {
        MOF mof;
        List list;
        MU9 mu9A01 = A01(this);
        if (mu9A01 == null || (mof = mu9A01.A00) == null || (list = mof.A00) == null) {
            return null;
        }
        return (C48155Mup) AbstractC12100Xa.A0V(list);
    }

    public static final MU9 A01(LxL lxL) {
        List list = lxL.A00.A06;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((MU9) next).A02 == null) {
                obj = next;
                break;
            }
        }
        return (MU9) obj;
    }

    @Override // p000X.OYk
    public String B3d() {
        String str;
        BTO bto = this.A01;
        if (bto != null && (str = bto.A01) != null) {
            return str;
        }
        String str2 = this.A00.A01;
        C24750yX.A0C(str2);
        return str2;
    }

    @Override // p000X.OYk
    public String B7H() {
        String str;
        C48155Mup c48155MupA00 = A00();
        return (c48155MupA00 == null || (str = c48155MupA00.A03) == null) ? "" : str;
    }

    @Override // p000X.OYk
    public long B7I() {
        C48155Mup c48155MupA00 = A00();
        if (c48155MupA00 != null) {
            return c48155MupA00.A02;
        }
        return 0L;
    }

    @Override // p000X.OYk
    public String B7J() {
        String str;
        C48155Mup c48155MupA00 = A00();
        return (c48155MupA00 == null || (str = c48155MupA00.A04) == null) ? "" : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x005a  */
    @Override // p000X.OYk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C23941BRs B8B() {
        int iB7I;
        String strB7J;
        Object next;
        MOF mof;
        List list;
        C48155Mup c48155Mup;
        String str = this.A02;
        if (str == null) {
            iB7I = (int) (B7I() / 10000);
            strB7J = B7J();
        } else {
            List list2 = this.A00.A06;
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (C24750yX.areEqual(((MU9) next).A02, str)) {
                        break;
                    }
                }
                MU9 mu9 = (MU9) next;
                if (mu9 == null || (mof = mu9.A00) == null || (list = mof.A00) == null || (c48155Mup = (C48155Mup) AbstractC12100Xa.A0V(list)) == null) {
                    iB7I = 0;
                } else {
                    iB7I = (int) (c48155Mup.A02 / 10000);
                    strB7J = c48155Mup.A04;
                    if (strB7J == null) {
                    }
                }
                strB7J = "";
            }
        }
        return new C23941BRs(iB7I, strB7J, 4);
    }

    @Override // p000X.OYk
    public String BEN() {
        String str = this.A00.A01;
        C24750yX.A0C(str);
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0149  */
    @Override // p000X.OYk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List BGh() {
        List list;
        Object next;
        Object next2;
        BTF btf;
        String str;
        Integer num;
        C22571Anq c22571Anq;
        List list2 = this.A00.A06;
        if (list2 == null) {
            return C17700kr.A00;
        }
        ArrayList<MU9> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list2) {
            if (((MU9) obj).A02 != null) {
                arrayListA0t.add(obj);
            }
        }
        BTO bto = this.A01;
        if (bto == null || (c22571Anq = (C22571Anq) bto.A00) == null || (list = (List) c22571Anq.A00) == null) {
            list = C17700kr.A00;
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (MU9 mu9 : arrayListA0t) {
            List list3 = mu9.A00.A00;
            C24750yX.A0C(list3);
            Iterator it = list3.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C48155Mup) next).A01 != 1) {
                    }
                } else {
                    next = null;
                }
            }
            C48155Mup c48155Mup = (C48155Mup) next;
            if (c48155Mup != null) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (C24750yX.areEqual(((BT1) next2).A00, mu9.A02)) {
                        }
                    } else {
                        next2 = null;
                    }
                }
                BT1 bt1 = (BT1) next2;
                String str2 = bt1 != null ? bt1.A01 : null;
                String str3 = c48155Mup.A05;
                if (AbstractC44810L6p.A01(str3) < 3 || str3.charAt(0) != 'P') {
                    btf = new BTF(C0RG.A0Y, 0);
                    switch (AnonymousClass001.A01(btf.A01)) {
                        case 1:
                            str = "Week";
                            break;
                        case 2:
                            str = "Month";
                            break;
                        case 3:
                            str = "Year";
                            break;
                        case 4:
                            str = "";
                            break;
                        default:
                            str = "Day";
                            break;
                    }
                    int i = btf.A00;
                    int i2 = c48155Mup.A00;
                    long j = c48155Mup.A02;
                    String str4 = c48155Mup.A03;
                    C24750yX.A0C(str4);
                    String str5 = mu9.A03;
                    C24750yX.A0C(str5);
                    C46088Lpp c46088Lpp = new C46088Lpp();
                    c46088Lpp.A06 = str;
                    c46088Lpp.A01 = i;
                    c46088Lpp.A00 = i2;
                    c46088Lpp.A02 = j;
                    c46088Lpp.A03 = str4;
                    c46088Lpp.A04 = str2;
                    c46088Lpp.A05 = str5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t2.add(c46088Lpp);
                } else {
                    String strA18 = AbstractC93734aB.A18(str3, 1);
                    int iA03 = AbstractC44810L6p.A03(strA18, 1);
                    if (iA03 < 0) {
                        iA03 = 0;
                    }
                    Integer numA0e = AbstractC18180ln.A0e(C0CQ.A02(strA18, iA03));
                    String strA03 = C0CQ.A03(str3, 1);
                    int iHashCode = strA03.hashCode();
                    if (iHashCode == 68) {
                        if (strA03.equals("D")) {
                            num = C0RG.A00;
                        }
                        if (numA0e == null) {
                        }
                    } else if (iHashCode == 77) {
                        if (strA03.equals("M")) {
                            num = C0RG.A0C;
                        }
                        if (numA0e == null) {
                        }
                    } else if (iHashCode != 87) {
                        num = (iHashCode == 89 && strA03.equals("Y")) ? C0RG.A0N : C0RG.A0Y;
                        if (numA0e == null && num != C0RG.A0Y) {
                            btf = new BTF(num, numA0e.intValue());
                        }
                        switch (AnonymousClass001.A01(btf.A01)) {
                        }
                        int i3 = btf.A00;
                        int i22 = c48155Mup.A00;
                        long j2 = c48155Mup.A02;
                        String str42 = c48155Mup.A03;
                        C24750yX.A0C(str42);
                        String str52 = mu9.A03;
                        C24750yX.A0C(str52);
                        C46088Lpp c46088Lpp2 = new C46088Lpp();
                        c46088Lpp2.A06 = str;
                        c46088Lpp2.A01 = i3;
                        c46088Lpp2.A00 = i22;
                        c46088Lpp2.A02 = j2;
                        c46088Lpp2.A03 = str42;
                        c46088Lpp2.A04 = str2;
                        c46088Lpp2.A05 = str52;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t2.add(c46088Lpp2);
                    } else {
                        if (strA03.equals("W")) {
                            num = C0RG.A01;
                        }
                        if (numA0e == null) {
                            btf = new BTF(C0RG.A0Y, 0);
                            switch (AnonymousClass001.A01(btf.A01)) {
                            }
                            int i32 = btf.A00;
                            int i222 = c48155Mup.A00;
                            long j22 = c48155Mup.A02;
                            String str422 = c48155Mup.A03;
                            C24750yX.A0C(str422);
                            String str522 = mu9.A03;
                            C24750yX.A0C(str522);
                            C46088Lpp c46088Lpp22 = new C46088Lpp();
                            c46088Lpp22.A06 = str;
                            c46088Lpp22.A01 = i32;
                            c46088Lpp22.A00 = i222;
                            c46088Lpp22.A02 = j22;
                            c46088Lpp22.A03 = str422;
                            c46088Lpp22.A04 = str2;
                            c46088Lpp22.A05 = str522;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t2.add(c46088Lpp22);
                        }
                    }
                }
            }
        }
        return arrayListA0t2;
    }
}
