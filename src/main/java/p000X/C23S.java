package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.analytics.impressiontracker.CommunityMessagingImpressionTracker;
import com.facebook.messaging.followup.plugins.impressiontracker.followup.InboxFollowupImpressionTracker;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.23S, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C23S {
    public final InterfaceC880248e A00;

    public C23S(final Context context, final FbUserSession fbUserSession, String str) {
        InterfaceC880248e interfaceC880248e;
        if (str.equals("Inbox")) {
            interfaceC880248e = new InterfaceC880248e(fbUserSession, context) { // from class: X.23T
                public InboxFollowupImpressionTracker A00;
                public Object A01;
                public final Context A02;
                public final FbUserSession A03;
                public final C4H2 A04 = C1Y9.A02;
                public final C1YE A05 = C1YE.A01;

                {
                    this.A02 = context;
                    this.A03 = fbUserSession;
                }

                /* JADX WARN: Removed duplicated region for block: B:140:0x01a0 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:152:0x00e7 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:43:0x00ac A[Catch: all -> 0x01f8, TRY_LEAVE, TryCatch #2 {all -> 0x01f8, blocks: (B:3:0x000f, B:5:0x0013, B:38:0x0098, B:40:0x00a0, B:35:0x008b, B:107:0x01f0, B:108:0x01f3, B:41:0x00a6, B:43:0x00ac, B:98:0x01d3, B:100:0x01db, B:104:0x01e5, B:44:0x00b4, B:45:0x00bf, B:47:0x00c6, B:49:0x00d3, B:50:0x00d5, B:52:0x00d9, B:53:0x00dd, B:55:0x00e3, B:56:0x00e7, B:58:0x00ed, B:60:0x0104, B:62:0x0108, B:63:0x0110, B:65:0x0118, B:67:0x0120, B:69:0x0126, B:71:0x012a, B:73:0x0134, B:75:0x013f, B:77:0x0145, B:79:0x0158, B:82:0x0161, B:93:0x019a, B:95:0x01a0, B:83:0x0168, B:85:0x0170, B:87:0x0176, B:89:0x0189, B:92:0x0193, B:96:0x01c7, B:102:0x01e3, B:6:0x001d, B:8:0x0025, B:24:0x006d, B:25:0x007a, B:23:0x006a, B:9:0x002a, B:11:0x0030, B:13:0x0034, B:14:0x0039, B:20:0x0061, B:17:0x003f, B:19:0x005e, B:29:0x0080, B:30:0x0083, B:32:0x0085, B:33:0x0089), top: B:117:0x000f, inners: #1, #3 }] */
                @Override // p000X.InterfaceC880248e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void Bhi(List list) {
                    long j;
                    int i;
                    ImmutableMap immutableMap;
                    String str2;
                    C51372Pc c51372PcA01;
                    C03R c03rA01;
                    ImmutableMap immutableMap2;
                    boolean zBooleanValue;
                    Boolean bool;
                    Object obj;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = this.A05;
                    c1ye.A05("messaging.inbox.impressiontracker.InboxImpressionTrackListenerInterfaceSpec", "logViewImpressionsOnIdle");
                    try {
                        if (this.A01 != null) {
                            if (this.A01 != C1Y5.A03) {
                            }
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        c1ye.A02("messaging.followup.impressiontracker.followup.InboxFollowupImpressionTracker");
                        try {
                            try {
                                Boolean boolBZU = this.A04.BZU("com.facebook.messaging.followup.plugins.impressiontracker.FollowupImpressiontrackerKillSwitch");
                                if (boolBZU != null) {
                                    zBooleanValue = boolBZU.booleanValue();
                                } else {
                                    int i2 = C1Y5.A00;
                                    int i3 = AbstractC123035ql.A00;
                                    if (i3 != i2 || (bool = AbstractC123035ql.A01) == null) {
                                        if (AbstractC123035ql.A01 == null || i3 != i2) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A03("messaging.followup.impressiontracker.FollowupImpressiontrackerKillSwitch");
                                            try {
                                                try {
                                                    AbstractC123035ql.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321962896673225L));
                                                    AbstractC123035ql.A00 = i2;
                                                } finally {
                                                    c1ye.A01();
                                                }
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        }
                                        zBooleanValue = AbstractC123035ql.A01.booleanValue();
                                    } else {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                }
                                if (zBooleanValue) {
                                    this.A00 = new InboxFollowupImpressionTracker(this.A03, this.A02);
                                    obj = C1Y5.A02;
                                } else {
                                    obj = C1Y5.A03;
                                }
                                this.A01 = obj;
                                long j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, -1763805368);
                                }
                                if (this.A01 != C1Y5.A03) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.followup.impressiontracker.followup.InboxFollowupImpressionTracker", "logViewImpressionsOnIdle");
                                    try {
                                        try {
                                            InboxFollowupImpressionTracker inboxFollowupImpressionTracker = this.A00;
                                            ArrayList<C51802Rf> arrayList = new ArrayList();
                                            Iterator it = list.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    break;
                                                }
                                                Object next = it.next();
                                                InboxTrackableItem inboxTrackableItem = (InboxTrackableItem) ((C51802Rf) next).A05;
                                                if ((inboxTrackableItem != null ? inboxTrackableItem.A06 : null) == C29L.A1N) {
                                                    arrayList.add(next);
                                                }
                                            }
                                            if (!arrayList.isEmpty()) {
                                                for (C51802Rf c51802Rf : arrayList) {
                                                    C2AT c2at = (C2AT) AbstractC29061Hl.A06(inboxFollowupImpressionTracker.A00, 68239);
                                                    InboxTrackableItem inboxTrackableItem2 = (InboxTrackableItem) c51802Rf.A05;
                                                    String str3 = (inboxTrackableItem2 == null || (immutableMap2 = inboxTrackableItem2.A08) == null) ? null : (String) immutableMap2.get("thread_tag_name");
                                                    if (C24750yX.areEqual(str3, "2") || C24750yX.areEqual(str3, ConstantsKt.CAMERA_ID_BACK)) {
                                                        InboxTrackableItem inboxTrackableItem3 = (InboxTrackableItem) c51802Rf.A05;
                                                        if (inboxTrackableItem3 != null && (immutableMap = inboxTrackableItem3.A08) != null && (str2 = (String) immutableMap.get("tk")) != null) {
                                                            Map map = c2at.A05;
                                                            Map mapA12 = C18N.A12(C2AV.A03, map);
                                                            boolean z = true;
                                                            if (mapA12 == null || !mapA12.containsKey(str2)) {
                                                                Map mapA122 = C18N.A12(C2AV.A02, map);
                                                                if (mapA122 == null || !mapA122.containsKey(str2)) {
                                                                    C18960nH.A0E("InboxFollowupHelperImpl", "logImpression skipped due to no matching active tag");
                                                                } else if (!C18N.A1X(C1Tk.A00(C2AT.A03(c2at)), 36321962897525197L) || !C24750yX.areEqual(c2at.A02, str2)) {
                                                                    c2at.A02 = str2;
                                                                    c51372PcA01 = C2AT.A01(c2at);
                                                                    z = false;
                                                                    c03rA01 = C51372Pc.A01(c51372PcA01, str2, z);
                                                                    if (c03rA01 == null) {
                                                                        String str4 = (String) c03rA01.first;
                                                                        int iA01 = AnonymousClass001.A01(c03rA01.second) + 1;
                                                                        C48c c48cA0A = C273418w.A0A(c51372PcA01.A03);
                                                                        c48cA0A.CkF(C51372Pc.A00(c51372PcA01, str2, z), AbstractC10760Rg.A0P(str4, '_', iA01));
                                                                        c48cA0A.commit();
                                                                        C51372Pc.A02(c51372PcA01, str2, str4, iA01);
                                                                    }
                                                                }
                                                            } else if (!C18N.A1X(C1Tk.A00(C2AT.A03(c2at)), 36321962897525197L) || !C24750yX.areEqual(c2at.A03, str2)) {
                                                                c2at.A03 = str2;
                                                                c51372PcA01 = C2AT.A01(c2at);
                                                                c03rA01 = C51372Pc.A01(c51372PcA01, str2, z);
                                                                if (c03rA01 == null) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            long j3 = c1ye.A00;
                                            if (Systrace.A0F(j3)) {
                                                C0CT.A00(j3, 820237276);
                                            }
                                        } catch (Exception e2) {
                                            throw e2;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = 820237276;
                                    }
                                }
                                return;
                            } catch (Exception e3) {
                                this.A01 = C1Y5.A03;
                                throw e3;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = -1763805368;
                        }
                        C0CT.A00(j, i);
                        throw th;
                    } finally {
                        c1ye.A00();
                    }
                }

                @Override // p000X.InterfaceC880248e
                public void Bm3() {
                    C1Y5.A04.getAndIncrement();
                    C1YE c1ye = this.A05;
                    c1ye.A05("messaging.inbox.impressiontracker.InboxImpressionTrackListenerInterfaceSpec", "notifyItemInViewport");
                    c1ye.A00();
                }

                @Override // p000X.InterfaceC880248e
                public void Bm5() {
                    C1Y5.A04.getAndIncrement();
                    C1YE c1ye = this.A05;
                    c1ye.A05("messaging.inbox.impressiontracker.InboxImpressionTrackListenerInterfaceSpec", "notifyItemNotInViewport");
                    c1ye.A00();
                }

                @Override // p000X.InterfaceC880248e
                public void D0R() {
                    C1Y5.A04.getAndIncrement();
                    C1YE c1ye = this.A05;
                    c1ye.A05("messaging.inbox.impressiontracker.InboxImpressionTrackListenerInterfaceSpec", "setIsVisibleToUser");
                    c1ye.A00();
                }

                @Override // p000X.InterfaceC880248e
                public void DIJ() {
                    C1Y5.A04.getAndIncrement();
                    C1YE c1ye = this.A05;
                    c1ye.A05("messaging.inbox.impressiontracker.InboxImpressionTrackListenerInterfaceSpec", "updateItemsForPageVisibility");
                    c1ye.A00();
                }
            };
        } else {
            if (!str.equals("CommunityChannelList")) {
                throw C18P.A0h(str);
            }
            interfaceC880248e = new InterfaceC880248e(fbUserSession, context) { // from class: X.2xe
                public CommunityMessagingImpressionTracker A00;
                public Object A01;
                public final Context A02;
                public final FbUserSession A03;
                public final C4H2 A04 = C1Y9.A02;
                public final C1YE A05 = C1YE.A01;

                {
                    this.A02 = context;
                    this.A03 = fbUserSession;
                }

                /* JADX WARN: Removed duplicated region for block: B:101:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // p000X.InterfaceC880248e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void Bhi(List list) {
                    long j;
                    int i;
                    ImmutableMap immutableMap;
                    String str2;
                    ImmutableMap immutableMap2;
                    boolean zA00;
                    Boolean bool;
                    Object obj;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = this.A05;
                    c1ye.A05("messaging.inbox.impressiontracker.InboxImpressionTrackListenerInterfaceSpec", "logViewImpressionsOnIdle");
                    try {
                        if (this.A01 != null) {
                            if (this.A01 != C1Y5.A03) {
                            }
                            return;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A02("messaging.communitymessaging.analytics.impressiontracker.CommunityMessagingImpressionTracker");
                        try {
                            try {
                                Boolean boolBZU = this.A04.BZU("com.facebook.messaging.communitymessaging.plugins.analytics.CommunitymessagingAnalyticsKillSwitch");
                                if (boolBZU != null) {
                                    zA00 = boolBZU.booleanValue();
                                } else {
                                    int i2 = C1Y5.A00;
                                    zA00 = (C2PK.A00 != i2 || (bool = C2PK.A01) == null) ? C2PK.A00(c1ye, atomicIntegerA15, i2) : bool.booleanValue();
                                }
                                if (zA00) {
                                    FbUserSession fbUserSession2 = this.A03;
                                    Context context2 = this.A02;
                                    C24750yX.A0H(fbUserSession2, 1, context2);
                                    CommunityMessagingImpressionTracker communityMessagingImpressionTracker = new CommunityMessagingImpressionTracker();
                                    communityMessagingImpressionTracker.A01 = fbUserSession2;
                                    communityMessagingImpressionTracker.A00 = context2;
                                    communityMessagingImpressionTracker.A08 = C18N.A10();
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A00 = communityMessagingImpressionTracker;
                                    obj = C1Y5.A02;
                                } else {
                                    obj = C1Y5.A03;
                                }
                                this.A01 = obj;
                                C18P.A17(c1ye);
                                if (this.A01 != C1Y5.A03) {
                                    try {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.analytics.impressiontracker.CommunityMessagingImpressionTracker", "logViewImpressionsOnIdle");
                                        try {
                                            CommunityMessagingImpressionTracker communityMessagingImpressionTracker2 = this.A00;
                                            if (!list.isEmpty()) {
                                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                Iterator it = list.iterator();
                                                int i3 = 0;
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        Object next = it.next();
                                                        int i4 = i3 + 1;
                                                        if (i3 < 0) {
                                                            AbstractC16250gj.A1L();
                                                            break;
                                                        }
                                                        InboxTrackableItem inboxTrackableItem = (InboxTrackableItem) ((C51802Rf) list.get(i3)).A05;
                                                        if ((inboxTrackableItem != null ? inboxTrackableItem.A06 : null) == C29L.A1N) {
                                                            arrayListA0t.add(next);
                                                        }
                                                        i3 = i4;
                                                    } else {
                                                        communityMessagingImpressionTracker2.A07 = arrayListA0t;
                                                        if (!arrayListA0t.isEmpty()) {
                                                            List list2 = communityMessagingImpressionTracker2.A07;
                                                            if (list2 == null) {
                                                                str2 = "threadItems";
                                                            } else {
                                                                InboxTrackableItem inboxTrackableItem2 = (InboxTrackableItem) ((C51802Rf) list2.get(0)).A05;
                                                                if (inboxTrackableItem2 != null) {
                                                                    immutableMap = inboxTrackableItem2.A08;
                                                                    if (immutableMap != null) {
                                                                        obj = immutableMap.get("f");
                                                                    }
                                                                } else {
                                                                    immutableMap = null;
                                                                }
                                                                if (C24750yX.areEqual(obj, EnumC28011By.A0E.toString())) {
                                                                    communityMessagingImpressionTracker2.A04 = String.valueOf(immutableMap.get("group_id"));
                                                                    communityMessagingImpressionTracker2.A02 = String.valueOf(immutableMap.get("community_id"));
                                                                    communityMessagingImpressionTracker2.A05 = "channel_item";
                                                                    communityMessagingImpressionTracker2.A06 = "channels_list";
                                                                    communityMessagingImpressionTracker2.A03 = "channel_list_rendered";
                                                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                                                    List list3 = communityMessagingImpressionTracker2.A07;
                                                                    if (list3 == null) {
                                                                        str2 = "threadItems";
                                                                    } else {
                                                                        Iterator it2 = list3.iterator();
                                                                        while (it2.hasNext()) {
                                                                            InboxTrackableItem inboxTrackableItem3 = (InboxTrackableItem) ((C51802Rf) it2.next()).A05;
                                                                            if (inboxTrackableItem3 == null || (immutableMap2 = inboxTrackableItem3.A08) == null) {
                                                                                throw AnonymousClass001.A0O();
                                                                            }
                                                                            sbA0k.append(AbstractC10760Rg.A0M((String) immutableMap2.get("thread_id"), ','));
                                                                        }
                                                                        Map map = communityMessagingImpressionTracker2.A08;
                                                                        String str3 = communityMessagingImpressionTracker2.A06;
                                                                        if (str3 == null) {
                                                                            str2 = "surface";
                                                                        } else {
                                                                            map.put(str3, sbA0k.toString());
                                                                            map.put("left_nav", "2");
                                                                        }
                                                                    }
                                                                }
                                                                C22724AqU c22724AqU = (C22724AqU) AbstractC272018e.A05(83048);
                                                                String str4 = communityMessagingImpressionTracker2.A02;
                                                                String str5 = communityMessagingImpressionTracker2.A04;
                                                                String str6 = communityMessagingImpressionTracker2.A05;
                                                                if (str6 == null) {
                                                                    str2 = Property.SYMBOL_Z_ORDER_SOURCE;
                                                                } else {
                                                                    String str7 = communityMessagingImpressionTracker2.A03;
                                                                    if (str7 == null) {
                                                                        str2 = "event";
                                                                    } else {
                                                                        c22724AqU.A02(new CommunityMessagingLoggerModel(null, null, str4, str5, null, null, str6, "messenger", str7, null, null, communityMessagingImpressionTracker2.A08));
                                                                    }
                                                                }
                                                            }
                                                            C24750yX.A0O(str2);
                                                        }
                                                    }
                                                }
                                                throw C0RU.createAndThrow();
                                            }
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = 820237276;
                                    }
                                }
                                return;
                            } catch (Exception e2) {
                                this.A01 = C1Y5.A03;
                                throw e2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = -1763805368;
                        }
                        C0CT.A00(j, i);
                        throw th;
                    } finally {
                        c1ye.A00();
                    }
                }

                @Override // p000X.InterfaceC880248e
                public void Bm3() {
                    C18N.A19();
                    C1YE c1ye = this.A05;
                    c1ye.A05("messaging.inbox.impressiontracker.InboxImpressionTrackListenerInterfaceSpec", "notifyItemInViewport");
                    c1ye.A00();
                }

                @Override // p000X.InterfaceC880248e
                public void Bm5() {
                    C18N.A19();
                    C1YE c1ye = this.A05;
                    c1ye.A05("messaging.inbox.impressiontracker.InboxImpressionTrackListenerInterfaceSpec", "notifyItemNotInViewport");
                    c1ye.A00();
                }

                @Override // p000X.InterfaceC880248e
                public void D0R() {
                    C18N.A19();
                    C1YE c1ye = this.A05;
                    c1ye.A05("messaging.inbox.impressiontracker.InboxImpressionTrackListenerInterfaceSpec", "setIsVisibleToUser");
                    c1ye.A00();
                }

                @Override // p000X.InterfaceC880248e
                public void DIJ() {
                    C18N.A19();
                    C1YE c1ye = this.A05;
                    c1ye.A05("messaging.inbox.impressiontracker.InboxImpressionTrackListenerInterfaceSpec", "updateItemsForPageVisibility");
                    c1ye.A00();
                }
            };
        }
        this.A00 = interfaceC880248e;
    }
}
