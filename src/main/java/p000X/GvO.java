package p000X;

import android.view.View;
import com.facebook.messaging.communitymessaging.block.plugins.core.groupmemberdata.CommunityGroupMemberDataProviderImplementation;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GvO implements E8L {
    public final /* synthetic */ CommunityGroupMemberDataProviderImplementation A00;

    public GvO(CommunityGroupMemberDataProviderImplementation communityGroupMemberDataProviderImplementation) {
        this.A00 = communityGroupMemberDataProviderImplementation;
    }

    @Override // p000X.E8L
    public final void Bue(View view, User user) {
        this.A00.A09.A00(view, user);
    }
}
