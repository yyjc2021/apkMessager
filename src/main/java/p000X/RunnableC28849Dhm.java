package p000X;

import android.os.Bundle;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.messaging.communitymessaging.invitelink.CommunityMessagingInviteLinkJoinBottomSheetFragment;
import com.facebook.messaging.communitymessaging.invitelink.joinv2.graphqlfetcher.C0130x90520c17;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Dhm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28849Dhm implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMessagingJoinFlowHandler$initiateJoinFlow$1$1";
    public final /* synthetic */ DAS A00;
    public final /* synthetic */ CCR A01;
    public final /* synthetic */ SettableFuture A02;
    public final /* synthetic */ Long A03;

    public RunnableC28849Dhm(DAS das, CCR ccr, SettableFuture settableFuture, Long l) {
        this.A02 = settableFuture;
        this.A00 = das;
        this.A01 = ccr;
        this.A03 = l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0130x90520c17 c0130x90520c17 = (C0130x90520c17) this.A02.get();
        if (c0130x90520c17 != null) {
            DAS das = this.A00;
            CCR ccr = this.A01;
            Long l = this.A03;
            CommunityMessagingInviteLinkData communityMessagingInviteLinkDataA00 = C27781D3x.A00.A00(ccr);
            D88 d88 = EBG.A01;
            CommunityMessagingInviteLinkData communityMessagingInviteLinkDataA002 = D88.A00(communityMessagingInviteLinkDataA00, l, null);
            CHG chg = MigBottomSheetDialogFragment.A00;
            EA6 ea6 = das.A0E;
            CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint = das.A0H;
            String str = das.A0I;
            Pj8 pj8 = das.A02;
            C24750yX.A0G(communityMessagingInviteLinkDataA002, 0);
            CommunityMessagingInviteLinkJoinBottomSheetFragment communityMessagingInviteLinkJoinBottomSheetFragment = new CommunityMessagingInviteLinkJoinBottomSheetFragment();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("arg_invite_link_data", communityMessagingInviteLinkDataA002);
            bundleA0G.putParcelable("arg_join_sheet_graph_ql_data", new OpaqueParcelable(c0130x90520c17));
            bundleA0G.putParcelable("arg_entrypoint", communityMessagingJoinFlowEntrypoint);
            bundleA0G.putString("arg_entrypoint_logging", str);
            bundleA0G.putSerializable("arg_invite_send_source", pj8);
            communityMessagingInviteLinkJoinBottomSheetFragment.A01 = ea6;
            communityMessagingInviteLinkJoinBottomSheetFragment.setArguments(bundleA0G);
            C0X0 c0x0 = das.A01;
            C24750yX.A0G(c0x0, 0);
            if (C0A8.A01(c0x0) && c0x0.A0a("CommunityMessagingInviteLinkJoinBottomSheetFragment") == null) {
                communityMessagingInviteLinkJoinBottomSheetFragment.A0x(c0x0, "CommunityMessagingInviteLinkJoinBottomSheetFragment");
            }
        }
    }
}
