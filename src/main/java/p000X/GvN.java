package p000X;

import android.view.View;
import com.facebook.messaging.communitymessaging.block.plugins.core.graphqlthreadmemberdata.CommunityBlockThreadMemberGraphQLDataSource;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GvN implements E8L {
    public final /* synthetic */ CommunityBlockThreadMemberGraphQLDataSource A00;

    public GvN(CommunityBlockThreadMemberGraphQLDataSource communityBlockThreadMemberGraphQLDataSource) {
        this.A00 = communityBlockThreadMemberGraphQLDataSource;
    }

    @Override // p000X.E8L
    public final void Bue(View view, User user) {
        this.A00.A0D.A00(view, user);
    }
}
