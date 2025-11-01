package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.2vZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64222vZ extends C48Z {

    /* renamed from: $t */
    public final int f266$t;
    public final Object A00;

    @NeverInline
    public C64222vZ(Object obj, int i) {
        this.f266$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C48Z
    public void A01(long j) {
        int i;
        int size;
        if (this.f266$t == 0) {
            C123485ra c123485ra = (C123485ra) this.A00;
            if (c123485ra.A00) {
                C123485ra.A01(c123485ra);
                return;
            }
            return;
        }
        C123425rU c123425rU = (C123425rU) this.A00;
        c123425rU.A02 = false;
        if (c123425rU.A03) {
            if (c123425rU.A00 != j) {
                C123415rT c123415rT = c123425rU.A01;
                synchronized (c123415rT) {
                    if (c123415rT.A00) {
                        ArrayList arrayList = c123415rT.A02;
                        arrayList.clear();
                        Set set = c123415rT.A06;
                        if (set.size() != 0) {
                            C0SN c0sn = new C0SN(0);
                            C0SJ c0sj = new C0SJ(0);
                            ArrayDeque arrayDeque = new ArrayDeque();
                            Iterator it = set.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList2 = ((C123445rW) it.next()).A05;
                                int size2 = arrayList2.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    AbstractC64232va abstractC64232va = (AbstractC64232va) arrayList2.get(i2);
                                    ArrayList arrayList3 = abstractC64232va.A02;
                                    if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                                        c0sj.put(abstractC64232va, Integer.valueOf(size));
                                    } else if (!c0sn.contains(abstractC64232va)) {
                                        arrayDeque.add(abstractC64232va);
                                        c0sn.add(abstractC64232va);
                                    }
                                }
                            }
                            if (!c0sj.isEmpty() && c0sn.isEmpty()) {
                                throw new C51765P1i("Graph has nodes, but they represent a cycle with no leaf nodes!");
                            }
                            while (!arrayDeque.isEmpty()) {
                                AbstractC64232va abstractC64232va2 = (AbstractC64232va) arrayDeque.pollFirst();
                                arrayList.add(abstractC64232va2);
                                Map map = abstractC64232va2.A03;
                                for (Object obj : map == null ? Collections.emptySet() : map.values()) {
                                    int iIntValue = ((Integer) c0sj.get(obj)).intValue() - 1;
                                    c0sj.put(obj, Integer.valueOf(iIntValue));
                                    if (iIntValue == 0) {
                                        arrayDeque.addLast(obj);
                                    } else if (iIntValue < 0) {
                                        throw new C51765P1i("Detected cycle.");
                                    }
                                }
                            }
                            if (arrayList.size() != c0sj.size() + c0sn.size()) {
                                throw new C51765P1i("Had unreachable nodes in graph -- this likely means there was a cycle");
                            }
                            Collections.reverse(arrayList);
                            c123415rT.A00 = false;
                        }
                    }
                    ArrayList arrayList4 = c123415rT.A02;
                    int size3 = arrayList4.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        AbstractC64232va abstractC64232va3 = (AbstractC64232va) arrayList4.get(i3);
                        float fA03 = abstractC64232va3.A03(j);
                        if (j == abstractC64232va3.A01) {
                            throw AnonymousClass001.A0T("Got a calculate value call multiple times in the same frame. This isn't expected.");
                        }
                        abstractC64232va3.A01 = j;
                        abstractC64232va3.A00 = fA03;
                    }
                    int size4 = arrayList4.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        AbstractC64232va abstractC64232va4 = (AbstractC64232va) arrayList4.get(i4);
                        Map map2 = c123415rT.A05;
                        C123545rg c123545rg = (C123545rg) map2.get(abstractC64232va4);
                        if (c123545rg != null && !c123545rg.A01) {
                            Map map3 = abstractC64232va4.A03;
                            Iterator it2 = (map3 == null ? Collections.emptySet() : map3.values()).iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!((C123545rg) map2.get(it2.next())).A01) {
                                        break;
                                    }
                                } else if (!(abstractC64232va4 instanceof InterfaceC75753dZ) || ((InterfaceC75753dZ) abstractC64232va4).BXc()) {
                                    c123545rg.A01 = true;
                                }
                            }
                        }
                    }
                    c123415rT.A01 = true;
                    Iterator it3 = c123415rT.A06.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        C123445rW c123445rW = (C123445rW) it3.next();
                        ArrayList arrayList5 = c123445rW.A05;
                        int size5 = arrayList5.size();
                        while (true) {
                            if (i >= size5) {
                                C123465rY c123465rY = c123445rW.A00;
                                if (c123465rY != null) {
                                    C79Q c79q = c123465rY.A00;
                                    c79q.A03();
                                    c79q.A08();
                                }
                                c123445rW.A00();
                            } else {
                                i = ((C123545rg) c123415rT.A05.get(arrayList5.get(i))).A01 ? i + 1 : 0;
                            }
                        }
                    }
                    c123415rT.A01 = false;
                    List list = c123415rT.A03;
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        c123415rT.A00((C123445rW) it4.next());
                    }
                    List list2 = c123415rT.A04;
                    Iterator it5 = list2.iterator();
                    while (it5.hasNext()) {
                        c123415rT.A01((C123445rW) it5.next());
                    }
                    list.clear();
                    list2.clear();
                }
                c123425rU.A00 = j;
            }
            if (!c123425rU.A03 || c123425rU.A02) {
                return;
            }
            c123425rU.A05.A01(c123425rU.A04);
            c123425rU.A02 = true;
        }
    }
}
