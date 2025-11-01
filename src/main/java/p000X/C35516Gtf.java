package p000X;

import com.facebook.messaging.groups.threadactions.AdminActionDialogFragment;

/* renamed from: X.Gtf */
/* loaded from: classes7.dex */
public final class C35516Gtf implements HPT {
    public final /* synthetic */ AdminActionDialogFragment A00;

    public C35516Gtf(AdminActionDialogFragment adminActionDialogFragment) {
        this.A00 = adminActionDialogFragment;
    }

    @Override // p000X.HPT
    public void C4K() {
        HQ1 hq1 = this.A00.A03;
        if (hq1 != null) {
            hq1.C4K();
        }
    }

    @Override // p000X.HPT
    public void CXb() {
        HQ1 hq1 = this.A00.A03;
        if (hq1 != null) {
            hq1.onSuccess();
        }
    }
}
