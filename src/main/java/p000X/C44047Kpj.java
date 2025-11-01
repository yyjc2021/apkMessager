package p000X;

import fxcache.model.FxCalAccount;
import fxcache.model.FxCalAccountInternalOnlyDONOTUSE;
import fxcache.model.FxCalAccountLinkageInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kpj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44047Kpj extends C0RQ implements Function2 {
    public static final C44047Kpj A00 = new C44047Kpj();

    public C44047Kpj() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        List list = (List) obj;
        List list2 = (List) obj2;
        boolean zA0Q = C24750yX.A0Q(0, list, list2);
        Object obj3 = list.get(0);
        C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
        Set set = (Set) obj3;
        Object obj4 = list2.get(0);
        C24750yX.A0K(obj4, "null cannot be cast to non-null type fxcache.model.FxCalAccountLinkageInfo");
        List list3 = ((FxCalAccountLinkageInfo) obj4).A01;
        ArrayList<FxCalAccountInternalOnlyDONOTUSE> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj5 : list3) {
            FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE = (FxCalAccountInternalOnlyDONOTUSE) obj5;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (AbstractC18140lj.A0c(AnonymousClass001.A0h(it), fxCalAccountInternalOnlyDONOTUSE.A01, zA0Q)) {
                        arrayListA0t.add(obj5);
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
}
