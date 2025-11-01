package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Arh */
/* loaded from: classes6.dex */
public final class C22790Arh extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22789Arg A01;

    public static C22789Arg A06(C1GB c1gb, C22790Arh c22790Arh) {
        c22790Arh.A2Q(c1gb);
        c22790Arh.A0D();
        return c22790Arh.A01;
    }

    public static void A07(C22790Arh c22790Arh, C2HE c2he, AnonymousClass277 anonymousClass277, int i) {
        c2he.A1z(anonymousClass277, i);
        c22790Arh.A2Q(c2he.A2N());
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        A0D();
        return this.A01;
    }

    public void A2O(float f) {
        this.A01.A00 = AbstractC22352AkD.A01(this, f);
    }

    public void A2P(int i) {
        this.A01.A00 = this.A02.A05(i);
    }

    @NeverInline
    public void A2Q(C1GB c1gb) {
        if (c1gb != null) {
            C22789Arg c22789Arg = this.A01;
            List arrayList = c22789Arg.A01;
            if (arrayList == Collections.EMPTY_LIST) {
                arrayList = new ArrayList();
                c22789Arg.A01 = arrayList;
            }
            arrayList.add(c1gb);
        }
    }

    public void A2R(List list) {
        C22789Arg c22789Arg = this.A01;
        if (c22789Arg.A01.isEmpty()) {
            c22789Arg.A01 = list;
        } else {
            c22789Arg.A01.addAll(list);
        }
    }
}
