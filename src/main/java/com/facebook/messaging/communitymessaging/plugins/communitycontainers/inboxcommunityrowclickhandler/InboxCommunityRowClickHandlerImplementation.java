package com.facebook.messaging.communitymessaging.plugins.communitycontainers.inboxcommunityrowclickhandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communitycontainers.model.SingleUnreadCommunityChannelMetadata;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.invitestatus.CommunityInviteStatusMetadata;
import java.util.HashSet;
import p000X.AbstractC10740Re;
import p000X.AbstractC165627oS;
import p000X.AbstractC181028fT;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22363AkO;
import p000X.AbstractC26325Cbc;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass289;
import p000X.BRJ;
import p000X.BVr;
import p000X.C0X0;
import p000X.C127065yn;
import p000X.C127075yo;
import p000X.C127085yp;
import p000X.C1736889c;
import p000X.C18M;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27797D4s;
import p000X.C27838D8y;
import p000X.C29B;
import p000X.C2KN;
import p000X.C2KO;
import p000X.C34491e2;
import p000X.C35811gf;
import p000X.C35821gg;
import p000X.C62112rg;
import p000X.C70203Jt;
import p000X.C77763jN;
import p000X.CKX;
import p000X.EnumC182918jA;
import p000X.EnumC28011By;
import p000X.EnumC28021Bz;
import p000X.EnumC35341fo;
import p000X.GA2;
import p000X.InterfaceC88804Cb;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class InboxCommunityRowClickHandlerImplementation {
    public Context A00;
    public AbstractC10740Re A01;
    public C0X0 A02;
    public FbUserSession A03;
    public CallerContext A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public InterfaceC88804Cb A08;
    public C29B A09;
    public C77763jN A0A;
    public String A0B;

    public final void A00() {
        BVr bVr;
        ThreadSummary threadSummary = this.A09.A01;
        ThreadKey threadKey = threadSummary.A0i;
        long jA0w = threadKey.A0w();
        long j = threadSummary.A06;
        String str = threadSummary.A1s;
        if (str == null) {
            str = "";
        }
        HeterogeneousMap heterogeneousMapB06 = threadSummary.B06();
        SingleUnreadCommunityChannelMetadata singleUnreadCommunityChannelMetadata = (SingleUnreadCommunityChannelMetadata) heterogeneousMapB06.A00(SingleUnreadCommunityChannelMetadata.A01);
        ThreadSummary threadSummary2 = singleUnreadCommunityChannelMetadata != null ? singleUnreadCommunityChannelMetadata.A00 : null;
        CommunityInviteStatusMetadata communityInviteStatusMetadata = (CommunityInviteStatusMetadata) heterogeneousMapB06.A00(CommunityInviteStatusMetadata.A02);
        EnumC182918jA enumC182918jAA00 = AbstractC181028fT.A00(communityInviteStatusMetadata != null ? Integer.valueOf(communityInviteStatusMetadata.A00) : null);
        if (enumC182918jAA00 != null) {
            AnonymousClass289 anonymousClass289 = BVr.A06;
            String strValueOf = String.valueOf(j);
            Long l = communityInviteStatusMetadata != null ? communityInviteStatusMetadata.A01 : null;
            C24750yX.A0G(strValueOf, 3);
            bVr = new BVr();
            bVr.A01 = enumC182918jAA00;
            bVr.A00 = jA0w;
            bVr.A05 = strValueOf;
            bVr.A03 = l;
            bVr.A04 = null;
            bVr.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            bVr = null;
        }
        String strValueOf2 = String.valueOf(j);
        ParcelableSecondaryData parcelableSecondaryDataA00 = C27797D4s.A00(new CommunityExtraData(null, null, false, null, null, null, strValueOf2, null, jA0w), new C27797D4s());
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C70203Jt c70203Jt = new C70203Jt(EnumC28011By.A0E, threadKey, parcelableSecondaryDataA00, null, str, AbstractC93764aE.A0e("folderName", hashSetA0x, hashSetA0x), true, false);
        C35821gg c35821ggA00 = C35811gf.A00();
        if (bVr != null) {
            c35821ggA00.A01(BVr.A06, bVr);
        }
        BRJ brj = new BRJ(null, CKX.A04, null, new CommunityDrawerFolderKey(null, strValueOf2, jA0w), c35821ggA00.A00(), null, str, null);
        if (enumC182918jAA00 == EnumC182918jA.A03 && bVr != null) {
            AbstractC26325Cbc.A00(this.A00, this.A02, this.A03, bVr, CommunityMessagingJoinFlowEntrypoint.A06);
            C273418w.A0G(this.A07);
            AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(jA0w), strValueOf2, null, null, null, "messenger_inbox", "invite_community_container_bump", null, null, null));
        } else if (enumC182918jAA00 == EnumC182918jA.A05 && C24750yX.areEqual(this.A0B, C34491e2.__redex_internal_original_name) && bVr != null) {
            AbstractC26325Cbc.A00(this.A00, this.A02, this.A03, bVr, CommunityMessagingJoinFlowEntrypoint.A05);
        } else {
            EnumC28021Bz enumC28021Bz = enumC182918jAA00 == EnumC182918jA.A02 ? EnumC28021Bz.A0b : null;
            Long lValueOf = Long.valueOf(j);
            if (threadSummary2 != null) {
                C27838D8y c27838D8y = (C27838D8y) C273418w.A0D(this.A06);
                InterfaceC88804Cb interfaceC88804Cb = this.A08;
                C29B c29b = this.A09;
                C1736889c c1736889c = new C1736889c(c29b.A02, enumC28021Bz, Integer.valueOf(c29b.AxD().A01), lValueOf, c29b.A03());
                C24750yX.A0G(interfaceC88804Cb, 0);
                C27838D8y.A00(c27838D8y, interfaceC88804Cb, AbstractC22352AkD.A0b(threadSummary2), threadSummary2.A0g, threadSummary2, null, c1736889c);
            } else if (C24750yX.areEqual(this.A0B, C34491e2.__redex_internal_original_name)) {
                this.A08.DAV(c70203Jt);
            } else {
                ((GA2) C273418w.A0D(this.A05)).A00(this.A03, EnumC35341fo.A06, String.valueOf(lValueOf), "messenger_inbox");
                this.A08.CfY(brj);
            }
        }
        C273418w.A0G(this.A07);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(this.A03, 0), C18M.A00(97));
        if (c62112rgA0A.isSampled()) {
            C127065yn c127065yn = new C127065yn();
            c127065yn.A01(C2KN.A0C, "major_surface");
            c127065yn.A01(C2KO.A0O, "minor_surface");
            C127075yo c127075yo = new C127075yo();
            AbstractC22358AkJ.A16(c127075yo, jA0w);
            AbstractC22363AkO.A1A(new C127085yp(), c127075yo, c127065yn, c62112rgA0A, "community");
        }
    }
}
