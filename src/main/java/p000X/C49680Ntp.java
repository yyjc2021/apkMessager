package p000X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.google.common.base.Preconditions;

/* renamed from: X.Ntp */
/* loaded from: classes9.dex */
public final class C49680Ntp implements OY7 {
    public final /* synthetic */ NLQ A00;
    public final /* synthetic */ OY7 A01;

    public C49680Ntp(NLQ nlq, OY7 oy7) {
        this.A00 = nlq;
        this.A01 = oy7;
    }

    public static void A00(C49680Ntp c49680Ntp) {
        NLQ nlq = c49680Ntp.A00;
        LiveData liveData = nlq.A01;
        if (liveData != null) {
            LifecycleOwner lifecycleOwner = nlq.A00;
            Preconditions.checkNotNull(lifecycleOwner);
            liveData.removeObservers(lifecycleOwner);
        }
    }

    @Override // p000X.OY7
    public void CHk() {
        A00(this);
        this.A01.CHk();
    }

    @Override // p000X.OY7
    public void CHl(String str) {
        A00(this);
        this.A01.CHl(str);
    }

    @Override // p000X.OY7
    public void CjU() {
        A00(this);
        this.A01.CjU();
    }

    @Override // p000X.OY7
    public void onCancel() {
        A00(this);
        this.A01.onCancel();
    }
}
