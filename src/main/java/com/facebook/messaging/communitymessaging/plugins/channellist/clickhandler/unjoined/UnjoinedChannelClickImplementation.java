package com.facebook.messaging.communitymessaging.plugins.channellist.clickhandler.unjoined;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.channels.pause.joinsheet.fragment.PausedChannelJoinSheetFragment;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.communitymessagingdisabling.communitymessagingdisablingbottomsheet.CommunityMessagingDisablingBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.threadfull.bottomsheet.CommunityMessagingThreadFullBottomSheetFragment;
import com.facebook.messaging.communitymessaging.threadfull.model.CommunityMessagingThreadFullData;
import com.facebook.messaging.communitymessaging.threadfull.model.ThreadFullnessState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Collections;
import java.util.HashSet;
import p000X.AbstractC071909t;
import p000X.AbstractC165627oS;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22362AkN;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC52392Tx;
import p000X.AbstractC68783Db;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C18N;
import p000X.C22592AoB;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27782D3y;
import p000X.C29B;
import p000X.C2Mz;
import p000X.C2N6;
import p000X.C2P5;
import p000X.C52712Wn;
import p000X.C52952Xu;
import p000X.CHG;
import p000X.CL6;
import p000X.D0E;
import p000X.D3K;
import p000X.InterfaceC875145m;
import p000X.InterfaceC88804Cb;
import p000X.Pj8;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class UnjoinedChannelClickImplementation {
    public Context A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public InterfaceC875145m A04;
    public C273418w A05;
    public C273418w A06;
    public InterfaceC88804Cb A07;
    public C29B A08;

    /* JADX WARN: Removed duplicated region for block: B:71:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00() {
        boolean z;
        C29B c29b = this.A08;
        ThreadSummary threadSummary = c29b.A01;
        String str = threadSummary.A1s;
        if (str == null || str.length() == 0) {
            return;
        }
        ThreadKey threadKey = threadSummary.A0g;
        Long lA0k = threadKey != null ? AbstractC22356AkH.A0k(threadKey) : null;
        long j = threadSummary.A06;
        C52712Wn c52712Wn = (C52712Wn) AbstractC29061Hl.A06(this.A03, 67855);
        AbstractC272018e.A05(67868);
        Uri uri = threadSummary.A0S;
        if (lA0k == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        long jLongValue = lA0k.longValue();
        boolean zA00 = c52712Wn.A00(0, jLongValue);
        if (C2P5.A0B(threadSummary)) {
            z = AbstractC52392Tx.A02(threadSummary) ? false : true;
        }
        if (C52952Xu.A00(threadSummary) && !zA00) {
            CHG chg = MigBottomSheetDialogFragment.A00;
            C0X0 c0x0 = this.A01;
            C24750yX.A0G(c0x0, 0);
            Bundle bundleA00 = AbstractC071909t.A00(AbstractC22356AkH.A1b("arg_bottom_sheet_channel_name", str, C18N.A17("arg_picture_uri", uri)));
            PausedChannelJoinSheetFragment pausedChannelJoinSheetFragment = new PausedChannelJoinSheetFragment();
            pausedChannelJoinSheetFragment.setArguments(bundleA00);
            pausedChannelJoinSheetFragment.A0x(c0x0, "PausedChannelJoinSheet");
            return;
        }
        ThreadSummary threadSummary2 = c29b.A01;
        if (threadSummary2.BIs() != ThreadFullnessState.A05 || !c52712Wn.A00(63, jLongValue)) {
            if (AbstractC52392Tx.A02(threadSummary)) {
                D3K d3k = (D3K) C273418w.A0D(this.A05);
                C0X0 c0x02 = this.A01;
                C24750yX.A0G(c0x02, 1);
                C273318u.A06(d3k.A00.A00.A00, 82251);
                D0E.A00(c0x02, threadSummary);
            } else {
                HeterogeneousMap heterogeneousMapB06 = threadSummary.B06();
                C24750yX.A0C(heterogeneousMapB06);
                if (AbstractC68783Db.A00(heterogeneousMapB06)) {
                    C27782D3y.A00.A00(this.A01, null, CommunityMessagingDisablingBottomSheetDialogFragment.A06, jLongValue, j);
                } else {
                    CL6 cl6 = (threadSummary.Aqk().A05 != C2Mz.A02 || zA00 || C2P5.A0B(threadSummary)) ? CL6.A03 : CL6.A05;
                    D3K d3k2 = (D3K) C273418w.A0D(this.A05);
                    D3K.A00(this.A00, this.A01, this.A02, Pj8.A0u, this.A03, d3k2, cl6, null, this.A08.A01, C0RG.A00, "channel_list", C22592AoB.A00(this, 39));
                }
            }
            if (z) {
                AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary2), AbstractC22353AkE.A0y(threadSummary2), AbstractC22353AkE.A0x(threadSummary2.A0i), null, "channel_item", "chat_row", "invited_chat_tapped", "channel_list", null, null));
                return;
            }
            return;
        }
        CHG chg2 = MigBottomSheetDialogFragment.A00;
        InterfaceC875145m interfaceC875145m = this.A04;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        if (uri == null) {
            uri = Uri.EMPTY;
        }
        C2N6.A07(uri, "channelImageUri");
        HashSet hashSetA0e = AbstractC93764aE.A0e("channelImageUri", hashSetA0x, hashSetA0x);
        boolean zA002 = c52712Wn.A00(0, jLongValue);
        boolean zA003 = c52712Wn.A00(32, jLongValue);
        CommunityMessagingThreadFullData communityMessagingThreadFullData = new CommunityMessagingThreadFullData();
        communityMessagingThreadFullData.A05 = zA002;
        communityMessagingThreadFullData.A06 = zA003;
        communityMessagingThreadFullData.A02 = uri;
        communityMessagingThreadFullData.A03 = str;
        communityMessagingThreadFullData.A00 = jLongValue;
        communityMessagingThreadFullData.A01 = j;
        communityMessagingThreadFullData.A04 = Collections.unmodifiableSet(hashSetA0e);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0G(interfaceC875145m, 0);
        CommunityMessagingThreadFullBottomSheetFragment communityMessagingThreadFullBottomSheetFragment = new CommunityMessagingThreadFullBottomSheetFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("arg_data", communityMessagingThreadFullData);
        communityMessagingThreadFullBottomSheetFragment.setArguments(bundleA0G);
        communityMessagingThreadFullBottomSheetFragment.A00 = interfaceC875145m;
        C0X0 c0x03 = this.A01;
        C24750yX.A0G(c0x03, 0);
        if (c0x03.A0a("CommunityMessagingThreadFullBottomSheetFragment") == null) {
            communityMessagingThreadFullBottomSheetFragment.A0x(c0x03, "CommunityMessagingThreadFullBottomSheetFragment");
        }
    }
}
