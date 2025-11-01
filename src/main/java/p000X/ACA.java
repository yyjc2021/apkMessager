package p000X;

import com.facebook.messaging.dialog.MenuDialogItem;
import java.util.Iterator;

/* loaded from: classes5.dex */
public final class ACA implements InterfaceC21950Ad9 {

    /* renamed from: $t */
    public final int f768$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public ACA(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f768$t = i;
        this.A03 = obj2;
        this.A00 = obj;
        this.A02 = obj3;
        this.A01 = obj4;
    }

    @Override // p000X.InterfaceC21950Ad9
    public final boolean CEl(MenuDialogItem menuDialogItem, Object obj) {
        Object next;
        C209489xe c209489xe;
        int i = this.f768$t;
        C24750yX.A0G(menuDialogItem, 0);
        Object obj2 = this.A03;
        if (i != 0) {
            int i2 = menuDialogItem.A02;
            Iterator<E> it = ((C21342AHy) obj2).A02.iterator();
            while (it.hasNext()) {
                c209489xe = (C209489xe) it.next();
                if (c209489xe.A06.ordinal() == i2) {
                }
            }
            return true;
        }
        Iterator<E> it2 = ((AI5) obj2).A04.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (((C209489xe) next).A06.ordinal() == menuDialogItem.A02) {
                break;
            }
        }
        c209489xe = (C209489xe) next;
        if (c209489xe == null) {
            return true;
        }
        InterfaceC22127AgD interfaceC22127AgD = c209489xe.A05;
        if (interfaceC22127AgD == null) {
            return true;
        }
        interfaceC22127AgD.CEn((C41681s6) this.A00, (C6BA) this.A02, c209489xe, (InterfaceC21908AcS) this.A01);
        return true;
    }
}
