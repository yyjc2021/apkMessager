package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.list.MontageListActivity;

/* loaded from: classes7.dex */
public final class GmW implements HPC {
    public final /* synthetic */ MontageListActivity A00;

    public GmW(MontageListActivity montageListActivity) {
        this.A00 = montageListActivity;
    }

    @Override // p000X.HPC
    public void CIT(ThreadKey threadKey) {
        MontageListActivity montageListActivity = this.A00;
        C1289265n c1289265n = montageListActivity.A00;
        if (c1289265n == null) {
            C24750yX.A0O("threadViewOpenHelper");
            throw C0RU.createAndThrow();
        }
        c1289265n.A06(threadKey, "messenger_montage_list");
        MontageListActivity.A1A(montageListActivity);
    }

    @Override // p000X.HPC
    public void CaL() {
        this.A00.finish();
    }
}
