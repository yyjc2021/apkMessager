package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import com.facebook.messaging.business.inboxads.plugins.inboxads.itemlistprocessor.InboxAdsItemListProcessorImplementation;
import com.facebook.messaging.friending.plugins.friendrequestinboxunit.itemsprocessor.FriendRequestItemProcessor;
import com.facebook.messaging.friending.plugins.inboxunit.itemsprocessor.PeopleYouMayKnowItemProcessor;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.inboxsubtabs.plugins.subtabs.itemlistprocessor.InboxSubtabsItemlistprocessorImplementation;
import com.facebook.messaging.inboxsubtabs.plugins.subtabs.nullstatelistprocessor.InboxSubtabsNullStateItemlistProcessorImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msplit.plugins.conversationstarters.itemlistprocessor.MSplitConversationStartersItemlistProcessorImplementation;
import com.facebook.messaging.nativepagereply.plugins.filters.filtersegmentedcontrolitemprocessor.FilterSegmentedControlItemProcessor;
import com.facebook.messaging.newfriendbump.plugins.positionedthreads.inboxitemsprocessor.NewFriendBumpInboxItemsProcessor;
import com.facebook.messaging.threadlist.morethreadsitem.plugins.itemlistprocessor.InboxMoreThreadsItemProcessorImplementation;
import com.facebook.messaging.threadlist.multiselect.plugins.itemlistprocessor.InboxMultiSelectModeEnabledProcessor;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.security.SecureRandom;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.28s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C478628s {
    public final C4B9 A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C478628s(final Context context, final FbUserSession fbUserSession, String str) {
        C4B9 c4b9;
        switch (str.hashCode()) {
            case -1499877767:
                if (str.equals("MarketplaceFolder")) {
                    c4b9 = new C4B9(fbUserSession, context) { // from class: X.3Od
                        public InboxSubtabsNullStateItemlistProcessorImplementation A01;
                        public Object A02;
                        public String[] A03;
                        public final Context A04;
                        public final FbUserSession A05;
                        public final C4H2 A06 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A07 = C1YE.A01;

                        {
                            this.A04 = context;
                            this.A05 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[Catch: Exception -> 0x004f, all -> 0x0055, TryCatch #0 {Exception -> 0x004f, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0034, B:17:0x0040, B:19:0x004c, B:18:0x004a, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:31:0x0012, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A00() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A02 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A07;
                                c1ye.A02("messaging.inboxsubtabs.subtabs.nullstatelistprocessor.InboxSubtabsNullStateItemlistProcessorImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A06.BZU("com.facebook.messaging.inboxsubtabs.plugins.subtabs.InboxSubtabsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC36731iG.A00 != i || (bool = AbstractC36731iG.A01) == null) ? AbstractC36731iG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A05;
                                            if (C18P.A0R(fbUserSession2).A01(fbUserSession2)) {
                                                this.A01 = new InboxSubtabsNullStateItemlistProcessorImplementation(fbUserSession2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A02 = obj;
                                        }
                                    } catch (Exception e) {
                                        this.A02 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A02 != C1Y5.A03;
                        }

                        /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
                        @Override // p000X.C4B9
                        public String[] B1f() {
                            String[] strArr = this.A03;
                            if (strArr == null) {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    this.A00 = A1N;
                                    i2 = A1N;
                                }
                                strArr = new String[i2];
                                if (A00()) {
                                    strArr[0] = "inbox_subtabs_null_state";
                                }
                                this.A03 = strArr;
                            }
                            return strArr;
                        }

                        @Override // p000X.C4B9
                        public ImmutableList CjG(HeterogeneousMap heterogeneousMap, C33901cz c33901cz, ImmutableList immutableList, String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A07;
                            c1ye.A05("messaging.inbox.itemlistprocessor.ItemListProcessorInterfaceSpec", "processItems");
                            try {
                                if (!str2.equals("inbox_subtabs_null_state") || !A00()) {
                                    return null;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.inboxsubtabs.subtabs.nullstatelistprocessor.InboxSubtabsNullStateItemlistProcessorImplementation", "processItems");
                                try {
                                    try {
                                        return this.A01.A00(immutableList);
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1396269673:
                if (str.equals("CommunityFolder")) {
                    c4b9 = new C4B9(fbUserSession, context) { // from class: X.3Of
                        public InboxSubtabsNullStateItemlistProcessorImplementation A01;
                        public Object A02;
                        public Object A03;
                        public Object A04;
                        public String[] A05;
                        public final Context A06;
                        public final FbUserSession A07;
                        public final C4H2 A08 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A09 = C1YE.A01;

                        {
                            this.A06 = context;
                            this.A07 = fbUserSession;
                        }

                        private boolean A00() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A02 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A09;
                                String strA00 = ECE.A00(2);
                                c1ye.A02("messaging.communitymessaging.communitieschatsdrawerfoldersection.itemlistprocessor.CommunitiesChatsDrawerFolderItemListProcessor");
                                try {
                                    try {
                                        Boolean boolBZU = this.A08.BZU(strA00);
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC69393Fo.A00 != i || (bool = AbstractC69393Fo.A01) == null) ? AbstractC69393Fo.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        this.A02 = zA00 ? C1Y5.A02 : C1Y5.A03;
                                    } catch (Exception e) {
                                        this.A02 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A02 != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[Catch: Exception -> 0x004f, all -> 0x0055, TryCatch #0 {Exception -> 0x004f, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0034, B:17:0x0040, B:19:0x004c, B:18:0x004a, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:31:0x0012, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A01() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A03 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A09;
                                c1ye.A02("messaging.inboxsubtabs.subtabs.nullstatelistprocessor.InboxSubtabsNullStateItemlistProcessorImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A08.BZU("com.facebook.messaging.inboxsubtabs.plugins.subtabs.InboxSubtabsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC36731iG.A00 != i || (bool = AbstractC36731iG.A01) == null) ? AbstractC36731iG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A07;
                                            if (C18P.A0R(fbUserSession2).A01(fbUserSession2)) {
                                                this.A01 = new InboxSubtabsNullStateItemlistProcessorImplementation(fbUserSession2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A03 = obj;
                                        }
                                    } catch (Exception e) {
                                        this.A03 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A03 != C1Y5.A03;
                        }

                        private boolean A02() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A04 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A09;
                                c1ye.A02("messaging.threadlist.morethreadsitem.itemlistprocessor.InboxMoreThreadsItemProcessorImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A08.BZU("com.facebook.messaging.threadlist.morethreadsitem.plugins.ThreadlistMorethreadsitemKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AnonymousClass298.A00 != i || (bool = AnonymousClass298.A01) == null) ? AnonymousClass298.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        this.A04 = zA00 ? C1Y5.A02 : C1Y5.A03;
                                    } catch (Exception e) {
                                        this.A04 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A04 != C1Y5.A03;
                        }

                        /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
                        @Override // p000X.C4B9
                        public String[] B1f() {
                            String[] strArr = this.A05;
                            if (strArr != null) {
                                return strArr;
                            }
                            int i = this.A00;
                            int i2 = i;
                            if (i == -1) {
                                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                int i3 = A1N;
                                if (A02()) {
                                    i3 = A1N + 1;
                                }
                                int i4 = i3;
                                if (A01()) {
                                    i4 = i3 + 1;
                                }
                                this.A00 = i4;
                                i2 = i4;
                            }
                            String[] strArr2 = new String[i2];
                            int i5 = 0;
                            if (A00()) {
                                strArr2[0] = "community_folder";
                                i5 = 1;
                            }
                            if (A02()) {
                                strArr2[i5] = "inbox_load_more";
                                i5++;
                            }
                            if (A01()) {
                                strArr2[i5] = "inbox_subtabs_null_state";
                            }
                            this.A05 = strArr2;
                            return strArr2;
                        }

                        @Override // p000X.C4B9
                        public ImmutableList CjG(HeterogeneousMap heterogeneousMap, C33901cz c33901cz, ImmutableList immutableList, String str2) {
                            ImmutableList immutableListA00;
                            long j;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A09;
                            c1ye.A05("messaging.inbox.itemlistprocessor.ItemListProcessorInterfaceSpec", "processItems");
                            try {
                                try {
                                    try {
                                        if (str2.equals("community_folder") && A00()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.communitieschatsdrawerfoldersection.itemlistprocessor.CommunitiesChatsDrawerFolderItemListProcessor", "processItems");
                                            C24750yX.A0G(immutableList, 0);
                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                            C4GG c4ggA0e = C18N.A0e(immutableList);
                                            while (c4ggA0e.hasNext()) {
                                                InterfaceC877646s interfaceC877646s = (InterfaceC877646s) c4ggA0e.next();
                                                if (interfaceC877646s instanceof C29B) {
                                                    ThreadSummary threadSummary = ((C29B) interfaceC877646s).A01;
                                                    if (C1289065j.A01(Long.valueOf(threadSummary.A0i.A0w()), threadSummary.A06)) {
                                                        arrayListA0t.add(interfaceC877646s);
                                                    } else {
                                                        arrayListA0t2.add(interfaceC877646s);
                                                    }
                                                } else {
                                                    C24750yX.A0F(interfaceC877646s);
                                                    arrayListA0t3.add(interfaceC877646s);
                                                }
                                            }
                                            ImmutableList.Builder builder = ImmutableList.builder();
                                            builder.addAll(arrayListA0t);
                                            builder.addAll(arrayListA0t3);
                                            if (!arrayListA0t2.isEmpty()) {
                                                builder.add((Object) new C48U() { // from class: X.33y
                                                    public static final StaticUnitConfig A01 = C18O.A0H(C0RG.A0M, "1982129382136295", AbstractC35771gZ.A00("1982129382136295"));
                                                    public final C29L A00;

                                                    {
                                                        StaticUnitConfig staticUnitConfig = A01;
                                                        this.A00 = C29L.A0I;
                                                    }

                                                    @Override // p000X.InterfaceC877646s
                                                    public C29L Auj() {
                                                        return this.A00;
                                                    }

                                                    @Override // p000X.InterfaceC877646s
                                                    public String BO4() {
                                                        return "COMMUNITY_FOLDER_FB_GROUP_HEADER";
                                                    }

                                                    @Override // p000X.InterfaceC877646s
                                                    public boolean Baq(InterfaceC877646s interfaceC877646s2) {
                                                        C24750yX.A0G(interfaceC877646s2, 0);
                                                        return interfaceC877646s2 instanceof C33y;
                                                    }
                                                });
                                                builder.addAll(arrayListA0t2);
                                            }
                                            immutableListA00 = C1C4.A01(builder);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (str2.equals("inbox_load_more") && A02()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.morethreadsitem.itemlistprocessor.InboxMoreThreadsItemProcessorImplementation", "processItems");
                                            immutableListA00 = InboxMoreThreadsItemProcessorImplementation.A00(immutableList);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else {
                                            if (!str2.equals("inbox_subtabs_null_state") || !A01()) {
                                                return null;
                                            }
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.inboxsubtabs.subtabs.nullstatelistprocessor.InboxSubtabsNullStateItemlistProcessorImplementation", "processItems");
                                            immutableListA00 = this.A01.A00(immutableList);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        }
                                        return immutableListA00;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A18(c1ye);
                                    throw th;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1079793746:
                if (str.equals("PublicChannelInvitesList")) {
                    c4b9 = new C4B9(fbUserSession, context) { // from class: X.3Oc
                        public Object A01;
                        public String[] A02;
                        public final Context A03;
                        public final FbUserSession A04;
                        public final C4H2 A05 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A06 = C1YE.A01;

                        {
                            this.A03 = context;
                            this.A04 = fbUserSession;
                        }

                        private boolean A00() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A01 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A06;
                                c1ye.A02("messaging.publicchats.threadlist.leftnav.nullstateitemlistprocessor.PublicChannelInvitesNullStateItemListProcessorImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A05.BZU("com.facebook.messaging.publicchats.plugins.threadlist.PublicchatsThreadlistKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (C2VE.A00 != i || (bool = C2VE.A01) == null) ? C2VE.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        this.A01 = zA00 ? C1Y5.A02 : C1Y5.A03;
                                    } catch (Exception e) {
                                        this.A01 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A01 != C1Y5.A03;
                        }

                        /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
                        @Override // p000X.C4B9
                        public String[] B1f() {
                            String[] strArr = this.A02;
                            if (strArr == null) {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    this.A00 = A1N;
                                    i2 = A1N;
                                }
                                strArr = new String[i2];
                                if (A00()) {
                                    strArr[0] = "public_channel_invites_null_state";
                                }
                                this.A02 = strArr;
                            }
                            return strArr;
                        }

                        @Override // p000X.C4B9
                        public ImmutableList CjG(HeterogeneousMap heterogeneousMap, C33901cz c33901cz, ImmutableList immutableList, String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A06;
                            c1ye.A05("messaging.inbox.itemlistprocessor.ItemListProcessorInterfaceSpec", "processItems");
                            try {
                                if (!str2.equals("public_channel_invites_null_state") || !A00()) {
                                    return null;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.publicchats.threadlist.leftnav.nullstateitemlistprocessor.PublicChannelInvitesNullStateItemListProcessorImplementation", "processItems");
                                try {
                                    try {
                                        C24750yX.A0G(immutableList, 0);
                                        if (immutableList.isEmpty()) {
                                            immutableList = ImmutableList.m411of((Object) new C48U() { // from class: X.33w
                                                public static final StaticUnitConfig A00 = C18O.A0H(C0RG.A0H, "826634672929275", null);

                                                {
                                                    StaticUnitConfig staticUnitConfig = A00;
                                                }

                                                @Override // p000X.InterfaceC877646s
                                                public C29L Auj() {
                                                    return C29L.A17;
                                                }

                                                @Override // p000X.InterfaceC877646s
                                                public String BO4() {
                                                    return "PUBLIC_CHANNEL_INVITES_NULL_STATE";
                                                }

                                                @Override // p000X.InterfaceC877646s
                                                public boolean Baq(InterfaceC877646s interfaceC877646s) {
                                                    C24750yX.A0G(interfaceC877646s, 0);
                                                    return interfaceC877646s instanceof C674233w;
                                                }
                                            });
                                            C24750yX.A0C(immutableList);
                                        }
                                        return immutableList;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 70791782:
                if (str.equals("Inbox")) {
                    c4b9 = new C4B9(fbUserSession, context) { // from class: X.28t
                        public InboxAdsItemListProcessorImplementation A01;
                        public FriendRequestItemProcessor A02;
                        public PeopleYouMayKnowItemProcessor A03;
                        public InboxSubtabsItemlistprocessorImplementation A04;
                        public InboxSubtabsNullStateItemlistProcessorImplementation A05;
                        public MSplitConversationStartersItemlistProcessorImplementation A06;
                        public FilterSegmentedControlItemProcessor A07;
                        public NewFriendBumpInboxItemsProcessor A08;
                        public InboxMultiSelectModeEnabledProcessor A09;
                        public Object A0A;
                        public Object A0B;
                        public Object A0C;
                        public Object A0D;
                        public Object A0E;
                        public Object A0F;
                        public Object A0G;
                        public Object A0H;
                        public Object A0I;
                        public Object A0J;
                        public String[] A0K;
                        public final Context A0L;
                        public final FbUserSession A0M;
                        public final C4H2 A0N = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0O = C1YE.A01;

                        {
                            this.A0L = context;
                            this.A0M = fbUserSession;
                        }

                        @NeverInline
                        public static int A00(C37601jo c37601jo) {
                            return (int) ((MobileConfigUnsafeContext) C37601jo.A00(c37601jo)).AxI(36604460077817030L);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public static ImmutableList A01(InboxAdsItemListProcessorImplementation inboxAdsItemListProcessorImplementation, C1YE c1ye, ImmutableList immutableList, ImmutableList immutableList2) {
                            try {
                                try {
                                    try {
                                        int iA00 = AbstractC29311Iu.A00(InboxAdsItemListProcessorImplementation.A08, immutableList2.iterator());
                                        if (iA00 != -1) {
                                            ImmutableList.Builder builder = ImmutableList.builder();
                                            builder.addAll(AbstractC53412Zr.A03(immutableList2, iA00));
                                            builder.addAll(AbstractC53412Zr.A02(immutableList2, iA00 + 1));
                                            immutableList = builder.build();
                                            C24750yX.A0F(immutableList);
                                            Predicate predicate = InboxAdsItemListProcessorImplementation.A09;
                                            C54702cC c54702cCA00 = AbstractC53412Zr.A00(predicate, immutableList);
                                            Function function = InboxAdsItemListProcessorImplementation.A07;
                                            ImmutableList immutableListCopyOf = ImmutableList.copyOf(AbstractC53412Zr.A01(function, c54702cCA00));
                                            C0M4 c0m4 = inboxAdsItemListProcessorImplementation.A04.A00;
                                            C28X c28x = (C28X) c0m4.get();
                                            C24750yX.A0F(immutableListCopyOf);
                                            C477128c c477128cA01 = c28x.A01(inboxAdsItemListProcessorImplementation.A02, immutableListCopyOf);
                                            int size = immutableList.size();
                                            int i = -1;
                                            for (int i2 = 0; i2 < size; i2++) {
                                                Object obj = immutableList.get(i2);
                                                if (predicate.apply(obj) && c477128cA01.apply(function.apply(obj))) {
                                                    i = i2;
                                                }
                                            }
                                            int i3 = i + 1;
                                            ((C28X) c0m4.get()).A01.A00.get();
                                            int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594598831393165L);
                                            ((C28X) c0m4.get()).A01.A00.get();
                                            int iNextInt = ((SecureRandom) inboxAdsItemListProcessorImplementation.A05.A00.get()).nextInt((iAxI - ((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594598831327628L))) + 1);
                                            ((C28X) c0m4.get()).A01.A00.get();
                                            int iAxI2 = i3 + ((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594598831327628L)) + iNextInt;
                                            if (iAxI2 < ((MobileConfigUnsafeContext) C1CO.A08()).AxI(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313123854818081L) ? 36594598831458702L : 36592206542340708L)) {
                                                C62112rg c62112rgA00 = C1NF.A00((C1NF) C36831iR.A00((C36831iR) inboxAdsItemListProcessorImplementation.A03.A00.get()), C1OD.A02, "inbox_ad_error");
                                                if (c62112rgA00.isSampled()) {
                                                    c62112rgA00.A69("error_type", Integer.valueOf(AbstractC68773Da.A00(C0RG.A0Y)));
                                                    c62112rgA00.A69("p_rows", Integer.valueOf(iAxI2));
                                                    c62112rgA00.A7f("pigeon_reserved_keyword_module", "messenger_inbox_ads");
                                                    c62112rgA00.Beo();
                                                }
                                            } else {
                                                E e = immutableList2.get(iA00);
                                                C24750yX.A0K(e, "null cannot be cast to non-null type com.facebook.messaging.business.inboxads.common.InboxAdsItem");
                                                InboxAdsItem inboxAdsItem = (InboxAdsItem) e;
                                                if (iAxI2 != inboxAdsItemListProcessorImplementation.A00 || inboxAdsItemListProcessorImplementation.A01 != inboxAdsItem) {
                                                    C36831iR c36831iR = (C36831iR) inboxAdsItemListProcessorImplementation.A03.A00.get();
                                                    String str2 = inboxAdsItem.A00.A0F;
                                                    C24750yX.A0C(str2);
                                                    c36831iR.A09(str2, iAxI2);
                                                }
                                                inboxAdsItemListProcessorImplementation.A00 = iAxI2;
                                                inboxAdsItemListProcessorImplementation.A01 = inboxAdsItem;
                                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                                builder2.addAll(AbstractC53412Zr.A03(immutableList, iAxI2));
                                                builder2.add(immutableList2.get(iA00));
                                                builder2.addAll(AbstractC53412Zr.A02(immutableList, iAxI2));
                                                immutableList = builder2.build();
                                                C24750yX.A0C(immutableList);
                                            }
                                        }
                                        return immutableList;
                                    } finally {
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Not initialized variable reg: 12, insn: 0x02e1: IGET (r1 I:long) = (r12 I:X.1YE) A[Catch: all -> 0x02f0, TRY_ENTER] X.1YE.A00 long, block:B:139:0x02e1 */
                        /* JADX WARN: Not initialized variable reg: 12, insn: 0x02f1: INVOKE (r12 I:X.1YE) VIRTUAL call: X.1YE.A00():void A[MD:():void (m)], block:B:144:0x02f1 */
                        /* JADX WARN: Removed duplicated region for block: B:122:0x028d A[Catch: Exception -> 0x02de, all -> 0x02e0, TryCatch #2 {Exception -> 0x02de, blocks: (B:3:0x0001, B:4:0x0017, B:6:0x001d, B:8:0x002b, B:9:0x002f, B:11:0x0035, B:13:0x003b, B:14:0x0043, B:16:0x0049, B:130:0x02c8, B:17:0x004d, B:19:0x0057, B:21:0x005d, B:23:0x0063, B:25:0x0069, B:26:0x007c, B:28:0x0082, B:40:0x00ba, B:29:0x0086, B:30:0x008a, B:32:0x0090, B:34:0x009e, B:36:0x00a6, B:37:0x00b0, B:39:0x00b6, B:41:0x00c0, B:42:0x00cf, B:43:0x00da, B:45:0x00e0, B:47:0x00e6, B:48:0x00f7, B:50:0x00fd, B:51:0x0101, B:52:0x0105, B:54:0x010b, B:56:0x0119, B:58:0x0138, B:60:0x013e, B:62:0x014c, B:63:0x0150, B:65:0x0158, B:66:0x016a, B:67:0x0172, B:69:0x0178, B:71:0x0186, B:73:0x018c, B:75:0x0190, B:77:0x0198, B:78:0x01a2, B:80:0x01a8, B:83:0x01bf, B:85:0x01c3, B:87:0x01c7, B:89:0x01ce, B:99:0x0208, B:101:0x020f, B:103:0x0237, B:105:0x0245, B:108:0x0252, B:106:0x024c, B:91:0x01d2, B:93:0x01d6, B:95:0x01dd, B:110:0x025b, B:113:0x0264, B:124:0x029e, B:125:0x02a6, B:117:0x026d, B:119:0x0273, B:122:0x028d, B:121:0x027b, B:123:0x029a, B:126:0x02a9, B:127:0x02be, B:129:0x02c4), top: B:146:0x0001, outer: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:28:0x0082 A[Catch: Exception -> 0x02de, all -> 0x02e0, LOOP:2: B:26:0x007c->B:28:0x0082, LOOP_END, TryCatch #2 {Exception -> 0x02de, blocks: (B:3:0x0001, B:4:0x0017, B:6:0x001d, B:8:0x002b, B:9:0x002f, B:11:0x0035, B:13:0x003b, B:14:0x0043, B:16:0x0049, B:130:0x02c8, B:17:0x004d, B:19:0x0057, B:21:0x005d, B:23:0x0063, B:25:0x0069, B:26:0x007c, B:28:0x0082, B:40:0x00ba, B:29:0x0086, B:30:0x008a, B:32:0x0090, B:34:0x009e, B:36:0x00a6, B:37:0x00b0, B:39:0x00b6, B:41:0x00c0, B:42:0x00cf, B:43:0x00da, B:45:0x00e0, B:47:0x00e6, B:48:0x00f7, B:50:0x00fd, B:51:0x0101, B:52:0x0105, B:54:0x010b, B:56:0x0119, B:58:0x0138, B:60:0x013e, B:62:0x014c, B:63:0x0150, B:65:0x0158, B:66:0x016a, B:67:0x0172, B:69:0x0178, B:71:0x0186, B:73:0x018c, B:75:0x0190, B:77:0x0198, B:78:0x01a2, B:80:0x01a8, B:83:0x01bf, B:85:0x01c3, B:87:0x01c7, B:89:0x01ce, B:99:0x0208, B:101:0x020f, B:103:0x0237, B:105:0x0245, B:108:0x0252, B:106:0x024c, B:91:0x01d2, B:93:0x01d6, B:95:0x01dd, B:110:0x025b, B:113:0x0264, B:124:0x029e, B:125:0x02a6, B:117:0x026d, B:119:0x0273, B:122:0x028d, B:121:0x027b, B:123:0x029a, B:126:0x02a9, B:127:0x02be, B:129:0x02c4), top: B:146:0x0001, outer: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:50:0x00fd A[Catch: Exception -> 0x02de, all -> 0x02e0, LOOP:5: B:48:0x00f7->B:50:0x00fd, LOOP_END, TryCatch #2 {Exception -> 0x02de, blocks: (B:3:0x0001, B:4:0x0017, B:6:0x001d, B:8:0x002b, B:9:0x002f, B:11:0x0035, B:13:0x003b, B:14:0x0043, B:16:0x0049, B:130:0x02c8, B:17:0x004d, B:19:0x0057, B:21:0x005d, B:23:0x0063, B:25:0x0069, B:26:0x007c, B:28:0x0082, B:40:0x00ba, B:29:0x0086, B:30:0x008a, B:32:0x0090, B:34:0x009e, B:36:0x00a6, B:37:0x00b0, B:39:0x00b6, B:41:0x00c0, B:42:0x00cf, B:43:0x00da, B:45:0x00e0, B:47:0x00e6, B:48:0x00f7, B:50:0x00fd, B:51:0x0101, B:52:0x0105, B:54:0x010b, B:56:0x0119, B:58:0x0138, B:60:0x013e, B:62:0x014c, B:63:0x0150, B:65:0x0158, B:66:0x016a, B:67:0x0172, B:69:0x0178, B:71:0x0186, B:73:0x018c, B:75:0x0190, B:77:0x0198, B:78:0x01a2, B:80:0x01a8, B:83:0x01bf, B:85:0x01c3, B:87:0x01c7, B:89:0x01ce, B:99:0x0208, B:101:0x020f, B:103:0x0237, B:105:0x0245, B:108:0x0252, B:106:0x024c, B:91:0x01d2, B:93:0x01d6, B:95:0x01dd, B:110:0x025b, B:113:0x0264, B:124:0x029e, B:125:0x02a6, B:117:0x026d, B:119:0x0273, B:122:0x028d, B:121:0x027b, B:123:0x029a, B:126:0x02a9, B:127:0x02be, B:129:0x02c4), top: B:146:0x0001, outer: #1 }] */
                        /* JADX WARN: Type inference failed for: r12v1, types: [X.1YE] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public static ImmutableList A02(FriendRequestItemProcessor friendRequestItemProcessor, C1YE c1ye, C33901cz c33901cz, ImmutableList immutableList, ImmutableList immutableList2) {
                            C1YE c1yeA00;
                            ?? r12;
                            ArrayList arrayListA0t;
                            boolean z;
                            int i;
                            int iA00;
                            ThreadSummary threadSummary;
                            boolean z2;
                            ThreadSummary threadSummary2;
                            ThreadSummary threadSummary3;
                            ThreadSummary threadSummary4;
                            Iterator<E> it;
                            Iterator<E> it2;
                            try {
                                try {
                                    try {
                                        C24750yX.A0G(c33901cz, 1);
                                        Function1 function1 = friendRequestItemProcessor.A06;
                                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                        Iterator<E> it3 = immutableList2.iterator();
                                        while (it3.hasNext()) {
                                            Object next = it3.next();
                                            if (AnonymousClass001.A1U(function1.invoke(next))) {
                                                arrayListA0t2.add(next);
                                            }
                                        }
                                        if (!arrayListA0t2.isEmpty()) {
                                            if (friendRequestItemProcessor.A04.A03) {
                                                arrayListA0t = AnonymousClass001.A0t();
                                                Iterator<E> it4 = immutableList2.iterator();
                                                while (it4.hasNext()) {
                                                    A0B(arrayListA0t, it4, function1);
                                                }
                                            } else {
                                                Boolean bool = (Boolean) c33901cz.A02("is_low_count_key", null);
                                                if (bool == null || !bool.booleanValue()) {
                                                    Function1 function12 = friendRequestItemProcessor.A05;
                                                    if ((immutableList2 instanceof Collection) && immutableList2.isEmpty()) {
                                                        A0A("FriendRequestItemProcessor", "wrong_friend_request_or_pymk_unit_type", "low_count");
                                                        arrayListA0t = AnonymousClass001.A0t();
                                                        it = immutableList2.iterator();
                                                        while (it.hasNext()) {
                                                        }
                                                    } else {
                                                        Iterator<E> it5 = immutableList2.iterator();
                                                        while (it5.hasNext()) {
                                                            if (AnonymousClass001.A1U(function12.invoke(it5.next()))) {
                                                                boolean zA1X = C18N.A1X(C37601jo.A00((C37601jo) C273418w.A0D(friendRequestItemProcessor.A03)), 36322985100005002L);
                                                                arrayListA0t = AnonymousClass001.A0t();
                                                                Iterator<E> it6 = immutableList2.iterator();
                                                                if (zA1X) {
                                                                    while (it6.hasNext()) {
                                                                        Object next2 = it6.next();
                                                                        InterfaceC877646s interfaceC877646s = (InterfaceC877646s) next2;
                                                                        C24750yX.A0F(interfaceC877646s);
                                                                        if (interfaceC877646s instanceof InboxAdsItem) {
                                                                            arrayListA0t.add(next2);
                                                                        }
                                                                    }
                                                                    int size = arrayListA0t.size();
                                                                    boolean z3 = false;
                                                                    if (size > 0) {
                                                                        z = true;
                                                                        i = ((AbstractC877946x) ((InterfaceC877646s) arrayListA0t.get(size - 1))).AxD().A01;
                                                                    } else {
                                                                        z = false;
                                                                        i = -1;
                                                                    }
                                                                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                                                    Iterator<E> it7 = immutableList2.iterator();
                                                                    while (it7.hasNext()) {
                                                                        Object next3 = it7.next();
                                                                        InterfaceC877646s interfaceC877646s2 = (InterfaceC877646s) next3;
                                                                        C24750yX.A0F(interfaceC877646s2);
                                                                        if ((interfaceC877646s2 instanceof C29B) && (threadSummary4 = ((C29B) interfaceC877646s2).A01) != null && threadSummary4.A2X) {
                                                                            arrayListA0t3.add(next3);
                                                                        }
                                                                    }
                                                                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                                                    C4GG c4ggA0e = C18N.A0e(immutableList2);
                                                                    boolean z4 = false;
                                                                    while (c4ggA0e.hasNext()) {
                                                                        InterfaceC877646s interfaceC877646s3 = (InterfaceC877646s) c4ggA0e.next();
                                                                        Function1 function13 = friendRequestItemProcessor.A06;
                                                                        C24750yX.A0F(interfaceC877646s3);
                                                                        if (!AnonymousClass001.A1U(function13.invoke(interfaceC877646s3))) {
                                                                            if (!z3 && !(interfaceC877646s3 instanceof InboxAdsItem) && ((!((z2 = interfaceC877646s3 instanceof C29B)) || (threadSummary3 = ((C29B) interfaceC877646s3).A01) == null || !threadSummary3.A2X) && z2 && (threadSummary2 = ((C29B) interfaceC877646s3).A01) != null && threadSummary2.A0N < friendRequestItemProcessor.A01.now() - TimeUnit.DAYS.toMillis(C18N.A0B(C37601jo.A00((C37601jo) C273418w.A0D(friendRequestItemProcessor.A03)), 36604460076899518L)))) {
                                                                                int iIndexOf = immutableList2.indexOf(interfaceC877646s3);
                                                                                C37601jo c37601jo = (C37601jo) C273418w.A0D(friendRequestItemProcessor.A03);
                                                                                if (iIndexOf > (z ? c37601jo.A02(friendRequestItemProcessor.A00) : A00(c37601jo))) {
                                                                                    arrayListA0t4.addAll(arrayListA0t2);
                                                                                    z3 = true;
                                                                                }
                                                                            }
                                                                            if ((interfaceC877646s3 instanceof C29B) && (threadSummary = ((C29B) interfaceC877646s3).A01) != null && threadSummary.A0N >= friendRequestItemProcessor.A01.now() - TimeUnit.DAYS.toMillis(C18N.A0B(C37601jo.A00((C37601jo) C273418w.A0D(friendRequestItemProcessor.A03)), 36604460076899518L))) {
                                                                                z4 = true;
                                                                            }
                                                                            arrayListA0t4.add(interfaceC877646s3);
                                                                        }
                                                                    }
                                                                    if (!z3) {
                                                                        if (z4) {
                                                                            arrayListA0t4.addAll(arrayListA0t2);
                                                                        } else {
                                                                            boolean zIsEmpty = arrayListA0t3.isEmpty();
                                                                            if (z) {
                                                                                iA00 = !zIsEmpty ? FriendRequestItemProcessor.A00(friendRequestItemProcessor, size, i, arrayListA0t3.size()) : arrayListA0t3.isEmpty() ? FriendRequestItemProcessor.A00(friendRequestItemProcessor, size, i, 0) : A00((C37601jo) C273418w.A0D(friendRequestItemProcessor.A03));
                                                                                arrayListA0t4.addAll(iA00, arrayListA0t2);
                                                                            } else {
                                                                                if (!zIsEmpty) {
                                                                                    iA00 = A00((C37601jo) C273418w.A0D(friendRequestItemProcessor.A03)) + arrayListA0t3.size();
                                                                                }
                                                                                arrayListA0t4.addAll(iA00, arrayListA0t2);
                                                                            }
                                                                        }
                                                                    }
                                                                    ImmutableList.Builder builder = ImmutableList.builder();
                                                                    builder.addAll(arrayListA0t4);
                                                                    C273418w.A0G(friendRequestItemProcessor.A02);
                                                                    immutableList = C28X.A00(immutableList2, C1C4.A01(builder));
                                                                } else {
                                                                    while (it6.hasNext()) {
                                                                        A0B(arrayListA0t, it6, function1);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        A0A("FriendRequestItemProcessor", "wrong_friend_request_or_pymk_unit_type", "low_count");
                                                        arrayListA0t = AnonymousClass001.A0t();
                                                        it = immutableList2.iterator();
                                                        while (it.hasNext()) {
                                                            A0B(arrayListA0t, it, function1);
                                                        }
                                                    }
                                                } else {
                                                    C75083cS c75083cS = C75083cS.A00;
                                                    if ((immutableList2 instanceof Collection) && immutableList2.isEmpty()) {
                                                        A0A("FriendRequestItemProcessor", "wrong_friend_request_or_pymk_unit_type", "all_count");
                                                        Function1 function14 = friendRequestItemProcessor.A06;
                                                        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                                                        it2 = immutableList2.iterator();
                                                        while (it2.hasNext()) {
                                                        }
                                                        immutableList = AbstractC07670Bu.A00(arrayListA0t5);
                                                    } else {
                                                        Iterator<E> it8 = immutableList2.iterator();
                                                        while (it8.hasNext()) {
                                                            if (AnonymousClass001.A1U(c75083cS.invoke(it8.next()))) {
                                                                if (c33901cz.A02(null, C37091iv.class) == null) {
                                                                    Function1 function15 = friendRequestItemProcessor.A06;
                                                                    ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                                                                    Iterator<E> it9 = immutableList2.iterator();
                                                                    while (it9.hasNext()) {
                                                                        A0B(arrayListA0t6, it9, function15);
                                                                    }
                                                                    ImmutableList immutableListA00 = AbstractC07670Bu.A00(arrayListA0t6);
                                                                    C273418w.A0G(friendRequestItemProcessor.A02);
                                                                    immutableList = C28X.A00(immutableList2, immutableListA00);
                                                                } else {
                                                                    C273418w.A0G(friendRequestItemProcessor.A02);
                                                                    immutableList = C28X.A00(immutableList2, immutableList2);
                                                                }
                                                            }
                                                        }
                                                        A0A("FriendRequestItemProcessor", "wrong_friend_request_or_pymk_unit_type", "all_count");
                                                        Function1 function142 = friendRequestItemProcessor.A06;
                                                        ArrayList arrayListA0t52 = AnonymousClass001.A0t();
                                                        it2 = immutableList2.iterator();
                                                        while (it2.hasNext()) {
                                                            A0B(arrayListA0t52, it2, function142);
                                                        }
                                                        immutableList = AbstractC07670Bu.A00(arrayListA0t52);
                                                    }
                                                }
                                            }
                                            immutableList = AbstractC07670Bu.A00(arrayListA0t);
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                        c1ye.A00();
                                        return immutableList;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    c1yeA00.A00();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                long j2 = r12.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                                throw th2;
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:10:0x0024 A[Catch: Exception -> 0x0088, all -> 0x008a, LOOP:0: B:8:0x001e->B:10:0x0024, LOOP_END, TryCatch #0 {Exception -> 0x0088, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000d, B:8:0x001e, B:10:0x0024, B:22:0x005a, B:11:0x0028, B:12:0x002c, B:14:0x0032, B:16:0x0040, B:18:0x0048, B:19:0x0050, B:21:0x0056, B:23:0x005f, B:24:0x006d), top: B:40:0x0001, outer: #2 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public static ImmutableList A03(PeopleYouMayKnowItemProcessor peopleYouMayKnowItemProcessor, C1YE c1ye, C33901cz c33901cz, ImmutableList immutableList, Function1 function1) {
                            ImmutableList immutableListA00;
                            Iterator<E> it;
                            try {
                                try {
                                    try {
                                        C75093cT c75093cT = C75093cT.A00;
                                        if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
                                            A0A("PeopleYouMayKnowItemProcessor", "wrong_pymk_unit_type", "all_count");
                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                            it = immutableList.iterator();
                                            while (it.hasNext()) {
                                            }
                                            immutableListA00 = AbstractC07670Bu.A00(arrayListA0t);
                                        } else {
                                            Iterator<E> it2 = immutableList.iterator();
                                            while (it2.hasNext()) {
                                                if (AnonymousClass001.A1U(c75093cT.invoke(it2.next()))) {
                                                    if (c33901cz.A02(null, C37091iv.class) == null) {
                                                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                        Iterator<E> it3 = immutableList.iterator();
                                                        while (it3.hasNext()) {
                                                            A0B(arrayListA0t2, it3, function1);
                                                        }
                                                        ImmutableList immutableListA002 = AbstractC07670Bu.A00(arrayListA0t2);
                                                        C273418w.A0G(peopleYouMayKnowItemProcessor.A02);
                                                        immutableListA00 = C28X.A00(immutableList, immutableListA002);
                                                    } else {
                                                        C273418w.A0G(peopleYouMayKnowItemProcessor.A02);
                                                        immutableListA00 = C28X.A00(immutableList, immutableList);
                                                    }
                                                }
                                            }
                                            A0A("PeopleYouMayKnowItemProcessor", "wrong_pymk_unit_type", "all_count");
                                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                            it = immutableList.iterator();
                                            while (it.hasNext()) {
                                                A0B(arrayListA0t3, it, function1);
                                            }
                                            immutableListA00 = AbstractC07670Bu.A00(arrayListA0t3);
                                        }
                                        return immutableListA00;
                                    } finally {
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0039 A[Catch: Exception -> 0x007a, all -> 0x007c, TryCatch #0 {Exception -> 0x007a, blocks: (B:3:0x0002, B:5:0x000e, B:25:0x0058, B:27:0x0060, B:13:0x002b, B:14:0x0033, B:16:0x0039, B:18:0x0041, B:28:0x0064, B:9:0x0021, B:11:0x0025, B:19:0x0045, B:20:0x0049, B:22:0x004f), top: B:44:0x0002, outer: #2 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public static ImmutableList A04(InboxSubtabsItemlistprocessorImplementation inboxSubtabsItemlistprocessorImplementation, C1YE c1ye, C33901cz c33901cz, ImmutableList immutableList, AbstractCollection abstractCollection) {
                            Iterator it;
                            try {
                                try {
                                    try {
                                        C24750yX.A0G(c33901cz, 1);
                                        AtomicBoolean atomicBoolean = inboxSubtabsItemlistprocessorImplementation.A00;
                                        if (!atomicBoolean.get()) {
                                            Object objA02 = c33901cz.A02(null, C37091iv.class);
                                            if (c33901cz.A02(null, EnumC28201Db.class) != EnumC28201Db.A02) {
                                                if (!(abstractCollection instanceof Collection) || !abstractCollection.isEmpty()) {
                                                    Iterator it2 = abstractCollection.iterator();
                                                    while (it2.hasNext()) {
                                                        if (it2.next() instanceof C29B) {
                                                            atomicBoolean.compareAndSet(false, true);
                                                            break;
                                                        }
                                                    }
                                                }
                                                ImmutableList.Builder builder = ImmutableList.builder();
                                                it = abstractCollection.iterator();
                                                while (it.hasNext()) {
                                                }
                                                immutableList = C1C4.A01(builder);
                                            } else {
                                                if (objA02 != null && !objA02.equals(C37091iv.A04)) {
                                                    atomicBoolean.compareAndSet(false, true);
                                                    break;
                                                }
                                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                                it = abstractCollection.iterator();
                                                while (it.hasNext()) {
                                                    Object next = it.next();
                                                    if (!(next instanceof C57292hS)) {
                                                        builder2.add(next);
                                                    }
                                                }
                                                immutableList = C1C4.A01(builder2);
                                            }
                                        }
                                        return immutableList;
                                    } finally {
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        public static ImmutableList A05(MSplitConversationStartersItemlistProcessorImplementation mSplitConversationStartersItemlistProcessorImplementation, C1YE c1ye, C33901cz c33901cz, ImmutableList immutableList, ImmutableList immutableList2) {
                            try {
                                try {
                                    try {
                                        C24750yX.A0G(c33901cz, 1);
                                        Object objA02 = c33901cz.A02(null, C37091iv.class);
                                        boolean z = false;
                                        if (!(immutableList2 instanceof Collection) || !immutableList2.isEmpty()) {
                                            Iterator<E> it = immutableList2.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    break;
                                                }
                                                if (it.next() instanceof C477428f) {
                                                    z = true;
                                                    break;
                                                }
                                            }
                                        }
                                        if (objA02 == null || z) {
                                            Function1 function1 = mSplitConversationStartersItemlistProcessorImplementation.A01;
                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                            Iterator<E> it2 = immutableList2.iterator();
                                            while (it2.hasNext()) {
                                                Object next = it2.next();
                                                if (AnonymousClass001.A1U(function1.invoke(next))) {
                                                    arrayListA0t.add(next);
                                                }
                                            }
                                            if (!arrayListA0t.isEmpty()) {
                                                ImmutableList.Builder builder = ImmutableList.builder();
                                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                Iterator<E> it3 = immutableList2.iterator();
                                                while (it3.hasNext()) {
                                                    A0B(arrayListA0t2, it3, function1);
                                                }
                                                ImmutableList immutableListA02 = C1C4.A02(builder, arrayListA0t2);
                                                C273418w.A0G(mSplitConversationStartersItemlistProcessorImplementation.A00);
                                                C24750yX.A0F(immutableListA02);
                                                immutableList = C28X.A00(immutableList2, immutableListA02);
                                            }
                                        }
                                        return immutableList;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A00();
                                }
                            } finally {
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            }
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
                        
                            if (r2 == false) goto L16;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
                        
                            r1 = r6.iterator();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
                        
                            if (r1.hasNext() == false) goto L57;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
                        
                            if ((r1.next() instanceof p000X.C29B) == false) goto L59;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
                        
                            if (r6.isEmpty() == false) goto L16;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
                        
                            r3 = p000X.AnonymousClass001.A0t();
                            r2 = r6.iterator();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
                        
                            if (r2.hasNext() == false) goto L52;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
                        
                            r1 = r2.next();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:28:0x005e, code lost:
                        
                            if ((r1 instanceof p000X.C673233m) != false) goto L55;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
                        
                            r3.add(r1);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:30:0x0064, code lost:
                        
                            r5 = p000X.AbstractC07670Bu.A00(r3);
                         */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public static ImmutableList A06(FilterSegmentedControlItemProcessor filterSegmentedControlItemProcessor, C1YE c1ye, ImmutableList immutableList, AbstractCollection abstractCollection) {
                            try {
                                try {
                                    try {
                                        if (((C35331fn) AbstractC29061Hl.A06(filterSegmentedControlItemProcessor.A00, 69567)).A00 == EnumC28201Db.A02 && (!((r2 = abstractCollection instanceof Collection)) || !abstractCollection.isEmpty())) {
                                            Iterator it = abstractCollection.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    break;
                                                }
                                                if (it.next() instanceof C673233m) {
                                                    break;
                                                }
                                            }
                                        }
                                        return immutableList;
                                    } finally {
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    }
                                } finally {
                                    c1ye.A00();
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public static ImmutableList A07(NewFriendBumpInboxItemsProcessor newFriendBumpInboxItemsProcessor, C1YE c1ye, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, C61792r9 c61792r9, int i) {
                            int i2 = 0;
                            try {
                                try {
                                    try {
                                        E e = immutableList2.get(i);
                                        C24750yX.A0K(e, "null cannot be cast to non-null type com.facebook.messaging.threadlist.threaditem.InboxUnitThreadItem");
                                        C29B c29b = (C29B) e;
                                        if (newFriendBumpInboxItemsProcessor.A02 == 0 && newFriendBumpInboxItemsProcessor.A01 == 0) {
                                            newFriendBumpInboxItemsProcessor.A02 = newFriendBumpInboxItemsProcessor.A00;
                                            newFriendBumpInboxItemsProcessor.A01 = c29b.AxD().A04;
                                            C273418w.A0G(newFriendBumpInboxItemsProcessor.A05);
                                            String strA0y = c29b.A01.A0i.A0y();
                                            long j = c29b.AxD().A01;
                                            C56332fO c56332fOA06 = C56332fO.A06(AbstractC187008qz.A01());
                                            if (C0JZ.A00(c56332fOA06)) {
                                                c56332fOA06.A0C("event", "new_friend_bump_reposition");
                                                c56332fOA06.A0C("thread_id", strA0y);
                                                c56332fOA06.A0B("previous_inbox_position", Long.valueOf(j));
                                                c56332fOA06.Beo();
                                            }
                                        }
                                        if (c29b.AxD().A04 == newFriendBumpInboxItemsProcessor.A01) {
                                            Iterator<E> it = immutableList2.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    break;
                                                }
                                                if (!AnonymousClass001.A1U(c61792r9.invoke(it.next()))) {
                                                    i2++;
                                                } else if (i2 != -1 && i2 < i) {
                                                    ImmutableList.Builder builder = ImmutableList.builder();
                                                    builder.addAll(AbstractC12100Xa.A0p(immutableList2, i2));
                                                    builder.add((Object) c29b);
                                                    ImmutableList immutableListSubList = immutableList2.subList(i2, immutableList2.size());
                                                    C24750yX.A0C(immutableListSubList);
                                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                    Iterator<E> it2 = immutableListSubList.iterator();
                                                    while (it2.hasNext()) {
                                                        Object next = it2.next();
                                                        if (!C24750yX.areEqual(next, immutableList2.get(i))) {
                                                            arrayListA0t.add(next);
                                                        }
                                                    }
                                                    builder.addAll(arrayListA0t);
                                                    immutableList3 = C1C4.A01(builder);
                                                }
                                            }
                                        }
                                        newFriendBumpInboxItemsProcessor.A04.A00.get();
                                        return C28X.A00(immutableList, immutableList3);
                                    } finally {
                                        long j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    }
                                } finally {
                                    c1ye.A00();
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        }

                        public static ImmutableList A08(C1YE c1ye, HeterogeneousMap heterogeneousMap, AbstractCollection abstractCollection) {
                            try {
                                try {
                                    try {
                                        C273418w c273418wA00 = C273518x.A00(67967);
                                        ImmutableList.Builder builder = ImmutableList.builder();
                                        Iterator it = abstractCollection.iterator();
                                        while (it.hasNext()) {
                                            InterfaceC877646s c35751gX = (InterfaceC877646s) it.next();
                                            C24750yX.A0F(c35751gX);
                                            C29L c29lAuj = c35751gX.Auj();
                                            if (c29lAuj != C29L.A14 && c29lAuj != C29L.A12 && c29lAuj != C29L.A15 && c29lAuj != C29L.A13) {
                                                if (c29lAuj == C29L.A0g || c29lAuj == C29L.A0d) {
                                                    c273418wA00.A00.get();
                                                    if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324140446209270L)) {
                                                    }
                                                }
                                                C29L c29lAuj2 = c35751gX.Auj();
                                                if (c29lAuj2 != C29L.A0j) {
                                                    if (c29lAuj2 == C29L.A0l) {
                                                        C35751gX c35751gX2 = (C35751gX) c35751gX;
                                                        StaticUnitConfig staticUnitConfig = ((C48U) c35751gX2).A00;
                                                        ImmutableList immutableList = c35751gX2.A04;
                                                        ImmutableList immutableList2 = c35751gX2.A05;
                                                        ImmutableList immutableList3 = c35751gX2.A07;
                                                        c35751gX = new C35751gX(staticUnitConfig, c35751gX2.A00, c35751gX2.A01, c35751gX2.A02, heterogeneousMap, immutableList, immutableList2, immutableList3, false);
                                                    } else if (c29lAuj2 == C29L.A0a) {
                                                        c35751gX = new C57292hS(((C57292hS) c35751gX).A00, heterogeneousMap);
                                                    } else if (c29lAuj2 != C29L.A1N || !(c35751gX instanceof C29B) || !C2PO.A03((C29B) c35751gX)) {
                                                    }
                                                    builder.add((Object) c35751gX);
                                                }
                                            }
                                        }
                                        ImmutableList immutableListBuild = builder.build();
                                        C24750yX.A0C(immutableListBuild);
                                        return immutableListBuild;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A00();
                                }
                            } finally {
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            }
                        }

                        public static ImmutableList A09(C1YE c1ye, AbstractCollection abstractCollection, Function1 function1) {
                            try {
                                try {
                                    try {
                                        A0A("PeopleYouMayKnowItemProcessor", "wrong_pymk_unit_type", "low_count");
                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                        Iterator it = abstractCollection.iterator();
                                        while (it.hasNext()) {
                                            A0B(arrayListA0t, it, function1);
                                        }
                                        return AbstractC07670Bu.A00(arrayListA0t);
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A00();
                                }
                            } finally {
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            }
                        }

                        public static void A0A(String str2, String str3, String str4) {
                            InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) AbstractC272018e.A05(66216)).ACl(str2, 616633150);
                            interfaceC09250JqACl.A8c(str3, str4);
                            interfaceC09250JqACl.report();
                        }

                        @NeverInline
                        public static void A0B(AbstractCollection abstractCollection, Iterator it, Function1 function1) {
                            Object next = it.next();
                            if (((Boolean) function1.invoke(next)).booleanValue()) {
                                return;
                            }
                            abstractCollection.add(next);
                        }

                        private boolean A0C() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0A == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.business.inboxads.inboxads.itemlistprocessor.InboxAdsItemListProcessorImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0N.BZU("com.facebook.messaging.business.inboxads.plugins.inboxads.InboxAdsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC36741iH.A00 != i || (bool = AbstractC36741iH.A01) == null) ? AbstractC36741iH.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A01 = new InboxAdsItemListProcessorImplementation(this.A0M, this.A0L);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0A = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0A = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0A != C1Y5.A03;
                        }

                        private boolean A0D() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0B == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.friending.friendrequestinboxunit.itemsprocessor.FriendRequestItemProcessor");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0N.BZU("com.facebook.messaging.friending.plugins.friendrequestinboxunit.FriendingFriendrequestinboxunitKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC37361jO.A00 != i || (bool = AbstractC37361jO.A01) == null) ? AbstractC37361jO.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A0M;
                                            C24750yX.A0G(fbUserSession2, 1);
                                            FriendRequestItemProcessor friendRequestItemProcessor = new FriendRequestItemProcessor();
                                            friendRequestItemProcessor.A00 = fbUserSession2;
                                            friendRequestItemProcessor.A02 = C273318u.A00(67363);
                                            friendRequestItemProcessor.A03 = C273518x.A00(66943);
                                            friendRequestItemProcessor.A04 = (C477828k) C1C7.A05(fbUserSession2, 82499);
                                            C17980lP c17980lP = C17980lP.A00;
                                            C24750yX.A0C(c17980lP);
                                            friendRequestItemProcessor.A01 = c17980lP;
                                            friendRequestItemProcessor.A06 = C75073cR.A00;
                                            friendRequestItemProcessor.A05 = C75063cQ.A00;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A02 = friendRequestItemProcessor;
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0B = obj;
                                    } catch (Exception e) {
                                        this.A0B = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A0B != C1Y5.A03;
                        }

                        private boolean A0E() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0C == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.friending.inboxunit.itemsprocessor.PeopleYouMayKnowItemProcessor");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0N.BZU("com.facebook.messaging.friending.plugins.inboxunit.InboxPeopleYouMayKnowSectionKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC37581jm.A00 != i || (bool = AbstractC37581jm.A01) == null) ? AbstractC37581jm.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A03 = new PeopleYouMayKnowItemProcessor(this.A0M);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0C = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0C = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0C != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:22:0x006b A[Catch: Exception -> 0x0070, all -> 0x0076, TryCatch #0 {Exception -> 0x0070, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x004a, B:19:0x0050, B:21:0x0061, B:23:0x006d, B:22:0x006b, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:37:0x0013, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0F() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0D == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.inboxsubtabs.subtabs.itemlistprocessor.InboxSubtabsItemlistprocessorImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0N.BZU("com.facebook.messaging.inboxsubtabs.plugins.subtabs.InboxSubtabsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC36731iG.A00 != i || (bool = AbstractC36731iG.A01) == null) ? AbstractC36731iG.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A0M;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            C35701gQ c35701gQ = (C35701gQ) C272118f.A01(163937);
                                            if (c35701gQ.A02(fbUserSession2) && c35701gQ.A02(fbUserSession2) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341555801431109L)) {
                                                this.A04 = new InboxSubtabsItemlistprocessorImplementation();
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0D = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0D = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0D != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:18:0x0054 A[Catch: Exception -> 0x0059, all -> 0x005f, TryCatch #0 {Exception -> 0x0059, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x004a, B:19:0x0056, B:18:0x0054, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:33:0x0013, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0G() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0E == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.inboxsubtabs.subtabs.nullstatelistprocessor.InboxSubtabsNullStateItemlistProcessorImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0N.BZU("com.facebook.messaging.inboxsubtabs.plugins.subtabs.InboxSubtabsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC36731iG.A00 != i || (bool = AbstractC36731iG.A01) == null) ? AbstractC36731iG.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A0M;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            if (((C35701gQ) C272118f.A01(163937)).A01(fbUserSession2)) {
                                                this.A05 = new InboxSubtabsNullStateItemlistProcessorImplementation(fbUserSession2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0E = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0E = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0E != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x005a, all -> 0x0060, TryCatch #1 {Exception -> 0x005a, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x004e, B:20:0x0057, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0H() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0F == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.msplit.conversationstarters.itemlistprocessor.MSplitConversationStartersItemlistProcessorImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0N.BZU("com.facebook.messaging.msplit.plugins.conversationstarters.MsplitConversationstartersKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC37641jt.A00 != i || (bool = AbstractC37641jt.A01) == null) ? AbstractC37641jt.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C24750yX.A0G(this.A0M, 0);
                                            if (((C37651ju) C272118f.A01(68039)).A01()) {
                                                this.A06 = new MSplitConversationStartersItemlistProcessorImplementation();
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0F = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0F = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0F != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0053, all -> 0x0059, TryCatch #1 {Exception -> 0x0053, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0047, B:20:0x0050, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0I() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0G == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.nativepagereply.filters.filtersegmentedcontrolitemprocessor.FilterSegmentedControlItemProcessor");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0N.BZU("com.facebook.messaging.nativepagereply.plugins.filters.BusinessInboxFiltersKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC36681iA.A00 != i || (bool = AbstractC36681iA.A01) == null) ? AbstractC36681iA.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A0M;
                                            Context context2 = this.A0L;
                                            if (C18P.A0S(fbUserSession2).A06(fbUserSession2)) {
                                                this.A07 = new FilterSegmentedControlItemProcessor(fbUserSession2, context2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0G = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0G = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0G != C1Y5.A03;
                        }

                        private boolean A0J() {
                            boolean zBooleanValue;
                            Boolean bool;
                            Object obj;
                            if (this.A0H == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.newfriendbump.positionedthreads.inboxitemsprocessor.NewFriendBumpInboxItemsProcessor");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0N.BZU("com.facebook.messaging.newfriendbump.plugins.positionedthreads.NewfriendbumpPositionedthreadsKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = AnonymousClass291.A00;
                                            if (i2 != i || (bool = AnonymousClass291.A01) == null) {
                                                if (AnonymousClass291.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.newfriendbump.positionedthreads.NewfriendbumpPositionedthreadsKillSwitch");
                                                    try {
                                                        try {
                                                            AnonymousClass291.A01 = true;
                                                            AnonymousClass291.A00 = i;
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } finally {
                                                        c1ye.A01();
                                                    }
                                                }
                                                zBooleanValue = AnonymousClass291.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        if (zBooleanValue) {
                                            this.A08 = new NewFriendBumpInboxItemsProcessor(this.A0M);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0H = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e2) {
                                        this.A0H = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0H != C1Y5.A03;
                        }

                        private boolean A0K() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A0I == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.threadlist.morethreadsitem.itemlistprocessor.InboxMoreThreadsItemProcessorImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0N.BZU("com.facebook.messaging.threadlist.morethreadsitem.plugins.ThreadlistMorethreadsitemKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AnonymousClass298.A00 != i || (bool = AnonymousClass298.A01) == null) ? AnonymousClass298.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        this.A0I = zA00 ? C1Y5.A02 : C1Y5.A03;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0I = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0I != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:24:0x0077 A[Catch: Exception -> 0x0083, all -> 0x0089, TryCatch #2 {Exception -> 0x0083, blocks: (B:5:0x0013, B:7:0x001b, B:21:0x0050, B:23:0x006d, B:25:0x0079, B:24:0x0077, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:29:0x007f, B:30:0x0082), top: B:46:0x0013, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0L() {
                            boolean zBooleanValue;
                            Boolean bool;
                            Object obj;
                            if (this.A0J == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0O;
                                c1ye.A02("messaging.threadlist.multiselect.itemlistprocessor.InboxMultiSelectModeEnabledProcessor");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0N.BZU("com.facebook.messaging.threadlist.multiselect.ThreadlistMultiselectKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = AnonymousClass296.A00;
                                            if (i2 != i || (bool = AnonymousClass296.A01) == null) {
                                                if (AnonymousClass296.A01 == null || i2 != i) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A03("messaging.threadlist.multiselect.ThreadlistMultiselectKillSwitch");
                                                    try {
                                                        try {
                                                            AnonymousClass296.A01 = true;
                                                            AnonymousClass296.A00 = i;
                                                        } finally {
                                                            c1ye.A01();
                                                        }
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                }
                                                zBooleanValue = AnonymousClass296.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        if (zBooleanValue) {
                                            FbUserSession fbUserSession2 = this.A0M;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            C272118f.A01(67967);
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324140445095149L)) {
                                                this.A09 = new InboxMultiSelectModeEnabledProcessor(fbUserSession2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0J = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e2) {
                                        this.A0J = C1Y5.A03;
                                        throw e2;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0J != C1Y5.A03;
                        }

                        @Override // p000X.C4B9
                        public String[] B1f() {
                            String[] strArr = this.A0K;
                            if (strArr != null) {
                                return strArr;
                            }
                            int i = this.A00;
                            if (i == -1) {
                                i = A0C() ? 1 : 0;
                                if (A0J()) {
                                    i++;
                                }
                                if (A0I()) {
                                    i++;
                                }
                                if (A0F()) {
                                    i++;
                                }
                                if (A0E()) {
                                    i++;
                                }
                                if (A0D()) {
                                    i++;
                                }
                                if (A0L()) {
                                    i++;
                                }
                                if (A0H()) {
                                    i++;
                                }
                                if (A0K()) {
                                    i++;
                                }
                                if (A0G()) {
                                    i++;
                                }
                                this.A00 = i;
                            }
                            String[] strArr2 = new String[i];
                            int i2 = 0;
                            if (A0C()) {
                                strArr2[0] = "inbox_ads";
                                i2 = 1;
                            }
                            if (A0J()) {
                                strArr2[i2] = "new_friend_bump_threads";
                                i2++;
                            }
                            if (A0I()) {
                                strArr2[i2] = "filter_segmented_control";
                                i2++;
                            }
                            if (A0F()) {
                                strArr2[i2] = "inbox_subtabs";
                                i2++;
                            }
                            if (A0E()) {
                                strArr2[i2] = "people_you_may_know";
                                i2++;
                            }
                            if (A0D()) {
                                strArr2[i2] = "friend_request";
                                i2++;
                            }
                            if (A0L()) {
                                strArr2[i2] = "inbox_multi_select_mode_enabled";
                                i2++;
                            }
                            if (A0H()) {
                                strArr2[i2] = "msplit_conversation_starters";
                                i2++;
                            }
                            if (A0K()) {
                                strArr2[i2] = "inbox_load_more";
                                i2++;
                            }
                            if (A0G()) {
                                strArr2[i2] = "inbox_subtabs_null_state";
                            }
                            this.A0K = strArr2;
                            return strArr2;
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:122:0x02f1, code lost:
                        
                            if (r0 == false) goto L125;
                         */
                        /* JADX WARN: Removed duplicated region for block: B:130:0x0306 A[Catch: Exception -> 0x05d9, all -> 0x05db, TryCatch #0 {Exception -> 0x05d9, blocks: (B:8:0x002b, B:16:0x004c, B:17:0x007c, B:19:0x0082, B:21:0x0092, B:22:0x0096, B:48:0x0140, B:49:0x0153, B:51:0x015a, B:54:0x016b, B:58:0x0179, B:25:0x00a6, B:26:0x00b2, B:28:0x00b8, B:30:0x00c0, B:31:0x00c4, B:32:0x00c8, B:34:0x00ce, B:35:0x00da, B:36:0x00de, B:38:0x00e4, B:40:0x0101, B:41:0x0111, B:42:0x0121, B:44:0x0127, B:46:0x0135, B:47:0x0139, B:67:0x01a4, B:75:0x01c7, B:83:0x01e8, B:84:0x01fd, B:86:0x0203, B:88:0x0213, B:89:0x0217, B:91:0x021d, B:93:0x0232, B:95:0x0245, B:96:0x024d, B:98:0x0253, B:211:0x04fc, B:99:0x0257, B:101:0x025d, B:103:0x0270, B:104:0x0278, B:106:0x027e, B:107:0x0282, B:109:0x0297, B:111:0x02a1, B:125:0x02f8, B:127:0x02fe, B:130:0x0306, B:131:0x030a, B:133:0x0310, B:135:0x0320, B:137:0x033e, B:139:0x0344, B:141:0x0352, B:142:0x0356, B:144:0x035e, B:145:0x0370, B:146:0x0379, B:148:0x037f, B:150:0x038d, B:152:0x0393, B:154:0x0397, B:156:0x039f, B:157:0x03ad, B:159:0x03b3, B:162:0x03ca, B:164:0x03ce, B:166:0x03d2, B:168:0x03d9, B:178:0x0412, B:180:0x0419, B:182:0x0440, B:184:0x044a, B:187:0x0455, B:185:0x044f, B:170:0x03dd, B:172:0x03e1, B:174:0x03e8, B:189:0x045d, B:192:0x0466, B:195:0x046e, B:200:0x04ae, B:206:0x04d4, B:196:0x048d, B:198:0x0493, B:203:0x04ba, B:205:0x04c7, B:204:0x04c3, B:207:0x04d7, B:208:0x04f2, B:210:0x04f8, B:112:0x02a6, B:114:0x02b0, B:115:0x02b8, B:118:0x02d0, B:119:0x02e6, B:219:0x051d, B:227:0x053e, B:239:0x0574, B:247:0x0595, B:256:0x05b8), top: B:277:0x001b, outer: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:133:0x0310 A[Catch: Exception -> 0x05d9, all -> 0x05db, TryCatch #0 {Exception -> 0x05d9, blocks: (B:8:0x002b, B:16:0x004c, B:17:0x007c, B:19:0x0082, B:21:0x0092, B:22:0x0096, B:48:0x0140, B:49:0x0153, B:51:0x015a, B:54:0x016b, B:58:0x0179, B:25:0x00a6, B:26:0x00b2, B:28:0x00b8, B:30:0x00c0, B:31:0x00c4, B:32:0x00c8, B:34:0x00ce, B:35:0x00da, B:36:0x00de, B:38:0x00e4, B:40:0x0101, B:41:0x0111, B:42:0x0121, B:44:0x0127, B:46:0x0135, B:47:0x0139, B:67:0x01a4, B:75:0x01c7, B:83:0x01e8, B:84:0x01fd, B:86:0x0203, B:88:0x0213, B:89:0x0217, B:91:0x021d, B:93:0x0232, B:95:0x0245, B:96:0x024d, B:98:0x0253, B:211:0x04fc, B:99:0x0257, B:101:0x025d, B:103:0x0270, B:104:0x0278, B:106:0x027e, B:107:0x0282, B:109:0x0297, B:111:0x02a1, B:125:0x02f8, B:127:0x02fe, B:130:0x0306, B:131:0x030a, B:133:0x0310, B:135:0x0320, B:137:0x033e, B:139:0x0344, B:141:0x0352, B:142:0x0356, B:144:0x035e, B:145:0x0370, B:146:0x0379, B:148:0x037f, B:150:0x038d, B:152:0x0393, B:154:0x0397, B:156:0x039f, B:157:0x03ad, B:159:0x03b3, B:162:0x03ca, B:164:0x03ce, B:166:0x03d2, B:168:0x03d9, B:178:0x0412, B:180:0x0419, B:182:0x0440, B:184:0x044a, B:187:0x0455, B:185:0x044f, B:170:0x03dd, B:172:0x03e1, B:174:0x03e8, B:189:0x045d, B:192:0x0466, B:195:0x046e, B:200:0x04ae, B:206:0x04d4, B:196:0x048d, B:198:0x0493, B:203:0x04ba, B:205:0x04c7, B:204:0x04c3, B:207:0x04d7, B:208:0x04f2, B:210:0x04f8, B:112:0x02a6, B:114:0x02b0, B:115:0x02b8, B:118:0x02d0, B:119:0x02e6, B:219:0x051d, B:227:0x053e, B:239:0x0574, B:247:0x0595, B:256:0x05b8), top: B:277:0x001b, outer: #1 }] */
                        @Override // p000X.C4B9
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public ImmutableList CjG(HeterogeneousMap heterogeneousMap, C33901cz c33901cz, ImmutableList immutableList, String str2) {
                            long j;
                            boolean zBooleanValue;
                            Iterator<E> it;
                            ArrayList arrayList;
                            boolean z;
                            int i;
                            int iA00;
                            boolean zA1X;
                            ThreadSummary threadSummary;
                            boolean z2;
                            ThreadSummary threadSummary2;
                            ThreadSummary threadSummary3;
                            ThreadSummary threadSummary4;
                            ImmutableList immutableListA01;
                            ImmutableList immutableListA00 = immutableList;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0O;
                            c1ye.A05("messaging.inbox.itemlistprocessor.ItemListProcessorInterfaceSpec", "processItems");
                            try {
                                try {
                                    try {
                                        if (str2.equals("inbox_ads") && A0C()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.business.inboxads.inboxads.itemlistprocessor.InboxAdsItemListProcessorImplementation", "processItems");
                                            InboxAdsItemListProcessorImplementation inboxAdsItemListProcessorImplementation = this.A01;
                                            C24750yX.A0G(immutableListA00, 0);
                                            return A01(inboxAdsItemListProcessorImplementation, c1ye, immutableListA00, immutableListA00);
                                        }
                                        if (str2.equals("new_friend_bump_threads") && A0J()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.newfriendbump.positionedthreads.inboxitemsprocessor.NewFriendBumpInboxItemsProcessor", "processItems");
                                            NewFriendBumpInboxItemsProcessor newFriendBumpInboxItemsProcessor = this.A08;
                                            C24750yX.A0G(immutableListA00, 0);
                                            AnonymousClass299 anonymousClass299 = (AnonymousClass299) AbstractC29061Hl.A06(newFriendBumpInboxItemsProcessor.A03, 67865);
                                            newFriendBumpInboxItemsProcessor.A00 = ((InterfaceC17960lN) C272118f.A01(131160)).now();
                                            C61792r9 c61792r9 = new C61792r9(newFriendBumpInboxItemsProcessor, 32);
                                            ArrayList arrayList2 = new ArrayList();
                                            Iterator<E> it2 = immutableListA00.iterator();
                                            while (it2.hasNext()) {
                                                Object next = it2.next();
                                                if (((Boolean) c61792r9.invoke(next)).booleanValue()) {
                                                    arrayList2.add(next);
                                                }
                                            }
                                            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList2);
                                            C24750yX.A0C(immutableListCopyOf);
                                            if (immutableListCopyOf.isEmpty()) {
                                                immutableListA01 = immutableListA00;
                                            } else {
                                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                Iterator<E> it3 = immutableListCopyOf.iterator();
                                                while (it3.hasNext()) {
                                                    Object next2 = it3.next();
                                                    if (next2 instanceof C29B) {
                                                        arrayListA0t2.add(next2);
                                                    }
                                                }
                                                Iterator it4 = arrayListA0t2.iterator();
                                                while (it4.hasNext()) {
                                                    arrayListA0t.add(((C29B) it4.next()).A01);
                                                }
                                                Iterator it5 = arrayListA0t.iterator();
                                                while (it5.hasNext()) {
                                                    ThreadSummary threadSummaryA0M = C18N.A0M(it5);
                                                    C273418w.A0G(newFriendBumpInboxItemsProcessor.A05);
                                                    String strA0y = threadSummaryA0M.A0i.A0y();
                                                    C56332fO c56332fOA06 = C56332fO.A06(AbstractC187008qz.A01());
                                                    if (C0JZ.A00(c56332fOA06)) {
                                                        c56332fOA06.A0C("event", "new_friend_bump_expiration");
                                                        c56332fOA06.A0C("thread_id", strA0y);
                                                        c56332fOA06.Beo();
                                                    }
                                                }
                                                AnonymousClass299.A00(null, anonymousClass299, arrayListA0t, true);
                                                ImmutableList.Builder builder = ImmutableList.builder();
                                                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                                Iterator<E> it6 = immutableListA00.iterator();
                                                while (it6.hasNext()) {
                                                    Object next3 = it6.next();
                                                    if (!AnonymousClass001.A1U(c61792r9.invoke(next3))) {
                                                        arrayListA0t3.add(next3);
                                                    }
                                                }
                                                builder.addAll(arrayListA0t3);
                                                immutableListA01 = C1C4.A01(builder);
                                            }
                                            C61792r9 c61792r92 = new C61792r9(newFriendBumpInboxItemsProcessor, 34);
                                            C61792r9 c61792r93 = new C61792r9(newFriendBumpInboxItemsProcessor, 33);
                                            Iterator<E> it7 = immutableListA01.iterator();
                                            int i2 = 0;
                                            while (true) {
                                                if (!it7.hasNext()) {
                                                    break;
                                                }
                                                if (!((Boolean) c61792r92.invoke(it7.next())).booleanValue()) {
                                                    i2++;
                                                } else if (i2 != -1) {
                                                    return A07(newFriendBumpInboxItemsProcessor, c1ye, immutableListA00, immutableListA01, immutableListA01, c61792r93, i2);
                                                }
                                            }
                                            newFriendBumpInboxItemsProcessor.A04.A00.get();
                                            immutableListA00 = C28X.A00(immutableListA00, immutableListA01);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else {
                                            if (str2.equals("filter_segmented_control") && A0I()) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.nativepagereply.filters.filtersegmentedcontrolitemprocessor.FilterSegmentedControlItemProcessor", "processItems");
                                                FilterSegmentedControlItemProcessor filterSegmentedControlItemProcessor = this.A07;
                                                C24750yX.A0G(immutableListA00, 0);
                                                return A06(filterSegmentedControlItemProcessor, c1ye, immutableListA00, immutableListA00);
                                            }
                                            if (str2.equals("inbox_subtabs") && A0F()) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.inboxsubtabs.subtabs.itemlistprocessor.InboxSubtabsItemlistprocessorImplementation", "processItems");
                                                InboxSubtabsItemlistprocessorImplementation inboxSubtabsItemlistprocessorImplementation = this.A04;
                                                C24750yX.A0G(immutableListA00, 0);
                                                return A04(inboxSubtabsItemlistprocessorImplementation, c1ye, c33901cz, immutableListA00, immutableListA00);
                                            }
                                            if (str2.equals("people_you_may_know") && A0E()) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.friending.inboxunit.itemsprocessor.PeopleYouMayKnowItemProcessor", "processItems");
                                                PeopleYouMayKnowItemProcessor peopleYouMayKnowItemProcessor = this.A03;
                                                C24750yX.A0G(immutableListA00, 0);
                                                C24750yX.A0G(c33901cz, 1);
                                                Function1 function1 = peopleYouMayKnowItemProcessor.A05;
                                                ArrayList arrayList3 = new ArrayList();
                                                Iterator<E> it8 = immutableListA00.iterator();
                                                while (it8.hasNext()) {
                                                    Object next4 = it8.next();
                                                    if (((Boolean) function1.invoke(next4)).booleanValue()) {
                                                        arrayList3.add(next4);
                                                    }
                                                }
                                                if (!arrayList3.isEmpty()) {
                                                    FbUserSession fbUserSession2 = peopleYouMayKnowItemProcessor.A00;
                                                    if (((C37121iz) AbstractC29061Hl.A06(fbUserSession2, 68238)).A00.get() == EnumC37081iu.A02 && C18N.A1X(C37601jo.A00(PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor)), 36322985102298774L)) {
                                                        arrayList = AnonymousClass001.A0t();
                                                        Iterator<E> it9 = immutableListA00.iterator();
                                                        while (it9.hasNext()) {
                                                            A0B(arrayList, it9, function1);
                                                        }
                                                    } else if (peopleYouMayKnowItemProcessor.A03.A03 && C18N.A1X(C37601jo.A00(PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor)), 36322985102757530L)) {
                                                        arrayList = AnonymousClass001.A0t();
                                                        Iterator<E> it10 = immutableListA00.iterator();
                                                        while (it10.hasNext()) {
                                                            A0B(arrayList, it10, function1);
                                                        }
                                                    } else {
                                                        if (((MobileConfigUnsafeContext) C37601jo.A00(PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor))).Ac4(36322985102757530L)) {
                                                            Boolean bool = (Boolean) c33901cz.A02("is_low_count_key", null);
                                                            if (bool != null) {
                                                                zBooleanValue = bool.booleanValue();
                                                            }
                                                            Function1 function12 = peopleYouMayKnowItemProcessor.A04;
                                                            if ((immutableListA00 instanceof Collection) || !immutableListA00.isEmpty()) {
                                                                it = immutableListA00.iterator();
                                                                while (it.hasNext()) {
                                                                    if (((Boolean) function12.invoke(it.next())).booleanValue()) {
                                                                        boolean zAc4 = ((MobileConfigUnsafeContext) C37601jo.A00(PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor))).Ac4(36322985100005002L);
                                                                        arrayList = new ArrayList();
                                                                        Iterator<E> it11 = immutableListA00.iterator();
                                                                        if (zAc4) {
                                                                            while (it11.hasNext()) {
                                                                                Object next5 = it11.next();
                                                                                InterfaceC877646s interfaceC877646s = (InterfaceC877646s) next5;
                                                                                C24750yX.A0F(interfaceC877646s);
                                                                                if (interfaceC877646s instanceof InboxAdsItem) {
                                                                                    arrayList.add(next5);
                                                                                }
                                                                            }
                                                                            int size = arrayList.size();
                                                                            boolean z3 = false;
                                                                            if (size > 0) {
                                                                                z = true;
                                                                                i = ((AbstractC877946x) ((InterfaceC877646s) arrayList.get(size - 1))).AxD().A01;
                                                                            } else {
                                                                                z = false;
                                                                                i = -1;
                                                                            }
                                                                            ArrayList arrayList4 = new ArrayList();
                                                                            Iterator<E> it12 = immutableListA00.iterator();
                                                                            while (it12.hasNext()) {
                                                                                Object next6 = it12.next();
                                                                                InterfaceC877646s interfaceC877646s2 = (InterfaceC877646s) next6;
                                                                                C24750yX.A0F(interfaceC877646s2);
                                                                                if ((interfaceC877646s2 instanceof C29B) && (threadSummary4 = ((C29B) interfaceC877646s2).A01) != null && threadSummary4.A2X) {
                                                                                    arrayList4.add(next6);
                                                                                }
                                                                            }
                                                                            ArrayList arrayList5 = new ArrayList();
                                                                            C4GG it13 = immutableListA00.iterator();
                                                                            C24750yX.A0C(it13);
                                                                            boolean z4 = false;
                                                                            while (it13.hasNext()) {
                                                                                InterfaceC877646s interfaceC877646s3 = (InterfaceC877646s) it13.next();
                                                                                C24750yX.A0F(interfaceC877646s3);
                                                                                if (!((Boolean) function1.invoke(interfaceC877646s3)).booleanValue()) {
                                                                                    if (!z3 && !(interfaceC877646s3 instanceof InboxAdsItem) && ((!((z2 = interfaceC877646s3 instanceof C29B)) || (threadSummary3 = ((C29B) interfaceC877646s3).A01) == null || !threadSummary3.A2X) && z2 && (threadSummary2 = ((C29B) interfaceC877646s3).A01) != null && threadSummary2.A0N < peopleYouMayKnowItemProcessor.A01.now() - TimeUnit.DAYS.toMillis(((MobileConfigUnsafeContext) C37601jo.A00(PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor))).AxI(36604460076899518L)))) {
                                                                                        int iIndexOf = immutableListA00.indexOf(interfaceC877646s3);
                                                                                        C37601jo c37601joA00 = PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor);
                                                                                        if (iIndexOf > (z ? c37601joA00.A02(fbUserSession2) : A00(c37601joA00))) {
                                                                                            arrayList5.addAll(arrayList3);
                                                                                            z3 = true;
                                                                                        }
                                                                                    }
                                                                                    if ((interfaceC877646s3 instanceof C29B) && (threadSummary = ((C29B) interfaceC877646s3).A01) != null && threadSummary.A0N >= peopleYouMayKnowItemProcessor.A01.now() - TimeUnit.DAYS.toMillis(((MobileConfigUnsafeContext) C37601jo.A00(PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor))).AxI(36604460076899518L))) {
                                                                                        z4 = true;
                                                                                    }
                                                                                    arrayList5.add(interfaceC877646s3);
                                                                                }
                                                                            }
                                                                            if (!z3) {
                                                                                if (z4) {
                                                                                    arrayList5.addAll(arrayList3);
                                                                                } else {
                                                                                    boolean zIsEmpty = arrayList4.isEmpty();
                                                                                    if (z) {
                                                                                        if (zIsEmpty) {
                                                                                            if (arrayList4.isEmpty()) {
                                                                                                zA1X = C18N.A1X(C37601jo.A00(PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor)), 36322985102495384L);
                                                                                                iA00 = PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor).A02(fbUserSession2);
                                                                                            }
                                                                                            arrayList5.addAll(iA00, arrayList3);
                                                                                        } else {
                                                                                            int size2 = arrayList4.size();
                                                                                            zA1X = C18N.A1X(C37601jo.A00(PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor)), 36322985102495384L);
                                                                                            iA00 = PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor).A02(fbUserSession2) + size2;
                                                                                        }
                                                                                        if (zA1X) {
                                                                                            iA00 = Math.max(iA00 + size, i + 1);
                                                                                        }
                                                                                        arrayList5.addAll(iA00, arrayList3);
                                                                                    } else {
                                                                                        iA00 = !zIsEmpty ? A00(PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor)) + arrayList4.size() : A00(PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor));
                                                                                        arrayList5.addAll(iA00, arrayList3);
                                                                                    }
                                                                                }
                                                                            }
                                                                            ImmutableList.Builder builder2 = ImmutableList.builder();
                                                                            builder2.addAll(arrayList5);
                                                                            peopleYouMayKnowItemProcessor.A02.A00.get();
                                                                            ImmutableList immutableListBuild = builder2.build();
                                                                            C24750yX.A0C(immutableListBuild);
                                                                            immutableListA00 = C28X.A00(immutableListA00, immutableListBuild);
                                                                        } else {
                                                                            while (it11.hasNext()) {
                                                                                A0B(arrayList, it11, function1);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            return A09(c1ye, immutableListA00, function1);
                                                        }
                                                        C37091iv c37091iv = (C37091iv) c33901cz.A02(null, C37091iv.class);
                                                        int size3 = c37091iv != null ? c37091iv.A02.A01.size() : 0;
                                                        if (((MobileConfigUnsafeContext) C37601jo.A00(PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor))).Ac4(36322985101971092L)) {
                                                            zBooleanValue = !((MobileConfigUnsafeContext) C37601jo.A00(PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor))).Ac4(36322985101905555L);
                                                        } else {
                                                            if (size3 <= PeopleYouMayKnowItemProcessor.A00(peopleYouMayKnowItemProcessor).A01()) {
                                                                return A03(peopleYouMayKnowItemProcessor, c1ye, c33901cz, immutableListA00, function1);
                                                            }
                                                            Function1 function122 = peopleYouMayKnowItemProcessor.A04;
                                                            if (immutableListA00 instanceof Collection) {
                                                                it = immutableListA00.iterator();
                                                                while (it.hasNext()) {
                                                                }
                                                                return A09(c1ye, immutableListA00, function1);
                                                            }
                                                        }
                                                    }
                                                    immutableListA00 = AbstractC07670Bu.A00(arrayList);
                                                }
                                            } else {
                                                if (str2.equals("friend_request") && A0D()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.friending.friendrequestinboxunit.itemsprocessor.FriendRequestItemProcessor", "processItems");
                                                    FriendRequestItemProcessor friendRequestItemProcessor = this.A02;
                                                    C24750yX.A0G(immutableListA00, 0);
                                                    return A02(friendRequestItemProcessor, c1ye, c33901cz, immutableListA00, immutableListA00);
                                                }
                                                if (str2.equals("inbox_multi_select_mode_enabled") && A0L()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.threadlist.multiselect.itemlistprocessor.InboxMultiSelectModeEnabledProcessor", "processItems");
                                                    C24750yX.A0G(immutableListA00, 0);
                                                    C24750yX.A0G(heterogeneousMap, 1);
                                                    if (heterogeneousMap.A00(C2QT.A01) != null) {
                                                        return A08(c1ye, heterogeneousMap, immutableListA00);
                                                    }
                                                    j = c1ye.A00;
                                                    if (Systrace.A0F(j)) {
                                                    }
                                                } else {
                                                    if (str2.equals("msplit_conversation_starters") && A0H()) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.msplit.conversationstarters.itemlistprocessor.MSplitConversationStartersItemlistProcessorImplementation", "processItems");
                                                        MSplitConversationStartersItemlistProcessorImplementation mSplitConversationStartersItemlistProcessorImplementation = this.A06;
                                                        C24750yX.A0G(immutableListA00, 0);
                                                        return A05(mSplitConversationStartersItemlistProcessorImplementation, c1ye, c33901cz, immutableListA00, immutableListA00);
                                                    }
                                                    if (str2.equals("inbox_load_more") && A0K()) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.threadlist.morethreadsitem.itemlistprocessor.InboxMoreThreadsItemProcessorImplementation", "processItems");
                                                        immutableListA00 = InboxMoreThreadsItemProcessorImplementation.A00(immutableListA00);
                                                        j = c1ye.A00;
                                                        if (Systrace.A0F(j)) {
                                                        }
                                                    } else {
                                                        if (!str2.equals("inbox_subtabs_null_state") || !A0G()) {
                                                            return null;
                                                        }
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.inboxsubtabs.subtabs.nullstatelistprocessor.InboxSubtabsNullStateItemlistProcessorImplementation", "processItems");
                                                        immutableListA00 = this.A05.A00(immutableListA00);
                                                        j = c1ye.A00;
                                                        if (Systrace.A0F(j)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        return immutableListA00;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    long j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1487485112:
                if (str.equals("CommunityChannelList")) {
                    c4b9 = new C4B9(fbUserSession, context) { // from class: X.2xn
                        public Object A01;
                        public String[] A02;
                        public final Context A03;
                        public final FbUserSession A04;
                        public final C4H2 A05 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A06 = C1YE.A01;

                        {
                            this.A03 = context;
                            this.A04 = fbUserSession;
                        }

                        private boolean A00() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A01 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A06;
                                String strA00 = AbstractC165597oP.A00(83);
                                c1ye.A02("messaging.communitymessaging.insights.insightsdashboardentrypointitemlistprocessor.InsightsDashboardEntryPointItemListProcessorImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A05.BZU(strA00);
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC69403Fp.A00 != i || (bool = AbstractC69403Fp.A01) == null) ? AbstractC69403Fp.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        this.A01 = zA00 ? C1Y5.A02 : C1Y5.A03;
                                    } catch (Exception e) {
                                        this.A01 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A01 != C1Y5.A03;
                        }

                        /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
                        @Override // p000X.C4B9
                        public String[] B1f() {
                            String[] strArr = this.A02;
                            if (strArr == null) {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    this.A00 = A1N;
                                    i2 = A1N;
                                }
                                strArr = new String[i2];
                                if (A00()) {
                                    strArr[0] = "community_insights_dashboard_entrypoint";
                                }
                                this.A02 = strArr;
                            }
                            return strArr;
                        }

                        @Override // p000X.C4B9
                        public ImmutableList CjG(HeterogeneousMap heterogeneousMap, C33901cz c33901cz, ImmutableList immutableList, String str2) {
                            int iOrdinal;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A06;
                            c1ye.A05("messaging.inbox.itemlistprocessor.ItemListProcessorInterfaceSpec", "processItems");
                            try {
                                if (!str2.equals("community_insights_dashboard_entrypoint") || !A00()) {
                                    return null;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.insights.insightsdashboardentrypointitemlistprocessor.InsightsDashboardEntryPointItemListProcessorImplementation", "processItems");
                                try {
                                    try {
                                        boolean zA0Q = C24750yX.A0Q(0, immutableList, c33901cz);
                                        SUJ suj = (SUJ) c33901cz.A02(null, SUJ.class);
                                        if (suj == null || (iOrdinal = suj.ordinal()) == -1 || iOrdinal == 0 || iOrdinal == 2) {
                                            ImmutableList.Builder builder = ImmutableList.builder();
                                            Iterator<E> it = immutableList.iterator();
                                            while (it.hasNext()) {
                                                Object next = it.next();
                                                if (!(next instanceof C4N)) {
                                                    builder.add(next);
                                                }
                                            }
                                            immutableList = C1C4.A01(builder);
                                        } else if (iOrdinal != 3 && iOrdinal != zA0Q) {
                                            throw C18N.A16();
                                        }
                                        return immutableList;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1753592634:
                if (str.equals("NFBOverflowFolder")) {
                    c4b9 = new C4B9(fbUserSession, context) { // from class: X.3Oe
                        public InboxSubtabsNullStateItemlistProcessorImplementation A01;
                        public Object A02;
                        public String[] A03;
                        public final Context A04;
                        public final FbUserSession A05;
                        public final C4H2 A06 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A07 = C1YE.A01;

                        {
                            this.A04 = context;
                            this.A05 = fbUserSession;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[Catch: Exception -> 0x004f, all -> 0x0055, TryCatch #0 {Exception -> 0x004f, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0034, B:17:0x0040, B:19:0x004c, B:18:0x004a, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:31:0x0012, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A00() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A02 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A07;
                                c1ye.A02("messaging.inboxsubtabs.subtabs.nullstatelistprocessor.InboxSubtabsNullStateItemlistProcessorImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A06.BZU("com.facebook.messaging.inboxsubtabs.plugins.subtabs.InboxSubtabsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC36731iG.A00 != i || (bool = AbstractC36731iG.A01) == null) ? AbstractC36731iG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A05;
                                            if (C18P.A0R(fbUserSession2).A01(fbUserSession2)) {
                                                this.A01 = new InboxSubtabsNullStateItemlistProcessorImplementation(fbUserSession2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A02 = obj;
                                        }
                                    } catch (Exception e) {
                                        this.A02 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A02 != C1Y5.A03;
                        }

                        /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
                        @Override // p000X.C4B9
                        public String[] B1f() {
                            String[] strArr = this.A03;
                            if (strArr == null) {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    this.A00 = A1N;
                                    i2 = A1N;
                                }
                                strArr = new String[i2];
                                if (A00()) {
                                    strArr[0] = "inbox_subtabs_null_state";
                                }
                                this.A03 = strArr;
                            }
                            return strArr;
                        }

                        @Override // p000X.C4B9
                        public ImmutableList CjG(HeterogeneousMap heterogeneousMap, C33901cz c33901cz, ImmutableList immutableList, String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A07;
                            c1ye.A05("messaging.inbox.itemlistprocessor.ItemListProcessorInterfaceSpec", "processItems");
                            try {
                                if (!str2.equals("inbox_subtabs_null_state") || !A00()) {
                                    return null;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.inboxsubtabs.subtabs.nullstatelistprocessor.InboxSubtabsNullStateItemlistProcessorImplementation", "processItems");
                                try {
                                    try {
                                        return this.A01.A00(immutableList);
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 2001077986:
                if (str.equals("NoProcessors")) {
                    c4b9 = new C4B9(fbUserSession, context) { // from class: X.3j5
                        public String[] A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final C4H2 A04 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A05 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                        }

                        @Override // p000X.C4B9
                        public String[] B1f() {
                            String[] strArr = this.A01;
                            if (strArr != null) {
                                return strArr;
                            }
                            int i = this.A00;
                            if (i == -1) {
                                i = 0;
                                this.A00 = 0;
                            }
                            String[] strArr2 = new String[i];
                            this.A01 = strArr2;
                            return strArr2;
                        }

                        @Override // p000X.C4B9
                        public ImmutableList CjG(HeterogeneousMap heterogeneousMap, C33901cz c33901cz, ImmutableList immutableList, String str2) {
                            C1Y5.A04.getAndIncrement();
                            C1YE c1ye = this.A05;
                            c1ye.A05(C18M.A00(1587), C18M.A00(2021));
                            c1ye.A00();
                            return null;
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        this.A00 = c4b9;
    }
}
