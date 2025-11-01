package p000X;

import android.view.View;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GvP implements E8L {
    public final /* synthetic */ ThreadSummaryGroupMemberDataProviderImplementation A00;

    public GvP(ThreadSummaryGroupMemberDataProviderImplementation threadSummaryGroupMemberDataProviderImplementation) {
        this.A00 = threadSummaryGroupMemberDataProviderImplementation;
    }

    @Override // p000X.E8L
    public final void Bue(View view, User user) {
        this.A00.A0B.A00(view, user);
    }
}
