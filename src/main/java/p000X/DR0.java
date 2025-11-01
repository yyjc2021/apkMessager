package p000X;

import android.content.Intent;

/* loaded from: classes6.dex */
public final class DR0 implements HO1 {
    public final /* synthetic */ C23341B4m A00;
    public final /* synthetic */ boolean A01;

    public DR0(C23341B4m c23341B4m, boolean z) {
        this.A01 = z;
        this.A00 = c23341B4m;
    }

    @Override // p000X.HO1
    public final void DBq(Intent intent) {
        AbstractC22364AkP.A0k(intent);
        if (this.A01) {
            intent.putExtra(AbstractC76793hO.A00(228), EnumC28021Bz.A09.toString());
        }
        C18O.A0M().A0B(this.A00.getContext(), intent);
    }
}
