package p000X;

import android.app.Activity;

/* loaded from: classes6.dex */
public final class DUZ implements InterfaceC30091E8d {
    public final /* synthetic */ C2H4 A00;

    public DUZ(C2H4 c2h4) {
        this.A00 = c2h4;
    }

    @Override // p000X.InterfaceC30091E8d
    public void Buc() {
        Activity activityA00 = C0A0.A00(AbstractC22353AkE.A09(this.A00));
        if (activityA00 != null) {
            activityA00.onBackPressed();
        }
    }
}
