package p000X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: X.KZr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43147KZr implements Runnable {
    public static final String __redex_internal_original_name = "NTStateEvalJsAction$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C38904IcA A01;
    public final /* synthetic */ C118825ig A02;
    public final /* synthetic */ L00 A03;
    public final /* synthetic */ HashMap A04;
    public final /* synthetic */ Map A05;
    public final /* synthetic */ Map A06;

    public RunnableC43147KZr(C38904IcA c38904IcA, C118825ig c118825ig, L00 l00, HashMap map, Map map2, Map map3, int i) {
        this.A01 = c38904IcA;
        this.A02 = c118825ig;
        this.A05 = map2;
        this.A06 = map3;
        this.A03 = l00;
        this.A00 = i;
        this.A04 = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        List linkedList;
        C118825ig c118825ig = this.A02;
        C36599HaA c36599HaAA04 = AbstractC42032JuC.A04(c118825ig);
        Iterator itA12 = AnonymousClass001.A12(this.A05);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            this.A06.put(strA0j, c36599HaAA04.A01(c118825ig, strA0j).D62(AbstractC42032JuC.A01(c118825ig), JOA.A00(Collections.emptyList()), entryA13.getValue()));
        }
        c36599HaAA04.A03(c118825ig, this.A06);
        L00 l00 = this.A03;
        int i = this.A00;
        l00.ASN(102, i, "update_states");
        C38904IcA c38904IcA = this.A01;
        HashMap map = this.A04;
        LinkedList linkedList2 = c38904IcA.A00.A04;
        if (linkedList2.isEmpty()) {
            linkedList = Collections.emptyList();
        } else {
            linkedList = new LinkedList(linkedList2);
            linkedList2.clear();
        }
        for (Object obj : linkedList) {
            L02 l02 = (L02) map.get(obj);
            if (l02 != null) {
                C36597Ha8.A0A(l02, c118825ig);
            } else {
                AbstractC41934Js0.A00(c118825ig, AnonymousClass001.A0P(String.format("Unknown followup action %s enqueued in js.", obj)));
            }
        }
        l00.ASN(102, i, "follow_up_actions");
    }
}
