package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class B3j extends C62082rd {
    public static final String __redex_internal_original_name = "GroupMemberSeeAllFriendsListFragment";
    public FbUserSession A00;
    public EnumC25897CIv A01;
    public ThreadKey A02;
    public List A03;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-369257949);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        S83 s83A00 = AbstractC57484SoH.A00(fbUserSession, this, "GroupMemberSeeAllFriendListFragment", AbstractC58461THe.A01(new C29996E4l(this, 19), 835728152, true));
        C0DX.A08(1576078403, iA02);
        return s83A00;
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle) {
        ArrayList parcelableArrayList;
        super.setArguments(bundle);
        if (bundle == null || (parcelableArrayList = bundle.getParcelableArrayList("group_member_friends_list")) == null) {
            throw AnonymousClass001.A0O();
        }
        this.A03 = parcelableArrayList;
        Serializable serializable = bundle.getSerializable("group_member_chat_type");
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.groups.members.component.seeall.GroupMemberSeeAllFriendsListFragment.GroupMemberChatType");
        this.A01 = (EnumC25897CIv) serializable;
        this.A02 = AbstractC22355AkG.A0T(bundle);
    }
}
