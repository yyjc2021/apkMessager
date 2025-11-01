package p000X;

import com.facebook.orca.R;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* renamed from: X.IcM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38916IcM extends AbstractC36708Hbw {
    public int A00;
    public final HashMap A02 = AnonymousClass001.A0w();
    public int A01 = 0;

    public static JQL A00(C38916IcM c38916IcM, C118825ig c118825ig, String str, int i) {
        L02 l02A02 = AbstractC42032JuC.A03(c118825ig).A02(c118825ig, i);
        if (l02A02 != null) {
            JQL jql = new JQL();
            jql.A00 = l02A02;
            jql.A01 = c118825ig;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return jql;
        }
        C118825ig c118825ig2 = (C118825ig) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0f9b);
        if (c118825ig2 != null) {
            return A00(c38916IcM, c118825ig2, str, i);
        }
        JQL jql2 = null;
        if (str == null) {
            C36600HaB.A01(c118825ig);
        }
        LinkedList linkedList = ((AbstractC36708Hbw) c38916IcM).A01;
        synchronized (linkedList) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C118825ig c118825ig3 = (C118825ig) ((WeakReference) it.next()).get();
                if (c118825ig3 == null) {
                    it.remove();
                } else {
                    L02 l02A022 = AbstractC42032JuC.A03(c118825ig3).A02(c118825ig3, i);
                    if (l02A022 != null) {
                        jql2 = new JQL();
                        jql2.A00 = l02A022;
                        jql2.A01 = c118825ig3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        break;
                    }
                }
            }
        }
        return jql2;
    }

    public L02 A09(C118825ig c118825ig, String str, int i) {
        JQL jqlA00 = A00(this, c118825ig, AbstractC10760Rg.A0Z("UTS.templateForClientId.", str), i);
        if (jqlA00 == null) {
            return null;
        }
        return jqlA00.A00;
    }

    @Deprecated
    public HashSet A0A() {
        HashSet hashSet;
        LinkedList linkedList = super.A01;
        synchronized (linkedList) {
            hashSet = new HashSet(linkedList);
        }
        return hashSet;
    }
}
