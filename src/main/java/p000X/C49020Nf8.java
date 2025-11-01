package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.Nf8, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49020Nf8 implements C4H3 {
    public final List A00 = AnonymousClass001.A0t();

    public C49020Nf8() {
        ((C29561Jx) C272118f.A01(67657)).A00.add(this);
    }

    @Override // p000X.C4H3
    public void AG0() {
        List list = this.A00;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((OTJ) it.next()).AG0();
        }
        list.clear();
    }
}
