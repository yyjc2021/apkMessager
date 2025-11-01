package p000X;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.M1t */
/* loaded from: classes9.dex */
public final class C46445M1t extends AbstractC46446M1u {
    public static final InterfaceC50541OXp A01 = new C49824O0c(1);
    public final C46878MUc A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public C46445M1t(NMM nmm, C46878MUc c46878MUc) {
        View view = c46878MUc.A00;
        super(view, nmm);
        NMM nmmA00 = A0c().A0t().A00(view, nmm, c46878MUc.A02);
        ((AbstractC46446M1u) this).A00 = nmmA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c46878MUc;
        if (nmmA00 != null) {
            A03();
        }
    }

    public static MU3 A00(C1GB c1gb) {
        Integer num = C0RG.A00;
        String strA0Y = AnonymousClass001.A0Y(c1gb);
        String simpleName = c1gb.getSimpleName();
        String hexString = Integer.toHexString(System.identityHashCode(c1gb));
        MU3 mu3 = new MU3();
        mu3.A00 = num;
        mu3.A01 = strA0Y;
        mu3.A03 = simpleName;
        mu3.A02 = hexString;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mu3;
    }

    public ArrayList A01() {
        C46878MUc c46878MUc = this.A00;
        C68653Ch c68653Ch = c46878MUc.A01;
        List list = c68653Ch.A03;
        if (list == null || list.isEmpty() || c46878MUc.A04) {
            return null;
        }
        A0c().A0u();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(0, A00((C1GB) it.next()));
        }
        while (true) {
            c68653Ch = c68653Ch.A02;
            if (c68653Ch == null || c46878MUc.A03.contains(c68653Ch)) {
                return arrayListA0t;
            }
            List list2 = c68653Ch.A03;
            if (list2 != null) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayListA0t.add(0, A00((C1GB) it2.next()));
                }
            }
        }
    }

    private void A03() {
        NMM.A0C(A0Y(), SX7.A0E, this, 33);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0044  */
    @Override // p000X.AbstractC46446M1u, p000X.NMM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List A0q() {
        List listA0q = super.A0q();
        C46878MUc c46878MUc = this.A00;
        C68653Ch c68653Ch = c46878MUc.A01;
        if (c68653Ch.A00 == 3) {
            AbstractC65272xU abstractC65272xU = (AbstractC65272xU) c46878MUc.A00;
            int i = 0;
            while (true) {
                C24750yX.A0G(abstractC65272xU, 0);
                if (i >= abstractC65272xU.A0R()) {
                    break;
                }
                Object obj = abstractC65272xU.A0S(i).A04;
                C68653Ch c68653Ch2 = C49912Hs.A00(abstractC65272xU.A0S(i).A01.A08).A05;
                if (c68653Ch2 != null) {
                    Set set = c46878MUc.A03;
                    set.add(c68653Ch2);
                    List list = c68653Ch2.A03;
                    if (list != null) {
                        boolean z = list.equals(c68653Ch.A03);
                        View view = obj instanceof View ? (View) obj : abstractC65272xU;
                        C46878MUc c46878MUc2 = new C46878MUc();
                        c46878MUc2.A02 = obj;
                        c46878MUc2.A00 = view;
                        c46878MUc2.A01 = c68653Ch2;
                        c46878MUc2.A03 = set;
                        c46878MUc2.A04 = z;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        listA0q.add(c46878MUc2);
                    }
                }
                i++;
            }
        }
        return listA0q;
    }

    @Override // p000X.NMM
    public boolean A0r() {
        return false;
    }
}
