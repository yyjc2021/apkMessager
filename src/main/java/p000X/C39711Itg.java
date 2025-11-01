package p000X;

import android.os.Parcelable;
import com.facebook.common.callercontext.CallerContext;
import fxcache.model.FxCalAccountInternalOnlyDONOTUSE;
import fxcache.model.FxCalAccountLinkageInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import libraries.fxcache.model.switcher.FxCalAccountLinkageInfoForSwitcher;

/* renamed from: X.Itg */
/* loaded from: classes8.dex */
public final class C39711Itg extends C4KO {
    public AnonymousClass473 A00;
    public C40329J9y A01;
    public AbstractC90454Kb A02;
    public C81533qR A03;
    public FxCalAccountLinkageInfo A04;
    public String A05;
    public HashMap A06;
    public ConcurrentHashMap A07;
    public C4D0 A08;
    public C5I4 A09;
    public C5I8 A0A;
    public HTC A0B;
    public FxCalAccountLinkageInfoForSwitcher A0C;

    private final Object A00(CallerContext callerContext, C40950JZf c40950JZf, String str, List list) {
        String strA00 = AbstractC76793hO.A00(58);
        String strA0G = callerContext.A0G();
        HashMap mapA03 = C05A.A03(AbstractC93754aD.A1b(strA00, strA0G));
        C81533qR c81533qR = this.A03;
        C81533qR.A00(c81533qR, c40950JZf.A01.A00, strA0G, mapA03);
        c81533qR.A09(str, A0K(), A09(), A08(), A07(c40950JZf));
        if (!c40950JZf.A06.contains(this.A05)) {
            JGN jgn = JGN.$redex_init_class;
            return C17700kr.A00;
        }
        List list2 = c40950JZf.A04;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            C40950JZf c40950JZf2 = (C40950JZf) this.A06.get(it.next());
            if (c40950JZf2 != null) {
                A04(c40950JZf2);
                A05(c40950JZf2);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayListA1R.add(this.A07.get(it2.next()));
        }
        EnumC39759IuS enumC39759IuS = c40950JZf.A00;
        JGN jgn2 = JGN.$redex_init_class;
        int iOrdinal = enumC39759IuS.ordinal();
        Object obj = c40950JZf.A02;
        C24750yX.A0K(obj, iOrdinal != 0 ? "null cannot be cast to non-null type kotlin.Function2<kotlin.collections.List<kotlin.Any>, kotlin.collections.List<kotlin.Any?>, kotlin.collections.List<libraries.fxcache.model.switcher.FxCalAccountWithSwitcherInfo>>" : "null cannot be cast to non-null type kotlin.Function2<kotlin.collections.List<kotlin.Any>, kotlin.collections.List<kotlin.Any?>, kotlin.collections.List<fxcache.model.FxCalAccount>>");
        C07260Aa.A04(obj, 2);
        return ((Function2) obj).invoke(list, arrayListA1R);
    }

    public static final C2WR A02(Object obj, Function1 function1) {
        C2WR c2wr = (C2WR) function1.invoke(obj);
        JGN jgn = JGN.$redex_init_class;
        int iOrdinal = c2wr.ordinal();
        return iOrdinal != 3 ? iOrdinal != 1 ? iOrdinal != 9 ? iOrdinal == 5 ? C2WR.A0C : c2wr : C2WR.A07 : C2WR.A05 : C2WR.A09;
    }

    private final void A04(C40950JZf c40950JZf) {
        if (A07(c40950JZf) && c40950JZf.A06.contains(this.A05)) {
            C81533qR.A00(this.A03, c40950JZf.A01.A02, "", null);
            C36497HVq.A00(c40950JZf, this, this.A08, 24);
        }
    }

    private final void A05(C40950JZf c40950JZf) {
        if (C0RG.A00 == super.A00) {
            Object obj = this.A07.get(c40950JZf.A00);
            if ((obj instanceof FxCalAccountLinkageInfo ? ((FxCalAccountLinkageInfo) obj).A00 : obj instanceof FxCalAccountLinkageInfoForSwitcher ? ((FxCalAccountLinkageInfoForSwitcher) obj).A00 : System.currentTimeMillis()) <= 0) {
                return;
            }
        }
        Integer num = A07(c40950JZf) ? C0RG.A0C : C0RG.A01;
        C24750yX.A0G(num, 0);
        super.A00 = num;
    }

    public static boolean A06() {
        C271918d.A00(98848).get();
        C18P.A0v();
        return C18N.A1X(C1CO.A03(), 72342827111228601L);
    }

    private final boolean A07(C40950JZf c40950JZf) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj = this.A07.get(c40950JZf.A00);
        return jCurrentTimeMillis - (obj instanceof FxCalAccountLinkageInfo ? ((FxCalAccountLinkageInfo) obj).A00 : obj instanceof FxCalAccountLinkageInfoForSwitcher ? ((FxCalAccountLinkageInfoForSwitcher) obj).A00 : System.currentTimeMillis()) > 518400000;
    }

    @Override // p000X.C4KO
    public AbstractC90454Kb A0E() {
        return this.A02;
    }

    @Override // p000X.C4KO
    public FxCalAccountLinkageInfo A0F() {
        return this.A04;
    }

    @Override // p000X.C4KO
    public String A0G() {
        return "fb_android_linking_cache_fx_internal";
    }

    @Override // p000X.C4KO
    public List A0H(CallerContext callerContext, String str) {
        if (!A06()) {
            return super.A0H(callerContext, str);
        }
        Set setSingleton = Collections.singleton("INSTAGRAM");
        C24750yX.A0C(setSingleton);
        List listA07 = C24750yX.A07(setSingleton);
        C40950JZf c40950JZf = (C40950JZf) this.A06.get(EnumC39759IuS.A02);
        if (c40950JZf != null) {
            Object objA00 = A00(callerContext, c40950JZf, str, listA07);
            C24750yX.A0K(objA00, "null cannot be cast to non-null type kotlin.collections.List<fxcache.model.FxCalAccount>");
            List list = (List) objA00;
            if (list != null) {
                return list;
            }
        }
        return C17700kr.A00;
    }

    @Override // p000X.C4KO
    public List A0I(CallerContext callerContext, String str) {
        Object objA00;
        List<FxCalAccountInternalOnlyDONOTUSE> list;
        C24750yX.A0G(callerContext, 1);
        if (!A06()) {
            return super.A0I(callerContext, str);
        }
        C40950JZf c40950JZf = (C40950JZf) this.A06.get(EnumC39759IuS.A02);
        if (c40950JZf != null) {
            if (c40950JZf.A06.contains(this.A05)) {
                Iterator it = c40950JZf.A04.iterator();
                while (it.hasNext()) {
                    C40950JZf c40950JZf2 = (C40950JZf) this.A06.get(it.next());
                    if (c40950JZf2 != null) {
                        A04(c40950JZf2);
                        A05(c40950JZf2);
                    }
                }
                objA00 = this.A07.get(c40950JZf.A00);
            } else {
                EnumC39759IuS enumC39759IuS = c40950JZf.A00;
                JGN jgn = JGN.$redex_init_class;
                if (enumC39759IuS.ordinal() != 0) {
                    C47R[] c47rArr = FxCalAccountLinkageInfoForSwitcher.A03;
                    objA00 = FxCalAccountLinkageInfoForSwitcher.Companion.A00();
                } else {
                    C47R[] c47rArr2 = FxCalAccountLinkageInfo.A03;
                    objA00 = FxCalAccountLinkageInfo.Companion.A00();
                }
            }
            C24750yX.A0K(objA00, "null cannot be cast to non-null type fxcache.model.FxCalAccountLinkageInfo");
            FxCalAccountLinkageInfo fxCalAccountLinkageInfo = (FxCalAccountLinkageInfo) objA00;
            if (fxCalAccountLinkageInfo != null && (list = fxCalAccountLinkageInfo.A01) != null) {
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                for (FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE : list) {
                    String str2 = fxCalAccountInternalOnlyDONOTUSE.A00;
                    String str3 = fxCalAccountInternalOnlyDONOTUSE.A02;
                    String str4 = fxCalAccountInternalOnlyDONOTUSE.A01;
                    String str5 = fxCalAccountInternalOnlyDONOTUSE.A03;
                    String str6 = fxCalAccountInternalOnlyDONOTUSE.A05;
                    String str7 = fxCalAccountInternalOnlyDONOTUSE.A06;
                    String str8 = fxCalAccountInternalOnlyDONOTUSE.A04;
                    AbstractC93754aD.A1K(str2, str4);
                    arrayListA1R.add(new FxCalAccountInternalOnlyDONOTUSE(str2, str3, str4, str5, str6, str7, str8));
                }
                return arrayListA1R;
            }
        }
        return C17700kr.A00;
    }

    @Override // p000X.C4KO
    public List A0J(CallerContext callerContext, String str, Set set) {
        if (!A06()) {
            return super.A0J(callerContext, str, set);
        }
        List listA07 = C24750yX.A07(set);
        C40950JZf c40950JZf = (C40950JZf) this.A06.get(EnumC39759IuS.A02);
        if (c40950JZf != null) {
            Object objA00 = A00(callerContext, c40950JZf, str, listA07);
            C24750yX.A0K(objA00, "null cannot be cast to non-null type kotlin.collections.List<fxcache.model.FxCalAccount>");
            List list = (List) objA00;
            if (list != null) {
                return list;
            }
        }
        return C17700kr.A00;
    }

    @Override // p000X.C4KO
    public Map A0K() {
        List list;
        FxCalAccountLinkageInfo fxCalAccountLinkageInfo;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Object obj = this.A07.get(EnumC39759IuS.A02);
        if (!(obj instanceof FxCalAccountLinkageInfo) || (fxCalAccountLinkageInfo = (FxCalAccountLinkageInfo) obj) == null || (list = fxCalAccountLinkageInfo.A01) == null) {
            list = C17700kr.A00;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((FxCalAccountInternalOnlyDONOTUSE) it.next()).A01;
            C18N.A1N(str, linkedHashMapA10, C18P.A03((Number) linkedHashMapA10.get(str)) + 1);
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (!"THREADS".equals(entryA13.getKey())) {
                AbstractC93754aD.A1Q(entryA13, linkedHashMapA102);
            }
        }
        return C05A.A0A(linkedHashMapA102);
    }

    @Override // p000X.C4KO
    public HTC A0L() {
        return this.A0B;
    }

    @Override // p000X.C4KO
    public FxCalAccountLinkageInfoForSwitcher A0M() {
        return this.A0C;
    }

    @Override // p000X.C4KO
    public FxCalAccountLinkageInfoForSwitcher A0N() {
        try {
            FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcherA01 = AbstractC48472N6m.A01(AbstractC99654l4.A00(this.A00, "fx_switcher_linkage_cache", ""));
            if (fxCalAccountLinkageInfoForSwitcherA01 != null) {
                return fxCalAccountLinkageInfoForSwitcherA01;
            }
            C47R[] c47rArr = FxCalAccountLinkageInfoForSwitcher.A03;
            return FxCalAccountLinkageInfoForSwitcher.Companion.A00();
        } catch (IOException unused) {
            C47R[] c47rArr2 = FxCalAccountLinkageInfoForSwitcher.A03;
            return FxCalAccountLinkageInfoForSwitcher.Companion.A00();
        }
    }

    @Override // p000X.C4KO
    public void A0O() {
        synchronized (this.A04) {
            C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
            this.A04 = FxCalAccountLinkageInfo.Companion.A00();
        }
        AbstractC99654l4.A04("fx_linkage_cache", this.A00);
    }

    @Override // p000X.C4KO
    public void A0P() {
        synchronized (this.A0C) {
            C47R[] c47rArr = FxCalAccountLinkageInfoForSwitcher.A03;
            this.A0C = FxCalAccountLinkageInfoForSwitcher.Companion.A00();
        }
        AbstractC99654l4.A04("fx_switcher_linkage_cache", this.A00);
    }

    @Override // p000X.C4KO
    public void A0Q(FxCalAccountLinkageInfo fxCalAccountLinkageInfo) {
        C2WR c2wr = fxCalAccountLinkageInfo.A02;
        JGN jgn = JGN.$redex_init_class;
        int iOrdinal = c2wr.ordinal();
        if (iOrdinal == 3) {
            c2wr = C2WR.A09;
        } else if (iOrdinal == 1) {
            c2wr = C2WR.A05;
        } else if (iOrdinal == 9) {
            c2wr = C2WR.A07;
        }
        String strA01 = AbstractC48469N6j.A01(new FxCalAccountLinkageInfo(fxCalAccountLinkageInfo.A01, c2wr, fxCalAccountLinkageInfo.A00));
        C24750yX.A0C(strA01);
        AbstractC99654l4.A02(this.A00, "fx_linkage_cache", strA01);
    }

    @Override // p000X.C4KO
    public void A0R(FxCalAccountLinkageInfo fxCalAccountLinkageInfo) {
        this.A04 = fxCalAccountLinkageInfo;
    }

    @Override // p000X.C4KO
    public void A0S(String str, Map map) {
    }

    @Override // p000X.C4KO
    public void A0T(FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcher) {
        C2WR c2wr = fxCalAccountLinkageInfoForSwitcher.A02;
        JGN jgn = JGN.$redex_init_class;
        int iOrdinal = c2wr.ordinal();
        if (iOrdinal == 3 || iOrdinal == 1 || iOrdinal == 9) {
            C2WR c2wr2 = C2WR.A05;
        }
        String strA00 = AbstractC48472N6m.A00(fxCalAccountLinkageInfoForSwitcher);
        C24750yX.A0C(strA00);
        AbstractC99654l4.A02(this.A00, "fx_switcher_linkage_cache", strA00);
    }

    @Override // p000X.C4KO
    public void A0U(FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcher) {
        this.A0C = fxCalAccountLinkageInfoForSwitcher;
    }

    @Override // p000X.C4KO
    public boolean A0V(CallerContext callerContext, String str) {
        return A06() ? !A0H(callerContext, str).isEmpty() : super.A0V(callerContext, str);
    }

    public final Parcelable A0W(C40950JZf c40950JZf) {
        Parcelable parcelableA00;
        if (c40950JZf.A06.contains(this.A05)) {
            try {
                String strA00 = AbstractC99654l4.A00(this.A00, c40950JZf.A03, "");
                if (C24750yX.areEqual(strA00, "")) {
                    EnumC39759IuS enumC39759IuS = c40950JZf.A00;
                    JGN jgn = JGN.$redex_init_class;
                    if (enumC39759IuS.ordinal() != 0) {
                        C47R[] c47rArr = FxCalAccountLinkageInfoForSwitcher.A03;
                        return FxCalAccountLinkageInfoForSwitcher.Companion.A00();
                    }
                    C47R[] c47rArr2 = FxCalAccountLinkageInfo.A03;
                    return FxCalAccountLinkageInfo.Companion.A00();
                }
                EnumC39759IuS enumC39759IuS2 = c40950JZf.A00;
                JGN jgn2 = JGN.$redex_init_class;
                if (enumC39759IuS2.ordinal() != 0) {
                    C5I4 c5i4 = this.A09;
                    C47R[] c47rArr3 = FxCalAccountLinkageInfoForSwitcher.A03;
                    return (Parcelable) c5i4.A00(strA00, OJI.A01);
                }
                C5I4 c5i42 = this.A09;
                C47R[] c47rArr4 = FxCalAccountLinkageInfo.A03;
                return (Parcelable) c5i42.A00(strA00, OJH.A00);
            } catch (IOException unused) {
                EnumC39759IuS enumC39759IuS3 = c40950JZf.A00;
                JGN jgn3 = JGN.$redex_init_class;
                if (enumC39759IuS3.ordinal() != 0) {
                }
                return parcelableA00;
            }
        }
        EnumC39759IuS enumC39759IuS4 = c40950JZf.A00;
        JGN jgn4 = JGN.$redex_init_class;
        if (enumC39759IuS4.ordinal() != 0) {
            C47R[] c47rArr5 = FxCalAccountLinkageInfoForSwitcher.A03;
            parcelableA00 = FxCalAccountLinkageInfoForSwitcher.Companion.A00();
        } else {
            C47R[] c47rArr6 = FxCalAccountLinkageInfo.A03;
            parcelableA00 = FxCalAccountLinkageInfo.Companion.A00();
        }
        return parcelableA00;
    }
}
