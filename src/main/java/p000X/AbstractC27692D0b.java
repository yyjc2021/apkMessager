package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.D0b */
/* loaded from: classes6.dex */
public abstract class AbstractC27692D0b {
    @NeverInline
    public static final void A00(Context context, FbUserSession fbUserSession, EnumC93794aH enumC93794aH, String str) {
        C24750yX.A0G(fbUserSession, 0);
        try {
            AbstractC22359AkK.A0d().A0L(context, AbstractC93734aB.A0F(AbstractC10760Rg.A0Z("https://facebook.com", str)), fbUserSession, enumC93794aH);
        } catch (SecurityException e) {
            C18960nH.A0J("HighlightsTabNavigationUtils", "navigateToFBPost - SecurityException", e);
        }
    }

    public static final void A01(C22485AmP c22485AmP, HighlightsFeedContent highlightsFeedContent, String str, boolean z) {
        C24750yX.A0I(highlightsFeedContent, c22485AmP);
        CLU cluA00 = AbstractC27691D0a.A00(highlightsFeedContent);
        if (cluA00 != null) {
            if (cluA00 == CLU.A0N) {
                Long l = highlightsFeedContent.A0L;
                FriendsTabFragment friendsTabFragment = c22485AmP.A00;
                if (friendsTabFragment.mListener == null || l == null) {
                    return;
                }
                ThreadKey threadKeyA07 = ThreadKey.A07(l.longValue());
                NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03(ECE.A00(535));
                ((C118315hS) C272118f.A01(68126)).A0D(friendsTabFragment.A03, EnumC28201Db.A0O, EnumC28021Bz.A17, l);
                friendsTabFragment.mListener.CIS(threadKeyA07, navigationTriggerA03, Boolean.valueOf(AbstractC26642ChB.A00.A00(highlightsFeedContent)), highlightsFeedContent.A0Y.trim());
                return;
            }
            if (cluA00 != CLU.A0A) {
                c22485AmP.A02(highlightsFeedContent, null, str);
                return;
            }
            Long l2 = highlightsFeedContent.A0L;
            EA8 ea8 = c22485AmP.A00.mListener;
            if (ea8 == null || l2 == null) {
                return;
            }
            ea8.CIL(ThreadKey.A07(l2.longValue()), NavigationTrigger.A03("highlights_tab_joined_channels_trigger"), Boolean.valueOf(AbstractC26642ChB.A00.A00(highlightsFeedContent)), highlightsFeedContent.A0Y.trim(), z ? highlightsFeedContent.A0V : null);
        }
    }
}
