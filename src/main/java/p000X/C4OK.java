package p000X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.4OK */
/* loaded from: classes3.dex */
public final class C4OK extends AbstractC92694Vo {
    public int A00;
    public ArrayList A01;

    public C4OK(C91044Mv c91044Mv, int i) {
        super(c91044Mv);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A01 = arrayListA0t;
        super.A01 = i;
        C91044Mv c91044Mv2 = this.A02;
        while (true) {
            C84293vw c84293vw = i == 0 ? c91044Mv2.A0e : c91044Mv2.A0g;
            C84293vw c84293vw2 = c84293vw.A04;
            if (c84293vw2 == null || c84293vw2.A04 != c84293vw) {
                break;
            } else {
                c91044Mv2 = c84293vw2.A07;
            }
        }
        this.A02 = c91044Mv2;
        arrayListA0t.add(i == 0 ? c91044Mv2.A0k : c91044Mv2.A0l);
        C84293vw c84293vw3 = i == 0 ? c91044Mv2.A0f : c91044Mv2.A0a;
        while (true) {
            C84293vw c84293vw4 = c84293vw3.A04;
            if (c84293vw4 == null || c84293vw4.A04 != c84293vw3) {
                break;
            }
            C91044Mv c91044Mv3 = c84293vw4.A07;
            arrayListA0t.add(i == 0 ? c91044Mv3.A0k : c91044Mv3.A0l);
            c84293vw3 = i == 0 ? c91044Mv3.A0f : c91044Mv3.A0a;
        }
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            AbstractC92694Vo abstractC92694Vo = (AbstractC92694Vo) it.next();
            int i2 = super.A01;
            if (i2 == 0) {
                abstractC92694Vo.A02.A0i = this;
            } else if (i2 == 1) {
                abstractC92694Vo.A02.A0j = this;
            }
        }
        int i3 = super.A01;
        if (i3 == 0 && ((C84273vu) this.A02.A0h).A0H && arrayListA0t.size() > 1) {
            this.A02 = AbstractC92694Vo.A02(arrayListA0t, arrayListA0t.size() - 1);
        }
        C91044Mv c91044Mv4 = this.A02;
        this.A00 = i3 == 0 ? c91044Mv4.A0C : c91044Mv4.A0P;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(super.A01 == 0 ? "horizontal : " : "vertical : ");
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            sb.append("<");
            sb.append(next);
            sb.append("> ");
        }
        return sb.toString();
    }
}
