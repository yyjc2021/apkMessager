package p000X;

import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.DirectAddDisclosureBottomSheetFragment;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.model.DisclosureBottomSheetParentSurface;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.invitestatus.CommunityInviteStatusMetadata;

/* renamed from: X.D3w, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27780D3w {
    public static final C27780D3w A00 = new C27780D3w();

    public final void A00(C0X0 c0x0, E7O e7o, ThreadSummary threadSummary, EnumC28021Bz enumC28021Bz, String str, boolean z) {
        CommunityInviteStatusMetadata communityInviteStatusMetadata = (CommunityInviteStatusMetadata) threadSummary.B06().A00(CommunityInviteStatusMetadata.A02);
        EnumC182918jA enumC182918jAA00 = AbstractC181028fT.A00(communityInviteStatusMetadata != null ? Integer.valueOf(communityInviteStatusMetadata.A00) : null);
        if (ThreadKey.A0a(threadSummary.A0i) && enumC28021Bz == EnumC28021Bz.A0b && enumC182918jAA00 == EnumC182918jA.A02 && z && c0x0 != null && !c0x0.A1S() && !c0x0.A0B) {
            DirectAddDisclosureBottomSheetFragment.A0C.A00(c0x0, e7o, DisclosureBottomSheetParentSurface.A02, Long.valueOf(threadSummary.A06), str, AbstractC22360AkL.A09(threadSummary.A0g));
        }
    }
}
