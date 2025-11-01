package com.facebook.messaging.groups.invitelink.join;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.broadcastchats.join.DiscoverablePublicBroadcastChatJoinNuxFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0X0;
import p000X.C179708cY;
import p000X.C18O;
import p000X.C18P;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27777D3q;
import p000X.C2MQ;
import p000X.C30185ECc;
import p000X.C31898EvP;
import p000X.C31903EvU;
import p000X.C31920Evm;
import p000X.C31921Evn;
import p000X.C31922Evo;
import p000X.C32958Fg0;
import p000X.C33768FvP;
import p000X.C35031GjO;
import p000X.C35032GjP;
import p000X.C35255Goo;
import p000X.C35257Goq;
import p000X.C41681s6;
import p000X.ECF;
import p000X.ECI;
import p000X.ECJ;
import p000X.ECL;
import p000X.EnumC113315Th;
import p000X.EnumC52332Tp;
import p000X.FLX;
import p000X.HIq;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GroupInviteLinkJoinFragment extends BaseGroupInviteLinkJoinFragment {
    public C273418w A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public String A04;

    public static final void A06(Context context, GroupInviteLinkJoinFragment groupInviteLinkJoinFragment) {
        ThreadKey threadKey = groupInviteLinkJoinFragment.A1e().A05;
        if (threadKey != null) {
            EnumC52332Tp enumC52332Tp = ECF.A0h(groupInviteLinkJoinFragment) == FLX.A06 ? EnumC52332Tp.A08 : EnumC52332Tp.A07;
            C2MQ c2mq = new C2MQ();
            ThreadKey threadKey2 = groupInviteLinkJoinFragment.A1e().A05;
            if (threadKey2 == null) {
                throw AnonymousClass001.A0O();
            }
            ThreadSummary threadSummaryA05 = ECL.A05(enumC52332Tp, groupInviteLinkJoinFragment, threadKey2, c2mq);
            C272118f.A01(67424);
            C32958Fg0 c32958Fg0 = (C32958Fg0) AbstractC272018e.A07(context, 100072);
            FbUserSession fbUserSession = groupInviteLinkJoinFragment.fbUserSession;
            C0X0 parentFragmentManager = groupInviteLinkJoinFragment.getParentFragmentManager();
            c32958Fg0.A01(ECL.A03(parentFragmentManager, parentFragmentManager), fbUserSession, threadKey, threadSummaryA05, EnumC113315Th.A0N);
        }
    }

    public static final void A0B(GroupInviteLinkJoinFragment groupInviteLinkJoinFragment) {
        C273418w.A0G(groupInviteLinkJoinFragment.A03);
    }

    public static final void A0C(GroupInviteLinkJoinFragment groupInviteLinkJoinFragment, String str) {
        groupInviteLinkJoinFragment.A1f();
        groupInviteLinkJoinFragment.A1i(str, groupInviteLinkJoinFragment.A04, new HIq(groupInviteLinkJoinFragment, 1), new HIq(groupInviteLinkJoinFragment, 2));
    }

    public static final void A0D(GroupInviteLinkJoinFragment groupInviteLinkJoinFragment, boolean z) {
        if (ECF.A0h(groupInviteLinkJoinFragment) == FLX.A06) {
            ((C30185ECc) C273418w.A0D(groupInviteLinkJoinFragment.A01)).A0F(groupInviteLinkJoinFragment.fbUserSession, ECI.A0t(groupInviteLinkJoinFragment.A1e().A05), groupInviteLinkJoinFragment.A04, groupInviteLinkJoinFragment.A1e().A0N, z);
        }
        C179708cY c179708cY = (C179708cY) C273418w.A0D(groupInviteLinkJoinFragment.A02);
        if (C179708cY.A00(c179708cY).isMarkerOn(946996509)) {
            C179708cY.A00(c179708cY).markerPoint(946996509, "channel_join_mutation_end");
        }
    }

    @Override // com.facebook.messaging.groups.invitelink.join.BaseGroupInviteLinkJoinFragment, p000X.AbstractC48312Ay, p000X.C4C1
    public void A1F(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) {
        C24750yX.A0G(layoutInflater, 0);
        super.A1F(bundle, layoutInflater, view, viewGroup);
        C27777D3q c27777D3q = DiscoverablePublicBroadcastChatJoinNuxFragment.A02;
        requireContext();
        c27777D3q.A01(getParentFragmentManager(), A1e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        C31898EvP c31898EvP;
        if (ECF.A0h(this) == FLX.A06) {
            if (ECJ.A1S(this)) {
                FbUserSession fbUserSession = this.fbUserSession;
                GroupInviteLinkData groupInviteLinkDataA1e = A1e();
                MigColorScheme migColorSchemeA1U = A1U();
                C35031GjO c35031GjO = new C35031GjO(this, 1);
                C35032GjP c35032GjP = new C35032GjP(this, 1);
                C18O.A1L(fbUserSession, 1, migColorSchemeA1U);
                C31922Evo c31922Evo = new C31922Evo();
                c31922Evo.A00 = fbUserSession;
                c31922Evo.A03 = groupInviteLinkDataA1e;
                c31922Evo.A04 = migColorSchemeA1U;
                c31922Evo.A01 = c35031GjO;
                c31922Evo.A02 = c35032GjP;
                c31898EvP = c31922Evo;
            } else {
                FbUserSession fbUserSession2 = this.fbUserSession;
                GroupInviteLinkData groupInviteLinkDataA1e2 = A1e();
                MigColorScheme migColorSchemeA1U2 = A1U();
                C35257Goq c35257Goq = new C35257Goq(this);
                C18P.A1J(fbUserSession2, migColorSchemeA1U2);
                C31921Evn c31921Evn = new C31921Evn();
                c31921Evn.A00 = fbUserSession2;
                c31921Evn.A02 = groupInviteLinkDataA1e2;
                c31921Evn.A04 = migColorSchemeA1U2;
                c31921Evn.A03 = c35257Goq;
                c31921Evn.A01 = C273518x.A00(82004);
                c31898EvP = c31921Evn;
            }
        } else if (ECF.A0h(this) != FLX.A05) {
            FbUserSession fbUserSession3 = this.fbUserSession;
            GroupInviteLinkData groupInviteLinkDataA1e3 = A1e();
            MigColorScheme migColorSchemeA1U3 = A1U();
            C33768FvP c33768FvP = new C33768FvP(this);
            C18P.A1J(fbUserSession3, migColorSchemeA1U3);
            C31898EvP c31898EvP2 = new C31898EvP();
            c31898EvP2.A00 = fbUserSession3;
            c31898EvP2.A02 = groupInviteLinkDataA1e3;
            c31898EvP2.A03 = migColorSchemeA1U3;
            c31898EvP2.A01 = c33768FvP;
            c31898EvP = c31898EvP2;
        } else if (ECJ.A1S(this)) {
            FbUserSession fbUserSession4 = this.fbUserSession;
            GroupInviteLinkData groupInviteLinkDataA1e4 = A1e();
            MigColorScheme migColorSchemeA1U4 = A1U();
            C35031GjO c35031GjO2 = new C35031GjO(this, 0);
            C35032GjP c35032GjP2 = new C35032GjP(this, 0);
            C18P.A1J(fbUserSession4, migColorSchemeA1U4);
            C31920Evm c31920Evm = new C31920Evm();
            c31920Evm.A00 = fbUserSession4;
            c31920Evm.A03 = groupInviteLinkDataA1e4;
            c31920Evm.A04 = migColorSchemeA1U4;
            c31920Evm.A01 = c35031GjO2;
            c31920Evm.A02 = c35032GjP2;
            c31898EvP = c31920Evm;
        } else {
            FbUserSession fbUserSession5 = this.fbUserSession;
            GroupInviteLinkData groupInviteLinkDataA1e5 = A1e();
            MigColorScheme migColorSchemeA1U5 = A1U();
            C35255Goo c35255Goo = new C35255Goo(this);
            C18P.A1J(fbUserSession5, migColorSchemeA1U5);
            C31903EvU c31903EvU = new C31903EvU();
            c31903EvU.A00 = fbUserSession5;
            c31903EvU.A01 = groupInviteLinkDataA1e5;
            c31903EvU.A03 = migColorSchemeA1U5;
            c31903EvU.A02 = c35255Goo;
            c31898EvP = c31903EvU;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31898EvP;
    }
}
