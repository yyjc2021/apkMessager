package p000X;

import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.invitestatus.CommunityInviteStatusMetadata;
import java.util.LinkedHashMap;

/* renamed from: X.D8y */
/* loaded from: classes6.dex */
public final class C27838D8y {
    public final C273418w A00 = AbstractC22354AkF.A0S();

    public static final void A00(C27838D8y c27838D8y, InterfaceC88804Cb interfaceC88804Cb, ThreadKey threadKey, ThreadKey threadKey2, ThreadSummary threadSummary, C29B c29b, C1736889c c1736889c) {
        EnumC28021Bz enumC28021Bz;
        String str;
        String str2;
        ThreadSummary threadSummary2;
        HeterogeneousMap heterogeneousMapB06;
        CommunityInviteStatusMetadata communityInviteStatusMetadata;
        if (c1736889c.A00 == EnumC35341fo.A0A) {
            enumC28021Bz = c1736889c.A01;
            if (enumC28021Bz == null) {
                enumC28021Bz = EnumC28021Bz.A0c;
            }
            str2 = "messenger_inbox";
            str = "messenger_inbox";
        } else {
            enumC28021Bz = EnumC28021Bz.A0X;
            str = "channel_open_channel_list";
            str2 = "messenger";
        }
        if (AbstractC181028fT.A00((c29b == null || (threadSummary2 = c29b.A01) == null || (heterogeneousMapB06 = threadSummary2.B06()) == null || (communityInviteStatusMetadata = (CommunityInviteStatusMetadata) heterogeneousMapB06.A00(CommunityInviteStatusMetadata.A02)) == null) ? null : Integer.valueOf(communityInviteStatusMetadata.A00)) == EnumC182918jA.A02) {
            enumC28021Bz = EnumC28021Bz.A0b;
        }
        c27838D8y.A01(interfaceC88804Cb, threadKey, threadKey2, threadSummary, c29b, c1736889c, enumC28021Bz, null, str, str2);
    }

    private final void A01(InterfaceC88804Cb interfaceC88804Cb, ThreadKey threadKey, ThreadKey threadKey2, ThreadSummary threadSummary, C29B c29b, C1736889c c1736889c, EnumC28021Bz enumC28021Bz, ThreadPreviewParams threadPreviewParams, String str, String str2) {
        String str3 = str2;
        long jA09 = AbstractC93754aD.A09(c1736889c.A03);
        if (enumC28021Bz != EnumC28021Bz.A0e) {
            String strA0g = threadKey2 != null ? C18O.A0g(threadKey2) : null;
            LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b("left_nav", "2"));
            C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(this.A00);
            String strValueOf = String.valueOf(jA09);
            String strA0g2 = C18O.A0g(threadKey);
            if (str2 == null) {
                str3 = "messenger";
            }
            c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf, strA0g2, null, str, str3, "thread_open", null, null, linkedHashMapA07));
        }
        NavigationTrigger navigationTriggerA02 = c29b != null ? C84p.A02(c29b, null, "community_list") : null;
        C141006ie c141006ie = new C141006ie();
        c141006ie.A08 = threadKey;
        c141006ie.A09 = navigationTriggerA02;
        c141006ie.A02(enumC28021Bz);
        c141006ie.A04 = jA09;
        c141006ie.A0F = threadPreviewParams;
        ThreadViewParams threadViewParams = new ThreadViewParams(c141006ie);
        if (threadSummary == null) {
            interfaceC88804Cb.Cg9(c29b, threadViewParams);
        } else {
            interfaceC88804Cb.CgD(threadSummary, c1736889c, threadViewParams);
        }
    }

    public final void A02(InterfaceC88804Cb interfaceC88804Cb, C29B c29b, long j) {
        C24750yX.A0I(interfaceC88804Cb, c29b);
        C1736889c c1736889c = new C1736889c(c29b.A02, null, Integer.valueOf(c29b.AxD().A01), Long.valueOf(j), c29b.A03());
        ThreadSummary threadSummary = c29b.A01;
        A00(this, interfaceC88804Cb, AbstractC22352AkD.A0b(threadSummary), threadSummary.A0g, null, c29b, c1736889c);
    }

    public final void A03(InterfaceC88804Cb interfaceC88804Cb, C29B c29b, EnumC28021Bz enumC28021Bz, ThreadPreviewParams threadPreviewParams, long j) {
        C18P.A1I(interfaceC88804Cb, c29b);
        C1736889c c1736889c = new C1736889c(c29b.A02, null, Integer.valueOf(c29b.AxD().A01), Long.valueOf(j), c29b.A03());
        ThreadSummary threadSummary = c29b.A01;
        A01(interfaceC88804Cb, AbstractC22352AkD.A0b(threadSummary), threadSummary.A0g, null, c29b, c1736889c, enumC28021Bz, threadPreviewParams, "channel_open_channel_list", null);
    }
}
