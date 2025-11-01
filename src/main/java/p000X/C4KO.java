package p000X;

import com.facebook.common.callercontext.CallerContext;
import fxcache.model.FxCalAccount;
import fxcache.model.FxCalAccountInternalOnlyDONOTUSE;
import fxcache.model.FxCalAccountLinkageInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import libraries.fxcache.model.switcher.FxCalAccountLinkageInfoForSwitcher;

/* renamed from: X.4KO */
/* loaded from: classes3.dex */
public abstract class C4KO {
    public Integer A00 = C0RG.A00;
    public final C0K4 A01 = AnonymousClass016.A00(C0RG.A01, C2WK.A00);

    public static List A01(CallerContext callerContext, C4KO c4ko, String str) {
        c4ko.A0E().A04(str, callerContext.A0G());
        A03(callerContext, c4ko, str);
        if (c4ko.A0D()) {
            AbstractC90454Kb.A01(c4ko.A0E(), "cache_eviction", c4ko.A0G(), null, null);
            c4ko.A0O();
        }
        c4ko.A02();
        c4ko.A0A();
        c4ko.A0S(str, c4ko.A0K());
        AbstractC90454Kb abstractC90454KbA0E = c4ko.A0E();
        Map mapA0K = c4ko.A0K();
        boolean zA0D = c4ko.A0D();
        abstractC90454KbA0E.A09(str, mapA0K, c4ko.A09(), c4ko.A08(), zA0D);
        return c4ko.A0F().A01;
    }

    private final void A02() {
        if (System.currentTimeMillis() - A0M().A00 > 86400000) {
            AbstractC90454Kb.A01(A0E(), "cache_eviction", A0G(), null, null);
            A0P();
        }
    }

    public static final void A03(CallerContext callerContext, C4KO c4ko, String str) {
        String str2;
        String str3;
        boolean zContains = ((Set) c4ko.A01.getValue()).contains(str);
        HTC htcA0L = c4ko.A0L();
        String strA0G = callerContext.A0G();
        Integer num = C0RG.A01;
        if (zContains) {
            C24750yX.A0G(num, 2);
            str2 = "acl_passed";
            str3 = "no_error";
        } else {
            C24750yX.A0G(num, 2);
            str2 = "acl_failed";
            str3 = "caller_name_not_found";
        }
        HTC.A00(str2, str3, str, strA0G, htcA0L);
    }

    public double A08() {
        return -1.0d;
    }

    public LinkedHashMap A09() {
        return new LinkedHashMap();
    }

    public final synchronized void A0A() {
        if (C0RG.A00 != this.A00 || A0F().A00 > 0) {
            this.A00 = A0D() ? C0RG.A0C : C0RG.A01;
        }
    }

    public final void A0B(CallerContext callerContext, FxCalAccountLinkageInfo fxCalAccountLinkageInfo) {
        C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
        FxCalAccountLinkageInfo fxCalAccountLinkageInfoA0F = A0F();
        C24750yX.A0G(fxCalAccountLinkageInfoA0F, 0);
        new FxCalAccountLinkageInfo(fxCalAccountLinkageInfoA0F.A01, fxCalAccountLinkageInfoA0F.A02, fxCalAccountLinkageInfoA0F.A00);
        new FxCalAccountLinkageInfo(fxCalAccountLinkageInfo.A01, fxCalAccountLinkageInfo.A02, fxCalAccountLinkageInfo.A00);
        synchronized (A0F()) {
            A0R(fxCalAccountLinkageInfo);
        }
        A0Q(fxCalAccountLinkageInfo);
        A0A();
        AbstractC90454Kb.A01(A0E(), "cache_write", "", null, C05A.A03(new C03R("caller_class", callerContext.A0G())));
    }

    public final void A0C(CallerContext callerContext, FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcher) {
        A0T(fxCalAccountLinkageInfoForSwitcher);
        synchronized (A0M()) {
            A0U(A0N());
        }
        A0A();
        AbstractC90454Kb.A01(A0E(), "cache_write", "", null, AbstractC76803hP.A0K(callerContext.A0G()));
    }

    public final boolean A0D() {
        return System.currentTimeMillis() - A0F().A00 > 518400000;
    }

    public abstract AbstractC90454Kb A0E();

    public abstract FxCalAccountLinkageInfo A0F();

    public abstract String A0G();

    public List A0H(CallerContext callerContext, String str) {
        Set setSingleton = Collections.singleton("INSTAGRAM");
        C24750yX.A0C(setSingleton);
        return A0J(callerContext, str, setSingleton);
    }

    public List A0I(CallerContext callerContext, String str) {
        C24750yX.A0G(callerContext, 1);
        List<FxCalAccountInternalOnlyDONOTUSE> listA01 = A01(callerContext, this, str);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA01);
        for (FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE : listA01) {
            String str2 = fxCalAccountInternalOnlyDONOTUSE.A00;
            String str3 = fxCalAccountInternalOnlyDONOTUSE.A02;
            String str4 = fxCalAccountInternalOnlyDONOTUSE.A01;
            String str5 = fxCalAccountInternalOnlyDONOTUSE.A03;
            String str6 = fxCalAccountInternalOnlyDONOTUSE.A05;
            String str7 = fxCalAccountInternalOnlyDONOTUSE.A06;
            String str8 = fxCalAccountInternalOnlyDONOTUSE.A04;
            C24750yX.A0H(str2, 0, str4);
            arrayListA1R.add(new FxCalAccountInternalOnlyDONOTUSE(str2, str3, str4, str5, str6, str7, str8));
        }
        return arrayListA1R;
    }

    public List A0J(CallerContext callerContext, String str, Set set) {
        List listA01 = A01(callerContext, this, str);
        ArrayList<FxCalAccountInternalOnlyDONOTUSE> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA01) {
            FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE = (FxCalAccountInternalOnlyDONOTUSE) obj;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (AbstractC18140lj.A0c(AnonymousClass001.A0h(it), fxCalAccountInternalOnlyDONOTUSE.A01, true)) {
                        arrayListA0t.add(obj);
                        break;
                    }
                }
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        for (FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE2 : arrayListA0t) {
            arrayListA1R.add(new FxCalAccount(fxCalAccountInternalOnlyDONOTUSE2.A01, fxCalAccountInternalOnlyDONOTUSE2.A03, fxCalAccountInternalOnlyDONOTUSE2.A05, fxCalAccountInternalOnlyDONOTUSE2.A06, fxCalAccountInternalOnlyDONOTUSE2.A04));
        }
        return arrayListA1R;
    }

    public Map A0K() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = A0F().A01.iterator();
        while (it.hasNext()) {
            String str = ((FxCalAccountInternalOnlyDONOTUSE) it.next()).A01;
            Number number = (Number) linkedHashMap.get(str);
            linkedHashMap.put(str, Integer.valueOf((number != null ? number.intValue() : 0) + 1));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!"THREADS".equals(entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return C05A.A0A(linkedHashMap2);
    }

    public abstract HTC A0L();

    public abstract FxCalAccountLinkageInfoForSwitcher A0M();

    public abstract FxCalAccountLinkageInfoForSwitcher A0N();

    public abstract void A0O();

    public abstract void A0P();

    public abstract void A0Q(FxCalAccountLinkageInfo fxCalAccountLinkageInfo);

    public abstract void A0R(FxCalAccountLinkageInfo fxCalAccountLinkageInfo);

    public abstract void A0S(String str, Map map);

    public abstract void A0T(FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcher);

    public abstract void A0U(FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcher);

    public boolean A0V(CallerContext callerContext, String str) {
        A0E().A04(str, callerContext.A0G());
        A03(callerContext, this, str);
        if (A0D()) {
            AbstractC90454Kb.A01(A0E(), "cache_eviction", A0G(), null, null);
            A0O();
        }
        A02();
        A0A();
        A0S(str, A0K());
        AbstractC90454Kb abstractC90454KbA0E = A0E();
        Map mapA0K = A0K();
        boolean zA0D = A0D();
        abstractC90454KbA0E.A09(str, mapA0K, A09(), A08(), zA0D);
        List list = A0F().A01;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = ((FxCalAccountInternalOnlyDONOTUSE) it.next()).A01;
                if (str2 != null && str2.equalsIgnoreCase("INSTAGRAM")) {
                    return true;
                }
            }
        }
        return false;
    }
}
