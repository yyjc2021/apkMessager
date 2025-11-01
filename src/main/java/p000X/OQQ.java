package p000X;

import fxcache.model.FxCalAccountInternalOnlyDONOTUSE;
import fxcache.model.FxCalAccountLinkageInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import libraries.fxcache.model.switcher.FxCalAccountLinkageInfoForSwitcher;
import libraries.fxcache.model.switcher.FxCalAccountWithSwitcherInfo;
import libraries.fxcache.model.switcher.SwitcherCategorizedNotifMap;

/* loaded from: classes9.dex */
public final class OQQ extends C0RQ implements Function2 {
    public static final OQQ A00 = new OQQ();

    public OQQ() {
        super(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0117 A[PHI: r0
      0x0117: PHI (r0v25 java.lang.String) = (r0v22 java.lang.String), (r0v26 java.lang.String) binds: [B:39:0x0115, B:37:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011b A[PHI: r0
      0x011b: PHI (r0v24 java.lang.String) = (r0v22 java.lang.String), (r0v25 java.lang.String) binds: [B:39:0x0115, B:41:0x0119] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x018d A[PHI: r1
      0x018d: PHI (r1v13 java.lang.String) = (r1v8 java.lang.String), (r1v14 java.lang.String) binds: [B:55:0x018b, B:53:0x0188] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0191 A[PHI: r1
      0x0191: PHI (r1v12 java.lang.String) = (r1v8 java.lang.String), (r1v13 java.lang.String) binds: [B:55:0x018b, B:57:0x018f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0194 A[PHI: r0 r1
      0x0194: PHI (r0v17 java.lang.String) = (r0v20 java.lang.String), (r0v21 java.lang.String) binds: [B:59:0x0192, B:57:0x018f] A[DONT_GENERATE, DONT_INLINE]
      0x0194: PHI (r1v9 java.lang.String) = (r1v12 java.lang.String), (r1v13 java.lang.String) binds: [B:59:0x0192, B:57:0x018f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x019a A[PHI: r0 r1
      0x019a: PHI (r0v19 java.lang.String) = (r0v17 java.lang.String), (r0v20 java.lang.String) binds: [B:61:0x0198, B:59:0x0192] A[DONT_GENERATE, DONT_INLINE]
      0x019a: PHI (r1v11 java.lang.String) = (r1v9 java.lang.String), (r1v12 java.lang.String) binds: [B:61:0x0198, B:59:0x0192] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        SwitcherCategorizedNotifMap switcherCategorizedNotifMap;
        FxCalAccountWithSwitcherInfo fxCalAccountWithSwitcherInfo;
        int i4;
        int i5;
        SwitcherCategorizedNotifMap switcherCategorizedNotifMap2;
        List list = (List) obj;
        List list2 = (List) obj2;
        boolean zA0Q = C24750yX.A0Q(0, list, list2);
        Object obj3 = list.get(0);
        String strA00 = AbstractC36434HSp.A00(374);
        C24750yX.A0K(obj3, strA00);
        Set set = (Set) obj3;
        Object obj4 = list.get(zA0Q ? 1 : 0);
        C24750yX.A0K(obj4, strA00);
        Iterable iterable = (Iterable) obj4;
        Object obj5 = list2.get(0);
        C24750yX.A0K(obj5, AbstractC36434HSp.A00(370));
        FxCalAccountLinkageInfo fxCalAccountLinkageInfo = (FxCalAccountLinkageInfo) obj5;
        Object obj6 = list2.get(zA0Q ? 1 : 0);
        C24750yX.A0K(obj6, AbstractC36434HSp.A00(376));
        List list3 = ((FxCalAccountLinkageInfoForSwitcher) obj6).A01;
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list3));
        Iterator it = list3.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str2 = ((FxCalAccountWithSwitcherInfo) next).A08;
            if (str2 != null) {
                str = str2;
            }
            linkedHashMapA0s.put(str, next);
        }
        List list4 = fxCalAccountLinkageInfo.A01;
        ArrayList<FxCalAccountInternalOnlyDONOTUSE> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj7 : list4) {
            FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE = (FxCalAccountInternalOnlyDONOTUSE) obj7;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it2 = set.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (AbstractC18140lj.A0c(AnonymousClass001.A0h(it2), fxCalAccountInternalOnlyDONOTUSE.A01, zA0Q) && !AbstractC12100Xa.A15(iterable, fxCalAccountInternalOnlyDONOTUSE.A02)) {
                        arrayListA0t.add(obj7);
                        break;
                    }
                }
            }
        }
        ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
        for (FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE2 : arrayListA0t) {
            FxCalAccountWithSwitcherInfo fxCalAccountWithSwitcherInfo2 = (FxCalAccountWithSwitcherInfo) linkedHashMapA0s.get(fxCalAccountInternalOnlyDONOTUSE2.A04);
            String str3 = fxCalAccountInternalOnlyDONOTUSE2.A01;
            C24750yX.A0G(str3, 0);
            String str4 = null;
            if (((Map) EnumC39890IwZ.A00.getValue()).get(AbstractC93754aD.A0t(str3)) == EnumC39890IwZ.A05) {
                String str5 = fxCalAccountInternalOnlyDONOTUSE2.A03;
                String str6 = fxCalAccountInternalOnlyDONOTUSE2.A06;
                String str7 = fxCalAccountInternalOnlyDONOTUSE2.A04;
                if (fxCalAccountWithSwitcherInfo2 != null) {
                    i4 = fxCalAccountWithSwitcherInfo2.A02;
                    str4 = fxCalAccountWithSwitcherInfo2.A0A;
                    i5 = fxCalAccountWithSwitcherInfo2.A03;
                    switcherCategorizedNotifMap2 = fxCalAccountWithSwitcherInfo2.A0E;
                    if (switcherCategorizedNotifMap2 == null) {
                    }
                    if (fxCalAccountWithSwitcherInfo2 != null || (str = fxCalAccountWithSwitcherInfo2.A0B) == null) {
                        String str8 = "";
                        if (fxCalAccountWithSwitcherInfo2 == null) {
                            String str9 = fxCalAccountWithSwitcherInfo2.A06;
                            if (str9 == null) {
                                str9 = "";
                            }
                            fxCalAccountWithSwitcherInfo = new FxCalAccountWithSwitcherInfo("THREADS", str5, str4, str6, str7, "", "", str8, str9, switcherCategorizedNotifMap2, i5, i5, i4, 0, 0, false, false, false);
                        }
                    }
                } else {
                    i4 = 0;
                    i5 = 0;
                }
                switcherCategorizedNotifMap2 = new SwitcherCategorizedNotifMap(0, 0, 0, 0, 0, 0, 0, 0, 0);
                if (fxCalAccountWithSwitcherInfo2 != null) {
                    String str82 = "";
                    if (fxCalAccountWithSwitcherInfo2 == null) {
                    }
                }
            } else {
                String str10 = fxCalAccountInternalOnlyDONOTUSE2.A01;
                String str11 = fxCalAccountInternalOnlyDONOTUSE2.A03;
                String str12 = fxCalAccountInternalOnlyDONOTUSE2.A05;
                String str13 = fxCalAccountInternalOnlyDONOTUSE2.A06;
                String str14 = fxCalAccountInternalOnlyDONOTUSE2.A04;
                if (fxCalAccountWithSwitcherInfo2 != null) {
                    i = fxCalAccountWithSwitcherInfo2.A00;
                    i2 = fxCalAccountWithSwitcherInfo2.A04;
                    i3 = fxCalAccountWithSwitcherInfo2.A02;
                    str4 = fxCalAccountWithSwitcherInfo2.A0C;
                    switcherCategorizedNotifMap = fxCalAccountWithSwitcherInfo2.A0E;
                    if (switcherCategorizedNotifMap == null) {
                    }
                    if (fxCalAccountWithSwitcherInfo2 != null || (str = fxCalAccountWithSwitcherInfo2.A0B) == null) {
                        String str15 = "";
                        if (fxCalAccountWithSwitcherInfo2 == null) {
                            String str16 = fxCalAccountWithSwitcherInfo2.A06;
                            if (str16 == null) {
                                str16 = "";
                                if (fxCalAccountWithSwitcherInfo2 != null) {
                                    boolean z = fxCalAccountWithSwitcherInfo2.A0G == zA0Q;
                                    fxCalAccountWithSwitcherInfo = new FxCalAccountWithSwitcherInfo(str10, str11, str12, str13, str14, str4, "", str15, str16, switcherCategorizedNotifMap, i, i2, i3, 0, 0, false, z, false);
                                }
                            }
                        }
                    }
                } else {
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                }
                switcherCategorizedNotifMap = new SwitcherCategorizedNotifMap(0, 0, 0, 0, 0, 0, 0, 0, 0);
                if (fxCalAccountWithSwitcherInfo2 != null) {
                    String str152 = "";
                    if (fxCalAccountWithSwitcherInfo2 == null) {
                    }
                }
            }
            arrayListA1S.add(fxCalAccountWithSwitcherInfo);
        }
        return arrayListA1S;
    }
}
