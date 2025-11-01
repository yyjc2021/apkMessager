package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.2GX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2GX {
    public List A00;
    public List A01;
    public List A02;

    public final void A00(InterfaceC75353cu interfaceC75353cu, InterfaceC76363f9 interfaceC76363f9) {
        AbstractC51872Rq abstractC51872RqAM7;
        List arrayList = this.A01;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A01 = arrayList;
        }
        arrayList.add(interfaceC76363f9);
        if (!interfaceC76363f9.BHA() || (abstractC51872RqAM7 = interfaceC76363f9.AM7(interfaceC75353cu)) == null) {
            return;
        }
        List listA0t = this.A00;
        if (listA0t == null) {
            listA0t = AnonymousClass001.A0t();
            this.A00 = listA0t;
        }
        listA0t.add(abstractC51872RqAM7);
    }

    public final void A01(C2GX c2gx) {
        List list = c2gx.A02;
        if (list != null) {
            List arrayList = this.A02;
            if (arrayList == null) {
                arrayList = new ArrayList(list.size());
                this.A02 = arrayList;
            }
            arrayList.addAll(list);
        }
        List list2 = c2gx.A01;
        if (list2 != null) {
            List arrayList2 = this.A01;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList(list2.size());
                this.A01 = arrayList2;
            }
            arrayList2.addAll(list2);
        }
        List list3 = c2gx.A00;
        if (list3 != null) {
            List listA0r = this.A00;
            if (listA0r == null) {
                listA0r = C18O.A0r(list3);
                this.A00 = listA0r;
            }
            listA0r.addAll(list3);
        }
    }
}
