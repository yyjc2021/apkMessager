package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.27P */
/* loaded from: classes2.dex */
public final class C27P {
    public InterfaceC75913e9 A00;
    public final List A03 = new ArrayList();
    public boolean A01 = false;
    public final C48J A02 = (C48J) AbstractC272018e.A05(16444);

    public static void A00(C27P c27p, List list, List list2) {
        List list3 = c27p.A03;
        list3.addAll(list);
        for (Object obj : list2) {
            if (!list3.remove(obj)) {
                C18960nH.A0C(C27P.class, "Unsubscribed from topic that was not subscribed: '%s'", obj);
            }
        }
    }
}
