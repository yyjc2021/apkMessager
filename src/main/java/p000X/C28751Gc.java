package p000X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1Gc */
/* loaded from: classes2.dex */
public final class C28751Gc {
    public static boolean A0D;
    public AbstractC56261RzD A00;
    public final C123315rJ A06;
    public final InterfaceC88734Bq A07;
    public final String A08;
    public final Map A0A = new HashMap();
    public final C123325rK A02 = new C123325rK();
    public final C0AF A01 = new C0AF();
    public final Map A0B = new HashMap();
    public final ArrayList A09 = new ArrayList();
    public final C123335rL A04 = new C123335rL(this);
    public final C123345rM A03 = new UAp() { // from class: X.5rM
        public C123345rM() {
        }

        @Override // p000X.UAp
        public void BtG(AbstractC56261RzD abstractC56261RzD) {
            this.A00.A09.remove(abstractC56261RzD);
        }

        @Override // p000X.UAp
        public void C5k(AbstractC56261RzD abstractC56261RzD) {
            this.A00.A09.remove(abstractC56261RzD);
        }

        @Override // p000X.UAp
        public void CRa(AbstractC56261RzD abstractC56261RzD) {
        }

        @Override // p000X.UAp
        public void Cet(AbstractC56261RzD abstractC56261RzD) {
            this.A00.A09.add(abstractC56261RzD);
        }

        @Override // p000X.UAp
        public boolean D8t(AbstractC56261RzD abstractC56261RzD) {
            return true;
        }
    };
    public final C123355rN A05 = new InterfaceC163547kd() { // from class: X.5rN
        public C123355rN() {
        }

        @Override // p000X.InterfaceC163547kd
        public C123475rZ AZ7(C123385rQ c123385rQ) {
            return ((C123375rP) ((C123365rO) this.A00.A02.A02.get(c123385rQ.A00)).A07.get(c123385rQ.A01)).A01;
        }

        @Override // p000X.InterfaceC163547kd
        public float Ahz(C123385rQ c123385rQ) {
            AnonymousClass488 anonymousClass488 = c123385rQ.A01;
            C123365rO c123365rO = (C123365rO) this.A00.A02.A02.get(c123385rQ.A00);
            C123375rP c123375rP = (C123375rP) c123365rO.A07.get(anonymousClass488);
            if (c123375rP != null) {
                return ((AbstractC64232va) c123375rP.A01).A00;
            }
            C49892Hq c49892Hq = c123365rO.A00 == 0 ? c123365rO.A03 : c123365rO.A01;
            if (c49892Hq != null) {
                return anonymousClass488.AVu((C2I1) c49892Hq.A02());
            }
            throw AnonymousClass001.A0T("Both LayoutOutputs were null!");
        }
    };
    public final Map A0C = new LinkedHashMap();

    public C28751Gc(C123315rJ c123315rJ, InterfaceC88734Bq interfaceC88734Bq, String str) {
        this.A06 = c123315rJ;
        this.A08 = str;
        this.A07 = interfaceC88734Bq;
    }

    public static AbstractC56261RzD A00(AbstractC51872Rq abstractC51872Rq, C28751Gc c28751Gc) {
        Object obj;
        Map map;
        C2GT c2gt;
        if (!(abstractC51872Rq instanceof C2S3)) {
            if (!(abstractC51872Rq instanceof C2S4)) {
                throw AnonymousClass001.A0T(AnonymousClass001.A0Z(abstractC51872Rq, "Unhandled Transition type: ", AnonymousClass001.A0k()));
            }
            C2S4 c2s4 = (C2S4) abstractC51872Rq;
            ArrayList arrayList = c2s4.A00;
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                AbstractC56261RzD abstractC56261RzDA00 = A00((AbstractC51872Rq) arrayList.get(i), c28751Gc);
                if (abstractC56261RzDA00 != null) {
                    arrayList2.add(abstractC56261RzDA00);
                }
            }
            if (arrayList2.isEmpty()) {
                return null;
            }
            return c2s4.A04(arrayList2);
        }
        C2S3 c2s3 = (C2S3) abstractC51872Rq;
        C2S5 c2s5 = c2s3.A02;
        ArrayList arrayList3 = new ArrayList();
        C51942Rx c51942Rx = c2s5.A00;
        switch (c51942Rx.A00.intValue()) {
            case 1:
                obj = c51942Rx.A01;
                map = (Map) c28751Gc.A02.A03.get(c2s3.A01);
                C2GT c2gt2 = map == null ? null : (C2GT) map.get(obj);
                c28751Gc.A06(c2s3, c2gt2, arrayList3);
                break;
            case 2:
                String[] strArr = (String[]) c51942Rx.A01;
                String str = c2s3.A01;
                for (String str2 : strArr) {
                    Map map2 = (Map) c28751Gc.A02.A03.get(str);
                    if (map2 != null && (c2gt = (C2GT) map2.get(str2)) != null) {
                        c28751Gc.A06(c2s3, c2gt, arrayList3);
                    }
                }
                break;
            case 3:
                obj = c51942Rx.A01;
                map = c28751Gc.A02.A01;
                c28751Gc.A06(c2s3, c2gt2, arrayList3);
                break;
            case 4:
                for (String str3 : (String[]) c51942Rx.A01) {
                    C2GT c2gt3 = (C2GT) c28751Gc.A02.A01.get(str3);
                    if (c2gt3 != null) {
                        c28751Gc.A06(c2s3, c2gt3, arrayList3);
                    }
                }
                break;
            default:
                Map map3 = c28751Gc.A02.A02;
                for (C2GT c2gt4 : map3.keySet()) {
                    if (((C123365rO) map3.get(c2gt4)).A05) {
                        c28751Gc.A06(c2s3, c2gt4, arrayList3);
                    }
                }
                break;
        }
        if (arrayList3.isEmpty()) {
            return null;
        }
        return arrayList3.size() == 1 ? (AbstractC56261RzD) arrayList3.get(0) : new C123485ra(arrayList3, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C79Q A01(C2S3 c2s3, C2GT c2gt, AnonymousClass488 anonymousClass488) {
        Float f;
        C123365rO c123365rO = (C123365rO) this.A02.A02.get(c2gt);
        C79Q c79qAJY = null;
        if (c123365rO != null && (c123365rO.A01 != null || c123365rO.A03 != null)) {
            InterfaceC89614Fy interfaceC89614Fy = c2s3.A05;
            boolean z = interfaceC89614Fy != null;
            if (!z) {
                boolean z2 = c123365rO.A04;
                c123365rO.A04 = z2;
                int i = c123365rO.A00;
                if ((i != -1 && i == 0 && c2s3.A04 == null) || (i == 2 && !z)) {
                    c123365rO.A06 = true;
                    return null;
                }
                Map map = c123365rO.A07;
                C123375rP c123375rP = (C123375rP) map.get(anonymousClass488);
                C123385rQ c123385rQ = new C123385rQ(c2gt, anonymousClass488);
                float fAVu = c123375rP != null ? ((AbstractC64232va) c123375rP.A01).A00 : c123365rO.A00 != 0 ? anonymousClass488.AVu((C2I1) c123365rO.A01.A02()) : c2s3.A04.CsE(c123385rQ, this.A05);
                float fAVu2 = c123365rO.A00 != 2 ? anonymousClass488.AVu((C2I1) c123365rO.A03.A02()) : interfaceC89614Fy.CsE(c123385rQ, this.A05);
                if (((c123375rP == null || (f = c123375rP.A04) == null) ? (fAVu > fAVu2 ? 1 : (fAVu == fAVu2 ? 0 : -1)) : (fAVu2 > f.floatValue() ? 1 : (fAVu2 == f.floatValue() ? 0 : -1))) != 0) {
                    c79qAJY = c2s3.A03.AJY(new C123395rR(c123385rQ, fAVu2));
                    c79qAJY.A01.add(this.A04);
                    ((AbstractC56261RzD) c79qAJY).A00 = c2s3.A00;
                    if (c123375rP == null) {
                        c123375rP = new C123375rP();
                        c123375rP.A01 = new C123475rZ(c123365rO.A02, anonymousClass488);
                        map.put(anonymousClass488, c123375rP);
                    }
                    C123475rZ c123475rZ = c123375rP.A01;
                    ((AbstractC64232va) c123475rZ).A00 = fAVu;
                    C123475rZ.A01(c123475rZ, fAVu);
                    c123375rP.A00++;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(c123385rQ);
                    this.A0A.put(c79qAJY, arrayList);
                    this.A0B.put(c123385rQ, Float.valueOf(fAVu));
                    if (!TextUtils.isEmpty(null)) {
                        this.A01.A08(c79qAJY.hashCode(), null);
                        return c79qAJY;
                    }
                }
            }
        }
        return c79qAJY;
    }

    private void A02(View view, boolean z) {
        ViewGroup viewGroup;
        boolean zBooleanValue;
        if (view instanceof AbstractC65272xU) {
            Map map = this.A0C;
            boolean zContainsKey = map.containsKey(view);
            if (!z) {
                if (!zContainsKey) {
                    ViewGroup viewGroup2 = (ViewGroup) view;
                    map.put(viewGroup2, Boolean.valueOf(viewGroup2.getClipChildren()));
                }
                viewGroup = (ViewGroup) view;
                zBooleanValue = false;
            } else if (zContainsKey) {
                viewGroup = (ViewGroup) view;
                zBooleanValue = ((Boolean) map.remove(view)).booleanValue();
            }
            viewGroup.setClipChildren(zBooleanValue);
        }
        Object parent = view.getParent();
        if (parent instanceof AbstractC65272xU) {
            A02((View) parent, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C49892Hq c49892Hq, C49892Hq c49892Hq2, C2GT c2gt, C28751Gc c28751Gc) {
        Map linkedHashMap;
        C123325rK c123325rK = c28751Gc.A02;
        Map map = c123325rK.A02;
        C123365rO c123365rO = (C123365rO) map.get(c2gt);
        if (c123365rO == null) {
            c123365rO = new C123365rO();
            if (map.put(c2gt, c123365rO) == null) {
                int i = c2gt.A00;
                if (i == 1) {
                    linkedHashMap = c123325rK.A01;
                } else if (i == 2) {
                    String str = c2gt.A01;
                    Map map2 = c123325rK.A03;
                    linkedHashMap = (Map) map2.get(str);
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                        map2.put(str, linkedHashMap);
                    }
                } else {
                    if (i != 3) {
                        throw new RuntimeException(AbstractC10760Rg.A0V("Unknown TransitionId type ", i));
                    }
                    linkedHashMap = c123325rK.A00;
                }
                linkedHashMap.put(c2gt.A02, c2gt);
            }
        }
        if (c49892Hq == null && c49892Hq2 == null) {
            throw AnonymousClass001.A0T("Both current and next LayoutOutput groups were null!");
        }
        if (c49892Hq == null) {
            int i2 = c49892Hq2 != null ? 0 : 2;
            c123365rO.A00 = i2;
            c123365rO.A01 = c49892Hq;
            c123365rO.A03 = c49892Hq2;
            C2I1 c2i1 = c49892Hq2 != null ? (C2I1) c49892Hq2.A02() : null;
            Map map3 = c123365rO.A07;
            for (AnonymousClass488 anonymousClass488 : map3.keySet()) {
                C123375rP c123375rP = (C123375rP) map3.get(anonymousClass488);
                if (c2i1 == null) {
                    c123375rP.A03 = null;
                } else {
                    c123375rP.A03 = Float.valueOf(anonymousClass488.AVu(c2i1));
                }
            }
            c123365rO.A05 = true;
        }
        if (c49892Hq2 != null) {
            c123365rO.A00 = 1;
            c123365rO.A01 = c49892Hq;
            c123365rO.A03 = c49892Hq2;
            if (c49892Hq2 != null) {
            }
            Map map32 = c123365rO.A07;
            while (r2.hasNext()) {
            }
            c123365rO.A05 = true;
        }
        int i3 = c123365rO.A00;
        if ((i3 == 0 || i3 == 1) && !c123365rO.A04) {
            c123365rO.A06 = true;
        }
        c123365rO.A00 = i2;
        c123365rO.A01 = c49892Hq;
        c123365rO.A03 = c49892Hq2;
        if (c49892Hq2 != null) {
        }
        Map map322 = c123365rO.A07;
        while (r2.hasNext()) {
        }
        c123365rO.A05 = true;
    }

    public static void A04(C49892Hq c49892Hq, C123365rO c123365rO, C28751Gc c28751Gc) {
        C49892Hq c49892Hq2 = c123365rO.A02;
        if (c49892Hq2 == null) {
            if (c49892Hq == null) {
                return;
            }
        } else if (c49892Hq2.equals(c49892Hq)) {
            return;
        }
        Map map = c123365rO.A07;
        if (c49892Hq2 != null) {
            for (AnonymousClass488 anonymousClass488 : map.keySet()) {
                C49892Hq c49892Hq3 = c123365rO.A02;
                short s = c49892Hq3.A00;
                for (int i = 0; i < s; i++) {
                    anonymousClass488.Crq(c49892Hq3.A01[c49892Hq3.A01(i)]);
                }
            }
            A05(c123365rO.A02, c28751Gc, true);
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            C123475rZ c123475rZ = ((C123375rP) it.next()).A01;
            C123475rZ.A00(c49892Hq, c123475rZ);
            C123475rZ.A01(c123475rZ, ((AbstractC64232va) c123475rZ).A00);
        }
        if (c49892Hq != null) {
            A05(c49892Hq, c28751Gc, false);
        }
        c123365rO.A02 = c49892Hq;
    }

    public static void A05(C49892Hq c49892Hq, C28751Gc c28751Gc, boolean z) {
        Object obj = c49892Hq.A01[3];
        if (obj instanceof View) {
            c28751Gc.A02((View) obj, z);
        }
    }

    private void A06(C2S3 c2s3, C2GT c2gt, ArrayList arrayList) {
        C51952Ry c51952Ry = c2s3.A02.A01;
        int iIntValue = c51952Ry.A00.intValue();
        int i = 0;
        if (iIntValue != 2) {
            if (iIntValue != 0) {
                C79Q c79qA01 = A01(c2s3, c2gt, (AnonymousClass488) c51952Ry.A01);
                if (c79qA01 != null) {
                    arrayList.add(c79qA01);
                    return;
                }
                return;
            }
            AnonymousClass488[] anonymousClass488Arr = (AnonymousClass488[]) c51952Ry.A01;
            while (i < anonymousClass488Arr.length) {
                C79Q c79qA012 = A01(c2s3, c2gt, anonymousClass488Arr[i]);
                if (c79qA012 != null) {
                    arrayList.add(c79qA012);
                }
                i++;
            }
            return;
        }
        while (true) {
            AnonymousClass488[] anonymousClass488Arr2 = C2IU.A09;
            if (i >= 4) {
                return;
            }
            C79Q c79qA013 = A01(c2s3, c2gt, anonymousClass488Arr2[i]);
            if (c79qA013 != null) {
                arrayList.add(c79qA013);
            }
            i++;
        }
    }

    public static void A07(C2GT c2gt, C28751Gc c28751Gc) {
        Map map;
        C123325rK c123325rK = c28751Gc.A02;
        Map map2 = c123325rK.A02;
        map2.get(c2gt);
        if (map2.remove(c2gt) != null) {
            int i = c2gt.A00;
            if (i == 1) {
                map = c123325rK.A01;
            } else {
                if (i == 2) {
                    String str = c2gt.A01;
                    Map map3 = c123325rK.A03;
                    Map map4 = (Map) map3.get(str);
                    map4.remove(c2gt.A02);
                    if (map4.isEmpty()) {
                        map3.remove(str);
                        return;
                    }
                    return;
                }
                if (i != 3) {
                    return;
                } else {
                    map = c123325rK.A00;
                }
            }
            map.remove(c2gt.A02);
        }
    }
}
