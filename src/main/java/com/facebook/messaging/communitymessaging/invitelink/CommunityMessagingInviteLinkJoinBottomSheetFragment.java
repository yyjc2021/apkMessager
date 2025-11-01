package com.facebook.messaging.communitymessaging.invitelink;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.invitelink.joinv2.graphqlfetcher.C0130x90520c17;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.io.Serializable;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27849D9s;
import p000X.EA6;
import p000X.Pj8;

/* loaded from: classes6.dex */
public final class CommunityMessagingInviteLinkJoinBottomSheetFragment extends MigBottomSheetDialogFragment {
    public Pj8 A00;
    public EA6 A01;
    public C0130x90520c17 A02;
    public CommunityMessagingInviteLinkData A03;
    public CommunityMessagingJoinFlowEntrypoint A04;
    public ThreadSummary A05;
    public String A06;
    public final C273418w A07 = C273518x.A00(82851);
    public final C273418w A08 = C273518x.A00(82852);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws Throwable {
        Throwable thA0P;
        int i;
        Parcelable.Creator creator;
        int iA02 = C0DX.A02(1635382813);
        super.onCreate(bundle);
        Parcelable parcelable = requireArguments().getParcelable("arg_invite_link_data");
        if (parcelable != null) {
            this.A03 = (CommunityMessagingInviteLinkData) parcelable;
            Bundle bundleRequireArguments = requireArguments();
            Object obj = C0130x90520c17.class.getDeclaredField("CREATOR").get(null);
            if (!(obj instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj) == null) {
                thA0P = AbstractC22361AkM.A0i(C0130x90520c17.class);
                i = -1390080655;
            } else {
                Parcelable parcelableA0I = AbstractC22358AkJ.A0I(bundleRequireArguments, creator, C0130x90520c17.class, "arg_join_sheet_graph_ql_data");
                if (parcelableA0I != null) {
                    this.A02 = (C0130x90520c17) parcelableA0I;
                    this.A04 = (CommunityMessagingJoinFlowEntrypoint) requireArguments().getParcelable("arg_entrypoint");
                    this.A06 = requireArguments().getString("arg_entrypoint_logging");
                    Serializable serializable = requireArguments().getSerializable("arg_invite_send_source");
                    this.A00 = serializable instanceof Pj8 ? (Pj8) serializable : null;
                    A1Z(true);
                    EA6 ea6 = this.A01;
                    if (ea6 != null) {
                        ea6.CAl();
                    }
                    C0DX.A08(1901455154, iA02);
                    return;
                }
                thA0P = AnonymousClass001.A0P("Required value was null.");
                i = 176077751;
            }
        } else {
            thA0P = AnonymousClass001.A0P("Required value was null.");
            i = 319850083;
        }
        C0DX.A08(i, iA02);
        throw thA0P;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(2062435940);
        super.onDestroy();
        if (isAdded() && !isStateSaved()) {
            C27849D9s c27849D9s = (C27849D9s) C273418w.A0D(this.A07);
            CommunityMessagingInviteLinkData communityMessagingInviteLinkData = this.A03;
            if (communityMessagingInviteLinkData == null) {
                C24750yX.A0O("inviteLinkData");
                throw C0RU.createAndThrow();
            }
            Integer num = C0RG.A00;
            c27849D9s.A03(this.A00, communityMessagingInviteLinkData, this.A04, num, 1L);
        }
        C0DX.A08(-864967397, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        CommunityMessagingInviteLinkData communityMessagingInviteLinkData = this.A03;
        if (communityMessagingInviteLinkData == null) {
            C24750yX.A0O("inviteLinkData");
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("arg_invite_link_data", communityMessagingInviteLinkData);
    }
}
