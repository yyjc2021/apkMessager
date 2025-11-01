package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.model.HighlightsReactionContent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.reactions.sendbar.colorstrategy.ReactionsBarColorStrategyParams;
import com.facebook.xapp.messaging.reactions.sendbar.fragment.ReactionsBarFragment;
import com.facebook.xapp.messaging.reactions.sendbar.fragment.ReactionsBarParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class Bs4 extends C1H4 {
    public int A00;
    public int A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C120855mo A04;
    public C22485AmP A05;
    public C22711AqC A06;
    public HighlightsFeedContent A07;
    public C22487AmR A08;
    public C23916BQt A09;
    public MigColorScheme A0A;
    public InterfaceC36356HPh A0B;

    public static void A05(MigColorScheme migColorScheme, C2HE c2he, String str, String str2) {
        c2he.A2q(AbstractC10760Rg.A0Z(str, str2));
        c2he.A2U();
        c2he.A15(migColorScheme.AeB());
    }

    public static final boolean A06(C41681s6 c41681s6, C208549vb c208549vb, Bs4 bs4, HighlightsFeedContent highlightsFeedContent) {
        AbstractC272018e.A05(131355);
        Context context = c41681s6.A0C;
        FbUserSession fbUserSession = bs4.A03;
        if (AnonymousClass001.A1P(C48458N5y.A00(context, fbUserSession, highlightsFeedContent).A05.A01, CLU.A0A.value)) {
            C24750yX.A0C(context);
            C51S c51s = (C51S) C28231Dh.A01(context, 65901);
            Long l = highlightsFeedContent.A0L;
            if (l == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ThreadKey threadKeyA02 = c51s.A02(l.longValue());
            if (threadKeyA02 != null) {
                C167057re c167057re = (C167057re) AbstractC272018e.A07(context, 67095);
                C166507qN c166507qN = (C166507qN) AbstractC272018e.A05(68577);
                int[] iArr = new int[2];
                c208549vb.A00().getLocationOnScreen(iArr);
                int height = iArr[1] + (c208549vb.A00().getHeight() / 2);
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                for (HighlightsReactionContent highlightsReactionContent : highlightsFeedContent.A0m) {
                    if (highlightsReactionContent.A04) {
                        linkedHashSetA1B.add(highlightsReactionContent.A03);
                    }
                }
                C22485AmP c22485AmP = bs4.A05;
                String str = highlightsFeedContent.A0V;
                if (str == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Long l2 = highlightsFeedContent.A0J;
                C4I c4i = new C4I();
                ((CRG) c4i).A00 = threadKeyA02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4i.A01 = str;
                c4i.A00 = l2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                List listA01 = c167057re.A01();
                Integer num = C0RG.A0C;
                String str2 = highlightsFeedContent.A0O;
                MigColorScheme migColorScheme = bs4.A0A;
                int iAeB = migColorScheme.AeB();
                int iBCk = migColorScheme.BCk();
                ReactionsBarColorStrategyParams reactionsBarColorStrategyParams = new ReactionsBarColorStrategyParams();
                reactionsBarColorStrategyParams.A00 = iAeB;
                reactionsBarColorStrategyParams.A01 = iBCk;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ReactionsBarParams reactionsBarParams = new ReactionsBarParams(reactionsBarColorStrategyParams, num, str2, new EnumMap(C9Y6.class), listA01, linkedHashSetA1B, height, 0, false, false, c166507qN.A02(fbUserSession));
                C120855mo c120855mo = bs4.A04;
                FriendsTabFragment friendsTabFragment = c22485AmP.A00;
                C0A7 c0a7A0H = AbstractC22353AkE.A0H(friendsTabFragment);
                ReactionsBarFragment reactionsBarFragmentA00 = AbstractC26607CgW.A00(reactionsBarParams);
                MigColorScheme migColorScheme2 = (MigColorScheme) friendsTabFragment.A05.get();
                C38848IbA c38848IbA = new C38848IbA();
                c38848IbA.A00 = migColorScheme2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FbUserSession fbUserSession2 = friendsTabFragment.A03;
                Preconditions.checkNotNull(fbUserSession2);
                friendsTabFragment.A15.get();
                C149926yW c149926yW = new C149926yW(friendsTabFragment.A03, context);
                C148316vo c148316vo = (C148316vo) friendsTabFragment.A0g.get();
                FragmentActivity activity = friendsTabFragment.getActivity();
                DWw dWw = new DWw();
                dWw.A03 = c149926yW;
                dWw.A05 = c148316vo;
                dWw.A01 = c4i;
                dWw.A00 = fbUserSession2;
                AbstractC272018e.A05(131355);
                dWw.A02 = C48458N5y.A00(context, fbUserSession2, highlightsFeedContent);
                NavigationTrigger navigationTrigger = (NavigationTrigger) AbstractC93744aC.A0h(AbstractC26705CiD.A00, highlightsFeedContent.A01);
                if (navigationTrigger == null) {
                    navigationTrigger = AbstractC26707CiG.A00;
                }
                ThreadKey threadKey = ((CRG) c4i).A00;
                C24750yX.A0G(fbUserSession2, 3);
                dWw.A04 = DWu.A00(context, threadKey, navigationTrigger, new DWs(activity, context, null, null, fbUserSession2, highlightsFeedContent, null), ImmutableList.m411of((Object) c149926yW));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                reactionsBarFragmentA00.A03 = dWw;
                reactionsBarFragmentA00.A1K(new DW3(c120855mo, c22485AmP));
                Drawable drawableA09 = AbstractC22356AkH.A09(EnumC34131dQ.A5n, (C45761zk) AbstractC22354AkF.A0u(), (MigColorScheme) friendsTabFragment.A05.get());
                FbUserSession fbUserSession3 = friendsTabFragment.A03;
                InterfaceC76673fl interfaceC76673fl = friendsTabFragment.A0F;
                InterfaceC22346Ak7 interfaceC22346Ak7 = (InterfaceC22346Ak7) C1C7.A03(interfaceC76673fl, fbUserSession3, 66588);
                reactionsBarFragmentA00.A05 = new C169547w8(context, drawableA09, null, new C167117rk(), c38848IbA, (C169537w7) AbstractC272018e.A07(context, 68578), (C146636st) AbstractC272018e.A09(interfaceC76673fl, 68579), interfaceC22346Ak7, friendsTabFragment, false, false);
                c0a7A0H.A0R(reactionsBarFragmentA00, C18M.A00(233));
                c0a7A0H.A06();
                return true;
            }
        }
        return false;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C26T c26t;
        C2H9 c2h9A2N;
        String strName;
        C2H9 c2h9A2N2;
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C22383Akj.A0B(c479229a, this, 14));
        C866641o c866641o = (C866641o) AbstractC272018e.A05(32913);
        C41681s6 c41681s6 = c479229a.A06;
        c866641o.CxP((ThreadViewColorScheme) AbstractC165607oQ.A13(c41681s6.A0C, 66153));
        HighlightsFeedContent highlightsFeedContent = this.A07;
        int i = this.A00;
        int i2 = this.A01;
        C24750yX.A0G(highlightsFeedContent, 1);
        C23908BQl c23908BQl = new C23908BQl();
        c23908BQl.A09 = highlightsFeedContent;
        c23908BQl.A00 = i;
        c23908BQl.A06 = i2;
        c23908BQl.A08 = -1L;
        c23908BQl.A03 = -1;
        c23908BQl.A01 = -1;
        c23908BQl.A07 = -1L;
        c23908BQl.A02 = -1;
        c23908BQl.A05 = -1;
        c23908BQl.A04 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C03R[] c03rArrA1b = AbstractC93754aD.A1b(InterfaceC36356HPh.class, this.A0B);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(AbstractC22360AkL.A0W(AbstractC22360AkL.A0V(C61692qy.A01(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, AbstractC480029j.A01(c2h4A0V)), 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190014)), C0RG.A0C, false, 2), C22383Akj.A0B(c2h4A0V, this, 12)), C22383Akj.A0B(c2h4A0V, this, 13), 2), C0RG.A03, function1A01, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A03;
        MigColorScheme migColorScheme = this.A0A;
        long j = C24925Bne.A03;
        int iA0A = AbstractC165627oS.A0A(fbUserSession, migColorScheme, 1);
        C24925Bne c24925Bne = new C24925Bne();
        c24925Bne.A00 = fbUserSession;
        c24925Bne.A01 = highlightsFeedContent;
        c24925Bne.A02 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24925Bne);
        C22485AmP c22485AmP = this.A05;
        C22711AqC c22711AqC = this.A06;
        C22487AmR c22487AmR = this.A08;
        C23916BQt c23916BQt = this.A09;
        C45761zk c45761zkA0F = AbstractC22355AkG.A0F();
        C18O.A1M(c22485AmP, iA0A, c22711AqC);
        AbstractC22361AkM.A0z(6, c22487AmR, c23916BQt, c45761zkA0F);
        C24732BkX c24732BkX = new C24732BkX();
        c24732BkX.A04 = highlightsFeedContent;
        c24732BkX.A07 = migColorScheme;
        c24732BkX.A02 = c22485AmP;
        c24732BkX.A03 = c22711AqC;
        c24732BkX.A00 = fbUserSession;
        c24732BkX.A05 = c22487AmR;
        c24732BkX.A06 = c23916BQt;
        c24732BkX.A01 = c45761zkA0F;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24732BkX);
        long jA04 = highlightsFeedContent.A01 == CLU.A08.value ? AbstractC165617oR.A04() : AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190004);
        C24750yX.A0G(function1A01, 7);
        C24731BkW c24731BkW = new C24731BkW();
        c24731BkW.A04 = highlightsFeedContent;
        c24731BkW.A06 = migColorScheme;
        c24731BkW.A02 = c22485AmP;
        c24731BkW.A05 = c22487AmR;
        c24731BkW.A03 = c22711AqC;
        c24731BkW.A01 = fbUserSession;
        c24731BkW.A07 = function1A01;
        c24731BkW.A00 = jA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c24731BkW);
        C24500Bgn c24500Bgn = new C24500Bgn();
        c24500Bgn.A03 = highlightsFeedContent;
        c24500Bgn.A04 = migColorScheme;
        c24500Bgn.A01 = c22485AmP;
        c24500Bgn.A02 = c22711AqC;
        c24500Bgn.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(c24500Bgn, c2h4A0V2);
        C31879Euw c31879EuwA05 = C32035Exv.A05(c41681s6A0M);
        C25817CEd c25817CEd = new C25817CEd();
        c25817CEd.A00 = c23908BQl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c31879EuwA05.A2P(c25817CEd);
        c31879EuwA05.A0R();
        c31879EuwA05.A0Q();
        c2h4A0V2.A00(c31879EuwA05.A2N());
        C272118f.A01(147815);
        AbstractC165607oQ.A1O(c41681s6A0M);
        if (C18P.A0W().Ac7(C18O.A0K(AbstractC26691Chz.A00, "highlightstab_enable_debug_overlay"), false)) {
            C26u c26uA01 = C26D.A01(c41681s6A0M, null, 0);
            c26uA01.A0R();
            c26uA01.A13(0.0f);
            c26uA01.A1v(AnonymousClass277.RIGHT, 0.0f);
            c26uA01.A11(4.0f);
            c26uA01.A10(4.0f);
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6A0M, migColorScheme, 0);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_OPPOSITE;
            c2heA0n.A2O(alignment);
            C29T c29t = C29T.A0B;
            c2heA0n.A2o(c29t);
            A05(migColorScheme, c2heA0n, "GenId: ", highlightsFeedContent.A0a);
            AbstractC165607oQ.A1L(c26uA01, c2heA0n);
            C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6A0M, migColorScheme, 0);
            c2heA0n2.A2O(alignment);
            c2heA0n2.A2o(c29t);
            A05(migColorScheme, c2heA0n2, "Id: ", highlightsFeedContent.A0O);
            AbstractC165607oQ.A1L(c26uA01, c2heA0n2);
            String str = highlightsFeedContent.A0V;
            C2H9 c2h9A2N3 = null;
            if (str != null && str.length() > 0) {
                C2HE c2heA0n3 = AbstractC165607oQ.A0n(c41681s6A0M, migColorScheme, 0);
                c2heA0n3.A2O(alignment);
                c2heA0n3.A2o(c29t);
                A05(migColorScheme, c2heA0n3, "MessageId: ", str);
                c2h9A2N3 = c2heA0n3.A2N();
            }
            c26uA01.A2P(c2h9A2N3);
            String str2 = highlightsFeedContent.A0b;
            if (str2 != null) {
                C2HE c2heA0n4 = AbstractC165607oQ.A0n(c41681s6A0M, migColorScheme, 0);
                c2heA0n4.A2O(alignment);
                c2heA0n4.A2o(c29t);
                A05(migColorScheme, c2heA0n4, "SecondaryMessageId: ", str2);
                c2h9A2N = c2heA0n4.A2N();
            } else {
                c2h9A2N = null;
            }
            c26uA01.A2P(c2h9A2N);
            CLU cluA00 = AbstractC27691D0a.A00(highlightsFeedContent);
            if (cluA00 == null || (strName = cluA00.name()) == null) {
                strName = "<UNKNOWN>";
            }
            C2HE c2heA0n5 = AbstractC165607oQ.A0n(c41681s6A0M, migColorScheme, 0);
            c2heA0n5.A2O(alignment);
            c2heA0n5.A2o(c29t);
            c2heA0n5.A2q(AbstractC10760Rg.A0Z("Type: ", strName));
            C29V c29v = C29V.A02;
            c2heA0n5.A2n(c29v);
            c2heA0n5.A15(migColorScheme.AeB());
            AbstractC165607oQ.A1L(c26uA01, c2heA0n5);
            Long l = highlightsFeedContent.A0L;
            if (l != null) {
                long jLongValue = l.longValue();
                C2HE c2heA0n6 = AbstractC165607oQ.A0n(c41681s6A0M, migColorScheme, 0);
                c2heA0n6.A2O(alignment);
                c2heA0n6.A2o(c29t);
                c2heA0n6.A2q(AbstractC10760Rg.A0W("ThreadId: ", jLongValue));
                c2heA0n6.A2U();
                c2heA0n6.A15(migColorScheme.AeB());
                c2h9A2N2 = c2heA0n6.A2N();
            } else {
                c2h9A2N2 = null;
            }
            c26uA01.A2P(c2h9A2N2);
            C2HE c2heA0n7 = AbstractC165607oQ.A0n(c41681s6A0M, migColorScheme, 0);
            c2heA0n7.A2O(alignment);
            c2heA0n7.A2o(c29t);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("IsThreadJoined: ");
            c2heA0n7.A2q(AnonymousClass001.A0b(highlightsFeedContent.A03, sbA0k));
            c2heA0n7.A2n(c29v);
            c2heA0n7.A15(migColorScheme.AeB());
            AbstractC165607oQ.A1L(c26uA01, c2heA0n7);
            C2HE c2heA0n8 = AbstractC165607oQ.A0n(c41681s6A0M, migColorScheme, 0);
            c2heA0n8.A2O(alignment);
            c2heA0n8.A2o(c29t);
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("RankingScore: ");
            c2heA0n8.A2q(AnonymousClass001.A0b(highlightsFeedContent.A04, sbA0k2));
            c2heA0n8.A2n(c29v);
            c2heA0n8.A15(migColorScheme.AeB());
            AbstractC165607oQ.A1L(c26uA01, c2heA0n8);
            c26t = c26uA01.A00;
        } else {
            c26t = null;
        }
        AbstractC165627oS.A1I(c26t, c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        C24878Bmt c24878Bmt = new C24878Bmt();
        c24878Bmt.A00 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22352AkD.A0V(AbstractC165617oR.A0H(c24878Bmt, c41681s6, c2h4A0V), c03rArrA1b, null);
    }
}
