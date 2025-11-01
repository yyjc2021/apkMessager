package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class QIV {
    public final List A00;
    public final List A01;
    public final List A02;

    public QIV(List list) {
        this.A01 = list;
        this.A00 = C18O.A0r(list);
        this.A02 = C18O.A0r(list);
        for (int i = 0; i < list.size(); i++) {
            this.A00.add(new AnonymousClass601(((C7Qx) list.get(i)).A01.A00));
            this.A02.add(new AnonymousClass602(((C7Qx) list.get(i)).A00.A00));
        }
    }
}
