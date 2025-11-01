package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.model.HighlightsReactionContent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.reactions.customreactions.fragment.CustomReactionFragment;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AmP */
/* loaded from: classes6.dex */
public final class C22485AmP {
    public final /* synthetic */ FriendsTabFragment A00;

    public C22485AmP(FriendsTabFragment friendsTabFragment) {
        this.A00 = friendsTabFragment;
    }

    public void A00(Context context, HighlightsFeedContent highlightsFeedContent, InterfaceC22056Aes interfaceC22056Aes) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        for (HighlightsReactionContent highlightsReactionContent : highlightsFeedContent.A0m) {
            if (highlightsReactionContent.A04) {
                hashSetA0x.add(highlightsReactionContent.A03);
            }
        }
        BTN btn = new BTN(hashSetA0x);
        FriendsTabFragment friendsTabFragment = this.A00;
        MigColorScheme migColorScheme = (MigColorScheme) friendsTabFragment.A05.get();
        C38848IbA c38848IbA = new C38848IbA();
        c38848IbA.A00 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = friendsTabFragment.A03;
        Preconditions.checkNotNull(fbUserSession);
        InterfaceC76673fl interfaceC76673fl = friendsTabFragment.A0F;
        InterfaceC22346Ak7 interfaceC22346Ak7 = (InterfaceC22346Ak7) C1C7.A03(interfaceC76673fl, fbUserSession, 66588);
        C146636st c146636st = (C146636st) AbstractC272018e.A09(interfaceC76673fl, 68579);
        C169537w7 c169537w7 = (C169537w7) AbstractC272018e.A07(context, 68578);
        C0A7 c0a7A0H = AbstractC22353AkE.A0H(friendsTabFragment);
        ALJ alj = new ALJ(0);
        C167117rk c167117rk = new C167117rk();
        AbstractC22360AkL.A1O(interfaceC22346Ak7, c146636st);
        C24750yX.A0G(c169537w7, 6);
        CustomReactionFragment customReactionFragment = new CustomReactionFragment();
        customReactionFragment.A00 = btn;
        customReactionFragment.A03 = c38848IbA;
        customReactionFragment.A08 = interfaceC22056Aes;
        customReactionFragment.A0A = interfaceC22346Ak7;
        customReactionFragment.A07 = c146636st;
        customReactionFragment.A09 = alj;
        customReactionFragment.A06 = c169537w7;
        customReactionFragment.A02 = c167117rk;
        customReactionFragment.A0C = true;
        customReactionFragment.A0B = true;
        customReactionFragment.A01 = null;
        customReactionFragment.A1G(c0a7A0H, "friends_tab", true);
    }

    public void A01(BTS bts, HighlightsAttachmentContent highlightsAttachmentContent, HighlightsFeedContent highlightsFeedContent) {
        FriendsTabFragment friendsTabFragment = this.A00;
        Context context = friendsTabFragment.getContext();
        if (context != null) {
            FbUserSession fbUserSession = friendsTabFragment.A03;
            C0X0 c0x0 = friendsTabFragment.mFragmentManager;
            C24750yX.A0G(fbUserSession, 0);
            AbstractC93764aE.A0k(2, c0x0, highlightsFeedContent, highlightsAttachmentContent);
            C5VO c5voA01 = D0Z.A01(highlightsAttachmentContent);
            if (c5voA01 != null) {
                Long l = highlightsFeedContent.A0L;
                if (l == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ThreadKey threadKeyA02 = ((C51S) C28231Dh.A01(context, 65901)).A02(l.longValue());
                if (threadKeyA02 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                long jA0A = AbstractC93754aD.A0A(highlightsFeedContent.A0F);
                if (highlightsFeedContent.A01 == CLU.A0D.value) {
                    InterfaceC15950gF interfaceC15950gF = (InterfaceC15950gF) AbstractC272018e.A05(100028);
                    String str = highlightsFeedContent.A0N;
                    if (str == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    try {
                        Uri uriA04 = C0C4.A04(str);
                        if (uriA04 != null) {
                            interfaceC15950gF.Bd4(context, uriA04);
                            return;
                        }
                        return;
                    } catch (SecurityException | UnsupportedOperationException unused) {
                        return;
                    }
                }
                List list = highlightsFeedContent.A0g;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(D0Z.A00((HighlightsAttachmentContent) it.next(), threadKeyA02, c5voA01, highlightsFeedContent.A0V, highlightsFeedContent.A0W, jA0A));
                }
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA1R);
                SharedMedia sharedMediaA00 = D0Z.A00(highlightsAttachmentContent, threadKeyA02, c5voA01, highlightsFeedContent.A0V, highlightsFeedContent.A0W, jA0A);
                int iA02 = c5voA01 == C5VO.A0I ? AbstractC165627oS.A0z().A07(DB4.A01, highlightsAttachmentContent.A06).A02() : 0;
                C24750yX.A0F(immutableListCopyOf);
                AbstractC26514Cen.A00(c0x0, fbUserSession, threadKeyA02, null, CKB.A03, sharedMediaA00, immutableListCopyOf, "photo_view_fragment", bts != null ? new C22370AkW(bts, 33) : null, iA02, false, true, false);
            }
        }
    }

    public void A02(HighlightsFeedContent highlightsFeedContent, Long l, String str) {
        FriendsTabFragment friendsTabFragment = this.A00;
        Context context = friendsTabFragment.getContext();
        if (context != null) {
            FbUserSession fbUserSession = friendsTabFragment.A03;
            Preconditions.checkNotNull(fbUserSession);
            int iA04 = AbstractC93754aD.A04(highlightsFeedContent, fbUserSession, 0);
            if (l == null && (l = highlightsFeedContent.A0L) == null) {
                throw AnonymousClass001.A0O();
            }
            C27765D3a.A0A.A02(context, fbUserSession, highlightsFeedContent.A0B, new HK9(context, highlightsFeedContent, fbUserSession, str, iA04), l.longValue());
        }
    }
}
