package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.events.creation.CommunityMessagingEventCreationViewData$CommunityInfo;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DfR */
/* loaded from: classes6.dex */
public final class RunnableC28704DfR implements Runnable {
    public static final String __redex_internal_original_name = "BaseEventCreationFragment$eventCreationStatusListener$1$onCreationSuccess$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ B4N A01;

    public RunnableC28704DfR(B4N b4n, long j) {
        this.A01 = b4n;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        CommunityMessagingEventCreationViewData$CommunityInfo communityMessagingEventCreationViewData$CommunityInfo;
        Long lA0g;
        B4N b4n = this.A01;
        long j = this.A00;
        if (b4n instanceof C25664C0w) {
            C25664C0w c25664C0w = (C25664C0w) b4n;
            View view = c25664C0w.A00;
            if (view != null) {
                view.post(new RunnableC28588DdG(c25664C0w));
                return;
            }
            str = "containerView";
        } else {
            C25663C0v c25663C0v = (C25663C0v) b4n;
            if (D9H.A00(c25663C0v).A0A) {
                C25663C0v.A02(c25663C0v);
                C1289265n c1289265n = (C1289265n) AbstractC22356AkH.A0l(c25663C0v, 68269);
                String str2 = c25663C0v.A03;
                if (str2 == null || (lA0g = AbstractC18180ln.A0g(str2)) == null) {
                    return;
                }
                c1289265n.A06(ThreadKey.A05(lA0g.longValue()), "standalone_event_association");
                return;
            }
            EAU eau = ((B4N) c25663C0v).A03;
            if (eau != null) {
                Parcelable parcelableBFK = eau.BFK();
                String str3 = (!(parcelableBFK instanceof CommunityMessagingEventCreationViewData$CommunityInfo) || (communityMessagingEventCreationViewData$CommunityInfo = (CommunityMessagingEventCreationViewData$CommunityInfo) parcelableBFK) == null) ? null : communityMessagingEventCreationViewData$CommunityInfo.A00;
                CWy cWy = (CWy) AbstractC165617oR.A0l(c25663C0v, 82570);
                FbUserSession fbUserSession = c25663C0v.A00;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    Context contextRequireContext = c25663C0v.requireContext();
                    ThreadKey threadKeyA05 = ThreadKey.A05(j);
                    InterfaceC875145m interfaceC875145m = c25663C0v.A01;
                    if (interfaceC875145m == null) {
                        str = "contentViewManager";
                    } else {
                        Long lValueOf = Long.valueOf(((B4N) c25663C0v).A00);
                        CommunityChannelPrivacyType communityChannelPrivacyType = CommunityChannelPrivacyType.PUBLIC;
                        LithoView lithoView = c25663C0v.A02;
                        if (lithoView != null) {
                            cWy.A00(contextRequireContext, lithoView, fbUserSession, interfaceC875145m, communityChannelPrivacyType, threadKeyA05, lValueOf, C25663C0v.__redex_internal_original_name, str3, C25663C0v.__redex_internal_original_name, null);
                            return;
                        }
                        str = "titlebarView";
                    }
                }
            } else {
                str = "eventCreationViewData";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
