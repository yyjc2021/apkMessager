package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity;

/* loaded from: classes7.dex */
public final class GnP implements HNH {
    public final /* synthetic */ MsysThreadViewActivity A00;

    public GnP(MsysThreadViewActivity msysThreadViewActivity) {
        this.A00 = msysThreadViewActivity;
    }

    @Override // p000X.HNH
    public final void BQu(ThreadKey threadKey, ThreadKey threadKey2) {
        C24750yX.A0G(threadKey2, 1);
        MsysThreadViewActivity msysThreadViewActivity = this.A00;
        if (C24750yX.areEqual(msysThreadViewActivity.threadKey, threadKey)) {
            msysThreadViewActivity.getIntent().putExtra("thread_key", threadKey2);
            msysThreadViewActivity.threadKey = threadKey2;
            MsysThreadViewActivity.A1A(msysThreadViewActivity.getIntent(), threadKey2, msysThreadViewActivity);
        }
    }
}
