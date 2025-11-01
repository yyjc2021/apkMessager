package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class HEC implements Runnable {
    public static final String __redex_internal_original_name = "MessagingSearchEditHistoryFragment$dbHelperCallbacks$1$onRecentSearcheItemsDeleted$1";
    public final /* synthetic */ EVm A00;
    public final /* synthetic */ ImmutableList A01;
    public final /* synthetic */ boolean A02;

    public HEC(EVm eVm, ImmutableList immutableList, boolean z) {
        this.A02 = z;
        this.A00 = eVm;
        this.A01 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmutableSet immutableSetBuild;
        boolean z = this.A02;
        EVm eVm = this.A00;
        EL0 el0 = EVm.A0J;
        if (!z) {
            AbstractC165617oR.A1T(ECH.A0e(eVm.A0C), 2132026038);
            return;
        }
        ImmutableList immutableList = this.A01;
        if (immutableList.isEmpty()) {
            immutableSetBuild = RegularImmutableSet.A05;
        } else {
            C1F6 c1f6A17 = ECF.A17();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                c1f6A17.A08(((C30246EEu) c4ggA0e.next()).A08(EF0.A00));
            }
            immutableSetBuild = c1f6A17.build();
        }
        C24750yX.A0C(immutableSetBuild);
        ImmutableList immutableList2 = eVm.A03;
        if (immutableList2 != null && !immutableList2.isEmpty() && !immutableSetBuild.isEmpty()) {
            ImmutableList immutableList3 = eVm.A03;
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator<E> it = immutableList3.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!immutableSetBuild.contains(((C30246EEu) next).A08(EF0.A00))) {
                    builder.add(next);
                }
            }
            eVm.A03 = C1C4.A01(builder);
        }
        EVm.A02(eVm);
        ImmutableList immutableList4 = eVm.A03;
        if (immutableList4 == null || immutableList4.isEmpty()) {
            eVm.A0F.CcD();
        }
    }
}
