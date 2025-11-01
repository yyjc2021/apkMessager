package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class HCZ implements Runnable {
    public static final String __redex_internal_original_name = "M4OmnipickerAddGroupMemberFragment$17$1";
    public final /* synthetic */ C35958H8w A00;
    public final /* synthetic */ ImmutableList A01;

    public HCZ(C35958H8w c35958H8w, ImmutableList immutableList) {
        this.A00 = c35958H8w;
        this.A01 = immutableList;
    }

    @Override // java.lang.Runnable
    public void run() {
        C35958H8w c35958H8w = this.A00;
        F2j f2j = (F2j) c35958H8w.A00;
        G8M g8m = (G8M) f2j.A0P.get();
        ImmutableList immutableList = this.A01;
        C24750yX.A0G(immutableList, 0);
        F2j.A0B(f2j, g8m.A00(immutableList, null, false), c35958H8w.A02);
    }
}
