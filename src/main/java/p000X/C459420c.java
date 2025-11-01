package p000X;

import android.graphics.Rect;
import com.facebook.rendercore.RenderTreeNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.20c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C459420c extends C4BG implements InterfaceC875745u, C49F {
    public static final C459420c A01 = new C459420c();
    public static final C459420c A00 = new C459420c();

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Rect rect, C459220a c459220a, C2I0 c2i0, boolean z) throws Throwable {
        boolean z2;
        long j = c2i0.A03;
        Object objA0D = c459220a.A00.A05.A0D(j);
        if ((!(objA0D instanceof AbstractC65272xU) || ((AbstractC65272xU) objA0D).A0R() <= 0) && !Rect.intersects(rect, c2i0.A04) && j != 0) {
            z2 = c2i0.A00;
        }
        boolean zContains = c459220a.A03.contains(Long.valueOf(j));
        if (z2) {
            if (zContains) {
                return;
            }
            c459220a.A01(j, z);
        } else if (zContains) {
            c459220a.A02(j, z);
        }
    }

    public static void A01(Rect rect, C459920h c459920h) {
        C2HB c2hb;
        int i;
        if (rect.isEmpty() || (c2hb = c459920h.A02) == null) {
            return;
        }
        C2I8 c2i8 = c2hb.A09;
        List list = c2i8.A0G;
        List list2 = c2i8.A0F;
        int size = c2i8.A0N.values().size();
        int i2 = rect.bottom;
        int i3 = size - 1;
        int i4 = i3;
        int i5 = 0;
        while (true) {
            if (i5 > i3) {
                i = size;
                break;
            }
            i = ((i3 - i5) / 2) + i5;
            if (i2 > ((C2I0) list.get(i)).A04.top) {
                i5 = i + 1;
            } else {
                if (i <= 0) {
                    if (i == 0) {
                        break;
                    }
                } else if (i2 <= ((C2I0) list.get(i - 1)).A04.top) {
                    i3 = i - 1;
                }
                if (i2 > ((C2I0) list.get(i - 1)).A04.top) {
                    break;
                }
            }
        }
        c459920h.A01 = i;
        int i6 = rect.top;
        int i7 = 0;
        while (i7 <= i4) {
            int i8 = ((i4 - i7) / 2) + i7;
            if (i6 >= ((C2I0) list2.get(i8)).A04.bottom) {
                i7 = i8 + 1;
            } else {
                if (i8 <= 0) {
                    if (i8 != 0) {
                    }
                    size = i8;
                    break;
                } else if (i6 < ((C2I0) list2.get(i8 - 1)).A04.bottom) {
                    i4 = i8 - 1;
                }
                if (i6 >= ((C2I0) list2.get(i8 - 1)).A04.bottom) {
                    size = i8;
                    break;
                }
            }
        }
        c459920h.A00 = size;
    }

    public static void A02(C459220a c459220a, Object obj) {
        C2IO.A02(null);
        C20Z c20z = c459220a.A00;
        InterfaceC88734Bq interfaceC88734Bq = c20z.A06;
        boolean zBc3 = interfaceC88734Bq.Bc3();
        if (zBc3) {
            interfaceC88734Bq.ABK("IncrementalMountExtension.recursivelyNotify");
        }
        if (c20z.A01) {
            c20z.A08.add(obj);
        } else {
            C2Tf.A00(interfaceC88734Bq, obj);
        }
        if (zBc3) {
            interfaceC88734Bq.ART();
        }
    }

    @Override // p000X.C4BG
    public /* bridge */ /* synthetic */ Object A0A() {
        return new C459920h();
    }

    @Override // p000X.C4BG
    public /* bridge */ /* synthetic */ void A0B(Rect rect, C459220a c459220a, Object obj) throws Throwable {
        C2HB c2hb = (C2HB) obj;
        InterfaceC88734Bq interfaceC88734Bq = c459220a.A00.A06;
        boolean zBc3 = interfaceC88734Bq.Bc3();
        if (zBc3) {
            interfaceC88734Bq.ABK("IncrementalMountExtension.beforeMount");
        }
        C459920h c459920h = (C459920h) c459220a.A02;
        C2HB c2hb2 = c459920h.A02;
        if (c2hb2 != null) {
            Iterator it = c2hb2.A09.A0N.values().iterator();
            while (it.hasNext()) {
                long j = ((C2I0) it.next()).A03;
                Map map = c2hb.A09.A0N;
                Long lValueOf = Long.valueOf(j);
                if (map.get(lValueOf) == null && c459220a.A03.contains(lValueOf)) {
                    c459220a.A02(j, false);
                }
            }
        }
        c459920h.A02 = c2hb;
        Rect rect2 = c459920h.A03;
        rect2.setEmpty();
        rect2.set(rect);
        if (zBc3) {
            interfaceC88734Bq.ART();
        }
    }

    @Override // p000X.C4BG
    public void A0C(C459220a c459220a) {
        InterfaceC88734Bq interfaceC88734Bq = c459220a.A00.A06;
        boolean zBc3 = interfaceC88734Bq.Bc3();
        if (zBc3) {
            interfaceC88734Bq.ABK("IncrementalMountExtension.afterMount");
        }
        C459920h c459920h = (C459920h) c459220a.A02;
        A01(c459920h.A03, c459920h);
        if (zBc3) {
            interfaceC88734Bq.ART();
        }
    }

    @Override // p000X.C4BG
    public void A0E(C459220a c459220a) {
        c459220a.A00();
        C459920h c459920h = (C459920h) c459220a.A02;
        c459920h.A03.setEmpty();
        c459920h.A05.clear();
    }

    @Override // p000X.InterfaceC875745u
    public void ABC(RenderTreeNode renderTreeNode, C459220a c459220a) throws Throwable {
        InterfaceC88734Bq interfaceC88734Bq = c459220a.A00.A06;
        boolean zBc3 = interfaceC88734Bq.Bc3();
        if (zBc3) {
            interfaceC88734Bq.ABK("IncrementalMountExtension.beforeMountItem");
        }
        long jA0M = renderTreeNode.A07.A0M();
        C459920h c459920h = (C459920h) c459220a.A02;
        C2HB c2hb = c459920h.A02;
        if (c2hb != null) {
            C2I0 c2i0 = (C2I0) c2hb.A09.A0N.get(Long.valueOf(jA0M));
            if (c2i0 == null) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0X("Output with id=", jA0M, " not found."));
            }
            A00(c459920h.A03, c459220a, c2i0, false);
            if (zBc3) {
                interfaceC88734Bq.ART();
            }
        }
    }

    @Override // p000X.InterfaceC875745u
    public void Brm(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
        if (abstractC89014Dc.A0J()) {
            A02(c459220a, obj);
        }
    }

    @Override // p000X.InterfaceC875745u
    public void Bs8(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
    }

    @Override // p000X.InterfaceC875745u
    public void CFz(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
        long jA0M = abstractC89014Dc.A0M();
        if (jA0M == 0 && !c459220a.A03.contains(Long.valueOf(jA0M))) {
            c459220a.A01(jA0M, false);
        }
        C459920h c459920h = (C459920h) c459220a.A02;
        C2HB c2hb = c459920h.A02;
        if (c2hb != null) {
            Set set = c2hb.A09.A0Q;
            Long lValueOf = Long.valueOf(jA0M);
            if (set.contains(lValueOf)) {
                c459920h.A06.add(lValueOf);
                c459920h.A04.put(lValueOf, obj);
            }
        }
    }

    @Override // p000X.InterfaceC875745u
    public void Cbx(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
        ((C459920h) c459220a.A02).A06.remove(Long.valueOf(abstractC89014Dc.A0M()));
    }

    @Override // p000X.InterfaceC875745u
    public void Cc4(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) throws Throwable {
        C459920h c459920h = (C459920h) c459220a.A02;
        long jA0M = abstractC89014Dc.A0M();
        if (jA0M == 0 && c459220a.A03.contains(Long.valueOf(jA0M))) {
            c459220a.A02(jA0M, false);
        }
        c459920h.A04.remove(Long.valueOf(jA0M));
    }

    @Override // p000X.C49F
    public void CeV(Rect rect, C459220a c459220a) throws Throwable {
        Object obj;
        C2IO.A02(null);
        C20Z c20z = c459220a.A00;
        InterfaceC88734Bq interfaceC88734Bq = c20z.A06;
        boolean zBc3 = interfaceC88734Bq.Bc3();
        if (zBc3) {
            interfaceC88734Bq.ABK("IncrementalMountExtension.onVisibleBoundsChanged");
        }
        C459920h c459920h = (C459920h) c459220a.A02;
        if (c459920h.A02 != null && (!rect.isEmpty() || !c459920h.A03.isEmpty())) {
            Rect rect2 = c459920h.A03;
            if (rect2.isEmpty() || rect.isEmpty() || rect.left != rect2.left || rect.right != rect2.right) {
                C2HB c2hb = c459920h.A02;
                if (c2hb != null) {
                    boolean z = AbstractC28661Fr.A02;
                    Collection collectionValues = c2hb.A09.A0N.values();
                    if (z) {
                        ArrayList arrayList = new ArrayList(collectionValues);
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            A00(rect, c459220a, (C2I0) arrayList.get(size), true);
                        }
                    } else {
                        Iterator it = collectionValues.iterator();
                        while (it.hasNext()) {
                            A00(rect, c459220a, (C2I0) it.next(), true);
                        }
                    }
                    A01(rect, c459920h);
                }
            } else if (c459920h.A02 != null) {
                boolean zBc32 = interfaceC88734Bq.Bc3();
                if (zBc32) {
                    interfaceC88734Bq.ABK("performIncrementalMount");
                }
                C1H9.A05("RenderCore.IncrementalMount.Start", new C62722sg(c459220a, 3), new C63702uW(rect, 1));
                C2I8 c2i8 = c459920h.A02.A09;
                List list = c2i8.A0G;
                List list2 = c2i8.A0F;
                int size2 = c2i8.A0N.values().size();
                if (rect.top >= 0 || rect2.top >= 0) {
                    while (true) {
                        int i = c459920h.A00;
                        if (i >= size2 || rect.top < ((C2I0) list2.get(i)).A04.bottom) {
                            break;
                        }
                        C2I0 c2i0 = (C2I0) list2.get(c459920h.A00);
                        long j = c2i0.A03;
                        if (c459220a.A03.contains(Long.valueOf(j)) && !c2i0.A00 && !AbstractC28661Fr.A00) {
                            c459220a.A02(j, true);
                        }
                        c459920h.A00++;
                    }
                    while (true) {
                        int i2 = c459920h.A00;
                        if (i2 <= 0 || rect.top >= ((C2I0) list2.get(i2 - 1)).A04.bottom) {
                            break;
                        }
                        long j2 = ((C2I0) list2.get(c459920h.A00 - 1)).A03;
                        if (rect.bottom >= ((C2I0) list2.get(c459920h.A00 - 1)).A04.top) {
                            Set set = c459220a.A03;
                            Long lValueOf = Long.valueOf(j2);
                            if (!set.contains(lValueOf)) {
                                c459220a.A01(j2, true);
                                c459920h.A05.add(lValueOf);
                            }
                        }
                        c459920h.A00--;
                    }
                }
                int height = c20z.A05.A06.getHeight();
                if (rect.bottom < height || rect2.bottom < height) {
                    while (true) {
                        int i3 = c459920h.A01;
                        if (i3 >= size2 || rect.bottom < ((C2I0) list.get(i3)).A04.top) {
                            break;
                        }
                        long j3 = ((C2I0) list.get(c459920h.A01)).A03;
                        if (rect.top <= ((C2I0) list.get(c459920h.A01)).A04.bottom) {
                            Set set2 = c459220a.A03;
                            Long lValueOf2 = Long.valueOf(j3);
                            if (!set2.contains(lValueOf2)) {
                                c459220a.A01(j3, true);
                                c459920h.A05.add(lValueOf2);
                            }
                        }
                        c459920h.A01++;
                    }
                    while (true) {
                        int i4 = c459920h.A01;
                        if (i4 <= 0 || rect.bottom >= ((C2I0) list.get(i4 - 1)).A04.top) {
                            break;
                        }
                        C2I0 c2i02 = (C2I0) list.get(c459920h.A01 - 1);
                        long j4 = c2i02.A03;
                        if (c459220a.A03.contains(Long.valueOf(j4)) && !c2i02.A00 && !AbstractC28661Fr.A00) {
                            c459220a.A02(j4, true);
                        }
                        c459920h.A01--;
                    }
                }
                HashMap map = c459920h.A04;
                for (Object obj2 : map.keySet()) {
                    if (!c459920h.A05.contains(obj2) && (obj = map.get(obj2)) != null) {
                        A02(c459220a, obj);
                    }
                }
                c459920h.A05.clear();
                if (zBc32) {
                    interfaceC88734Bq.ART();
                }
                C1H9.A05("RenderCore.IncrementalMount.End", new C62722sg(c459220a, 4), new Function1() { // from class: X.2cw
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        Map map2 = (Map) obj3;
                        map2.put("numItemsMounted", 0);
                        map2.put("numItemsUnmounted", 0);
                        return C0Es.A00;
                    }
                });
            }
            rect2.set(rect);
        }
        if (zBc3) {
            interfaceC88734Bq.ART();
        }
    }

    @Override // p000X.InterfaceC875745u
    public boolean D97() {
        return false;
    }
}
