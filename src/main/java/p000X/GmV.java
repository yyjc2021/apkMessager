package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* loaded from: classes7.dex */
public final class GmV implements HPC {
    public final /* synthetic */ F04 A00;

    public GmV(F04 f04) {
        this.A00 = f04;
    }

    @Override // p000X.HPC
    public void CIT(ThreadKey threadKey) {
        C56333S1c c56333S1c = this.A00.A00;
        if (c56333S1c != null) {
            C141006ie c141006ie = new C141006ie();
            c141006ie.A00(threadKey);
            c141006ie.A09 = NavigationTrigger.A03("messenger_montage_viewer");
            c141006ie.A02(EnumC28021Bz.A1i);
            c56333S1c.A01(new ThreadViewParams(c141006ie));
        }
    }

    @Override // p000X.HPC
    public void CaL() {
    }
}
