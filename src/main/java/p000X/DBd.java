package p000X;

import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.memberlistitem.bannedmemberscountlistitem.BannedMembersCountListItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* loaded from: classes6.dex */
public final class DBd implements DialogInterface.OnClickListener {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ View A02;
    public final /* synthetic */ Fragment A03;
    public final /* synthetic */ FbUserSession A04;
    public final /* synthetic */ C177708Wo A05;
    public final /* synthetic */ BannedMembersCountListItemImplementation A06;

    public DBd(View view, Fragment fragment, FbUserSession fbUserSession, C177708Wo c177708Wo, BannedMembersCountListItemImplementation bannedMembersCountListItemImplementation, long j, long j2) {
        this.A06 = bannedMembersCountListItemImplementation;
        this.A04 = fbUserSession;
        this.A05 = c177708Wo;
        this.A01 = j;
        this.A00 = j2;
        this.A03 = fragment;
        this.A02 = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) {
        String strA0g;
        Long lValueOf;
        User user;
        ThreadKey threadKey;
        BannedMembersCountListItemImplementation bannedMembersCountListItemImplementation = this.A06;
        FbUserSession fbUserSession = this.A04;
        C177708Wo c177708Wo = this.A05;
        long j = this.A01;
        long j2 = this.A00;
        LifecycleOwner viewLifecycleOwner = this.A03.getViewLifecycleOwner();
        View view = this.A02;
        C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(bannedMembersCountListItemImplementation.A03);
        ThreadSummary threadSummary = bannedMembersCountListItemImplementation.A04;
        String str = null;
        if (threadSummary == null || (threadKey = threadSummary.A0g) == null) {
            strA0g = null;
            if (threadSummary == null) {
                lValueOf = null;
            }
            String strValueOf = String.valueOf(lValueOf);
            if (threadSummary != null) {
                throw AnonymousClass001.A0O();
            }
            String strA0g2 = C18O.A0g(threadSummary.A0i);
            C28565Dct c28565Dct = bannedMembersCountListItemImplementation.A05;
            if (c28565Dct != null && (user = c28565Dct.A03) != null) {
                str = user.A17;
            }
            c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf, strA0g2, str, "unban_button", "unban_chat_member_dialog", "unban_chat_member_confirmed", "channel_member_list", null, AbstractC26305CbE.A00(bannedMembersCountListItemImplementation.A00, fbUserSession, threadSummary)));
            DGL.A00(viewLifecycleOwner, c177708Wo.A0A(C0RG.A01, j2, j), new C22732Aqe(34, view, bannedMembersCountListItemImplementation, fbUserSession), 46);
            return;
        }
        strA0g = C18O.A0g(threadKey);
        lValueOf = Long.valueOf(threadSummary.A06);
        String strValueOf2 = String.valueOf(lValueOf);
        if (threadSummary != null) {
        }
    }
}
