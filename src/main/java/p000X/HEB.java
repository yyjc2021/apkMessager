package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;

/* loaded from: classes7.dex */
public final class HEB implements Runnable {
    public static final String __redex_internal_original_name = "EditHistoryDBHelper$deleteItemsFromDB$1";
    public final /* synthetic */ C32751Fas A00;
    public final /* synthetic */ ImmutableList A01;
    public final /* synthetic */ ImmutableSet A02;

    public HEB(C32751Fas c32751Fas, ImmutableList immutableList, ImmutableSet immutableSet) {
        this.A00 = c32751Fas;
        this.A02 = immutableSet;
        this.A01 = immutableList;
    }

    @Override // java.lang.Runnable
    public void run() {
        C32751Fas c32751Fas = this.A00;
        boolean zA02 = ((C30376EKi) C273418w.A0D(c32751Fas.A01)).A02(ImmutableList.copyOf((Collection) this.A02));
        C33888Fxd c33888Fxd = c32751Fas.A03;
        if (c33888Fxd != null) {
            ImmutableList immutableList = this.A01;
            EVm eVm = c33888Fxd.A00;
            EL0 el0 = EVm.A0J;
            C273418w.A0E(eVm.A0D).execute(new HEC(eVm, immutableList, zA02));
        }
    }
}
