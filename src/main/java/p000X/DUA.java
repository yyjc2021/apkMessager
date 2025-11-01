package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DUA implements InterfaceC36353HPe {
    public final /* synthetic */ List A00;
    public final /* synthetic */ List A01;
    public final /* synthetic */ Function1 A02;

    public DUA(List list, List list2, Function1 function1) {
        this.A00 = list;
        this.A01 = list2;
        this.A02 = function1;
    }

    @Override // p000X.InterfaceC36353HPe
    public void CYB(List list) {
        Object next;
        String str;
        Object next2;
        String str2;
        List list2 = this.A00;
        List list3 = this.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list2) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (C24750yX.areEqual(((BTO) next2).A01, obj)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            BTO bto = (BTO) next2;
            if (bto != null && (str2 = bto.A02) != null) {
                arrayListA0t.add(str2);
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj2 : list3) {
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (C24750yX.areEqual(((BTO) next).A01, obj2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BTO bto2 = (BTO) next;
            if (bto2 != null && (str = bto2.A02) != null) {
                arrayListA0t2.add(str);
            }
        }
        this.A02.invoke(new NDJ(arrayListA0t, arrayListA0t2, list));
    }

    @Override // p000X.InterfaceC36353HPe
    public void onFailure(Throwable th) {
        Function1 function1 = this.A02;
        C17700kr c17700kr = C17700kr.A00;
        function1.invoke(new NDJ(c17700kr, c17700kr, null));
    }
}
