package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.messaging.groups.invitelink.join.BaseGroupInviteLinkJoinFragment;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class ECL {
    public static int A00(Fragment fragment, int i) {
        int iA02 = C0DX.A02(i);
        C09Z c09z = (C09Z) fragment.getChildFragmentManager().A0a("groupCreateAskToUnblockDialog");
        if (c09z != null) {
            c09z.A0z();
        }
        return iA02;
    }

    public static long A01(String str) {
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str);
    }

    public static PendingIntent A02(Context context, C273418w c273418w, AnonymousClass103 anonymousClass103) {
        return anonymousClass103.A01(context, ((Random) c273418w.A00.get()).nextInt(), 134217728);
    }

    public static C0X0 A03(C0X0 c0x0, C0X0 c0x02) {
        List listA0B = c0x0.A0U.A0B();
        C24750yX.A0C(listA0B);
        int size = listA0B.size();
        if (size <= 0) {
            return c0x02;
        }
        C0X0 childFragmentManager = ((Fragment) listA0B.get(size - 1)).getChildFragmentManager();
        C24750yX.A0F(childFragmentManager);
        return childFragmentManager;
    }

    public static Message A04(C64Z c64z, C5QF c5qf, Object obj) {
        c64z.A05(ImmutableList.m412of(obj, (Object) C6GL.A0C), "style_list");
        C118265hN c118265hNA03 = c64z.A03();
        C24750yX.A0C(c118265hNA03);
        C64Z c64zA00 = C6GM.A00();
        c64zA00.setTree("story_attachment", (Tree) c118265hNA03);
        C6GM c6gmA04 = c64zA00.A04();
        C24750yX.A0C(c6gmA04);
        c5qf.A02(c6gmA04);
        return new Message(c5qf);
    }

    public static ThreadSummary A05(EnumC52332Tp enumC52332Tp, BaseGroupInviteLinkJoinFragment baseGroupInviteLinkJoinFragment, ThreadKey threadKey, C2MQ c2mq) {
        c2mq.A0i = threadKey;
        c2mq.A0U = enumC52332Tp;
        c2mq.A04 = baseGroupInviteLinkJoinFragment.A1e().A00;
        c2mq.A2W = baseGroupInviteLinkJoinFragment.A1e().A0L;
        c2mq.A1s = baseGroupInviteLinkJoinFragment.A1e().A0G;
        c2mq.A0c = EnumC28011By.A0M;
        c2mq.A0N = baseGroupInviteLinkJoinFragment.A1e().A02;
        return new ThreadSummary(c2mq);
    }

    public static NavigationTrigger A06(Bundle bundle, NavigationTrigger navigationTrigger) {
        return NavigationTrigger.A02(AbstractC92494Uk.A00(bundle, navigationTrigger), navigationTrigger.A05, navigationTrigger.A08, navigationTrigger.A07, navigationTrigger.A06, navigationTrigger.A00, navigationTrigger.A09);
    }

    public static C25452Bwq A07(FbUserSession fbUserSession, C41681s6 c41681s6, MigColorScheme migColorScheme) {
        BZP bzpA05 = C25452Bwq.A05(c41681s6);
        bzpA05.A2Q(fbUserSession);
        bzpA05.A2P();
        bzpA05.A0G();
        bzpA05.A2R(migColorScheme);
        return bzpA05.A2N();
    }

    public static C14000cq A08(String str, String str2) {
        C14000cq c14000cq = new C14000cq();
        c14000cq.A05(str);
        c14000cq.A03(str2);
        return c14000cq;
    }

    public static SettableFuture A09(AbstractC91064Mx abstractC91064Mx, AnonymousClass473 anonymousClass473) {
        C1OB c1ob = (C1OB) C1C7.A04(anonymousClass473, 16586);
        abstractC91064Mx.A07 = new C53582a8(2809349952654335L);
        return c1ob.A06(abstractC91064Mx);
    }

    public static Boolean A0A(C867842a c867842a) {
        c867842a.A03();
        return Boolean.valueOf(C0FA.A0L(c867842a.A01().A0F("success"), false));
    }

    public static Object A0B(Parcel parcel, Iterator it) {
        Map.Entry entry = (Map.Entry) it.next();
        parcel.writeString((String) entry.getKey());
        return entry.getValue();
    }

    public static String A0C(Matcher matcher) {
        return AbstractC10760Rg.A0x(matcher.group(4), matcher.group(1), matcher.group(2), matcher.group(3));
    }

    public static HashMap A0D(boolean z) {
        return C05A.A03(new C03R("ACTOR_IS_ADMIN", String.valueOf(z)));
    }

    public static void A0E(Context context, View view, int i) {
        View viewRequireViewById = view.requireViewById(i);
        C24750yX.A0C(viewRequireViewById);
        int iA01 = AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b8b);
        float dimension = context.getResources().getDimension(2132344832) / 2.0f;
        viewRequireViewById.setBackground(JFH.A00(dimension, dimension, dimension, dimension, iA01));
    }

    public static void A0F(Context context, LinearLayout linearLayout) {
        linearLayout.setOrientation(1);
        linearLayout.setBackground(JFH.A00(context.getResources().getDimension(C01882._name_removed__res_0x7f19000d), context.getResources().getDimension(C01882._name_removed__res_0x7f19000d), 0.0f, 0.0f, AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b8a)));
    }

    public static void A0G(AbstractC09640Lv abstractC09640Lv, long j, long j2) {
        abstractC09640Lv.A06("member_cnt", Long.valueOf(j));
        abstractC09640Lv.A06("active_member_cnt", Long.valueOf(j2));
    }

    public static void A0H(C56332fO c56332fO, ThreadKey threadKey, long j) {
        c56332fO.A0B("limit", Long.valueOf(j));
        c56332fO.A00.A69("limit_type", 4);
        c56332fO.A08(AbstractC156197Uf.A00(threadKey), "thread_type");
        c56332fO.Beo();
    }

    public static void A0I(FbNetworkManager fbNetworkManager, C31461Sv c31461Sv, C27U c27u, InterfaceC09250Jq interfaceC09250Jq) {
        interfaceC09250Jq.A8c("mqttConnectionState", c27u.A01().toString());
        interfaceC09250Jq.A8d("networkConnected", fbNetworkManager.A0R());
        interfaceC09250Jq.A8c("chatDConnectionState", c31461Sv.A03());
        interfaceC09250Jq.report();
    }

    public static void A0J(C45761zk c45761zk, C2H4 c2h4, GroupInviteLinkData groupInviteLinkData, MigColorScheme migColorScheme) {
        c2h4.A00(new C31956EwM(groupInviteLinkData.A03, c45761zk, migColorScheme));
        String str = groupInviteLinkData.A0G;
        C24750yX.A0C(str);
        c2h4.A00(new C31954EwK(migColorScheme, str));
    }

    public static void A0K(C26u c26u, C41681s6 c41681s6) {
        c26u.A0T();
        c26u.A0K();
        c26u.A2U();
        c26u.A2V();
        C57702iD c57702iDA05 = C57692iC.A05(c41681s6);
        c57702iDA05.A0p(48.0f);
        c57702iDA05.A0a(48.0f);
        c57702iDA05.A0D();
        c26u.A2P(c57702iDA05.A01);
    }

    public static void A0L(C41681s6 c41681s6, AnonymousClass273 anonymousClass273, MigColorScheme migColorScheme) {
        anonymousClass273.A2U();
        anonymousClass273.A2V();
        C22876At8 c22876At8A05 = C22877At9.A05(c41681s6);
        c22876At8A05.A2P(36.0f);
        c22876At8A05.A2Q(migColorScheme);
        anonymousClass273.A2O(c22876At8A05);
    }

    public static void A0M(C101124nq c101124nq, Message message, MessagesCollection messagesCollection, int i) {
        c101124nq.A06(C101074nl.A06(message, messagesCollection, i), (User) AbstractC272018e.A05(66265), false, false);
    }

    public static void A0N(HighlightsFeedContent highlightsFeedContent) {
        Integer num = C0RG.A0C;
        highlightsFeedContent.A0p = AnonymousClass016.A00(num, HJM.A00);
        highlightsFeedContent.A0o = AnonymousClass016.A00(num, new C29102DnB(highlightsFeedContent, 34));
        highlightsFeedContent.A0q = AnonymousClass016.A00(num, new C29102DnB(highlightsFeedContent, 35));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A0O(String str, C2WO c2wo) {
        c2wo.A00(str);
        c2wo.A00("timestampMs");
        c2wo.A00("contentId");
        c2wo.A00("messageBody");
        c2wo.A00("messageOwnerId");
        c2wo.A00("messageOwnerName");
        c2wo.A00("messageOwnerProfileImageUrl");
        c2wo.A00("isInsertedOnClient");
    }
}
