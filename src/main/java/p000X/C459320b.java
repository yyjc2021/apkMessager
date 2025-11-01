package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.ComponentHost;
import com.facebook.rendercore.RenderTreeNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.20b */
/* loaded from: classes2.dex */
public final class C459320b extends C4BG implements InterfaceC875745u {
    public static C459320b A01;
    public static final C459320b A02 = new C459320b(null);
    public final String A00;

    public C459320b(String str) {
        this.A00 = str;
    }

    public static int A00(C2HB c2hb, int i) {
        RenderTreeNode renderTreeNodeA02 = c2hb.A02(i);
        int size = i + 1;
        List list = c2hb.A09.A0H;
        int size2 = list.size();
        loop0: while (true) {
            if (size >= size2) {
                size = list.size();
                break;
            }
            RenderTreeNode renderTreeNodeA022 = c2hb.A02(size);
            do {
                renderTreeNodeA022 = renderTreeNodeA022.A06;
                if (renderTreeNodeA022 != renderTreeNodeA02) {
                    if (renderTreeNodeA022 == null) {
                        break loop0;
                    }
                }
            } while (renderTreeNodeA022.A06 != null);
            size++;
        }
        return size - 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C2HB c2hb, C459220a c459220a) {
        C2IT c2it;
        C2IT c2it2;
        C2GT c2gt;
        InterfaceC75353cu interfaceC75353cu;
        List list;
        C459520d c459520d = (C459520d) c459220a.A02;
        C2IO.A02(null);
        if (c459520d.A05) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        C2I8 c2i8 = c2hb.A09;
        C2GX c2gx = c2i8.A0B;
        if (c2gx != null && (list = c2gx.A02) != null) {
            arrayList.addAll(list);
        }
        C2HB c2hb2 = c459520d.A02;
        int i = c2hb2 != null ? c2hb2.A09.A01 : -1;
        ArrayList arrayList2 = null;
        if (c2gx != null && !C2GZ.A00(c2gx)) {
            arrayList2 = new ArrayList();
            boolean z = false;
            if (c2i8.A02 == i) {
                z = true;
                List list2 = c2gx.A00;
                if (list2 != null) {
                    arrayList2.addAll(list2);
                }
            }
            C20H c20h = c2hb2 != null ? c2hb2.A0C : null;
            List<InterfaceC76363f9> list3 = c2gx.A01;
            if (list3 != null) {
                for (InterfaceC76363f9 interfaceC76363f9 : list3) {
                    if (!interfaceC76363f9.BHA() || !z) {
                        if (c20h != null) {
                            C179598cJ c179598cJAsG = interfaceC76363f9.AsG();
                            C24750yX.A0G(c179598cJAsG, 0);
                            interfaceC75353cu = (InterfaceC75353cu) c20h.A02.A01.get(c179598cJAsG);
                        } else {
                            interfaceC75353cu = null;
                        }
                        AbstractC51872Rq abstractC51872RqAM7 = interfaceC76363f9.AM7(interfaceC75353cu);
                        if (abstractC51872RqAM7 != null) {
                            arrayList2.add(abstractC51872RqAM7);
                        }
                    }
                }
            }
        }
        C20H c20h2 = c2hb.A0C;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = c20h2.A04.A03().values().iterator();
        while (it.hasNext()) {
            arrayList3.addAll((Collection) it.next());
        }
        Iterator it2 = c20h2.A03.A03().values().iterator();
        while (it2.hasNext()) {
            arrayList3.addAll((Collection) it2.next());
        }
        if (arrayList3.isEmpty()) {
            if (arrayList2 != null) {
            }
            c2it = new C2IT();
            c2it2 = new C2IT();
            c2gt = c2hb.A0B;
            if (c2gt != null) {
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    AbstractC51872Rq abstractC51872Rq = (AbstractC51872Rq) arrayList.get(i2);
                    if (abstractC51872Rq == null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("NULL_TRANSITION when collecting root bounds anim. Root: ");
                        String simpleName = c2hb.A0A.A01.getSimpleName();
                        C24750yX.A0C(simpleName);
                        sbA0k.append(simpleName);
                        throw C18P.A0d(c2gt, ", root TransitionId: ", sbA0k);
                    }
                    A04(c2it, abstractC51872Rq, c2gt, C2IU.A06);
                    A04(c2it2, abstractC51872Rq, c2gt, C2IU.A01);
                }
            }
            if (!c2it.A01) {
                c2it = null;
            }
            if (!c2it2.A01) {
                c2it2 = null;
            }
            c2hb.A01 = c2it;
            c2hb.A00 = c2it2;
            c459520d.A03 = !arrayList.isEmpty() ? null : arrayList.size() == 1 ? (AbstractC51872Rq) arrayList.get(0) : new C123295rH(arrayList);
            c459520d.A05 = true;
        }
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        arrayList2.addAll(arrayList3);
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            C2S2.A02((AbstractC51872Rq) it3.next(), arrayList);
        }
        c2it = new C2IT();
        c2it2 = new C2IT();
        c2gt = c2hb.A0B;
        if (c2gt != null) {
        }
        if (!c2it.A01) {
        }
        if (!c2it2.A01) {
        }
        c2hb.A01 = c2it;
        c2hb.A00 = c2it2;
        c459520d.A03 = !arrayList.isEmpty() ? null : arrayList.size() == 1 ? (AbstractC51872Rq) arrayList.get(0) : new C123295rH(arrayList);
        c459520d.A05 = true;
    }

    public static void A02(C2HB c2hb, C459220a c459220a, int i, boolean z) throws Throwable {
        int iA00 = A00(c2hb, i);
        for (int i2 = i; i2 <= iA00; i2++) {
            long jA0M = c2hb.A02(i2).A07.A0M();
            boolean zContains = c459220a.A03.contains(Long.valueOf(jA0M));
            if (z) {
                if (!zContains) {
                    c459220a.A01(jA0M, false);
                }
            } else if (zContains) {
                c459220a.A02(jA0M, false);
            }
        }
        RenderTreeNode renderTreeNodeA02 = c2hb.A02(i);
        while (true) {
            renderTreeNodeA02 = renderTreeNodeA02.A06;
            if (renderTreeNodeA02 == null || renderTreeNodeA02.A06 == null) {
                return;
            }
            long jA0M2 = renderTreeNodeA02.A07.A0M();
            boolean zContains2 = c459220a.A03.contains(Long.valueOf(jA0M2));
            if (z) {
                if (!zContains2) {
                    c459220a.A01(jA0M2, false);
                }
            } else if (zContains2) {
                c459220a.A02(jA0M2, false);
            }
        }
    }

    public static void A03(C49892Hq c49892Hq, C459220a c459220a) throws Throwable {
        C123365rO c123365rO;
        C459520d c459520d = (C459520d) c459220a.A02;
        C2GT c2gt = ((C2I1) c459520d.A0A.get(((C50372Jt) c49892Hq.A02()).A01.A07)).A04;
        C28751Gc c28751Gc = c459520d.A04;
        if (c28751Gc != null && c2gt != null && (c123365rO = (C123365rO) c28751Gc.A02.A02.get(c2gt)) != null) {
            C28751Gc.A04(null, c123365rO, c28751Gc);
        }
        short s = c49892Hq.A00;
        for (int i = 0; i < s; i++) {
            A05((C50372Jt) c49892Hq.A01[c49892Hq.A01(i)], c459220a, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C2IT c2it, AbstractC51872Rq abstractC51872Rq, C2GT c2gt, AnonymousClass488 anonymousClass488) {
        int iIntValue;
        Object[] objArr;
        C24750yX.A0G(abstractC51872Rq, 1);
        int i = 0;
        if (abstractC51872Rq instanceof C2S4) {
            ArrayList arrayList = ((C2S4) abstractC51872Rq).A00;
            C24750yX.A0C(arrayList);
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                C24750yX.A0C(obj);
                A04(c2it, (AbstractC51872Rq) obj, c2gt, anonymousClass488);
                i++;
            }
            return;
        }
        if (!(abstractC51872Rq instanceof C2S3)) {
            if (!(abstractC51872Rq instanceof C49U)) {
                throw AnonymousClass001.A0T(AnonymousClass001.A0Z(abstractC51872Rq, "Unhandled transition type: ", AnonymousClass001.A0k()));
            }
            C49U c49u = (C49U) abstractC51872Rq;
            c49u.A00();
            ArrayList arrayList2 = c49u.A06;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                C24750yX.A0C(obj2);
                A04(c2it, (AbstractC51872Rq) obj2, c2gt, anonymousClass488);
                i++;
            }
            return;
        }
        C2S3 c2s3 = (C2S3) abstractC51872Rq;
        C2S5 c2s5 = c2s3.A02;
        C51942Rx c51942Rx = c2s5.A00;
        int iIntValue2 = c51942Rx.A00.intValue();
        if (iIntValue2 != 1) {
            if (iIntValue2 != 2) {
                if (iIntValue2 != 3) {
                    if (iIntValue2 == 4) {
                    }
                }
                C51952Ry c51952Ry = c2s5.A01;
                iIntValue = c51952Ry.A00.intValue();
                if (iIntValue == 0) {
                    objArr = (Object[]) c51952Ry.A01;
                } else {
                    if (iIntValue == 1) {
                        if (!anonymousClass488.equals(c51952Ry.A01)) {
                            return;
                        }
                        c2it.A01 = true;
                        if (c2s3.A04 == null) {
                            c2it.A00 = c2s3;
                            return;
                        }
                        return;
                    }
                    objArr = C2IU.A09;
                }
                for (Object obj3 : objArr) {
                    if (obj3 == anonymousClass488) {
                        c2it.A01 = true;
                        if (c2s3.A04 == null) {
                        }
                    }
                }
            }
            String str = c2s3.A01;
            String str2 = c2gt.A01;
            if (str != str2 && (str == null || str2 == null || !str.equals(str2))) {
                return;
            }
            Object[] objArr2 = (Object[]) c51942Rx.A01;
            String str3 = c2gt.A02;
            for (Object obj4 : objArr2) {
                if (obj4 == str3) {
                    C51952Ry c51952Ry2 = c2s5.A01;
                    iIntValue = c51952Ry2.A00.intValue();
                    if (iIntValue == 0) {
                    }
                    while (i < r3) {
                    }
                }
            }
            return;
        }
        String str4 = c2s3.A01;
        String str5 = c2gt.A01;
        if (str4 != str5 && (str4 == null || str5 == null || !str4.equals(str5))) {
            return;
        }
        if (!c2gt.A02.equals(c51942Rx.A01)) {
            return;
        }
        C51952Ry c51952Ry22 = c2s5.A01;
        iIntValue = c51952Ry22.A00.intValue();
        if (iIntValue == 0) {
        }
        while (i < r3) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A05(C50372Jt c50372Jt, C459220a c459220a, boolean z) throws Throwable {
        C459520d c459520d = (C459520d) c459220a.A02;
        Object obj = c50372Jt.A04;
        if (c50372Jt.A01.A07 instanceof AbstractC63602uL) {
            if ((obj instanceof InterfaceC75423d1) && !(obj instanceof InterfaceC75933eC)) {
                AbstractC65272xU abstractC65272xU = (AbstractC65272xU) obj;
                int iA0R = abstractC65272xU.A0R();
                while (true) {
                    iA0R--;
                    if (iA0R < 0) {
                        break;
                    }
                    try {
                        A05(abstractC65272xU.A0S(iA0R), c459220a, false);
                    } catch (RuntimeException e) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        AnonymousClass001.A1D(obj, "content: <cls>", sbA0k);
                        sbA0k.append("</cls>\nrenderunit: <cls>");
                        sbA0k.append(c50372Jt.A01.A07.getClass());
                        throw C18N.A0r(AnonymousClass001.A0e("</cls>", sbA0k), e);
                    }
                }
                if (abstractC65272xU.A0R() > 0) {
                    throw AnonymousClass001.A0P("Recursively unmounting items from a Host, left some items behind, this should never happen.");
                }
            }
            AbstractC65272xU abstractC65272xU2 = z ? (AbstractC65272xU) c459520d.A08.get(c50372Jt) : c50372Jt.A00;
            if (abstractC65272xU2 == 0) {
                throw AnonymousClass001.A0P("Disappearing mountItem has no host, can not be unmounted.");
            }
            if (z) {
                ComponentHost componentHost = (ComponentHost) ((InterfaceC75423d1) abstractC65272xU2);
                ArrayList arrayList = componentHost.A0C;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    componentHost.A0C = arrayList;
                }
                if (!arrayList.remove(c50372Jt)) {
                    throw AnonymousClass001.A0T(AnonymousClass001.A0Z(((C2I1) c459520d.A0A.get(c50372Jt.A01.A07)).A04, "Tried to remove non-existent disappearing item, transitionId: ", AnonymousClass001.A0k()));
                }
                if (obj instanceof Drawable) {
                    Drawable drawable = (Drawable) obj;
                    AbstractC42311tU.A00();
                    drawable.setCallback(null);
                    componentHost.invalidate(drawable.getBounds());
                    ComponentHost.A0M(componentHost);
                } else if (obj instanceof View) {
                    ComponentHost.A0J((View) obj, componentHost);
                    componentHost.A0G = true;
                }
                ComponentHost.A0O(componentHost, AbstractC63612uM.A00(c50372Jt.A01));
                c459520d.A08.remove(c50372Jt);
            } else {
                abstractC65272xU2.A0W(c50372Jt);
            }
            C42131sw c42131sw = c459220a.A00.A05;
            if (c50372Jt.A02) {
                C42131sw.A04(c50372Jt, c42131sw);
            }
            if (obj instanceof View) {
                ((View) obj).setPadding(0, 0, 0, 0);
            }
            RenderTreeNode renderTreeNode = c50372Jt.A01;
            AbstractC89014Dc abstractC89014Dc = renderTreeNode.A07;
            C24750yX.A0K(abstractC89014Dc, "null cannot be cast to non-null type com.facebook.rendercore.RenderUnit<kotlin.Any>");
            C42131sw.A02(c50372Jt.A03, c42131sw, renderTreeNode, abstractC89014Dc, obj);
            Context context = c42131sw.A07.A02;
            RenderTreeNode renderTreeNode2 = c50372Jt.A01;
            C2K4.A01(context, renderTreeNode2.A07.A0N(), renderTreeNode2.A05, obj);
            c459520d.A0A.remove(c50372Jt.A01.A07);
        }
    }

    public static void A06(C459220a c459220a) throws Throwable {
        C459520d c459520d = (C459520d) c459220a.A02;
        if (c459520d.A04 == null) {
            return;
        }
        Map map = c459520d.A09;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            A03((C49892Hq) it.next(), c459220a);
        }
        c459220a.A00();
        map.clear();
        c459520d.A0A.clear();
        c459520d.A07.clear();
        C28751Gc c28751Gc = c459520d.A04;
        if (C28751Gc.A0D) {
            c28751Gc.A0B.clear();
        }
        C123325rK c123325rK = c28751Gc.A02;
        Map map2 = c123325rK.A02;
        Iterator it2 = map2.keySet().iterator();
        while (it2.hasNext()) {
            C123365rO c123365rO = (C123365rO) map2.get(it2.next());
            C28751Gc.A04(null, c123365rO, c28751Gc);
            if (c123365rO.A01 != null) {
                c123365rO.A01 = null;
            }
            if (c123365rO.A03 != null) {
                c123365rO.A03 = null;
            }
        }
        c123325rK.A01.clear();
        c123325rK.A03.clear();
        c123325rK.A00.clear();
        map2.clear();
        c28751Gc.A01.A06();
        c28751Gc.A0A.clear();
        ArrayList arrayList = c28751Gc.A09;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                arrayList.clear();
                c28751Gc.A00 = null;
                c28751Gc.A0C.clear();
                return;
            }
            ((AbstractC56261RzD) arrayList.get(size)).A08();
        }
    }

    public static void A07(C459220a c459220a, int i) throws Throwable {
        if (c459220a.A00.A05.A0A(i) == null) {
            long jA0M = ((C459520d) c459220a.A02).A02.A02(i).A07.A0M();
            if (c459220a.A03.contains(Long.valueOf(jA0M))) {
                c459220a.A02(jA0M, false);
            }
            c459220a.A01(jA0M, true);
            c459220a.A02(jA0M, false);
        }
    }

    public static void A08(C459220a c459220a, int i) throws Throwable {
        RenderTreeNode renderTreeNodeA02;
        RenderTreeNode renderTreeNode;
        int iA00;
        C2HB c2hb = ((C459520d) c459220a.A02).A02;
        if (c2hb == null || i < 0 || (renderTreeNodeA02 = c2hb.A02(i)) == null || (renderTreeNode = renderTreeNodeA02.A06) == null || (iA00 = c2hb.A00(renderTreeNode.A07.A0M())) < 0 || c459220a.A00.A05.A0A(iA00) != null) {
            return;
        }
        A08(c459220a, iA00);
        A07(c459220a, iA00);
    }

    public static boolean A09(C2HB c2hb, C459520d c459520d) {
        C2HB c2hb2;
        if (c2hb == null || (c2hb2 = c459520d.A01) == null) {
            return false;
        }
        if (c459520d.A00 == c2hb.A07) {
            return true;
        }
        C20F c20f = c2hb2.A0A.A02.A0D;
        return c20f != null && c20f.A03.BXe();
    }

    @Override // p000X.C4BG
    public /* bridge */ /* synthetic */ Object A0A() {
        return new C459520d(this.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:266:0x003c A[Catch: all -> 0x044e, TryCatch #0 {all -> 0x044e, blocks: (B:260:0x0022, B:262:0x0026, B:264:0x0033, B:266:0x003c, B:268:0x0044, B:269:0x004c, B:271:0x0052, B:273:0x005e, B:274:0x0062, B:276:0x0068, B:278:0x006f, B:280:0x0073, B:281:0x0083, B:285:0x008d, B:286:0x00a4, B:288:0x00ab, B:291:0x00b7, B:292:0x00bf, B:294:0x00c5, B:313:0x0137, B:314:0x014a, B:316:0x0150, B:318:0x0164, B:320:0x016b, B:321:0x016d, B:323:0x0171, B:324:0x0173, B:325:0x0177, B:326:0x017b, B:328:0x0181, B:329:0x018b, B:330:0x0196, B:332:0x019c, B:334:0x01ae, B:295:0x00db, B:296:0x00e8, B:298:0x00ee, B:301:0x00fb, B:303:0x0109, B:304:0x010c, B:307:0x0113, B:308:0x011b, B:310:0x0121, B:312:0x012d, B:284:0x0089, B:335:0x01b4, B:337:0x01b8, B:338:0x01ca, B:340:0x01d0, B:342:0x01da, B:343:0x01eb, B:345:0x01f1, B:347:0x01fb, B:348:0x0204, B:350:0x020f, B:351:0x021c, B:353:0x0222, B:355:0x0232, B:357:0x023d, B:358:0x0254, B:360:0x0258, B:362:0x0260, B:364:0x0276, B:365:0x0281), top: B:440:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:428:0x041b  */
    @Override // p000X.C4BG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A0B(Rect rect, C459220a c459220a, Object obj) throws Throwable {
        C2HB c2hb;
        C123365rO c123365rO;
        int left;
        int iWidth;
        int top;
        int iHeight;
        C2HB c2hb2 = (C2HB) obj;
        C459520d c459520d = (C459520d) c459220a.A02;
        c459520d.A01 = c2hb2;
        int i = c2hb2.A07;
        if (i != c459520d.A00) {
            c459520d.A02 = null;
        }
        String str = this.A00;
        InterfaceC88734Bq interfaceC88734Bq = c2hb2.A0D;
        interfaceC88734Bq.ABK("MountState.updateTransitions");
        try {
            if (c459520d.A00 != i) {
                A06(c459220a);
                C20F c20f = c459520d.A01.A0A.A02.A0D;
                if (c20f != null && c20f.A03.BXe()) {
                    Map map = c459520d.A09;
                    if (!map.isEmpty()) {
                        Iterator itA0v = C18O.A0v(c2hb2.A09.A0P);
                        while (itA0v.hasNext()) {
                            C49892Hq c49892Hq = (C49892Hq) map.remove(itA0v.next());
                            if (c49892Hq != null) {
                                A03(c49892Hq, c459220a);
                            }
                        }
                    }
                    if (A09(c2hb2, c459520d)) {
                        A01(c2hb2, c459220a);
                        AbstractC51872Rq abstractC51872Rq = c459520d.A03;
                        if (abstractC51872Rq != null) {
                            C28751Gc c28751Gc = c459520d.A04;
                            if (c28751Gc == null) {
                                c28751Gc = new C28751Gc(new C123315rJ(c459220a), c459520d.A01.A0D, str);
                                c459520d.A04 = c28751Gc;
                            }
                            C2HB c2hb3 = c459520d.A02;
                            Map map2 = c2hb3 == null ? null : c2hb3.A09.A0P;
                            Map map3 = c2hb2.A09.A0P;
                            InterfaceC88734Bq interfaceC88734Bq2 = c28751Gc.A07;
                            interfaceC88734Bq2.ABK("TransitionManager.setupTransition");
                            Map map4 = c28751Gc.A02.A02;
                            Iterator it = map4.values().iterator();
                            while (it.hasNext()) {
                                ((C123365rO) it.next()).A05 = false;
                            }
                            if (map2 == null) {
                                for (Map.Entry entry : map3.entrySet()) {
                                    C28751Gc.A03(null, (C49892Hq) entry.getValue(), (C2GT) entry.getKey(), c28751Gc);
                                }
                            } else {
                                HashSet hashSet = new HashSet();
                                for (C2GT c2gt : map3.keySet()) {
                                    boolean z = c2gt.A00 == 3;
                                    C49892Hq c49892Hq2 = (C49892Hq) map3.get(c2gt);
                                    C49892Hq c49892Hq3 = (C49892Hq) map2.get(c2gt);
                                    if (c49892Hq2 != null) {
                                        hashSet.add(c2gt);
                                    } else if (z) {
                                    }
                                    C28751Gc.A03(c49892Hq3, c49892Hq2, c2gt, c28751Gc);
                                }
                                for (C2GT c2gt2 : map2.keySet()) {
                                    if (!hashSet.contains(c2gt2)) {
                                        C28751Gc.A03((C49892Hq) map2.get(c2gt2), null, c2gt2, c28751Gc);
                                    }
                                }
                            }
                            c28751Gc.A00 = C28751Gc.A00(abstractC51872Rq, c28751Gc);
                            HashSet hashSet2 = new HashSet();
                            for (C2GT c2gt3 : map4.keySet()) {
                                C123365rO c123365rO2 = (C123365rO) map4.get(c2gt3);
                                if (c123365rO2.A07.isEmpty()) {
                                    C28751Gc.A04(null, c123365rO2, c28751Gc);
                                    if (c123365rO2.A01 != null) {
                                        c123365rO2.A01 = null;
                                    }
                                    if (c123365rO2.A03 != null) {
                                        c123365rO2.A03 = null;
                                    }
                                    hashSet2.add(c2gt3);
                                }
                            }
                            Iterator it2 = hashSet2.iterator();
                            while (it2.hasNext()) {
                                C28751Gc.A07((C2GT) it2.next(), c28751Gc);
                            }
                            interfaceC88734Bq2.ART();
                            for (C2GT c2gt4 : map3.keySet()) {
                                if (c459520d.A04.A02.A02.containsKey(c2gt4)) {
                                    c459520d.A07.add(c2gt4);
                                }
                            }
                        }
                    }
                    C28751Gc c28751Gc2 = c459520d.A04;
                    if (c28751Gc2 != null) {
                        Iterator it3 = new ArrayList(c28751Gc2.A02.A02.values()).iterator();
                        while (it3.hasNext()) {
                            C123365rO c123365rO3 = (C123365rO) it3.next();
                            if (c123365rO3.A06) {
                                c123365rO3.A06 = false;
                                Iterator it4 = new ArrayList(c123365rO3.A07.values()).iterator();
                                while (it4.hasNext()) {
                                    AbstractC56261RzD abstractC56261RzD = ((C123375rP) it4.next()).A02;
                                    if (abstractC56261RzD != null) {
                                        abstractC56261RzD.A08();
                                        C123335rL.A00(c28751Gc2.A04, abstractC56261RzD);
                                    }
                                }
                            }
                        }
                    }
                    c459220a.A00();
                    HashSet hashSet3 = c459520d.A07;
                    if (!hashSet3.isEmpty()) {
                        C2I8 c2i8 = c2hb2.A09;
                        for (Map.Entry entry2 : c2i8.A0P.entrySet()) {
                            if (hashSet3.contains(entry2.getKey())) {
                                C49892Hq c49892Hq4 = (C49892Hq) entry2.getValue();
                                short s = c49892Hq4.A00;
                                for (int i2 = 0; i2 < s; i2++) {
                                    A02(c2hb2, c459220a, c2hb2.A00(((C2I1) c49892Hq4.A01[c49892Hq4.A01(i2)]).A01), true);
                                }
                            }
                        }
                        if (c459520d.A06 != null) {
                            int size = c2i8.A0H.size();
                            for (int i3 = 0; i3 < size; i3++) {
                                RenderTreeNode renderTreeNodeA02 = c2hb2.A02(i3);
                                if (c459220a.A03.contains(Long.valueOf(renderTreeNodeA02.A07.A0M()))) {
                                    c2i8.A05.A06(renderTreeNodeA02.A07.A0M());
                                }
                            }
                        }
                    }
                }
            }
            interfaceC88734Bq.ART();
            C42131sw c42131sw = c459220a.A00.A05;
            C2IB c2ib = c42131sw.A02;
            int length = c2ib != null ? c2ib.A05.length : 0;
            C2HB c2hb4 = c459520d.A02;
            if (c2hb4 == null || length == 0) {
                return;
            }
            int i4 = 1;
            while (i4 < length) {
                if (A09(c2hb2, c459520d) && c459520d.A03 != null && c459520d.A04 != null && (c2hb = c459520d.A02) != null) {
                    C2GT c2gt5 = ((C2I1) c2hb.A09.A05.A06(c2hb.A02(i4).A07.A0M())).A04;
                    if (c2gt5 != null && (c123365rO = (C123365rO) c459520d.A04.A02.A02.get(c2gt5)) != null && c123365rO.A00 == 2 && c123365rO.A04) {
                        A08(c459220a, i4);
                        int iA00 = A00(c2hb4, i4);
                        for (int i5 = i4; i5 <= iA00; i5++) {
                            A07(c459220a, i5);
                            AbstractC89014Dc abstractC89014Dc = c42131sw.A0A(i5).A01.A07;
                            c459520d.A0A.put(abstractC89014Dc, c2hb4.A09.A05.A06(abstractC89014Dc.A0M()));
                        }
                        C50372Jt c50372JtA0A = c42131sw.A0A(i4);
                        if (c50372JtA0A == null) {
                            throw C18O.A0V("The root of the disappearing subtree should not be null, acquireMountReference on this index should be called before this. Index: ", i4);
                        }
                        int iMax = Math.max(c2hb4.A02(0) == null ? 0 : c2hb4.A02(0).A00(), c2hb2.A02(0) == null ? 0 : c2hb2.A02(0).A00());
                        AbstractC65272xU abstractC65272xU = c42131sw.A06;
                        AbstractC65272xU abstractC65272xU2 = c50372JtA0A.A00;
                        if (abstractC65272xU2 == null) {
                            throw C18O.A0V("Disappearing item host should never be null. Index: ", iMax);
                        }
                        if (abstractC65272xU != abstractC65272xU2) {
                            Object obj2 = c50372JtA0A.A04;
                            int x = 0;
                            int y = 0;
                            for (View view = abstractC65272xU2; view != abstractC65272xU; view = (View) view.getParent()) {
                                x = (int) (x + view.getX());
                                y = (int) (y + view.getY());
                            }
                            if (obj2 instanceof View) {
                                View view2 = (View) obj2;
                                left = x + view2.getLeft();
                                top = y + view2.getTop();
                                iWidth = view2.getWidth() + left;
                                iHeight = view2.getHeight();
                            } else {
                                Rect bounds = ((Drawable) obj2).getBounds();
                                left = x + bounds.left;
                                iWidth = bounds.width() + left;
                                top = y + bounds.top;
                                iHeight = bounds.height();
                            }
                            int i6 = iHeight + top;
                            if (AbstractC28661Fr.A04) {
                                ((View) obj2).dispatchStartTemporaryDetach();
                            }
                            abstractC65272xU2.A0W(c50372JtA0A);
                            AbstractC50412Jx.A00(null, interfaceC88734Bq, obj2, left, top, iWidth, i6, false);
                            abstractC65272xU.A0X(c50372JtA0A, iMax);
                            if (AbstractC28661Fr.A04) {
                                ((View) obj2).dispatchFinishTemporaryDetach();
                            }
                        }
                        C2I1 c2i1 = (C2I1) c459520d.A02.A09.A05.A06(c50372JtA0A.A01.A07.A0M());
                        C2GT c2gt6 = c2i1.A04;
                        Map map5 = c459520d.A09;
                        C49892Hq c49892Hq5 = (C49892Hq) map5.get(c2gt6);
                        if (c49892Hq5 == null) {
                            c49892Hq5 = new C49892Hq();
                            map5.put(c2gt6, c49892Hq5);
                        }
                        int i7 = c2i1.A00;
                        Object[] objArr = c49892Hq5.A01;
                        if (objArr[i7] != null) {
                            C1HA c1ha = C1HA.A03;
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Disappearing pair already exists for, component: ");
                            String simpleName = c459520d.A02.A0A.A01.getSimpleName();
                            C24750yX.A0C(simpleName);
                            sbA0k.append(simpleName);
                            sbA0k.append(", transition_id: ");
                            sbA0k.append(c2gt6);
                            sbA0k.append(", type: ");
                            sbA0k.append(i7);
                            String string = sbA0k.toString();
                            C24750yX.A0G(string, 2);
                            C28901Gt.A01(c1ha, "OutputUnitsAffinityGroup:mapDissapearingItemsWithTransitionId", string, null);
                            if (objArr[i7] != null) {
                                objArr[i7] = c50372JtA0A;
                            } else {
                                c49892Hq5.A03(i7, c50372JtA0A);
                            }
                            c42131sw.A0H(c50372JtA0A.A01.A07.A0M());
                            i4 = iA00 + 1;
                        }
                    }
                }
                i4++;
            }
        } catch (Throwable th) {
            interfaceC88734Bq.ART();
            throw th;
        }
    }

    @Override // p000X.C4BG
    public void A0C(C459220a c459220a) {
        C459520d c459520d = (C459520d) c459220a.A02;
        if (c459520d.A04 != null) {
            InterfaceC88734Bq interfaceC88734Bq = c459520d.A01.A0D;
            interfaceC88734Bq.ABK("updateAnimatingMountContent");
            LinkedHashMap linkedHashMap = new LinkedHashMap(c459520d.A07.size());
            C42131sw c42131sw = c459220a.A00.A05;
            C2IB c2ib = c42131sw.A02;
            if (c2ib != null) {
                int length = c2ib.A05.length;
                for (int i = 0; i < length; i++) {
                    C50372Jt c50372JtA0A = c42131sw.A0A(i);
                    if (c50372JtA0A != null) {
                        C2HB c2hb = c459520d.A01;
                        C2I1 c2i1 = (C2I1) c2hb.A09.A05.A06(c50372JtA0A.A01.A07.A0M());
                        C2GT c2gt = c2i1.A04;
                        if (c2gt != null) {
                            int i2 = c2i1.A00;
                            C49892Hq c49892Hq = (C49892Hq) linkedHashMap.get(c2gt);
                            if (c49892Hq == null) {
                                c49892Hq = new C49892Hq();
                                linkedHashMap.put(c2gt, c49892Hq);
                            }
                            Object obj = c50372JtA0A.A04;
                            Object[] objArr = c49892Hq.A01;
                            if (objArr[i2] != null) {
                                objArr[i2] = obj;
                            } else {
                                c49892Hq.A03(i2, obj);
                            }
                        }
                    }
                }
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                C28751Gc c28751Gc = c459520d.A04;
                Object key = entry.getKey();
                C49892Hq c49892Hq2 = (C49892Hq) entry.getValue();
                C123365rO c123365rO = (C123365rO) c28751Gc.A02.A02.get(key);
                if (c123365rO != null) {
                    C28751Gc.A04(c49892Hq2, c123365rO, c28751Gc);
                }
            }
            for (Map.Entry entry2 : c459520d.A09.entrySet()) {
                C49892Hq c49892Hq3 = (C49892Hq) entry2.getValue();
                C49892Hq c49892Hq4 = new C49892Hq();
                short s = c49892Hq3.A00;
                for (int i3 = 0; i3 < s; i3++) {
                    c49892Hq4.A03(c49892Hq3.A01(i3), ((C50372Jt) c49892Hq3.A01[c49892Hq3.A01(i3)]).A04);
                }
                C28751Gc c28751Gc2 = c459520d.A04;
                C123365rO c123365rO2 = (C123365rO) c28751Gc2.A02.A02.get(entry2.getKey());
                if (c123365rO2 != null) {
                    C28751Gc.A04(c49892Hq4, c123365rO2, c28751Gc2);
                }
            }
            interfaceC88734Bq.ART();
        }
        if (A09(c459520d.A01, c459520d) && c459520d.A03 != null) {
            final C28751Gc c28751Gc3 = c459520d.A04;
            InterfaceC88734Bq interfaceC88734Bq2 = c28751Gc3.A07;
            interfaceC88734Bq2.ABK("runTransitions");
            C123385rQ c123385rQ = null;
            try {
                Map map = c28751Gc3.A0B;
                for (final C123385rQ c123385rQ2 : map.keySet()) {
                    try {
                        float fFloatValue = ((Float) map.get(c123385rQ2)).floatValue();
                        C49892Hq c49892Hq5 = ((C123365rO) c28751Gc3.A02.A02.get(c123385rQ2.A00)).A02;
                        if (c49892Hq5 != null) {
                            AnonymousClass488 anonymousClass488 = c123385rQ2.A01;
                            short s2 = c49892Hq5.A00;
                            for (int i4 = 0; i4 < s2; i4++) {
                                anonymousClass488.Cvl(c49892Hq5.A01[c49892Hq5.A01(i4)], fFloatValue);
                            }
                        }
                        c123385rQ = c123385rQ2;
                    } catch (Exception e) {
                        e = e;
                        throw new RuntimeException(c123385rQ2, e) { // from class: X.3bM
                            public C123385rQ lastPropHandle;

                            {
                                super(e);
                                this.lastPropHandle = c123385rQ2;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:9:0x0074  */
                            @Override // java.lang.Throwable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public String getMessage() {
                                boolean z;
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("Inconsistent initial state restoration:\n");
                                sbA0k.append("- mAnimationStates (");
                                sbA0k.append(this.this$0.A02.A02.keySet().size());
                                sbA0k.append("):\n");
                                sbA0k.append("   - ids: ");
                                sbA0k.append(this.this$0.A02.A02.keySet());
                                sbA0k.append("\n- mInitialStatesToRestore (");
                                sbA0k.append(this.this$0.A0B.size());
                                sbA0k.append("):\n");
                                Iterator itA0v = C18O.A0v(this.this$0.A0B);
                                while (itA0v.hasNext()) {
                                    C123385rQ c123385rQ3 = (C123385rQ) itA0v.next();
                                    Object obj2 = this.this$0.A0B.get(c123385rQ3);
                                    C2GT c2gt2 = c123385rQ3.A00;
                                    C123385rQ c123385rQ4 = this.lastPropHandle;
                                    if (c123385rQ4 != null) {
                                        z = c123385rQ4.A00.equals(c2gt2);
                                    }
                                    String name = c123385rQ3.A01.getName();
                                    sbA0k.append("   - propertyHandle[transitionId=");
                                    sbA0k.append(c2gt2);
                                    sbA0k.append(", property=");
                                    sbA0k.append(name);
                                    sbA0k.append("]");
                                    sbA0k.append(z ? "[crashing] " : " ");
                                    sbA0k.append(obj2);
                                    sbA0k.append("\n");
                                }
                                return sbA0k.toString();
                            }
                        };
                    }
                }
                map.clear();
                AbstractC56261RzD abstractC56261RzD = c28751Gc3.A00;
                if (abstractC56261RzD != null) {
                    abstractC56261RzD.A01.add(c28751Gc3.A03);
                    c28751Gc3.A00.A09(c28751Gc3.A05);
                    c28751Gc3.A00 = null;
                }
                interfaceC88734Bq2.ART();
            } catch (Exception e2) {
                e = e2;
                c123385rQ2 = c123385rQ;
            }
        }
        C20F c20f = c459520d.A01.A0A.A02.A0D;
        if (c20f != null) {
            c20f.A03.Cz5(false);
        }
        C2HB c2hb2 = c459520d.A01;
        c459520d.A02 = c2hb2;
        c459520d.A05 = false;
        c459520d.A00 = c2hb2.A07;
    }

    @Override // p000X.C4BG
    public void A0D(C459220a c459220a) {
        c459220a.A00();
    }

    @Override // p000X.C4BG
    public void A0E(C459220a c459220a) throws Throwable {
        A06(c459220a);
        c459220a.A00();
        ((C459520d) c459220a.A02).A00 = -1;
    }

    @Override // p000X.InterfaceC875745u
    public void ABC(RenderTreeNode renderTreeNode, C459220a c459220a) {
    }

    @Override // p000X.InterfaceC875745u
    public void Brm(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC875745u
    public void Bs8(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
        C2HB c2hb = ((C459520d) c459220a.A02).A01;
        if (c2hb == null || !c2hb.A0A.A02.A03.A01.A0O) {
            return;
        }
        long jA0M = abstractC89014Dc.A0M();
        Set set = c459220a.A03;
        Long lValueOf = Long.valueOf(jA0M);
        if (set.contains(lValueOf) && c2hb.A09.A0Q.contains(lValueOf)) {
            C2IO.A02(null);
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.push(obj);
            while (!arrayDeque.isEmpty()) {
                View view = (View) arrayDeque.pop();
                if (view instanceof InterfaceC75933eC) {
                    ((InterfaceC75933eC) view).Bmr(new Rect(0, 0, view.getWidth(), view.getHeight()), false);
                } else if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    while (true) {
                        childCount--;
                        if (childCount >= 0) {
                            arrayDeque.push(viewGroup.getChildAt(childCount));
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC875745u
    public void CFz(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
    }

    @Override // p000X.InterfaceC875745u
    public void Cbx(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
    }

    @Override // p000X.InterfaceC875745u
    public void Cc4(AbstractC89014Dc abstractC89014Dc, C459220a c459220a, Object obj) {
    }

    @Override // p000X.InterfaceC875745u
    public boolean D97() {
        return false;
    }
}
