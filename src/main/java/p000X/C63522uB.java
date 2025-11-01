package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadAssociatedFbGroup;
import com.facebook.messaging.model.threads.GroupThreadAssociatedObject;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.threadview.ThreadViewBubblesActivity;
import com.facebook.threadview.ThreadViewMessagesRecyclerView;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRenderStart;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.2uB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63522uB implements Observer {

    /* renamed from: $t */
    public final int f232$t;
    public final Object A00;

    public C63522uB(Object obj, int i) {
        this.f232$t = i;
        this.A00 = obj;
    }

    public static void A00(C0M4 c0m4, C6SR c6sr, Integer num) {
        ((MessagingPerformanceLogger) c0m4.get()).A0e(num);
        if (c6sr.A0g == null || c6sr.A0F == null) {
            return;
        }
        ((C94784cC) c6sr.A3G.get()).A02(c6sr.A0F, num, c6sr.A0g.A0z().hashCode());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0484 A[Catch: all -> 0x0561, TryCatch #0 {all -> 0x0561, blocks: (B:157:0x03e5, B:159:0x03fd, B:161:0x0405, B:162:0x041c, B:164:0x0431, B:166:0x0445, B:171:0x0450, B:173:0x0458, B:175:0x0470, B:176:0x047b, B:178:0x0484, B:179:0x048d, B:181:0x0493, B:184:0x0499, B:186:0x04a4, B:188:0x04a8, B:190:0x04af, B:192:0x04b7, B:194:0x04be, B:196:0x04dc, B:199:0x04f2, B:201:0x04f8, B:203:0x04fe, B:204:0x0540, B:205:0x0542, B:209:0x055a, B:210:0x0560, B:163:0x042c), top: B:224:0x03e5, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0493 A[Catch: all -> 0x0561, TryCatch #0 {all -> 0x0561, blocks: (B:157:0x03e5, B:159:0x03fd, B:161:0x0405, B:162:0x041c, B:164:0x0431, B:166:0x0445, B:171:0x0450, B:173:0x0458, B:175:0x0470, B:176:0x047b, B:178:0x0484, B:179:0x048d, B:181:0x0493, B:184:0x0499, B:186:0x04a4, B:188:0x04a8, B:190:0x04af, B:192:0x04b7, B:194:0x04be, B:196:0x04dc, B:199:0x04f2, B:201:0x04f8, B:203:0x04fe, B:204:0x0540, B:205:0x0542, B:209:0x055a, B:210:0x0560, B:163:0x042c), top: B:224:0x03e5, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01be A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0204  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        String str;
        boolean z;
        C6SR c6sr;
        boolean z2;
        Context context;
        C6SR c6sr2;
        UserKey userKeyA0R;
        FbUserSession fbUserSession;
        GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup;
        Runnable runnable;
        ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView;
        ThreadViewMessagesInitParams threadViewMessagesInitParams;
        int i;
        switch (this.f232$t) {
            case 0:
                C40251pL.A00((C40251pL) this.A00, ((Boolean) obj).booleanValue());
                return;
            case 1:
                C37711k3 c37711k3 = (C37711k3) obj;
                C24750yX.A0G(c37711k3, 0);
                C34871er c34871er = (C34871er) this.A00;
                CallerContext callerContext = C34871er.A1R;
                AnonymousClass650 anonymousClass650 = (AnonymousClass650) c34871er.A0v.A00.get();
                if (c34871er.A09 == null) {
                    str = "fbUserSession";
                } else {
                    Context context2 = c34871er.A05;
                    if (context2 != null) {
                        if (c37711k3.A00 == C0RG.A01) {
                            String strA0t = C18N.A0t(context2, 2132032911);
                            String string = context2.getString(2132032910);
                            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A08(context2, null, 66203);
                            C273418w.A0G(anonymousClass650.A00);
                            C24750yX.A0I(context2, migColorScheme);
                            C23061AwO c23061AwO = new C23061AwO(context2, migColorScheme);
                            c23061AwO.A0P(strA0t);
                            c23061AwO.A0J(string);
                            c23061AwO.A09(new GTN());
                            c23061AwO.A03();
                            return;
                        }
                        return;
                    }
                    str = "themedContext";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 2:
                C60U c60u = (C60U) obj;
                C34231dc c34231dc = (C34231dc) this.A00;
                ThreadSummary threadSummary = c60u.A03;
                if (threadSummary != null && threadSummary.A0i.A06 == C2M9.A0O && (groupThreadAssociatedFbGroup = c34231dc.A0I) != null && !AbstractC29281Ij.A0D(groupThreadAssociatedFbGroup.A04)) {
                    GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup2 = c34231dc.A0I;
                    if (groupThreadAssociatedFbGroup2 != null) {
                        C50902Mt c50902Mt = new C50902Mt();
                        long j = groupThreadAssociatedFbGroup2.A03;
                        String str2 = EnumC30397ELg.A03.typeName;
                        C24750yX.A0G(str2, 1);
                        GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup3 = c34231dc.A0I;
                        if (groupThreadAssociatedFbGroup3 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c50902Mt.A04 = new GroupThreadAssociatedObject(groupThreadAssociatedFbGroup3, str2, j);
                        GroupThreadData groupThreadData = new GroupThreadData(c50902Mt);
                        GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup4 = c34231dc.A0I;
                        if (groupThreadAssociatedFbGroup4 != null && groupThreadAssociatedFbGroup4.A04 != null) {
                            C2MQ c2mq = new C2MQ(threadSummary);
                            GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup5 = c34231dc.A0I;
                            c2mq.A1s = groupThreadAssociatedFbGroup5.A04;
                            String str3 = groupThreadAssociatedFbGroup5.A05;
                            c2mq.A0S = str3 != null ? C0C4.A04(str3) : Uri.EMPTY;
                            c2mq.A03(groupThreadData);
                            threadSummary = new ThreadSummary(c2mq);
                        }
                    }
                    User user = c60u.A05;
                    C60X c60x = c60u.A07;
                    MessagesCollection messagesCollection = c60u.A01;
                    List list = c60u.A08;
                    boolean z3 = c60u.A09;
                    DataFetchDisposition dataFetchDisposition = c60u.A00;
                    ThreadCustomization threadCustomization = c60u.A02;
                    C60Y c60y = c60u.A04;
                    C33901cz c33901cz = c60u.A06;
                    C18O.A1O(c60x, 2, dataFetchDisposition);
                    C18O.A1Q(c60y, 8, c33901cz);
                    c60u = new C60U(dataFetchDisposition, messagesCollection, threadCustomization, threadSummary, c60y, user, c33901cz, c60x, list, z3);
                }
                ThreadKey threadKey = c34231dc.A0H;
                if (threadKey == null) {
                    return;
                }
                ThreadSummary threadSummary2 = c60u.A03;
                ThreadKey threadKey2 = threadSummary2 == null ? null : threadSummary2.A0i;
                MessagesCollection messagesCollection2 = c60u.A01;
                ThreadKey threadKey3 = messagesCollection2 != null ? messagesCollection2.A00 : null;
                if (threadKey2 != null) {
                    z = false;
                    if (threadKey2.equals(threadKey)) {
                    }
                    if (threadKey3 == null) {
                        boolean z4 = threadKey3.equals(threadKey);
                        if (!z) {
                            C34231dc.A0A(threadKey, threadKey2, c34231dc, "thread_summary");
                            return;
                        } else if (!z4) {
                            C34231dc.A0A(threadKey, threadKey3, c34231dc, "messages");
                            return;
                        }
                    }
                    c6sr = c34231dc.A0b;
                    if (c6sr != null) {
                    }
                    C34231dc.A0L(c34231dc, (ThreadThemeInfo) c60u.A06.A02(null, ThreadThemeInfo.class));
                    C34231dc.A0J(c34231dc);
                    if (threadSummary2 == null) {
                        z2 = false;
                    }
                    if (z2) {
                    }
                    if (!Boolean.TRUE.equals(Boolean.valueOf(c60u.A09))) {
                    }
                    context = c34231dc.getContext();
                    if (context != null) {
                        fbUserSession = c34231dc.A08;
                        Preconditions.checkNotNull(fbUserSession);
                        if (fbUserSession != null) {
                        }
                    }
                    C34231dc.A0H(c34231dc);
                    if (threadSummary2 != null) {
                    }
                    userKeyA0R = ThreadKey.A0R(c34231dc.A0H);
                    if (userKeyA0R != null) {
                    }
                    c34231dc.A1J.A0a(c34231dc.A0H, "thread_load_new_result");
                    C34231dc.A0M(c34231dc, "thread_load_new_result");
                    if (threadSummary2 != null) {
                    }
                    if (z2) {
                    }
                } else if (threadKey3 == null) {
                    if (c60u.A05 == null) {
                        return;
                    }
                    c6sr = c34231dc.A0b;
                    if (c6sr != null) {
                        c6sr.A1f(c60u);
                    }
                    C34231dc.A0L(c34231dc, (ThreadThemeInfo) c60u.A06.A02(null, ThreadThemeInfo.class));
                    C34231dc.A0J(c34231dc);
                    if (threadSummary2 == null || threadSummary2.A0U == null) {
                        z2 = false;
                    } else {
                        z2 = true;
                        if (threadSummary2.A0E <= 0) {
                        }
                    }
                    if (z2) {
                        ((C179708cY) c34231dc.A17.get()).A09(c34231dc.A0V, "load_thread_preview_ended");
                        if (c34231dc.A0f.booleanValue()) {
                            c34231dc.A0f = false;
                            C6SR c6sr3 = c34231dc.A0b;
                            if (c6sr3 != null) {
                                c6sr3.A1d = false;
                                c6sr3.A1k = false;
                                c6sr3.A1L.setVisibility(8);
                            }
                            c34231dc.A0Y.D5Q(c34231dc.A0H, c34231dc.A0P, c60u, c34231dc.A0e, c34231dc.A0i, c34231dc.A0f.booleanValue());
                            C34231dc.A0B(c60u, c34231dc);
                        }
                    }
                    if (!Boolean.TRUE.equals(Boolean.valueOf(c60u.A09)) && messagesCollection2 == null) {
                        c34231dc.A0Y.D5Q(c34231dc.A0H, c34231dc.A0P, c60u, c34231dc.A0e, c34231dc.A0i, c34231dc.A0f.booleanValue());
                        C34231dc.A0B(c60u, c34231dc);
                        return;
                    }
                    context = c34231dc.getContext();
                    if (context != null && threadSummary2 != null) {
                        fbUserSession = c34231dc.A08;
                        Preconditions.checkNotNull(fbUserSession);
                        if (fbUserSession != null) {
                            C461721e c461721e = (C461721e) C272118f.A01(98532);
                            c461721e.A00(threadSummary2, 5);
                            FbUserSession fbUserSession2 = c34231dc.A08;
                            Preconditions.checkNotNull(fbUserSession2);
                            if (AbstractC134076Rg.A00(context, fbUserSession2, threadSummary2)) {
                                C35509GtY c35509GtY = (C35509GtY) AbstractC272018e.A05(98533);
                                if (AbstractC31971Xk.A00(context)) {
                                    c461721e.A00 = null;
                                    c461721e.A01 = null;
                                    FbUserSession fbUserSession3 = c34231dc.A08;
                                    Preconditions.checkNotNull(fbUserSession3);
                                    C35509GtY.A00(fbUserSession3, threadSummary2);
                                    return;
                                }
                                if (!(context instanceof ThreadViewBubblesActivity)) {
                                    C34231dc.A0F(c34231dc);
                                    return;
                                }
                                c461721e.A00 = null;
                                c461721e.A01 = null;
                                FbUserSession fbUserSession4 = c34231dc.A08;
                                Preconditions.checkNotNull(fbUserSession4);
                                c35509GtY.A02(context, fbUserSession4, threadSummary2);
                                return;
                            }
                            c461721e.A00 = null;
                            c461721e.A01 = null;
                        }
                    }
                    C34231dc.A0H(c34231dc);
                    if (threadSummary2 != null) {
                        C6SR c6sr4 = c34231dc.A0b;
                        boolean z5 = threadSummary2.A2U;
                        if (c6sr4.A0t != null) {
                            c6sr4.A05 = z5 ? AbstractC81593qX.A02(40.0f) : 0;
                            C136046Zj c136046Zj = c6sr4.A0t.A0F;
                            c136046Zj.A03 = z5;
                            C136046Zj.A01(c136046Zj);
                        }
                        C4DQ c4dq = (C4DQ) c34231dc.A1H.get();
                        int iHashCode = c34231dc.A0H.A0z().hashCode();
                        int size = threadSummary2.A1B.size();
                        C4D5 c4d5A00 = C4DQ.A00(c4dq, iHashCode);
                        if (c4d5A00 != null) {
                            c4d5A00.BiY("group_size", size);
                        }
                        Integer num = c34231dc.A0g;
                        if (num != null) {
                            C34231dc.A0K(c34231dc, num.intValue());
                            c34231dc.A0g = null;
                        }
                    } else {
                        User user2 = c60u.A05;
                        if (user2 != null && (c6sr2 = c34231dc.A0b) != null) {
                            ThreadKey threadKey4 = c34231dc.A0H;
                            Name name = user2.A0a;
                            if (Objects.equal(threadKey4, c6sr2.A0g) && !Objects.equal(name, c6sr2.A1I)) {
                                c6sr2.A1I = name;
                                ((C171527zV) c6sr2.A1F.A0H.get()).A00 = name;
                                C6SR.A0j(c6sr2);
                            }
                        }
                    }
                    userKeyA0R = ThreadKey.A0R(c34231dc.A0H);
                    if (userKeyA0R != null) {
                        ((C46M) c34231dc.A1E.get()).A7S(userKeyA0R);
                    }
                    c34231dc.A1J.A0a(c34231dc.A0H, "thread_load_new_result");
                    C34231dc.A0M(c34231dc, "thread_load_new_result");
                    if (threadSummary2 != null) {
                        C179708cY c179708cY = (C179708cY) c34231dc.A17.get();
                        Preconditions.checkNotNull(c34231dc.A08);
                        c179708cY.A08(threadSummary2.A0i, "load_thread_view_ended");
                    }
                    if (z2) {
                        C179708cY c179708cY2 = (C179708cY) c34231dc.A17.get();
                        if (C179708cY.A00(c179708cY2).isMarkerOn(947008942) && threadSummary2 != null && threadSummary2.A2W) {
                            ThreadKey threadKey5 = threadSummary2.A0i;
                            C24750yX.A0C(threadKey5);
                            String str4 = threadKey5.A1J() ? "broadcast" : "social";
                            C179708cY.A00(c179708cY2).markerPoint(947008942, "joining_channel_ended");
                            C179708cY.A00(c179708cY2).markerAnnotate(947008942, "channel_type", str4);
                            C179708cY.A00(c179708cY2).markerEnd(947008942, (short) 2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                z = true;
                if (threadKey3 == null) {
                }
                c6sr = c34231dc.A0b;
                if (c6sr != null) {
                }
                C34231dc.A0L(c34231dc, (ThreadThemeInfo) c60u.A06.A02(null, ThreadThemeInfo.class));
                C34231dc.A0J(c34231dc);
                if (threadSummary2 == null) {
                }
                if (z2) {
                }
                if (!Boolean.TRUE.equals(Boolean.valueOf(c60u.A09))) {
                }
                context = c34231dc.getContext();
                if (context != null) {
                }
                C34231dc.A0H(c34231dc);
                if (threadSummary2 != null) {
                }
                userKeyA0R = ThreadKey.A0R(c34231dc.A0H);
                if (userKeyA0R != null) {
                }
                c34231dc.A1J.A0a(c34231dc.A0H, "thread_load_new_result");
                C34231dc.A0M(c34231dc, "thread_load_new_result");
                if (threadSummary2 != null) {
                }
                if (z2) {
                }
                break;
            default:
                ImmutableList immutableList = (ImmutableList) obj;
                final C6SR c6sr5 = (C6SR) this.A00;
                Capabilities capabilities = C6SR.A02(c6sr5).A0A;
                c6sr5.A1M = capabilities;
                C6TQ c6tq = c6sr5.A0q;
                C24750yX.A0G(capabilities, 0);
                c6tq.A04.A00 = capabilities;
                c6sr5.A0y.CHG(C6SR.A02(c6sr5).A08(), null);
                if (c6sr5.getHost() != null) {
                    C6UK c6uk = c6sr5.A0q.A0A;
                    if (c6uk.A00) {
                        c6uk.A01 = true;
                        return;
                    }
                    C0M4 c0m4 = c6sr5.A2n;
                    MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c0m4.get();
                    Integer num2 = C0RG.A01;
                    C24750yX.A0G(num2, 0);
                    C102184ps c102184psA03 = MessagingPerformanceLogger.A03(messagingPerformanceLogger);
                    Iterator it = c102184psA03.A08.iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        C0M4 c0m42 = c102184psA03.A03.A00;
                        c0m42.get();
                        int iHashCode2 = strA0h.hashCode();
                        Map map = C102424qM.A00;
                        AbstractC181198fo.A01(iHashCode2, map);
                        c0m42.get();
                        String strA00 = AbstractC181188fn.A00(num2);
                        C24750yX.A0G(map, 2);
                        c102184psA03.A05(strA0h, AbstractC10760Rg.A0Z(AbstractC181198fo.A00(strA00, map, iHashCode2), "_start"));
                    }
                    MessagingPerformanceLogger.A0F(messagingPerformanceLogger);
                    if (c6sr5.A0g != null) {
                        if (c6sr5.A0F != null) {
                            ((C94784cC) c6sr5.A3G.get()).A03(c6sr5.A0F, num2, C18O.A03(c6sr5.A0g));
                        }
                        C25W.A01(null, new MessageListOnDataRenderStart(C18O.A03(c6sr5.A0g)));
                    }
                    C02M.A05("ThreadViewMessagesFragment.renderMessageList", -719776879);
                    try {
                        C0M4 c0m43 = c6sr5.A0Z;
                        AnonymousClass066.A00(c0m43);
                        ((C179828co) c0m43.get()).A01(c6sr5.A0g, "loader_result_update");
                        if (C6SR.A03(c6sr5).A02 == null && C6SR.A03(c6sr5).A06 == null) {
                            ((C179828co) c6sr5.A0Z.get()).A01(c6sr5.A0g, "cancelled_no_data");
                            A00(c0m4, c6sr5, num2);
                            i = 1856513514;
                        } else {
                            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c6sr5.A0y.A0R);
                            C02M.A05("ThreadViewMessagesFragment.processMessageAndRowStateChanges", -264898645);
                            try {
                                c6sr5.A3S.CF4(immutableListCopyOf, immutableList);
                                C02M.A00(952114570);
                                List list2 = C6SR.A03(c6sr5).A06;
                                MessagesCollection messagesCollection3 = C6SR.A03(c6sr5).A01;
                                if (list2 == null || list2.isEmpty()) {
                                    runnable = null;
                                    C6SR.A0o(c6sr5, immutableList, runnable);
                                    threadViewMessagesRecyclerView = c6sr5.A0y.A0N;
                                    if (threadViewMessagesRecyclerView != null) {
                                        threadViewMessagesRecyclerView.getViewTreeObserver().addOnPreDrawListener(c6sr5.A28);
                                    }
                                    c6sr5.A1W = false;
                                    threadViewMessagesInitParams = c6sr5.A12;
                                    if (threadViewMessagesInitParams != null) {
                                        boolean z6 = threadViewMessagesInitParams.A0N;
                                        C6SR.A0s(c6sr5, z6);
                                        ThreadSummary threadSummary3 = C6SR.A03(c6sr5).A02;
                                        if (threadSummary3 != null && !c6sr5.A1e) {
                                            FbUserSession fbUserSession5 = c6sr5.A0F;
                                            AnonymousClass066.A00(fbUserSession5);
                                            if (fbUserSession5 != null && c6sr5.A0q.A0I.A04 != null) {
                                                boolean zA1S = AnonymousClass001.A1S(threadSummary3.A1p);
                                                C0M4 c0m44 = c6sr5.A2J;
                                                C6HS c6hs = (C6HS) c0m44.get();
                                                FbUserSession fbUserSession6 = c6sr5.A0F;
                                                AnonymousClass066.A00(fbUserSession6);
                                                c6hs.A05(fbUserSession6, c6sr5.A0g, c6sr5.A0q.A0I.A04, c6sr5.A1P, "THREAD_OPEN", zA1S);
                                                if (zA1S) {
                                                    C6HS c6hs2 = (C6HS) c0m44.get();
                                                    FbUserSession fbUserSession7 = c6sr5.A0F;
                                                    AnonymousClass066.A00(fbUserSession7);
                                                    ThreadKey threadKey6 = c6sr5.A0g;
                                                    String str5 = c6sr5.A1P;
                                                    C24750yX.A0G(fbUserSession7, 0);
                                                    if (threadKey6 != null && str5 != null && str5.length() != 0 && C6HS.A04(c6hs2, threadKey6)) {
                                                        C0M4 c0m45 = c6hs2.A05.A00;
                                                        C48c c48cA0U = C18P.A0U(c0m45);
                                                        C28051Cd c28051Cd = C1DM.A46;
                                                        c48cA0U.CkF(C18O.A0K(c28051Cd.A06(AbstractC93724aA.A00(1301)), threadKey6.toString()), str5);
                                                        c48cA0U.commit();
                                                        C48c c48cA0U2 = C18P.A0U(c0m45);
                                                        c48cA0U2.CkB(C18O.A0K(c28051Cd.A06(AbstractC93724aA.A00(1302)), threadKey6.toString()), System.currentTimeMillis());
                                                        c48cA0U2.commit();
                                                    }
                                                }
                                                c6sr5.A1e = true;
                                            }
                                        }
                                        C6SR.A0f(c6sr5);
                                        i = 252490240;
                                    }
                                } else {
                                    if (messagesCollection3 != null) {
                                        if (messagesCollection3.A01.isEmpty() || (!Objects.equal(((Message) r5.get(0)).A1q, ((Message) list2.get(0)).A1q))) {
                                        }
                                        C6SR.A0o(c6sr5, immutableList, runnable);
                                        threadViewMessagesRecyclerView = c6sr5.A0y.A0N;
                                        if (threadViewMessagesRecyclerView != null) {
                                        }
                                        c6sr5.A1W = false;
                                        threadViewMessagesInitParams = c6sr5.A12;
                                        if (threadViewMessagesInitParams != null) {
                                        }
                                    }
                                    final List list3 = C6SR.A03(c6sr5).A06;
                                    runnable = new Runnable() { // from class: X.3YP
                                        public static final String __redex_internal_original_name = "ThreadViewMessagesFragment$39";

                                        @Override // java.lang.Runnable
                                        public void run() {
                                            List list4 = list3;
                                            if (list4 != null) {
                                                Iterator it2 = list4.iterator();
                                                while (it2.hasNext()) {
                                                    it2.next();
                                                    C6SR c6sr6 = c6sr5;
                                                    ImmutableSet immutableSet = C6SR.A4C;
                                                    c6sr6.A3B.get();
                                                }
                                            }
                                            C6SR c6sr7 = c6sr5;
                                            ImmutableSet immutableSet2 = C6SR.A4C;
                                            ((MessagingPerformanceLogger) c6sr7.A2n.get()).A0g("litho_components_generation_end");
                                        }
                                    };
                                    C6SR.A0o(c6sr5, immutableList, runnable);
                                    threadViewMessagesRecyclerView = c6sr5.A0y.A0N;
                                    if (threadViewMessagesRecyclerView != null) {
                                    }
                                    c6sr5.A1W = false;
                                    threadViewMessagesInitParams = c6sr5.A12;
                                    if (threadViewMessagesInitParams != null) {
                                    }
                                }
                            } catch (Throwable th) {
                                C02M.A00(1787202792);
                                throw th;
                            }
                        }
                        C02M.A00(i);
                        A00(c0m4, c6sr5, num2);
                        c6sr5.A3B.get();
                        new Bundle();
                        return;
                    } catch (Throwable th2) {
                        C02M.A00(2017759955);
                        A00(c0m4, c6sr5, num2);
                        c6sr5.A3B.get();
                        new Bundle();
                        throw th2;
                    }
                }
                return;
        }
    }
}
