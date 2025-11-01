package p000X;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1gL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35651gL {
    public C35641gK A00;
    public List A01;
    public boolean A02;
    public boolean A03;
    public final List A04;

    public C35651gL(C35641gK c35641gK, List list) {
        this.A04 = list;
        this.A00 = c35641gK;
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C35621gI) it.next()).A00(this.A00));
        }
        this.A01 = arrayList;
    }

    public static C35641gK A00(C35651gL c35651gL) {
        C35641gK c35641gK = c35651gL.A00;
        new HashSet();
        C2N6.A06(c35641gK);
        return c35641gK;
    }

    public final void A01() {
        boolean z = this.A03;
        if (!z) {
            AnonymousClass066.A05(z);
            throw C0RU.createAndThrow();
        }
        this.A03 = false;
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            ((C35681gO) it.next()).A00.A00.Bdk();
        }
    }

    public final void A02() {
        boolean z = this.A02;
        if (!z) {
            AnonymousClass066.A05(z);
            throw C0RU.createAndThrow();
        }
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            ((C35681gO) it.next()).A00.A00.CcC();
        }
        this.A02 = false;
    }

    public final void A03() {
        boolean z = !this.A02;
        if (!z) {
            AnonymousClass066.A05(z);
            throw C0RU.createAndThrow();
        }
        this.A02 = true;
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            ((C35681gO) it.next()).A00.A00.CXX();
        }
    }

    public final void A04() {
        boolean z = !this.A03;
        if (!z) {
            AnonymousClass066.A05(z);
            throw C0RU.createAndThrow();
        }
        this.A03 = true;
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            ((C35681gO) it.next()).A00.A00.Bdl();
        }
    }

    public final void A05(C35641gK c35641gK) {
        Object objA00;
        if (c35641gK.equals(this.A00)) {
            return;
        }
        c35641gK.toString();
        boolean z = this.A03;
        boolean z2 = this.A02;
        if (z2) {
            A02();
        }
        if (z) {
            A01();
        }
        List list = this.A04;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C35621gI c35621gI = (C35621gI) obj;
            C35681gO c35681gO = (C35681gO) this.A01.get(i);
            boolean[] zArrDB7 = c35681gO.A00.A00.DB7(c35641gK, this.A00);
            C24750yX.A0F(zArrDB7);
            int length = zArrDB7.length;
            if (length != 0) {
                int i3 = 0;
                while (zArrDB7[i3]) {
                    i3++;
                    if (i3 >= length) {
                        objA00 = this.A01.get(i);
                        break;
                    }
                }
                objA00 = c35621gI.A00(c35641gK);
            } else {
                objA00 = c35621gI.A00(c35641gK);
            }
            arrayListA1R.add(objA00);
            i = i2;
        }
        this.A01 = arrayListA1R;
        this.A00 = c35641gK;
        if (z) {
            A04();
        }
        if (z2) {
            A03();
        }
    }
}
