package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.4Dc */
/* loaded from: classes3.dex */
public abstract class AbstractC89014Dc {
    public List A00;
    public List A01;
    public Map A02;
    public Map A03;
    public final Integer A04;
    public final List A05;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC89014Dc(Integer num) {
        C24750yX.A0G(num, 1);
        C17700kr c17700kr = C17700kr.A00;
        this(num, c17700kr, c17700kr, c17700kr);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(AbstractC56240Ryp abstractC56240Ryp, Object obj, Object obj2, List list, List list2, List list3, List list4, Map map) {
        C2G0 c2g0;
        if (list == null || list.isEmpty()) {
            if (list2 != null) {
                list3.addAll(list2);
                return;
            }
            return;
        }
        if (list2 == null || list2.isEmpty()) {
            list4.addAll(list);
            return;
        }
        HashMap map2 = new HashMap(list2.size());
        int size = list2.size();
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= size) {
                break;
            }
            C2G0 c2g02 = (C2G0) list2.get(i);
            InterfaceC90814Lr interfaceC90814Lr = c2g02.A00.A02;
            if (map == null || (c2g0 = (C2G0) map.get(interfaceC90814Lr)) == null) {
                list3.add(c2g02);
            } else {
                if (!abstractC56240Ryp.A05(c2g02.A00) && !c2g02.A01.D95(c2g0.A02, c2g02.A02, obj, obj2)) {
                    z = false;
                }
                map2.put(interfaceC90814Lr, Boolean.valueOf(z));
                if (z) {
                }
            }
            i++;
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            C2G0 c2g03 = (C2G0) list.get(i2);
            InterfaceC90814Lr interfaceC90814Lr2 = c2g03.A00.A02;
            if (!map2.containsKey(interfaceC90814Lr2) || C24750yX.areEqual(map2.get(interfaceC90814Lr2), true)) {
                list4.add(c2g03);
            }
        }
    }

    @NeverInline
    public static void A01(C2G1 c2g1) {
        C49462Fx c49462Fx = c2g1.A01.A01.A02;
        C49952Hz c49952Hz = C49952Hz.A00;
        C24750yX.A0D(c49952Hz);
        c49462Fx.A0H(new C49452Fw(c49952Hz, c49462Fx));
    }

    @NeverInline
    public static void A02(C2G0 c2g0, InterfaceC88734Bq interfaceC88734Bq) {
        String strAjd = c2g0.A01.Ajd();
        if (strAjd.length() > 127) {
            strAjd = strAjd.substring(0, StringTreeSet.OFFSET_BASE_ENCODING);
            C24750yX.A0C(strAjd);
        }
        interfaceC88734Bq.ABK(strAjd);
    }

    public static final void A03(C49452Fw c49452Fw, Integer num, List list, Map map, long j) {
        C4H0 c4h0 = c49452Fw.A00;
        C49482Fz c49482Fz = new C49482Fz(c4h0.Aux(), num, j);
        C2G0 c2g0 = new C2G0(c49482Fz, c4h0, c49452Fw.A01);
        InterfaceC90814Lr interfaceC90814Lr = c49482Fz.A02;
        if (map.put(interfaceC90814Lr, c2g0) != null) {
            int size = list.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    if (!C24750yX.areEqual(((C2G0) list.get(size)).A00.A02, interfaceC90814Lr)) {
                        if (i < 0) {
                            break;
                        } else {
                            size = i;
                        }
                    } else {
                        list.remove(size);
                        break;
                    }
                }
            }
            throw AnonymousClass001.A0P("Binder Map and Binder List out of sync!");
        }
        list.add(c2g0);
    }

    @NeverInline
    public static void A04(InterfaceC88734Bq interfaceC88734Bq, String str, String str2) {
        String strA0Z = AbstractC10760Rg.A0Z(str, str2);
        if (strA0Z.length() > 127) {
            strA0Z = strA0Z.substring(0, StringTreeSet.OFFSET_BASE_ENCODING);
            C24750yX.A0C(strA0Z);
        }
        interfaceC88734Bq.ABK(strA0Z);
    }

    public C4H0 A07(InterfaceC90814Lr interfaceC90814Lr) {
        C2G0 c2g0;
        Map map = this.A02;
        if (map == null || (c2g0 = (C2G0) map.get(interfaceC90814Lr)) == null) {
            return null;
        }
        return c2g0.A01;
    }

    public String A08() {
        return String.valueOf(A0M());
    }

    public String A09() {
        return this instanceof C4O5 ? ((C4O5) this).A02 : C29Z.A00(getClass());
    }

    public void A0A() {
    }

    public void A0B() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:396:0x00fd A[Catch: Exception -> 0x044e, TryCatch #0 {Exception -> 0x044e, blocks: (B:360:0x005f, B:362:0x006d, B:370:0x0080, B:375:0x008f, B:376:0x0097, B:378:0x009d, B:382:0x00ab, B:383:0x00b3, B:385:0x00bd, B:386:0x00c5, B:387:0x00cd, B:390:0x00d2, B:392:0x00d9, B:394:0x00ed, B:397:0x0102, B:396:0x00fd, B:365:0x0075), top: B:635:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0255 A[LOOP:5: B:479:0x0255->B:489:0x027a, LOOP_START, PHI: r12
      0x0255: PHI (r12v18 int) = (r12v1 int), (r12v20 int) binds: [B:478:0x0253, B:489:0x027a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x037b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:588:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x040a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:631:0x044d A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0C(AbstractC56240Ryp abstractC56240Ryp, C50382Ju c50382Ju, C42191tD c42191tD, C20Z c20z, AbstractC89014Dc abstractC89014Dc, Object obj, Object obj2, Object obj3, boolean z) {
        ArrayList arrayList;
        int size;
        int size2;
        int i;
        int size3;
        int i2;
        Object obj4;
        String str;
        C2G0 c2g0;
        int size4;
        C2G0 c2g02;
        C24750yX.A0G(c42191tD, 0);
        C24750yX.A0G(abstractC89014Dc, 2);
        C24750yX.A0G(c50382Ju, 6);
        InterfaceC88734Bq interfaceC88734Bq = c42191tD.A04;
        boolean zBc3 = interfaceC88734Bq.Bc3();
        List list = this.A01;
        ArrayList arrayList2 = new ArrayList(list != null ? list.size() : 0);
        List list2 = abstractC89014Dc.A01;
        ArrayList arrayList3 = new ArrayList(list2 != null ? list2.size() : 0);
        List list3 = this.A00;
        ArrayList arrayList4 = new ArrayList(list3 != null ? list3.size() : 0);
        List list4 = abstractC89014Dc.A00;
        ArrayList arrayList5 = new ArrayList(list4 != null ? list4.size() : 0);
        try {
            List list5 = abstractC89014Dc.A05;
            List list6 = this.A05;
            long j = 0;
            if ((list5 != null && !list5.isEmpty()) || (list6 != null && !list6.isEmpty())) {
                if (!C24750yX.areEqual(list5 != null ? Integer.valueOf(list5.size()) : null, list6 != null ? Integer.valueOf(list6.size()) : null)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Current and new fixed Mount Binders are of sync: \ncurrentFixedBinders.size() = ");
                    sbA0k.append(list5 != null ? Integer.valueOf(list5.size()) : null);
                    sbA0k.append("\nnewFixedBinders.size() = ");
                    throw AnonymousClass001.A0P(AnonymousClass001.A0b(list6 != null ? Integer.valueOf(list6.size()) : null, sbA0k));
                }
                if (list5 != null && list6 != null) {
                    int size5 = list5.size();
                    for (int i3 = 0; i3 < size5; i3++) {
                        C2G0 c2g03 = (C2G0) list5.get(i3);
                        C2G0 c2g04 = (C2G0) list6.get(i3);
                        if (!abstractC56240Ryp.A05(c2g04.A00)) {
                            C24750yX.A0G(c2g03, 0);
                            if (c2g04.A01.D95(c2g03.A02, c2g04.A02, obj2, obj3)) {
                                j |= 1 << i3;
                            }
                        }
                    }
                }
            }
            A00(abstractC56240Ryp, obj2, obj3, abstractC89014Dc.A01, this.A01, arrayList2, arrayList3, abstractC89014Dc.A02);
            A00(abstractC56240Ryp, obj2, obj3, abstractC89014Dc.A00, this.A00, arrayList4, arrayList5, abstractC89014Dc.A03);
            if (c20z != null) {
                List list7 = c20z.A07;
                int size6 = list7.size();
                arrayList = null;
                for (int i4 = 0; i4 < size6; i4++) {
                    obj4 = list7.get(i4);
                    str = "null cannot be cast to non-null type com.facebook.rendercore.extensions.ExtensionState<kotlin.Any>";
                    if (obj4 == null) {
                        break;
                    }
                    C459220a c459220a = (C459220a) obj4;
                    C4BG c4bg = c459220a.A01;
                    if (c4bg instanceof InterfaceC875745u) {
                        boolean zBc32 = interfaceC88734Bq.Bc3();
                        if (zBc32) {
                            C18P.A1D(c4bg, interfaceC88734Bq, "Extension:shouldUpdateItem ");
                        }
                        boolean zD97 = ((InterfaceC875745u) c4bg).D97();
                        if (zBc32) {
                            interfaceC88734Bq.ART();
                        }
                        if (zD97) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(list7.size());
                            }
                            arrayList.add(c459220a);
                        }
                    }
                }
            } else {
                arrayList = null;
            }
            if (z) {
                if (c20z != null && arrayList != null && !arrayList.isEmpty()) {
                    int size7 = arrayList.size();
                    for (int i5 = 0; i5 < size7; i5++) {
                        obj4 = arrayList.get(i5);
                        str = "null cannot be cast to non-null type com.facebook.rendercore.extensions.ExtensionState<kotlin.Any>";
                        if (obj4 == null) {
                            break;
                        }
                        C459220a c459220a2 = (C459220a) obj4;
                        C4BG c4bg2 = c459220a2.A01;
                        if (c4bg2 instanceof InterfaceC875745u) {
                            boolean zBc33 = interfaceC88734Bq.Bc3();
                            if (zBc33) {
                                C18P.A1D(c4bg2, interfaceC88734Bq, C18M.A00(721));
                            }
                            ((InterfaceC875745u) c4bg2).Cbx(abstractC89014Dc, c459220a2, obj);
                            if (zBc33) {
                                interfaceC88734Bq.ART();
                            }
                        }
                    }
                }
                if (zBc3) {
                    A04(interfaceC88734Bq, A09(), ":detach");
                }
                int size8 = arrayList3.size() - 1;
                if (size8 >= 0) {
                    while (true) {
                        int i6 = size8 - 1;
                        C2G0 c2g05 = (C2G0) arrayList3.get(size8);
                        if (zBc3) {
                            A02(c2g05, interfaceC88734Bq);
                        }
                        InterfaceC90814Lr interfaceC90814Lr = c2g05.A00.A02;
                        Map map = c50382Ju.A00;
                        c2g05.A01(c42191tD, obj, obj2, map != null ? map.remove(interfaceC90814Lr) : null);
                        if (zBc3) {
                            interfaceC88734Bq.ART();
                        }
                        if (i6 < 0) {
                            break;
                        } else {
                            size8 = i6;
                        }
                    }
                }
                if (zBc3) {
                    interfaceC88734Bq.ART();
                }
                if (c20z != null) {
                    if (zBc3) {
                    }
                    size = arrayList5.size() - 1;
                    if (size >= 0) {
                    }
                    if (zBc3) {
                    }
                    if (j != 0) {
                    }
                    if (j != 0) {
                    }
                    List list8 = this.A00;
                    if (list8 != null) {
                    }
                    if (zBc3) {
                    }
                    size2 = arrayList4.size();
                    while (i < size2) {
                    }
                    if (zBc3) {
                    }
                    if (c20z != null) {
                    }
                }
            } else {
                if (c20z != null || arrayList == null || arrayList.isEmpty()) {
                    if (zBc3) {
                        A04(interfaceC88734Bq, A09(), ":unmount-optional");
                    }
                    size = arrayList5.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i7 = size - 1;
                            C2G0 c2g06 = (C2G0) arrayList5.get(size);
                            if (zBc3) {
                                A02(c2g06, interfaceC88734Bq);
                            }
                            InterfaceC90814Lr interfaceC90814Lr2 = c2g06.A00.A02;
                            Map map2 = c50382Ju.A01;
                            c2g06.A01(c42191tD, obj, obj2, map2 != null ? map2.remove(interfaceC90814Lr2) : null);
                            if (zBc3) {
                                interfaceC88734Bq.ART();
                            }
                            if (i7 < 0) {
                                break;
                            } else {
                                size = i7;
                            }
                        }
                    }
                    if (zBc3) {
                        interfaceC88734Bq.ART();
                    }
                    if (j != 0) {
                        if (zBc3) {
                            A04(interfaceC88734Bq, A09(), ":unmount-fixed");
                        }
                        if (list6 != null && list6.size() - 1 >= 0) {
                            while (true) {
                                int i8 = size4 - 1;
                                if ((j & (1 << size4)) != 0 && list5 != null && (c2g02 = (C2G0) list5.get(size4)) != null) {
                                    if (zBc3) {
                                        A02(c2g02, interfaceC88734Bq);
                                    }
                                    Object[] objArr = c50382Ju.A02;
                                    Object obj5 = null;
                                    if (objArr != null) {
                                        Object obj6 = objArr[size4];
                                        objArr[size4] = null;
                                        obj5 = obj6;
                                    }
                                    c2g02.A01(c42191tD, obj, obj2, obj5);
                                    if (zBc3) {
                                        interfaceC88734Bq.ART();
                                    }
                                }
                                if (i8 < 0) {
                                    break;
                                } else {
                                    size4 = i8;
                                }
                            }
                        }
                        if (zBc3) {
                            interfaceC88734Bq.ART();
                        }
                    }
                    if (j != 0) {
                        int size9 = list6 != null ? list6.size() : 0;
                        if (zBc3) {
                            A04(interfaceC88734Bq, A09(), ":mount-fixed");
                        }
                        for (int i9 = 0; i9 < size9; i9++) {
                            if ((j & (1 << i9)) != 0 && list6 != null && (c2g0 = (C2G0) list6.get(i9)) != null) {
                                if (zBc3) {
                                    A02(c2g0, interfaceC88734Bq);
                                }
                                Object objA00 = c2g0.A00(c42191tD, obj, obj3);
                                if (objA00 != null) {
                                    Object[] objArr2 = c50382Ju.A02;
                                    Object[] objArr3 = objArr2 == null ? new Object[size9] : objArr2;
                                    objArr3[i9] = objA00;
                                    if (objArr2 == null) {
                                        c50382Ju.A02 = objArr3;
                                    }
                                }
                                if (zBc3) {
                                    interfaceC88734Bq.ART();
                                }
                            }
                        }
                        if (zBc3) {
                            interfaceC88734Bq.ART();
                        }
                    }
                    List list82 = this.A00;
                    int size10 = list82 != null ? list82.size() : 0;
                    if (zBc3) {
                        A04(interfaceC88734Bq, A09(), ":mount-optional");
                    }
                    size2 = arrayList4.size();
                    for (i = 0; i < size2; i++) {
                        C2G0 c2g07 = (C2G0) arrayList4.get(i);
                        if (zBc3) {
                            A02(c2g07, interfaceC88734Bq);
                        }
                        Object objA002 = c2g07.A00(c42191tD, obj, obj3);
                        InterfaceC90814Lr interfaceC90814Lr3 = c2g07.A00.A02;
                        if (objA002 != null) {
                            Map linkedHashMap = c50382Ju.A01;
                            if (linkedHashMap == null) {
                                linkedHashMap = new LinkedHashMap(size10);
                            }
                            linkedHashMap.put(interfaceC90814Lr3, objA002);
                            if (c50382Ju.A01 == null) {
                                c50382Ju.A01 = linkedHashMap;
                            }
                        }
                        if (zBc3) {
                            interfaceC88734Bq.ART();
                        }
                    }
                    if (zBc3) {
                        interfaceC88734Bq.ART();
                    }
                    if (c20z != null && arrayList != null && !arrayList.isEmpty()) {
                        int size11 = arrayList.size();
                        for (int i10 = 0; i10 < size11; i10++) {
                            obj4 = arrayList.get(i10);
                            str = "null cannot be cast to non-null type com.facebook.rendercore.extensions.ExtensionState<kotlin.Any>";
                            if (obj4 == null) {
                                break;
                            }
                            C459220a c459220a3 = (C459220a) obj4;
                            C4BG c4bg3 = c459220a3.A01;
                            if (c4bg3 instanceof InterfaceC875745u) {
                                boolean zBc34 = interfaceC88734Bq.Bc3();
                                if (zBc34) {
                                    C18P.A1D(c4bg3, interfaceC88734Bq, C18M.A00(720));
                                }
                                ((InterfaceC875745u) c4bg3).CFz(this, c459220a3, obj);
                                if (zBc34) {
                                    interfaceC88734Bq.ART();
                                }
                            }
                        }
                        List list9 = this.A01;
                        if (list9 != null) {
                        }
                        if (zBc3) {
                        }
                        size3 = arrayList2.size();
                        while (i2 < size3) {
                        }
                        if (zBc3) {
                        }
                        if (c20z == null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    List list92 = this.A01;
                    int size12 = list92 != null ? list92.size() : 0;
                    if (zBc3) {
                        A04(interfaceC88734Bq, A09(), ":attach");
                    }
                    size3 = arrayList2.size();
                    for (i2 = 0; i2 < size3; i2++) {
                        C2G0 c2g08 = (C2G0) arrayList2.get(i2);
                        if (zBc3) {
                            A02(c2g08, interfaceC88734Bq);
                        }
                        Object objA003 = c2g08.A00(c42191tD, obj, obj3);
                        InterfaceC90814Lr interfaceC90814Lr4 = c2g08.A00.A02;
                        if (objA003 != null) {
                            Map linkedHashMap2 = c50382Ju.A00;
                            if (linkedHashMap2 == null) {
                                linkedHashMap2 = new LinkedHashMap(size12);
                            }
                            linkedHashMap2.put(interfaceC90814Lr4, objA003);
                            if (c50382Ju.A00 == null) {
                                c50382Ju.A00 = linkedHashMap2;
                            }
                        }
                        if (zBc3) {
                            interfaceC88734Bq.ART();
                        }
                    }
                    if (zBc3) {
                        interfaceC88734Bq.ART();
                    }
                    if (c20z == null || arrayList == null || arrayList.isEmpty()) {
                        return;
                    }
                    int size13 = arrayList.size();
                    for (int i11 = 0; i11 < size13; i11++) {
                        obj4 = arrayList.get(i11);
                        str = "null cannot be cast to non-null type com.facebook.rendercore.extensions.ExtensionState<kotlin.Any>";
                        if (obj4 != null) {
                            C459220a c459220a4 = (C459220a) obj4;
                            C4BG c4bg4 = c459220a4.A01;
                            if (c4bg4 instanceof InterfaceC875745u) {
                                boolean zBc35 = interfaceC88734Bq.Bc3();
                                if (zBc35) {
                                    C18P.A1D(c4bg4, interfaceC88734Bq, C18M.A00(719));
                                }
                                ((InterfaceC875745u) c4bg4).Brm(this, c459220a4, obj);
                                if (zBc35) {
                                    interfaceC88734Bq.ART();
                                }
                            }
                        }
                    }
                    return;
                }
                int size14 = arrayList.size();
                for (int i12 = 0; i12 < size14; i12++) {
                    obj4 = arrayList.get(i12);
                    str = "null cannot be cast to non-null type com.facebook.rendercore.extensions.ExtensionState<kotlin.Any>";
                    if (obj4 == null) {
                        break;
                    }
                    C459220a c459220a5 = (C459220a) obj4;
                    C4BG c4bg5 = c459220a5.A01;
                    if (c4bg5 instanceof InterfaceC875745u) {
                        boolean zBc36 = interfaceC88734Bq.Bc3();
                        if (zBc36) {
                            C18P.A1D(c4bg5, interfaceC88734Bq, C18M.A00(722));
                        }
                        ((InterfaceC875745u) c4bg5).Cc4(abstractC89014Dc, c459220a5, obj);
                        if (zBc36) {
                            interfaceC88734Bq.ART();
                        }
                    }
                }
                if (zBc3) {
                }
                size = arrayList5.size() - 1;
                if (size >= 0) {
                }
                if (zBc3) {
                }
                if (j != 0) {
                }
                if (j != 0) {
                }
                List list822 = this.A00;
                if (list822 != null) {
                }
                if (zBc3) {
                }
                size2 = arrayList4.size();
                while (i < size2) {
                }
                if (zBc3) {
                }
                if (c20z != null) {
                    List list922 = this.A01;
                    if (list922 != null) {
                    }
                    if (zBc3) {
                    }
                    size3 = arrayList2.size();
                    while (i2 < size3) {
                    }
                    if (zBc3) {
                    }
                    if (c20z == null) {
                    }
                }
            }
            C24750yX.A0K(obj4, str);
            throw C0RU.createAndThrow();
        } catch (Exception e) {
            throw new C4YM(this, "Exception resolving fixed mount binders to update", e);
        }
    }

    public void A0D(C50382Ju c50382Ju, C42191tD c42191tD, Object obj, Object obj2) {
        C24750yX.A0G(c42191tD, 0);
        C24750yX.A0G(c50382Ju, 3);
        InterfaceC88734Bq interfaceC88734Bq = c42191tD.A04;
        List list = this.A01;
        if (list != null) {
            boolean zBc3 = interfaceC88734Bq.Bc3();
            int size = list.size();
            if (zBc3) {
                A04(interfaceC88734Bq, A09(), ":attach");
            }
            for (int i = 0; i < size; i++) {
                C2G0 c2g0 = (C2G0) list.get(i);
                if (zBc3) {
                    A02(c2g0, interfaceC88734Bq);
                }
                Object objA00 = c2g0.A00(c42191tD, obj, obj2);
                InterfaceC90814Lr interfaceC90814Lr = c2g0.A00.A02;
                if (objA00 != null) {
                    Map linkedHashMap = c50382Ju.A00;
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap(size);
                    }
                    linkedHashMap.put(interfaceC90814Lr, objA00);
                    if (c50382Ju.A00 == null) {
                        c50382Ju.A00 = linkedHashMap;
                    }
                }
                if (zBc3) {
                    interfaceC88734Bq.ART();
                }
            }
            if (zBc3) {
                interfaceC88734Bq.ART();
            }
        }
    }

    public void A0E(C50382Ju c50382Ju, C42191tD c42191tD, Object obj, Object obj2) {
        C24750yX.A0G(c42191tD, 0);
        C24750yX.A0G(c50382Ju, 3);
        InterfaceC88734Bq interfaceC88734Bq = c42191tD.A04;
        List list = this.A01;
        if (list != null) {
            boolean zBc3 = interfaceC88734Bq.Bc3();
            if (zBc3) {
                A04(interfaceC88734Bq, A09(), ":detach");
            }
            int size = list.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    C2G0 c2g0 = (C2G0) list.get(size);
                    if (zBc3) {
                        A02(c2g0, interfaceC88734Bq);
                    }
                    InterfaceC90814Lr interfaceC90814Lr = c2g0.A00.A02;
                    Map map = c50382Ju.A00;
                    c2g0.A01(c42191tD, obj, obj2, map != null ? map.remove(interfaceC90814Lr) : null);
                    if (zBc3) {
                        interfaceC88734Bq.ART();
                    }
                    if (i < 0) {
                        break;
                    } else {
                        size = i;
                    }
                }
            }
            if (zBc3) {
                interfaceC88734Bq.ART();
            }
        }
    }

    public void A0F(C50382Ju c50382Ju, C42191tD c42191tD, Object obj, Object obj2) {
        C24750yX.A0G(c42191tD, 0);
        C24750yX.A0G(obj, 1);
        C24750yX.A0G(c50382Ju, 3);
        InterfaceC88734Bq interfaceC88734Bq = c42191tD.A04;
        boolean zBc3 = interfaceC88734Bq.Bc3();
        List list = this.A05;
        if (list != null) {
            int size = list.size();
            if (zBc3) {
                A04(interfaceC88734Bq, A09(), ":mount-fixed");
            }
            for (int i = 0; i < size; i++) {
                C2G0 c2g0 = (C2G0) list.get(i);
                if (zBc3) {
                    A02(c2g0, interfaceC88734Bq);
                }
                try {
                    try {
                        Object objA00 = c2g0.A00(c42191tD, obj, obj2);
                        if (objA00 != null) {
                            Object[] objArr = c50382Ju.A02;
                            Object[] objArr2 = objArr == null ? new Object[size] : objArr;
                            objArr2[i] = objA00;
                            if (objArr == null) {
                                c50382Ju.A02 = objArr2;
                            }
                        }
                        if (zBc3) {
                            interfaceC88734Bq.ART();
                        }
                    } catch (Exception e) {
                        throw new C4YM(this, AbstractC10760Rg.A0Z("Exception binding fixed mount binder: ", c2g0.A01.Ajd()), e);
                    }
                } finally {
                    if (zBc3) {
                        interfaceC88734Bq.ART();
                    }
                }
            }
            if (zBc3) {
                interfaceC88734Bq.ART();
            }
        }
        List list2 = this.A00;
        zBc3 = interfaceC88734Bq.Bc3();
        if (list2 != null) {
            int size2 = list2.size();
            if (zBc3) {
                A04(interfaceC88734Bq, A09(), ":mount-optional");
            }
            for (int i2 = 0; i2 < size2; i2++) {
                C2G0 c2g02 = (C2G0) list2.get(i2);
                if (zBc3) {
                    A02(c2g02, interfaceC88734Bq);
                }
                try {
                    Object objA002 = c2g02.A00(c42191tD, obj, obj2);
                    InterfaceC90814Lr interfaceC90814Lr = c2g02.A00.A02;
                    if (objA002 != null) {
                        Map linkedHashMap = c50382Ju.A01;
                        if (linkedHashMap == null) {
                            linkedHashMap = new LinkedHashMap(size2);
                        }
                        linkedHashMap.put(interfaceC90814Lr, objA002);
                        if (c50382Ju.A01 == null) {
                            c50382Ju.A01 = linkedHashMap;
                        }
                    }
                } catch (Exception e2) {
                    throw new C4YM(this, AbstractC10760Rg.A0Z("Exception while mounting optional mount binder: ", c2g02.A01.Ajd()), e2);
                }
            }
            if (zBc3) {
                interfaceC88734Bq.ART();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0G(C50382Ju c50382Ju, C42191tD c42191tD, Object obj, Object obj2) throws Throwable {
        List list;
        C24750yX.A0G(c42191tD, 0);
        C24750yX.A0G(c50382Ju, 3);
        InterfaceC88734Bq interfaceC88734Bq = c42191tD.A04;
        List list2 = this.A00;
        if (list2 == null) {
            boolean zBc3 = interfaceC88734Bq.Bc3();
            list = this.A05;
            if (list == null) {
                if (zBc3) {
                    A04(interfaceC88734Bq, A09(), ":unmount-fixed");
                }
                int size = list.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i = size - 1;
                        C2G0 c2g0 = (C2G0) list.get(size);
                        if (zBc3) {
                            A02(c2g0, interfaceC88734Bq);
                        }
                        try {
                            try {
                                Object[] objArr = c50382Ju.A02;
                                Object obj3 = null;
                                if (objArr != null) {
                                    Object obj4 = objArr[size];
                                    objArr[size] = null;
                                    obj3 = obj4;
                                }
                                c2g0.A01(c42191tD, obj, obj2, obj3);
                                if (zBc3) {
                                    interfaceC88734Bq.ART();
                                }
                                if (i < 0) {
                                    break;
                                } else {
                                    size = i;
                                }
                            } catch (Exception e) {
                                throw new C4YM(this, AbstractC10760Rg.A0Z("Exception while unmounting fixed binder: ", c2g0.A01.Ajd()), e);
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (!zBc3) {
                                throw th;
                            }
                        }
                    }
                }
                if (zBc3) {
                    interfaceC88734Bq.ART();
                    return;
                }
                return;
            }
            return;
        }
        boolean zBc32 = interfaceC88734Bq.Bc3();
        if (zBc32) {
            A04(interfaceC88734Bq, A09(), ":unmount-optional");
        }
        int size2 = list2.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i2 = size2 - 1;
                C2G0 c2g02 = (C2G0) list2.get(size2);
                if (zBc32) {
                    A02(c2g02, interfaceC88734Bq);
                }
                try {
                    try {
                        InterfaceC90814Lr interfaceC90814Lr = c2g02.A00.A02;
                        Map map = c50382Ju.A01;
                        c2g02.A01(c42191tD, obj, obj2, map != null ? map.remove(interfaceC90814Lr) : null);
                        if (zBc32) {
                            interfaceC88734Bq.ART();
                        }
                        if (i2 < 0) {
                            break;
                        } else {
                            size2 = i2;
                        }
                    } catch (Exception e2) {
                        throw new C4YM(this, AbstractC10760Rg.A0x("Exception while unmounting optional binder: [", A09(), "] ", c2g02.A01.Ajd()), e2);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (!zBc32) {
                        throw th;
                    }
                }
            }
        }
        if (zBc32) {
            interfaceC88734Bq.ART();
        }
        boolean zBc33 = interfaceC88734Bq.Bc3();
        list = this.A05;
        if (list == null) {
        }
        interfaceC88734Bq.ART();
        throw th;
    }

    public void A0H(C49452Fw c49452Fw) {
        C24750yX.A0G(c49452Fw, 0);
        List arrayList = this.A01;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (arrayList == null) {
            this.A01 = arrayList;
            if (this.A02 != null) {
                throw AnonymousClass001.A0P("Binder Map and Binder List out of sync!");
            }
            this.A02 = new HashMap();
        }
        Map map = this.A02;
        if (map != null) {
            A03(c49452Fw, C0RG.A01, arrayList, map, A0M());
        }
    }

    public void A0I(C49452Fw c49452Fw) {
        C24750yX.A0G(c49452Fw, 0);
        List arrayList = this.A00;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (arrayList == null) {
            this.A00 = arrayList;
            if (this.A03 != null) {
                throw AnonymousClass001.A0P("Binder Map and Binder List out of sync!");
            }
            this.A03 = new HashMap();
        }
        Map map = this.A03;
        if (map != null) {
            A03(c49452Fw, C0RG.A00, arrayList, map, A0M());
        }
    }

    public boolean A0J() {
        return false;
    }

    public boolean A0K(C49452Fw c49452Fw) {
        Map map = this.A02;
        if (map != null) {
            return map.containsKey(c49452Fw.A00.Aux());
        }
        return false;
    }

    public boolean A0L(C49452Fw c49452Fw) {
        Map map = this.A03;
        if (map != null) {
            return map.containsKey(c49452Fw.A00.Aux());
        }
        return false;
    }

    public long A0M() {
        return ((C4O5) this).A00;
    }

    public C4E5 A0N() {
        return ((C4O5) this).A01;
    }

    public final Integer B9e() {
        return this.A04;
    }

    public AbstractC89014Dc(Integer num, List list, List list2, List list3) {
        ArrayList arrayList;
        C24750yX.A0G(list2, 3);
        C24750yX.A0G(list3, 4);
        if (list.size() <= 64) {
            this.A04 = num;
            long jA0M = A0M();
            HT3 ht3 = new HT3(this, 0);
            if (list.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    C49452Fw c49452Fw = (C49452Fw) obj;
                    C49482Fz c49482Fz = new C49482Fz(new InterfaceC90814Lr(i) { // from class: X.2Fy
                        public final int A00;

                        public C49472Fy(int i3) {
                            this.A00 = i3;
                        }

                        public boolean equals(Object obj2) {
                            return this == obj2 || ((obj2 instanceof C49472Fy) && this.A00 == ((C49472Fy) obj2).A00);
                        }

                        @Override // p000X.InterfaceC90814Lr
                        public int hashCode() {
                            return this.A00;
                        }

                        public String toString() {
                            return AbstractC10760Rg.A0R("IndexedBinderKey(index=", ')', this.A00);
                        }
                    }, C0RG.A00, jA0M);
                    c49482Fz.A00 = ht3;
                    arrayList.add(new C2G0(c49482Fz, c49452Fw.A00, c49452Fw.A01));
                    i3 = i2;
                }
            }
            this.A05 = arrayList;
            int size = list2.size();
            for (int i3 = 0; i3 < size; i3++) {
                A0I((C49452Fw) list2.get(i3));
            }
            int size2 = list3.size();
            for (int i4 = 0; i4 < size2; i4++) {
                A0H((C49452Fw) list3.get(i4));
            }
            return;
        }
        throw AnonymousClass001.A0P("Too many fixed mount binders. Max is 64");
    }
}
