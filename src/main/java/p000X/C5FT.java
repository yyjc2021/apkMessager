package p000X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.5FT */
/* loaded from: classes4.dex */
public final class C5FT extends AbstractC89414Fa {
    public final C78283kM A00;
    public final C78283kM A01;
    public final C49192Ev A02;
    public final Map A03;
    public final C49182Eu[] A04;

    public C5FT(C49102Em c49102Em, InterfaceC880148d interfaceC880148d, C31B c31b, C2Ee c2Ee) throws C79383mU {
        super(c49102Em, interfaceC880148d, c31b);
        C110265Er c110265Er = c31b.A00;
        if (c110265Er == null) {
            throw new C79383mU(C18M.A00(798));
        }
        this.A00 = AbstractC49172Et.A00(c2Ee, Collections.singletonList(c110265Er));
        this.A01 = null;
        String str = c31b.A01;
        C49142Eq c49142Eq = new C49142Eq();
        c49142Eq.A02 = str;
        c49142Eq.A01 = "DUMMY_PARAM_NAME";
        C49192Ev c49192EvA01 = AbstractC49172Et.A01(Collections.singletonList(c49142Eq));
        this.A02 = c49192EvA01;
        String str2 = c31b.A02;
        C49152Er c49152Er = new C49152Er();
        c49152Er.A00 = "DUMMY_PARAM_NAME";
        c49152Er.A01 = str2;
        C49182Eu[] c49182EuArrA02 = AbstractC49172Et.A02(c49192EvA01, Collections.singletonList(c49152Er));
        this.A04 = c49182EuArrA02;
        List<C157067Xv> list = c31b.A03;
        if (list == null) {
            throw new C79383mU("Missing table");
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (C157067Xv c157067Xv : list) {
            C5FS c5fs = new C5FS();
            c5fs.A00 = c157067Xv.A00;
            ArrayList arrayListA0u = AnonymousClass001.A0u(1);
            c5fs.A01 = arrayListA0u;
            C49152Er c49152Er2 = new C49152Er();
            c49152Er2.A01 = c157067Xv.A01;
            c49152Er2.A00 = "DUMMY_PARAM_NAME";
            arrayListA0u.add(c49152Er2);
            arrayListA0t.add(c5fs);
        }
        this.A03 = A00(c49192EvA01, arrayListA0t, c49182EuArrA02);
    }

    public static HashMap A00(C49192Ev c49192Ev, List list, C49182Eu[] c49182EuArr) throws C79383mU {
        int iIntValue;
        HashMap mapA0w = AnonymousClass001.A0w();
        if (list == null) {
            throw new C79383mU("Missing table");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C5FS c5fs = (C5FS) it.next();
            int i = c49192Ev.A00;
            C49182Eu[] c49182EuArr2 = new C49182Eu[i];
            List<C49152Er> list2 = c5fs.A01;
            if (list2 == null) {
                throw new C79383mU("Missing table item values");
            }
            if (c5fs.A00 == null) {
                throw new C79383mU("Missing table item bucket");
            }
            for (C49152Er c49152Er : list2) {
                Number numberA0m = C18N.A0m(c49152Er.A00, c49192Ev.A01);
                if (numberA0m == null || (iIntValue = numberA0m.intValue()) >= i) {
                    throw new C79383mU(C18M.A00(867), c49152Er.A00);
                }
                c49182EuArr2[iIntValue] = new C49182Eu(c49192Ev.A02[iIntValue], c49152Er.A01);
            }
            for (int i2 = 0; i2 < i; i2++) {
                if (c49182EuArr2[i2] == null) {
                    c49182EuArr2[i2] = c49182EuArr[i2];
                }
            }
            mapA0w.put(c5fs.A00.toLowerCase(Locale.US), c49182EuArr2);
        }
        return mapA0w;
    }

    @Override // p000X.InterfaceC49092El
    public C110295Eu[] AgW() {
        return this.A00.A02;
    }

    @Override // p000X.InterfaceC49092El
    public C110295Eu[] B0x() {
        C78283kM c78283kM = this.A01;
        if (c78283kM != null) {
            return c78283kM.A02;
        }
        return null;
    }

    @Override // p000X.InterfaceC49092El
    public int B4K(String str) {
        Number numberA0m = C18N.A0m(str, this.A02.A01);
        if (numberA0m == null) {
            return -1;
        }
        return numberA0m.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x002b  */
    @Override // p000X.InterfaceC49092El
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C49202Ew CsB(InterfaceC162097iB interfaceC162097iB) {
        String name;
        C78283kM c78283kM = this.A00;
        C49182Eu[] c49182EuArrA00 = AbstractC110335Ey.A00(c78283kM, interfaceC162097iB);
        int i = c78283kM.A00;
        C110305Ev[] c110305EvArr = c78283kM.A01;
        String[] strArr = new String[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            C49182Eu c49182Eu = c49182EuArrA00[i2];
            if (c49182Eu != null) {
                List<InterfaceC163507kZ> list = c110305EvArr[i2].A00;
                if (list.isEmpty()) {
                    name = c49182Eu.toString().toLowerCase(Locale.US);
                } else {
                    for (InterfaceC163507kZ interfaceC163507kZ : list) {
                        if (interfaceC163507kZ.Bit(c49182Eu)) {
                            name = interfaceC163507kZ.getName();
                        }
                    }
                    name = "n/a";
                }
                if (name == null) {
                    name = "n/a";
                }
            }
            strArr[i2] = name;
            i2++;
        }
        C78283kM c78283kM2 = this.A01;
        C49182Eu[] c49182EuArrA002 = c78283kM2 != null ? AbstractC110335Ey.A00(c78283kM2, interfaceC162097iB) : null;
        C49182Eu[] c49182EuArr = (C49182Eu[]) this.A03.get(TextUtils.join(", ", strArr));
        if (c49182EuArr == null) {
            c49182EuArr = this.A04;
        }
        this.A06.ClU(this, c49182EuArrA00, c49182EuArrA002, c49182EuArr, strArr, super.A00);
        return new C49202Ew(this, c49182EuArr);
    }

    public C5FT(C49102Em c49102Em, InterfaceC880148d interfaceC880148d, C5FR c5fr, C2Ee c2Ee) {
        C78283kM c78283kMA00;
        super(c49102Em, interfaceC880148d, c5fr);
        this.A00 = AbstractC49172Et.A00(c2Ee, c5fr.A00);
        List list = c5fr.A02;
        if (list != null && !list.isEmpty()) {
            c78283kMA00 = AbstractC49172Et.A00(c2Ee, c5fr.A02);
        } else {
            c78283kMA00 = null;
        }
        this.A01 = c78283kMA00;
        C49192Ev c49192EvA01 = AbstractC49172Et.A01(c5fr.A03);
        this.A02 = c49192EvA01;
        C49182Eu[] c49182EuArrA02 = AbstractC49172Et.A02(c49192EvA01, c5fr.A01);
        this.A04 = c49182EuArrA02;
        this.A03 = A00(c49192EvA01, c5fr.A04, c49182EuArrA02);
    }
}
