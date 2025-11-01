package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.AwT */
/* loaded from: classes6.dex */
public final class C23063AwT extends C0VN {
    public final /* synthetic */ C28172DOw A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23063AwT(C28172DOw c28172DOw) {
        super(1);
        this.A00 = c28172DOw;
    }

    @Override // p000X.C0VN
    public C0A1 A01(C0A1 c0a1, List list) {
        C24750yX.A0I(c0a1, list);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if ((((C0VV) next).A00.A07() & 8) != 0) {
                if (next != null) {
                    C28172DOw c28172DOw = this.A00;
                    C08290Eo c08290Eo = c0a1.A00;
                    int i = c08290Eo.A0C(8).A00 - c08290Eo.A0C(2).A00;
                    if (i < 0) {
                        i = 0;
                    }
                    c28172DOw.A00 = i;
                    AbstractC22353AkE.A1V(c28172DOw.A04, i);
                }
            }
        }
        return c0a1;
    }

    @Override // p000X.C0VN
    public void A03(C0VV c0vv) {
        C28172DOw c28172DOw = this.A00;
        c28172DOw.A06.invoke(Boolean.valueOf(c28172DOw.A00()), Integer.valueOf(c28172DOw.A00));
        c28172DOw.A07 = false;
    }

    @Override // p000X.C0VN
    public void A04(C0VV c0vv) {
        C28172DOw c28172DOw = this.A00;
        c28172DOw.A07 = true;
        AbstractC165617oR.A1Z(c28172DOw.A05, !c28172DOw.A00());
    }
}
