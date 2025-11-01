package com.facebook.messaging.publicchats.join;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.invitelink.join.BaseGroupInviteLinkJoinFragment;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC50862Ofx;
import p000X.AnonymousClass001;
import p000X.C072509z;
import p000X.C0DX;
import p000X.C0K8;
import p000X.C0R7;
import p000X.C0X0;
import p000X.C18P;
import p000X.C1GB;
import p000X.C23370uy;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C2MQ;
import p000X.C30185ECc;
import p000X.C31903EvU;
import p000X.C31904EvV;
import p000X.C31920Evm;
import p000X.C31921Evn;
import p000X.C31922Evo;
import p000X.C32958Fg0;
import p000X.C34023G0q;
import p000X.C35032GjP;
import p000X.C35256Gop;
import p000X.C35258Gor;
import p000X.C36160HGz;
import p000X.C41681s6;
import p000X.ECF;
import p000X.ECJ;
import p000X.ECL;
import p000X.EnumC52332Tp;
import p000X.FLX;
import p000X.HH0;
import p000X.InterfaceC23460v8;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ChannelNotificationGroupInviteFragment extends BaseGroupInviteLinkJoinFragment {
    public static final /* synthetic */ C0K8[] A07 = {new C0R7(ChannelNotificationGroupInviteFragment.class, "channelId", "getChannelId()J", 0), new C072509z(ChannelNotificationGroupInviteFragment.class, "groupInviteLinkLogger", "getGroupInviteLinkLogger()Lcom/facebook/messaging/groups/invitelink/logs/GroupInviteLinkLogger;"), new C072509z(ChannelNotificationGroupInviteFragment.class, "socialChannelLogger", "getSocialChannelLogger()Lcom/facebook/messaging/publicchats/logger/DiscoverablePublicChatLogger;"), new C072509z(ChannelNotificationGroupInviteFragment.class, "broadcastChannelLogger", "getBroadcastChannelLogger()Lcom/facebook/messaging/publicchats/broadcastchats/logger/DiscoverablePublicBroadcastChatLogger;"), new C072509z(ChannelNotificationGroupInviteFragment.class, "discoverablePublicChatPerfLogger", "getDiscoverablePublicChatPerfLogger()Lcom/facebook/messaging/publicchats/logger/perf/DiscoverablePublicChatPerfLogger;")};
    public boolean A00;
    public boolean A01;
    public final InterfaceC23460v8 A06 = new C23370uy();
    public final C273418w A04 = C27791Ba.A01(this, 83093);
    public final C273418w A05 = C273518x.A00(100340);
    public final C273418w A02 = AbstractC22354AkF.A0I();
    public final C273418w A03 = C273518x.A00(68129);

    public static final long A06(ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment) {
        return AnonymousClass001.A07(channelNotificationGroupInviteFragment.A06.BMe(A07[0]));
    }

    public static final String A0B(ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment) {
        int i;
        if (channelNotificationGroupInviteFragment.A01) {
            i = 40;
        } else {
            if (channelNotificationGroupInviteFragment.A00) {
                return "public_chats:direct_invite_accept_notification";
            }
            i = 41;
        }
        return AbstractC50862Ofx.A00(i);
    }

    public static final void A0C(Context context, ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment) {
        ThreadKey threadKey = channelNotificationGroupInviteFragment.A1e().A05;
        if (threadKey != null) {
            EnumC52332Tp enumC52332Tp = ECF.A0h(channelNotificationGroupInviteFragment) == FLX.A05 ? EnumC52332Tp.A07 : EnumC52332Tp.A08;
            C2MQ c2mq = new C2MQ();
            ThreadKey threadKey2 = channelNotificationGroupInviteFragment.A1e().A05;
            if (threadKey2 == null) {
                throw AnonymousClass001.A0O();
            }
            ThreadSummary threadSummaryA05 = ECL.A05(enumC52332Tp, channelNotificationGroupInviteFragment, threadKey2, c2mq);
            C32958Fg0 c32958Fg0 = (C32958Fg0) AbstractC272018e.A07(context, 100072);
            FbUserSession fbUserSession = channelNotificationGroupInviteFragment.fbUserSession;
            C0X0 parentFragmentManager = channelNotificationGroupInviteFragment.getParentFragmentManager();
            c32958Fg0.A00(ECL.A03(parentFragmentManager, parentFragmentManager), fbUserSession, threadKey, threadSummaryA05);
        }
    }

    public static final void A0D(ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment, boolean z) {
        if (ECF.A0h(channelNotificationGroupInviteFragment) == FLX.A06) {
            ((C30185ECc) C273418w.A0D(channelNotificationGroupInviteFragment.A05)).A0F(channelNotificationGroupInviteFragment.fbUserSession, Long.valueOf(A06(channelNotificationGroupInviteFragment)), A0B(channelNotificationGroupInviteFragment), channelNotificationGroupInviteFragment.A1e().A0N, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        C31903EvU c31903EvU;
        if (ECJ.A1S(this)) {
            if (ECF.A0h(this) == FLX.A06) {
                FbUserSession fbUserSession = this.fbUserSession;
                GroupInviteLinkData groupInviteLinkDataA1e = A1e();
                MigColorScheme migColorSchemeA1U = A1U();
                HH0 hh0 = new HH0(this);
                C35032GjP c35032GjP = new C35032GjP(this, 4);
                C18P.A1J(fbUserSession, migColorSchemeA1U);
                C31922Evo c31922Evo = new C31922Evo();
                c31922Evo.A00 = fbUserSession;
                c31922Evo.A03 = groupInviteLinkDataA1e;
                c31922Evo.A04 = migColorSchemeA1U;
                c31922Evo.A01 = hh0;
                c31922Evo.A02 = c35032GjP;
                c31903EvU = c31922Evo;
            } else {
                if (ECF.A0h(this) != FLX.A05) {
                    throw AnonymousClass001.A0P("Invalid paused channel type when showing bottom sheet");
                }
                FbUserSession fbUserSession2 = this.fbUserSession;
                GroupInviteLinkData groupInviteLinkDataA1e2 = A1e();
                MigColorScheme migColorSchemeA1U2 = A1U();
                C36160HGz c36160HGz = new C36160HGz(this);
                C35032GjP c35032GjP2 = new C35032GjP(this, 3);
                AbstractC22357AkI.A1T(fbUserSession2, migColorSchemeA1U2, 3);
                C31920Evm c31920Evm = new C31920Evm();
                c31920Evm.A00 = fbUserSession2;
                c31920Evm.A03 = groupInviteLinkDataA1e2;
                c31920Evm.A04 = migColorSchemeA1U2;
                c31920Evm.A01 = c36160HGz;
                c31920Evm.A02 = c35032GjP2;
                c31903EvU = c31920Evm;
            }
        } else if (this.A00) {
            FbUserSession fbUserSession3 = this.fbUserSession;
            GroupInviteLinkData groupInviteLinkDataA1e3 = A1e();
            MigColorScheme migColorSchemeA1U3 = A1U();
            C34023G0q c34023G0q = new C34023G0q(this);
            C18P.A1J(fbUserSession3, migColorSchemeA1U3);
            C31904EvV c31904EvV = new C31904EvV();
            c31904EvV.A00 = fbUserSession3;
            c31904EvV.A01 = groupInviteLinkDataA1e3;
            c31904EvV.A03 = migColorSchemeA1U3;
            c31904EvV.A02 = c34023G0q;
            c31903EvU = c31904EvV;
        } else {
            if (!this.A01) {
                throw AnonymousClass001.A0P("Invalid channel invite type");
            }
            if (ECF.A0h(this) == FLX.A06) {
                FbUserSession fbUserSession4 = this.fbUserSession;
                GroupInviteLinkData groupInviteLinkDataA1e4 = A1e();
                MigColorScheme migColorSchemeA1U4 = A1U();
                C35258Gor c35258Gor = new C35258Gor(this);
                C18P.A1J(fbUserSession4, migColorSchemeA1U4);
                C31921Evn c31921Evn = new C31921Evn();
                c31921Evn.A00 = fbUserSession4;
                c31921Evn.A02 = groupInviteLinkDataA1e4;
                c31921Evn.A04 = migColorSchemeA1U4;
                c31921Evn.A03 = c35258Gor;
                c31921Evn.A01 = C273518x.A00(82004);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c31921Evn;
            }
            if (ECF.A0h(this) != FLX.A05) {
                throw AnonymousClass001.A0P("Invite is not a broadcast or social channel");
            }
            FbUserSession fbUserSession5 = this.fbUserSession;
            GroupInviteLinkData groupInviteLinkDataA1e5 = A1e();
            MigColorScheme migColorSchemeA1U5 = A1U();
            C35256Gop c35256Gop = new C35256Gop(this);
            C18P.A1J(fbUserSession5, migColorSchemeA1U5);
            C31903EvU c31903EvU2 = new C31903EvU();
            c31903EvU2.A00 = fbUserSession5;
            c31903EvU2.A01 = groupInviteLinkDataA1e5;
            c31903EvU2.A03 = migColorSchemeA1U5;
            c31903EvU2.A02 = c35256Gop;
            c31903EvU = c31903EvU2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31903EvU;
    }

    @Override // com.facebook.messaging.groups.invitelink.join.BaseGroupInviteLinkJoinFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        int iA02 = C0DX.A02(1234975249);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        this.A00 = bundle2 != null ? bundle2.getBoolean("arg_is_channel_direct_invite") : false;
        Bundle bundle3 = this.mArguments;
        this.A01 = bundle3 != null ? bundle3.getBoolean("arg_is_new_channel_notif") : false;
        Bundle bundle4 = this.mArguments;
        if (bundle4 == null || (string = bundle4.getString("arg_channel_id")) == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-1579295785, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A06.D61(Long.valueOf(Long.parseLong(string)), A07[0]);
        C0DX.A08(-2085922692, iA02);
    }
}
