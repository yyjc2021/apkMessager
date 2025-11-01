package p000X;

import android.util.Pair;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.4Au */
/* loaded from: classes3.dex */
public abstract class AbstractC88564Au {
    public void A00() {
        InterfaceC877346o interfaceC877346o;
        Pair pair;
        boolean zRemove;
        ArrayList arrayList;
        C46J c46j;
        ArrayList arrayListA03;
        ArrayList arrayListA01;
        if (this instanceof C4MZ) {
            C4MZ c4mz = (C4MZ) this;
            C2LG c2lg = c4mz.A01;
            synchronized (c2lg) {
                CopyOnWriteArraySet copyOnWriteArraySet = c2lg.A06;
                pair = c4mz.A00;
                zRemove = copyOnWriteArraySet.remove(pair);
                arrayList = null;
                if (!zRemove) {
                    c46j = null;
                    arrayListA03 = null;
                } else if (copyOnWriteArraySet.isEmpty()) {
                    c46j = c2lg.A02;
                    arrayListA03 = null;
                } else {
                    ArrayList arrayListA02 = C2LG.A02(c2lg);
                    arrayListA03 = C2LG.A03(c2lg);
                    arrayListA01 = C2LG.A01(c2lg);
                    c46j = null;
                    arrayList = arrayListA02;
                }
                arrayListA01 = null;
            }
            C46J.A01(arrayList);
            C46J.A02(arrayListA03);
            C46J.A00(arrayListA01);
            if (c46j != null) {
                if (!c2lg.A07.A05 || c46j.BaC()) {
                    c46j.A04();
                } else {
                    C46J.A02(c46j.A03(EnumC49262Fc.A03));
                }
            }
            if (!zRemove) {
                return;
            } else {
                interfaceC877346o = (InterfaceC877346o) pair.first;
            }
        } else {
            if (!(this instanceof C4QB)) {
                AnonymousClass437 anonymousClass437 = (AnonymousClass437) this;
                anonymousClass437.A01.A01 = ((C0Js) anonymousClass437.A02.A06.A00.get()).now();
                anonymousClass437.A00.hashCode();
                return;
            }
            C4QB c4qb = (C4QB) this;
            if (c4qb.f370$t == 0) {
                ((C44O) c4qb.A01).A01();
                return;
            }
            C126665xm c126665xm = (C126665xm) c4qb.A00;
            if (!C126665xm.A01(c126665xm)) {
                return;
            } else {
                interfaceC877346o = ((C4L0) c126665xm).A00;
            }
        }
        interfaceC877346o.BtI();
    }

    public void A01() {
        if (this instanceof C4MZ) {
            C46J.A00(C2LG.A01(((C4MZ) this).A01));
        }
    }
}
