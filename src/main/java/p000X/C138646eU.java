package p000X;

import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.6eU */
/* loaded from: classes4.dex */
public final class C138646eU implements InterfaceC164587mR {
    public final Set A01 = new C0SN(0);
    public final Set A02 = new C0SN(0);
    public final Set A00 = new C0SN(0);

    private final void A00(ImmutableList immutableList, int i, int i2) {
        List list;
        Set set = this.A02;
        Set set2 = this.A01;
        set.addAll(set2);
        set2.clear();
        while (i <= i2 && set2.size() < 3) {
            InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) immutableList.get(i);
            if ((interfaceC22329Ajq instanceof C181488gO) && (list = ((C181488gO) interfaceC22329Ajq).A0R) != null && !list.isEmpty()) {
                Object obj = list.get(0);
                C24750yX.A0C(obj);
                if (AbstractC177428Va.A01((ImageAttachmentData) obj)) {
                    set2.add(((C181488gO) interfaceC22329Ajq).A03.A1q);
                }
            }
            i++;
        }
        Set set3 = this.A00;
        set3.addAll(set2);
        set3.removeAll(set);
        set.removeAll(set2);
    }

    public static final void A01(ImmutableList immutableList, Set set) {
        if (set.isEmpty()) {
            return;
        }
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            C208919wN c208919wN = (C208919wN) c4ggA0e.next();
            Message message = c208919wN.A00;
            C24750yX.A0K(message, "null cannot be cast to non-null type com.facebook.messaging.model.messages.Message");
            if (set.contains(message.A1q)) {
                c208919wN.A00();
            }
        }
    }

    @Override // p000X.InterfaceC164587mR
    public void CF4(ImmutableList immutableList, ImmutableList immutableList2) {
        A00(immutableList, 0, immutableList.size() - 1);
        Set set = this.A02;
        AbstractC138656eV.A00(EnumC105054wK.A09, immutableList2, set);
        set.clear();
        Set set2 = this.A00;
        A01(immutableList2, set2);
        set2.clear();
    }

    @Override // p000X.InterfaceC164587mR
    public void CRq(ImmutableList immutableList, ImmutableList immutableList2, int i, int i2) {
        int size = (immutableList.size() - i) - i2;
        int size2 = (immutableList.size() - i) - 1;
        if (size < 0 || size2 >= immutableList.size()) {
            return;
        }
        ImmutableList immutableListReverse = immutableList.reverse();
        C24750yX.A0C(immutableListReverse);
        A00(immutableListReverse, size, size2);
        Set set = this.A02;
        AbstractC138656eV.A00(EnumC105054wK.A09, immutableList2, set);
        set.clear();
        Set set2 = this.A00;
        A01(immutableList2, set2);
        set2.clear();
    }

    @Override // p000X.InterfaceC164587mR
    public void Ce5(ImmutableList immutableList, String str) {
        Object next;
        if (this.A01.contains(str)) {
            Iterator<E> it = immutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                C208919wN c208919wN = (C208919wN) next;
                Message message = c208919wN.A00;
                C24750yX.A0K(message, "null cannot be cast to non-null type com.facebook.messaging.model.messages.Message");
                if (message.A1q != null) {
                    Message message2 = c208919wN.A00;
                    C24750yX.A0K(message2, "null cannot be cast to non-null type com.facebook.messaging.model.messages.Message");
                    if (C24750yX.areEqual(message2.A1q, str)) {
                        break;
                    }
                }
            }
            C208919wN c208919wN2 = (C208919wN) next;
            if (c208919wN2 != null) {
                c208919wN2.A00();
            }
        }
    }

    @Override // p000X.InterfaceC164587mR
    public void Cgg(EnumC105054wK enumC105054wK, ImmutableList immutableList, Set set) {
        C24750yX.A0G(set, 0);
        C24750yX.A0G(enumC105054wK, 2);
        AbstractC138656eV.A00(enumC105054wK, immutableList, set);
    }

    @Override // p000X.InterfaceC164587mR
    public void Csa(ImmutableList immutableList) {
        A01(immutableList, this.A01);
    }
}
