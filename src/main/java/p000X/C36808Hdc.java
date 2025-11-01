package p000X;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Hdc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36808Hdc implements InterfaceC44484KxQ {
    public final Object A00;
    public final C36621HaW A01;
    public final String A02;
    public final Map A03;
    public final boolean A04;

    public C36808Hdc(C36621HaW c36621HaW, Object obj, String str, Map map, boolean z) {
        C24750yX.A0G(c36621HaW, 5);
        this.A02 = str;
        this.A00 = obj;
        this.A04 = z;
        this.A03 = map;
        this.A01 = c36621HaW;
    }

    @Override // p000X.InterfaceC44484KxQ
    public Runnable AH2(C118825ig c118825ig, HYP hyp, String str) {
        RunnableC36623HaY runnableC36623HaY;
        C24750yX.A0G(str, 1);
        C24750yX.A0G(hyp, 2);
        boolean z = this.A04;
        C36621HaW c36621HaW = this.A01;
        String str2 = this.A02;
        Object obj = this.A00;
        synchronized (c36621HaW) {
            if (z) {
                c36621HaW.A01(str2, obj);
                C36622HaX c36622HaXA00 = C36621HaW.A00(hyp, c36621HaW);
                Map map = c36622HaXA00.A02;
                Set set = (Set) map.get(str2);
                Set set2 = set;
                if (set == null) {
                    HashSet hashSet = new HashSet(1);
                    hashSet.add(str);
                    map.put(str2, hashSet);
                    set2 = hashSet;
                }
                set2.add(str);
                runnableC36623HaY = c36622HaXA00.A00;
            } else {
                Object obj2 = c36621HaW.A00.get(str2);
                if (obj2 == null) {
                    c36621HaW.A01(str2, obj);
                } else if (obj2 != obj) {
                    hyp.A0G(c36621HaW.A00, obj2, "gs", str);
                }
                C36622HaX c36622HaXA002 = C36621HaW.A00(hyp, c36621HaW);
                Map map2 = c36622HaXA002.A02;
                Set set3 = (Set) map2.get(str2);
                Set set4 = set3;
                if (set3 == null) {
                    HashSet hashSet2 = new HashSet(1);
                    hashSet2.add(str);
                    map2.put(str2, hashSet2);
                    set4 = hashSet2;
                }
                set4.add(str);
                runnableC36623HaY = c36622HaXA002.A00;
            }
        }
        JG9.A00();
        return runnableC36623HaY;
    }

    @Override // p000X.InterfaceC44484KxQ
    public Object At8() {
        return this.A00;
    }
}
