package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class RZF implements InterfaceC55896Rrx {
    public final String A00;
    public final List A01;
    public final C55393Rh9 A02;

    public RZF(String str, List list, C55393Rh9 c55393Rh9) {
        C24750yX.A0G(c55393Rh9, 1);
        this.A02 = c55393Rh9;
        this.A01 = list;
        this.A00 = str;
        int size = list.size();
        int i = (c55393Rh9.A01 - 1) + 1;
        if (size == i) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC36438HSt.A1X("The number of values (", sbA0k, list);
        sbA0k.append(") in ");
        sbA0k.append(list);
        sbA0k.append(" does not match the range of the field (");
        throw AnonymousClass001.A0L(AbstractC36440HSv.A0h(sbA0k, i));
    }

    @Override // p000X.InterfaceC55896Rrx
    public Rl4 AVZ() {
        C51173OlY c51173OlY = new C51173OlY(this, 27);
        RZU rzu = new RZU();
        rzu.A00 = c51173OlY;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rzu;
    }

    @Override // p000X.InterfaceC55896Rrx
    public /* bridge */ /* synthetic */ AbstractC52806Pti Aoh() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55896Rrx
    public QNR Cga() {
        List list = this.A01;
        RZY rzy = new RZY(this);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("one of ");
        sbA0k.append(list);
        sbA0k.append(" for ");
        String strA0e = AnonymousClass001.A0e(this.A00, sbA0k);
        C24750yX.A0G(strA0e, 3);
        C43263Kbs c43263Kbs = new C43263Kbs();
        c43263Kbs.A01 = rzy;
        c43263Kbs.A00 = strA0e;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        JR9 jr9 = new JR9();
        jr9.A00 = arrayListA0t;
        jr9.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c43263Kbs.A02 = jr9;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            int length = strA0h.length();
            if (length <= 0) {
                throw AbstractC10760Rg.A04("Found an empty string in ", c43263Kbs.A00);
            }
            JR9 jr92 = c43263Kbs.A02;
            int i = 0;
            do {
                char cCharAt = strA0h.charAt(i);
                List list2 = jr92.A00;
                String strValueOf = String.valueOf(cCharAt);
                int iA1C = AbstractC16250gj.A1C(list2, new HV9(strValueOf, 14), list2.size());
                if (iA1C < 0) {
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    jr92 = new JR9();
                    jr92.A00 = arrayListA0t2;
                    jr92.A01 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    list2.add((-iA1C) - 1, C18N.A17(String.valueOf(cCharAt), jr92));
                } else {
                    jr92 = (JR9) ((C03R) list2.get(iA1C)).second;
                }
                i++;
            } while (i < length);
            if (jr92.A01) {
                throw C18O.A0S("The string '", strA0h, "' was passed several times");
            }
            jr92.A01 = true;
        }
        C43263Kbs.A00(c43263Kbs.A02);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new QNR(C24750yX.A07(c43263Kbs), C17700kr.A00);
    }
}
