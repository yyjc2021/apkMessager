package p000X;

import java.util.Iterator;

/* renamed from: X.9vh */
/* loaded from: classes5.dex */
public final class C208609vh {
    public final /* synthetic */ A62 A00;

    public C208609vh(A62 a62) {
        this.A00 = a62;
    }

    public void A00(double d) {
        C199429ba c199429ba = this.A00.A01;
        if (c199429ba == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        Iterator it = c199429ba.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC22247AiR) it.next()).D6n(d);
        }
    }
}
