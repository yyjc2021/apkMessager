package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionContactLoadStart;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.NoteLoadStart;
import com.facebook.messaging.archivedchats.plugins.archive.archivedchatsheaderitemsupplier.ArchivedChatsHeaderItemSupplierImplementation;
import com.facebook.messaging.business.inboxads.plugins.inboxads.itemsupplier.InboxAdsItemSupplierImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.secondarydataitemsupplier.CommunitiesChatsDrawerFolderSecondaryDataItemSupplier;
import com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychats.suggestedcommunitychatitemsupplier.SuggestedCommunityChatItemSupplierImplementation;
import com.facebook.messaging.friending.plugins.friendrequestinboxunit.itemsupplier.FriendRequestInboxItemSupplierImplementation;
import com.facebook.messaging.friending.plugins.inboxunit.itemsupplier.PeopleYouMayKnowItemSupplierImplementation;
import com.facebook.messaging.friendsinboxunit.plugins.inboxunit.itemsupplier.FriendsInboxUnitItemSupplierImplementation;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.inboxsubtabs.plugins.subtabs.itemsupplier.InboxSubtabsItemSupplierImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.msplit.plugins.conversationstarters.itemsupplier.MSplitConversationStartersItemSupplierImplementation;
import com.facebook.messaging.msys.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation;
import com.facebook.messaging.nativepagereply.plugins.filters.filtereditemsupplier.FilteredItemSupplierImplementation;
import com.facebook.messaging.nativepagereply.plugins.filters.filtersegmentedcontrolitemsupplier.FilterSegmentedControlItemSupplierImplementation;
import com.facebook.messaging.newfriendbump.plugins.inboxfolder.header.NewFriendBumpOverflowFolderHeaderItemSupplierImplementation;
import com.facebook.messaging.publicchats.plugins.channelinvites.publicchannelinvitesitemsupplier.PublicChannelInvitesItemSupplierImplementation;
import com.facebook.messaging.quicksnap.plugins.quicksnaprefresh.InboxTrayMsgrQuicksnapLoaderImpl;
import com.facebook.messaging.reels.dal.MsysUnreadReelsLoader;
import com.facebook.messaging.service.model.virtualfolders.FetchVirtualFolderThreadsResult;
import com.facebook.messaging.tray.plugins.loader.closeconnections.TrayCloseConnectionsLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.memories.TrayMemoriesLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.montage.TrayMontageLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.noteprompts.TrayNotePromptsLoaderImpl;
import com.facebook.messaging.tray.plugins.loader.notes.TrayNotesLoaderImpl;
import com.facebook.messaging.tray.plugins.strategy.itemsupplier.PlatformedTrayInboxUnitItemSupplierStrategyImpl;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadlist.analytics.MessageRequestsFlowLoggerSupplierImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadlist.topbannersupplier.MessageRequestsTopBannerSupplierImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.presence.note.loader.AiNotesLoader;
import com.facebook.presence.note.loader.AiNotesLoader$start$$inlined$CoroutineExceptionHandler$1;
import com.facebook.presence.note.loader.C0206x6906caf3;
import com.facebook.presence.note.loader.NotePromptsLoader;
import com.facebook.presence.plugins.threadlist.supplier.ThreadListPresenceSupplier;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.enums.EnumEntries;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.C$StoreFenceHelper;

/* renamed from: X.1gM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35661gM {
    public final InterfaceC89644Gd A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C35661gM(final Context context, final FbUserSession fbUserSession, final AbstractC90674Kz abstractC90674Kz, final C35611gH c35611gH, final C35641gK c35641gK, String str) {
        InterfaceC89644Gd s1r;
        switch (str.hashCode()) {
            case -2103936202:
                if (str.equals("MessageRequestFolder")) {
                    s1r = new InterfaceC89644Gd(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK) { // from class: X.2yI
                        public ThreadListItemSupplierImplementation A01;
                        public MessageRequestsFlowLoggerSupplierImplementation A02;
                        public MessageRequestsTopBannerSupplierImplementation A03;
                        public Object A04;
                        public Object A05;
                        public Object A06;
                        public String[] A07;
                        public final Context A08;
                        public final FbUserSession A09;
                        public final AbstractC90674Kz A0B;
                        public final C35611gH A0C;
                        public final C35641gK A0D;
                        public final C4H2 A0A = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0E = C1YE.A01;

                        {
                            this.A08 = context;
                            this.A09 = fbUserSession;
                            this.A0B = abstractC90674Kz;
                            this.A0C = c35611gH;
                            this.A0D = c35641gK;
                        }

                        public static MessageRequestsTopBannerSupplierImplementation A00(Context context2, FbUserSession fbUserSession2, C35641gK c35641gK2) {
                            C24750yX.A0J(context2, c35641gK2);
                            MessageRequestsTopBannerSupplierImplementation messageRequestsTopBannerSupplierImplementation = new MessageRequestsTopBannerSupplierImplementation();
                            messageRequestsTopBannerSupplierImplementation.A01 = fbUserSession2;
                            messageRequestsTopBannerSupplierImplementation.A00 = context2;
                            messageRequestsTopBannerSupplierImplementation.A04 = c35641gK2;
                            messageRequestsTopBannerSupplierImplementation.A03 = C273318u.A00(99607);
                            messageRequestsTopBannerSupplierImplementation.A02 = C273518x.A00(82827);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return messageRequestsTopBannerSupplierImplementation;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[Catch: Exception -> 0x0036, all -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0036, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x0022, B:10:0x0030, B:11:0x0033), top: B:23:0x0010, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A01() {
                            Object obj;
                            if (this.A04 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0E;
                                c1ye.A02("messaging.msys.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation");
                                try {
                                    try {
                                        if (C18Q.A0h(this.A0A, c1ye, atomicIntegerA15)) {
                                            C35641gK c35641gK2 = this.A0D;
                                            FbUserSession fbUserSession2 = this.A09;
                                            if (ThreadListItemSupplierImplementation.A0E(fbUserSession2, c35641gK2)) {
                                                this.A01 = AbstractC68973Dv.A00(this.A08, fbUserSession2, this.A0B, this.A0C, c35641gK2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A04 = obj;
                                        }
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

                        private boolean A02() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A05 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0E;
                                c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.threadlist.analytics.MessageRequestsFlowLoggerSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0A.BZU("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadlist.WellbeingUnknowncontactMessagerequestsThreadlistKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (C2Ue.A00 != i || (bool = C2Ue.A01) == null) ? C2Ue.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A02 = new MessageRequestsFlowLoggerSupplierImplementation(this.A09, this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A05 = obj;
                                    } catch (Exception e) {
                                        this.A05 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A05 != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[Catch: Exception -> 0x0069, all -> 0x006f, TryCatch #0 {Exception -> 0x0069, blocks: (B:5:0x0012, B:7:0x001a, B:17:0x0038, B:19:0x004b, B:21:0x005a, B:22:0x0066, B:16:0x0035, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:34:0x0012, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A03() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A06 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0E;
                                c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.threadlist.topbannersupplier.MessageRequestsTopBannerSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0A.BZU("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadlist.WellbeingUnknowncontactMessagerequestsThreadlistKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (C2Ue.A00 != i || (bool = C2Ue.A01) == null) ? C2Ue.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A09;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            C1C7.A02(null, fbUserSession2, 83054);
                                            if (!C18P.A1O() || C18N.A1X(C1CO.A08(), 36326622936194224L)) {
                                                this.A03 = A00(this.A08, fbUserSession2, this.A0D);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A06 = obj;
                                        }
                                    } catch (Exception e) {
                                        this.A06 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A06 != C1Y5.A03;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public ImmutableList Asn(String str2) {
                            String str3;
                            ImmutableList immutableListA0c;
                            long j;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
                            try {
                                try {
                                    try {
                                        if (str2.equals("MESSAGE_REQUEST_DISCLAIMER") && A03()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.threadlist.topbannersupplier.MessageRequestsTopBannerSupplierImplementation", "getInboxItems");
                                            MessageRequestsTopBannerSupplierImplementation messageRequestsTopBannerSupplierImplementation = this.A03;
                                            EnumC28011By enumC28011ByA00 = messageRequestsTopBannerSupplierImplementation.A04.A00();
                                            C24750yX.A0C(enumC28011ByA00);
                                            C65712yJ c65712yJ = (C65712yJ) C273418w.A0D(messageRequestsTopBannerSupplierImplementation.A02);
                                            FbUserSession fbUserSession2 = messageRequestsTopBannerSupplierImplementation.A01;
                                            EnumC28011By enumC28011By = EnumC28011By.A0V;
                                            boolean z = enumC28011ByA00 != enumC28011By;
                                            String str4 = enumC28011ByA00.dbName;
                                            C24750yX.A0B(str4);
                                            c65712yJ.A03(enumC28011By.dbName.equals(str4) ? "fetch_threads_start_pending" : "fetch_threads_start_other", z ? "server" : "cache");
                                            immutableListA0c = ImmutableList.m411of((Object) new C65642yA(MessageRequestsTopBannerSupplierImplementation.A05, ((ENf) C273418w.A0D(messageRequestsTopBannerSupplierImplementation.A03)).A00(messageRequestsTopBannerSupplierImplementation.A00, fbUserSession2)));
                                            C24750yX.A0C(immutableListA0c);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (C18N.A1Y(str2) && A01()) {
                                            C18O.A18(c1ye, "getInboxItems", atomicIntegerA15);
                                            immutableListA0c = this.A01.A0F();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else {
                                            if (!str2.equals("MESSAGE_REQUEST_ANALYTICS") || !A02()) {
                                                return null;
                                            }
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.threadlist.analytics.MessageRequestsFlowLoggerSupplierImplementation", "getInboxItems");
                                            MessageRequestsFlowLoggerSupplierImplementation messageRequestsFlowLoggerSupplierImplementation = this.A02;
                                            EnumC28011By enumC28011ByA002 = messageRequestsFlowLoggerSupplierImplementation.A02.A00();
                                            C24750yX.A0C(enumC28011ByA002);
                                            C0M4 c0m4 = messageRequestsFlowLoggerSupplierImplementation.A01.A00;
                                            C65712yJ c65712yJ2 = (C65712yJ) c0m4.get();
                                            boolean z2 = false;
                                            if (enumC28011ByA002 != EnumC28011By.A0V) {
                                                z2 = true;
                                                str3 = "threads_rendered_other";
                                            } else {
                                                str3 = "threads_rendered_pending";
                                            }
                                            c65712yJ2.A03(str3, z2 ? "server" : "cache");
                                            ((C65712yJ) c0m4.get()).A04();
                                            immutableListA0c = C18N.A0c();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        }
                                        return immutableListA0c;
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

                        /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        public String[] B1f() {
                            String[] strArr = this.A07;
                            if (strArr != null) {
                                return strArr;
                            }
                            int i = this.A00;
                            int i2 = i;
                            if (i == -1) {
                                ?? A1N = AnonymousClass001.A1N(A03() ? 1 : 0);
                                int i3 = A1N;
                                if (A01()) {
                                    i3 = A1N + 1;
                                }
                                int i4 = i3;
                                if (A02()) {
                                    i4 = i3 + 1;
                                }
                                this.A00 = i4;
                                i2 = i4;
                            }
                            String[] strArr2 = new String[i2];
                            int i5 = 0;
                            if (A03()) {
                                strArr2[0] = "MESSAGE_REQUEST_DISCLAIMER";
                                i5 = 1;
                            }
                            if (A01()) {
                                strArr2[i5] = "MSYS_THREAD_LIST";
                                i5++;
                            }
                            if (A02()) {
                                strArr2[i5] = "MESSAGE_REQUEST_ANALYTICS";
                            }
                            this.A07 = strArr2;
                            return strArr2;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void BCN(C478428q c478428q) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, "getSecondaryData", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0M(c478428q);
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdk() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, "legacyOnFragmentInvisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0G();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdl() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, "legacyOnFragmentVisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0H();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdm(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
                            try {
                                if (C18N.A1Y(str2) && A01()) {
                                    C18O.A18(c1ye, "legacyStartLoadMoreThreads", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0I();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CXX() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, "onSubscribe", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0J();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CcC() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, "onUnsubscribe", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0K();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Clw() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            String strA0u = C18N.A0u(c1ye);
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, strA0u, atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0L();
                                            C18P.A18(c1ye);
                                        } catch (Throwable th) {
                                            C18P.A18(c1ye);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        public boolean[] DB7(C35641gK c35641gK2, C35641gK c35641gK3) {
                            C18N.A19();
                            C1YE c1ye = this.A0E;
                            C18N.A1E(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A03() ? 1 : 0);
                                    int i3 = A1N;
                                    if (A01()) {
                                        i3 = A1N + 1;
                                    }
                                    int i4 = i3;
                                    if (A02()) {
                                        i4 = i3 + 1;
                                    }
                                    this.A00 = i4;
                                    i2 = i4;
                                }
                                return new boolean[i2];
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1818272142:
                if (str.equals("HistoryInbox")) {
                    s1r = new InterfaceC89644Gd(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK) { // from class: X.3Oh
                        public ThreadListItemSupplierImplementation A01;
                        public Object A02;
                        public String[] A03;
                        public final Context A04;
                        public final FbUserSession A05;
                        public final AbstractC90674Kz A07;
                        public final C35611gH A08;
                        public final C35641gK A09;
                        public final C4H2 A06 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0A = C1YE.A01;

                        {
                            this.A04 = context;
                            this.A05 = fbUserSession;
                            this.A07 = abstractC90674Kz;
                            this.A08 = c35611gH;
                            this.A09 = c35641gK;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[Catch: Exception -> 0x0036, all -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0036, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x0022, B:10:0x0030, B:11:0x0033), top: B:23:0x0010, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A00() {
                            Object obj;
                            if (this.A02 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0A;
                                c1ye.A02("messaging.msys.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation");
                                try {
                                    try {
                                        if (C18Q.A0h(this.A06, c1ye, atomicIntegerA15)) {
                                            C35641gK c35641gK2 = this.A09;
                                            FbUserSession fbUserSession2 = this.A05;
                                            if (ThreadListItemSupplierImplementation.A0E(fbUserSession2, c35641gK2)) {
                                                this.A01 = AbstractC68973Dv.A00(this.A04, fbUserSession2, this.A07, this.A08, c35641gK2);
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

                        @Override // p000X.InterfaceC89644Gd
                        public ImmutableList Asn(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
                            try {
                                if (!C18N.A1Y(str2) || !A00()) {
                                    return null;
                                }
                                C18O.A18(c1ye, "getInboxItems", atomicIntegerA15);
                                try {
                                    try {
                                        return this.A01.A0F();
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

                        /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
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
                                    strArr[0] = "MSYS_THREAD_LIST";
                                }
                                this.A03 = strArr;
                            }
                            return strArr;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void BCN(C478428q c478428q) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "getSecondaryData", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0M(c478428q);
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdk() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "legacyOnFragmentInvisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0G();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdl() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "legacyOnFragmentVisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0H();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdm(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
                            try {
                                if (C18N.A1Y(str2) && A00()) {
                                    C18O.A18(c1ye, "legacyStartLoadMoreThreads", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0I();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CXX() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "onSubscribe", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0J();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CcC() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "onUnsubscribe", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0K();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Clw() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            String strA0u = C18N.A0u(c1ye);
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, strA0u, atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0L();
                                            C18P.A18(c1ye);
                                        } catch (Throwable th) {
                                            C18P.A18(c1ye);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        public boolean[] DB7(C35641gK c35641gK2, C35641gK c35641gK3) {
                            C18N.A19();
                            C1YE c1ye = this.A0A;
                            C18N.A1E(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    this.A00 = A1N;
                                    i2 = A1N;
                                }
                                return new boolean[i2];
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1709177359:
                if (str.equals("CategoryChannelsManagement")) {
                    s1r = new C58836TdU(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK);
                    break;
                }
                throw C18P.A0h(str);
            case -1515260148:
                if (str.equals("CommunityTab")) {
                    s1r = new InterfaceC89644Gd(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK) { // from class: X.3Og
                        public String[] A01;
                        public final Context A02;
                        public final FbUserSession A03;
                        public final AbstractC90674Kz A05;
                        public final C35611gH A06;
                        public final C35641gK A07;
                        public final C4H2 A04 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A08 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A03 = fbUserSession;
                            this.A05 = abstractC90674Kz;
                            this.A06 = c35611gH;
                            this.A07 = c35641gK;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public ImmutableList Asn(String str2) {
                            C18N.A19();
                            C1YE c1ye = this.A08;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
                            c1ye.A00();
                            return null;
                        }

                        @Override // p000X.InterfaceC89644Gd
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

                        @Override // p000X.InterfaceC89644Gd
                        public void BCN(C478428q c478428q) {
                            C18N.A19();
                            C1YE c1ye = this.A08;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
                            c1ye.A00();
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdk() {
                            C18N.A19();
                            C1YE c1ye = this.A08;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
                            c1ye.A00();
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdl() {
                            C18N.A19();
                            C1YE c1ye = this.A08;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
                            c1ye.A00();
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdm(String str2) {
                            C18N.A19();
                            C1YE c1ye = this.A08;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
                            c1ye.A00();
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CXX() {
                            C18N.A19();
                            C1YE c1ye = this.A08;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
                            c1ye.A00();
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CcC() {
                            C18N.A19();
                            C1YE c1ye = this.A08;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
                            c1ye.A00();
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Clw() {
                            C18N.A19();
                            C1YE c1ye = this.A08;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "refreshOnUserRequest");
                            c1ye.A00();
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public boolean[] DB7(C35641gK c35641gK2, C35641gK c35641gK3) {
                            C18N.A19();
                            C1YE c1ye = this.A08;
                            C18N.A1E(c1ye);
                            try {
                                int i = this.A00;
                                if (i == -1) {
                                    i = 0;
                                    this.A00 = 0;
                                }
                                return new boolean[i];
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1499877767:
                if (str.equals("MarketplaceFolder")) {
                    s1r = new InterfaceC89644Gd(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK) { // from class: X.3Oo
                        public InboxSubtabsItemSupplierImplementation A01;
                        public ThreadListItemSupplierImplementation A02;
                        public Object A03;
                        public Object A04;
                        public String[] A05;
                        public final Context A06;
                        public final FbUserSession A07;
                        public final AbstractC90674Kz A09;
                        public final C35611gH A0A;
                        public final C35641gK A0B;
                        public final C4H2 A08 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0C = C1YE.A01;

                        {
                            this.A06 = context;
                            this.A07 = fbUserSession;
                            this.A09 = abstractC90674Kz;
                            this.A0A = c35611gH;
                            this.A0B = c35641gK;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[Catch: Exception -> 0x0058, all -> 0x005e, TryCatch #0 {Exception -> 0x0058, blocks: (B:5:0x0012, B:7:0x001a, B:17:0x0038, B:19:0x0044, B:20:0x0055, B:16:0x0035, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:32:0x0012, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A00() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A03 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.inboxsubtabs.subtabs.itemsupplier.InboxSubtabsItemSupplierImplementation");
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
                                            if (C18P.A0R(fbUserSession2).A02(fbUserSession2)) {
                                                this.A01 = new InboxSubtabsItemSupplierImplementation(this.A06, fbUserSession2, this.A09, this.A0A, this.A0B);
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

                        /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[Catch: Exception -> 0x0036, all -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0036, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x0022, B:10:0x0030, B:11:0x0033), top: B:23:0x0010, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A01() {
                            Object obj;
                            if (this.A04 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.msys.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation");
                                try {
                                    try {
                                        if (C18Q.A0h(this.A08, c1ye, atomicIntegerA15)) {
                                            C35641gK c35641gK2 = this.A0B;
                                            FbUserSession fbUserSession2 = this.A07;
                                            if (ThreadListItemSupplierImplementation.A0E(fbUserSession2, c35641gK2)) {
                                                this.A02 = AbstractC68973Dv.A00(this.A06, fbUserSession2, this.A09, this.A0A, c35641gK2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A04 = obj;
                                        }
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

                        @Override // p000X.InterfaceC89644Gd
                        public ImmutableList Asn(String str2) {
                            ImmutableList immutableListA0F;
                            long j;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
                            try {
                                try {
                                    try {
                                        if (str2.equals("INBOX_SUBTABS") && A00()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.inboxsubtabs.subtabs.itemsupplier.InboxSubtabsItemSupplierImplementation", "getInboxItems");
                                            immutableListA0F = this.A01.A00();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else {
                                            if (!C18N.A1Y(str2) || !A01()) {
                                                return null;
                                            }
                                            C18O.A18(c1ye, "getInboxItems", atomicIntegerA15);
                                            immutableListA0F = this.A02.A0F();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        }
                                        return immutableListA0F;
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

                        /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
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
                                if (A01()) {
                                    i3 = A1N + 1;
                                }
                                this.A00 = i3;
                                i2 = i3;
                            }
                            String[] strArr2 = new String[i2];
                            char c = 0;
                            if (A00()) {
                                strArr2[0] = "INBOX_SUBTABS";
                                c = 1;
                            }
                            if (A01()) {
                                strArr2[c] = "MSYS_THREAD_LIST";
                            }
                            this.A05 = strArr2;
                            return strArr2;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void BCN(C478428q c478428q) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
                            try {
                                try {
                                    if (A00()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.inboxsubtabs.subtabs.itemsupplier.InboxSubtabsItemSupplierImplementation", "getSecondaryData");
                                        try {
                                            InboxSubtabsItemSupplierImplementation inboxSubtabsItemSupplierImplementation = this.A01;
                                            C24750yX.A0G(c478428q, 0);
                                            c478428q.A01(EnumC28201Db.class, inboxSubtabsItemSupplierImplementation.A04.A01());
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A01()) {
                                        C18O.A18(c1ye, "getSecondaryData", atomicIntegerA15);
                                        this.A02.A0M(c478428q);
                                        C18P.A18(c1ye);
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdk() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, "legacyOnFragmentInvisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A02.A0G();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdl() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, "legacyOnFragmentVisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A02.A0H();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdm(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
                            try {
                                if (C18N.A1Y(str2) && A01()) {
                                    C18O.A18(c1ye, "legacyStartLoadMoreThreads", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A02.A0I();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CXX() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
                            try {
                                try {
                                    if (A00()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.inboxsubtabs.subtabs.itemsupplier.InboxSubtabsItemSupplierImplementation", "onSubscribe");
                                        try {
                                            this.A01.A01();
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A01()) {
                                        C18O.A18(c1ye, "onSubscribe", atomicIntegerA15);
                                        this.A02.A0J();
                                        C18P.A18(c1ye);
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CcC() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
                            try {
                                try {
                                    if (A00()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.inboxsubtabs.subtabs.itemsupplier.InboxSubtabsItemSupplierImplementation", "onUnsubscribe");
                                        try {
                                            this.A01.A02();
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A01()) {
                                        C18O.A18(c1ye, "onUnsubscribe", atomicIntegerA15);
                                        this.A02.A0K();
                                        C18P.A18(c1ye);
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Clw() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            String strA0u = C18N.A0u(c1ye);
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, strA0u, atomicIntegerA15);
                                    try {
                                        try {
                                            this.A02.A0L();
                                            C18P.A18(c1ye);
                                        } catch (Throwable th) {
                                            C18P.A18(c1ye);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        public boolean[] DB7(C35641gK c35641gK2, C35641gK c35641gK3) {
                            C18N.A19();
                            C1YE c1ye = this.A0C;
                            C18N.A1E(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    int i3 = A1N;
                                    if (A01()) {
                                        i3 = A1N + 1;
                                    }
                                    this.A00 = i3;
                                    i2 = i3;
                                }
                                return new boolean[i2];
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
                    s1r = new InterfaceC89644Gd(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK) { // from class: X.3On
                        public CommunitiesChatsDrawerFolderSecondaryDataItemSupplier A01;
                        public ThreadListItemSupplierImplementation A02;
                        public Object A03;
                        public Object A04;
                        public String[] A05;
                        public final Context A06;
                        public final FbUserSession A07;
                        public final AbstractC90674Kz A09;
                        public final C35611gH A0A;
                        public final C35641gK A0B;
                        public final C4H2 A08 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0C = C1YE.A01;

                        {
                            this.A06 = context;
                            this.A07 = fbUserSession;
                            this.A09 = abstractC90674Kz;
                            this.A0A = c35611gH;
                            this.A0B = c35641gK;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:20:0x0086 A[Catch: Exception -> 0x008b, all -> 0x0091, TryCatch #1 {Exception -> 0x008b, blocks: (B:5:0x0015, B:7:0x001d, B:15:0x0037, B:17:0x0045, B:19:0x0081, B:21:0x0088, B:20:0x0086, B:8:0x0022, B:10:0x0028, B:12:0x002c, B:13:0x0031), top: B:33:0x0015, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A00() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A03 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                String strA00 = ECE.A00(2);
                                c1ye.A02("messaging.communitymessaging.communitieschatsdrawerfoldersection.secondarydataitemsupplier.CommunitiesChatsDrawerFolderSecondaryDataItemSupplier");
                                try {
                                    try {
                                        Boolean boolBZU = this.A08.BZU(strA00);
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC69393Fo.A00 != i || (bool = AbstractC69393Fo.A01) == null) ? AbstractC69393Fo.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C35641gK c35641gK2 = this.A0B;
                                            C24750yX.A0G(c35641gK2, 0);
                                            if (c35641gK2.A00() == EnumC28011By.A0F) {
                                                FbUserSession fbUserSession2 = this.A07;
                                                AbstractC90674Kz abstractC90674Kz2 = this.A09;
                                                C35611gH c35611gH2 = this.A0A;
                                                C24750yX.A0G(fbUserSession2, 1);
                                                C24750yX.A0J(abstractC90674Kz2, c35611gH2);
                                                final CommunitiesChatsDrawerFolderSecondaryDataItemSupplier communitiesChatsDrawerFolderSecondaryDataItemSupplier = new CommunitiesChatsDrawerFolderSecondaryDataItemSupplier();
                                                communitiesChatsDrawerFolderSecondaryDataItemSupplier.A00 = fbUserSession2;
                                                communitiesChatsDrawerFolderSecondaryDataItemSupplier.A01 = abstractC90674Kz2;
                                                communitiesChatsDrawerFolderSecondaryDataItemSupplier.A05 = c35611gH2;
                                                communitiesChatsDrawerFolderSecondaryDataItemSupplier.A06 = c35641gK2;
                                                communitiesChatsDrawerFolderSecondaryDataItemSupplier.A03 = new C27616Cyg(fbUserSession2);
                                                communitiesChatsDrawerFolderSecondaryDataItemSupplier.A07 = (C37311jI) abstractC90674Kz2.A00(68240);
                                                communitiesChatsDrawerFolderSecondaryDataItemSupplier.A04 = new C3GP(communitiesChatsDrawerFolderSecondaryDataItemSupplier);
                                                communitiesChatsDrawerFolderSecondaryDataItemSupplier.A02 = new E7P() { // from class: X.3RP
                                                    @Override // p000X.E7P
                                                    public final void Blk() {
                                                        communitiesChatsDrawerFolderSecondaryDataItemSupplier.A05.A00("COMMUNITY_FOLDER", "community threads changed");
                                                    }
                                                };
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A01 = communitiesChatsDrawerFolderSecondaryDataItemSupplier;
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

                        /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[Catch: Exception -> 0x0036, all -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0036, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x0022, B:10:0x0030, B:11:0x0033), top: B:23:0x0010, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A01() {
                            Object obj;
                            if (this.A04 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.msys.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation");
                                try {
                                    try {
                                        if (C18Q.A0h(this.A08, c1ye, atomicIntegerA15)) {
                                            C35641gK c35641gK2 = this.A0B;
                                            FbUserSession fbUserSession2 = this.A07;
                                            if (ThreadListItemSupplierImplementation.A0E(fbUserSession2, c35641gK2)) {
                                                this.A02 = AbstractC68973Dv.A00(this.A06, fbUserSession2, this.A09, this.A0A, c35641gK2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A04 = obj;
                                        }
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

                        @Override // p000X.InterfaceC89644Gd
                        public ImmutableList Asn(String str2) {
                            ImmutableList immutableListA0F;
                            long j;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
                            try {
                                try {
                                    try {
                                        if (str2.equals("COMMUNITY_FOLDER") && A00()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.communitieschatsdrawerfoldersection.secondarydataitemsupplier.CommunitiesChatsDrawerFolderSecondaryDataItemSupplier", "getInboxItems");
                                            immutableListA0F = this.A01.A07.A01 ? ImmutableList.m411of((Object) new C48U() { // from class: X.33x
                                                public static final StaticUnitConfig A01 = C18O.A0H(C0RG.A0M, "1982129382136295", AbstractC35771gZ.A00("1982129382136295"));
                                                public final C29L A00;

                                                {
                                                    StaticUnitConfig staticUnitConfig = A01;
                                                    this.A00 = C29L.A0J;
                                                }

                                                @Override // p000X.InterfaceC877646s
                                                public C29L Auj() {
                                                    return this.A00;
                                                }

                                                @Override // p000X.InterfaceC877646s
                                                public String BO4() {
                                                    return "COMMUNITY_FOLDER_SELECTION_BANNER";
                                                }

                                                @Override // p000X.InterfaceC877646s
                                                public boolean Baq(InterfaceC877646s interfaceC877646s) {
                                                    C24750yX.A0G(interfaceC877646s, 0);
                                                    return interfaceC877646s instanceof C674333x;
                                                }
                                            }) : ImmutableList.m410of();
                                            C24750yX.A0C(immutableListA0F);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else {
                                            if (!C18N.A1Y(str2) || !A01()) {
                                                return null;
                                            }
                                            C18O.A18(c1ye, "getInboxItems", atomicIntegerA15);
                                            immutableListA0F = this.A02.A0F();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        }
                                        return immutableListA0F;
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

                        /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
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
                                if (A01()) {
                                    i3 = A1N + 1;
                                }
                                this.A00 = i3;
                                i2 = i3;
                            }
                            String[] strArr2 = new String[i2];
                            char c = 0;
                            if (A00()) {
                                strArr2[0] = "COMMUNITY_FOLDER";
                                c = 1;
                            }
                            if (A01()) {
                                strArr2[c] = "MSYS_THREAD_LIST";
                            }
                            this.A05 = strArr2;
                            return strArr2;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void BCN(C478428q c478428q) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
                            try {
                                if (A00()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.communitieschatsdrawerfoldersection.secondarydataitemsupplier.CommunitiesChatsDrawerFolderSecondaryDataItemSupplier", "getSecondaryData");
                                    try {
                                        try {
                                            CommunitiesChatsDrawerFolderSecondaryDataItemSupplier communitiesChatsDrawerFolderSecondaryDataItemSupplier = this.A01;
                                            C24750yX.A0G(c478428q, 0);
                                            C27616Cyg c27616Cyg = communitiesChatsDrawerFolderSecondaryDataItemSupplier.A03;
                                            c478428q.A03(new BTJ(c27616Cyg.A02, c27616Cyg.A01, communitiesChatsDrawerFolderSecondaryDataItemSupplier.A07.A01));
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                        C18P.A18(c1ye);
                                    }
                                }
                                if (A01()) {
                                    C18O.A18(c1ye, "getSecondaryData", atomicIntegerA15);
                                    this.A02.A0M(c478428q);
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdk() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, "legacyOnFragmentInvisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A02.A0G();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdl() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, "legacyOnFragmentVisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A02.A0H();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdm(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
                            try {
                                if (C18N.A1Y(str2) && A01()) {
                                    C18O.A18(c1ye, "legacyStartLoadMoreThreads", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A02.A0I();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CXX() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
                            try {
                                try {
                                    if (A00()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.communitieschatsdrawerfoldersection.secondarydataitemsupplier.CommunitiesChatsDrawerFolderSecondaryDataItemSupplier", "onSubscribe");
                                        try {
                                            final CommunitiesChatsDrawerFolderSecondaryDataItemSupplier communitiesChatsDrawerFolderSecondaryDataItemSupplier = this.A01;
                                            communitiesChatsDrawerFolderSecondaryDataItemSupplier.A03.A01(communitiesChatsDrawerFolderSecondaryDataItemSupplier.A00, communitiesChatsDrawerFolderSecondaryDataItemSupplier.A02);
                                            C37311jI c37311jI = communitiesChatsDrawerFolderSecondaryDataItemSupplier.A07;
                                            c37311jI.A00 = new C4DZ() { // from class: X.3SD
                                                @Override // p000X.C4DZ
                                                public void CT8() {
                                                    communitiesChatsDrawerFolderSecondaryDataItemSupplier.A05.A00("COMMUNITY_FOLDER", "selected community threads changed");
                                                }
                                            };
                                            C3GP c3gp = communitiesChatsDrawerFolderSecondaryDataItemSupplier.A04;
                                            C24750yX.A0G(c3gp, 0);
                                            c37311jI.A04.add(c3gp);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A01()) {
                                        C18O.A18(c1ye, "onSubscribe", atomicIntegerA15);
                                        this.A02.A0J();
                                        C18P.A18(c1ye);
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CcC() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
                            try {
                                try {
                                    if (A00()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.communitieschatsdrawerfoldersection.secondarydataitemsupplier.CommunitiesChatsDrawerFolderSecondaryDataItemSupplier", "onUnsubscribe");
                                        try {
                                            CommunitiesChatsDrawerFolderSecondaryDataItemSupplier communitiesChatsDrawerFolderSecondaryDataItemSupplier = this.A01;
                                            communitiesChatsDrawerFolderSecondaryDataItemSupplier.A03.A00();
                                            C37311jI c37311jI = communitiesChatsDrawerFolderSecondaryDataItemSupplier.A07;
                                            C3GP c3gp = communitiesChatsDrawerFolderSecondaryDataItemSupplier.A04;
                                            C24750yX.A0G(c3gp, 0);
                                            c37311jI.A04.remove(c3gp);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A01()) {
                                        C18O.A18(c1ye, "onUnsubscribe", atomicIntegerA15);
                                        this.A02.A0K();
                                        C18P.A18(c1ye);
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Clw() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            String strA0u = C18N.A0u(c1ye);
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, strA0u, atomicIntegerA15);
                                    try {
                                        try {
                                            this.A02.A0L();
                                            C18P.A18(c1ye);
                                        } catch (Throwable th) {
                                            C18P.A18(c1ye);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        public boolean[] DB7(C35641gK c35641gK2, C35641gK c35641gK3) {
                            C18N.A19();
                            C1YE c1ye = this.A0C;
                            C18N.A1E(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    int i3 = A1N;
                                    if (A01()) {
                                        i3 = A1N + 1;
                                    }
                                    this.A00 = i3;
                                    i2 = i3;
                                }
                                return new boolean[i2];
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1284039920:
                if (str.equals("ArchivedFolder")) {
                    s1r = new InterfaceC89644Gd(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK) { // from class: X.3Oq
                        public ArchivedChatsHeaderItemSupplierImplementation A01;
                        public ThreadListItemSupplierImplementation A02;
                        public com.facebook.messaging.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation A03;
                        public Object A04;
                        public Object A05;
                        public Object A06;
                        public String[] A07;
                        public final Context A08;
                        public final FbUserSession A09;
                        public final AbstractC90674Kz A0B;
                        public final C35611gH A0C;
                        public final C35641gK A0D;
                        public final C4H2 A0A = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0E = C1YE.A01;

                        {
                            this.A08 = context;
                            this.A09 = fbUserSession;
                            this.A0B = abstractC90674Kz;
                            this.A0C = c35611gH;
                            this.A0D = c35641gK;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[Catch: Exception -> 0x006b, all -> 0x0071, TryCatch #1 {Exception -> 0x006b, blocks: (B:5:0x0016, B:7:0x001e, B:15:0x0038, B:17:0x0054, B:19:0x0061, B:21:0x0068, B:20:0x0066, B:8:0x0023, B:10:0x0029, B:12:0x002d, B:13:0x0032), top: B:33:0x0016, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A00() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A04 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0E;
                                String strA00 = AbstractC165597oP.A00(31);
                                c1ye.A02("messaging.archivedchats.archive.archivedchatsheaderitemsupplier.ArchivedChatsHeaderItemSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0A.BZU(strA00);
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC69383Fn.A00 != i || (bool = AbstractC69383Fn.A01) == null) ? AbstractC69383Fn.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            Context context2 = this.A08;
                                            C24750yX.A0G(this.A09, 1);
                                            AbstractC272018e.A05(68673);
                                            if (C18N.A1X(C1CO.A08(), 36320704471253735L)) {
                                                C24750yX.A0G(context2, 1);
                                                ArchivedChatsHeaderItemSupplierImplementation archivedChatsHeaderItemSupplierImplementation = new ArchivedChatsHeaderItemSupplierImplementation();
                                                archivedChatsHeaderItemSupplierImplementation.A00 = context2;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A01 = archivedChatsHeaderItemSupplierImplementation;
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A04 = obj;
                                        }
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

                        /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[Catch: Exception -> 0x0036, all -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0036, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x0022, B:10:0x0030, B:11:0x0033), top: B:23:0x0010, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A01() {
                            Object obj;
                            if (this.A05 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0E;
                                c1ye.A02("messaging.msys.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation");
                                try {
                                    try {
                                        if (C18Q.A0h(this.A0A, c1ye, atomicIntegerA15)) {
                                            C35641gK c35641gK2 = this.A0D;
                                            FbUserSession fbUserSession2 = this.A09;
                                            if (ThreadListItemSupplierImplementation.A0E(fbUserSession2, c35641gK2)) {
                                                this.A02 = AbstractC68973Dv.A00(this.A08, fbUserSession2, this.A0B, this.A0C, c35641gK2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A05 = obj;
                                        }
                                    } catch (Exception e) {
                                        this.A05 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A05 != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:11:0x0036 A[Catch: Exception -> 0x0039, all -> 0x003f, TRY_LEAVE, TryCatch #0 {Exception -> 0x0039, blocks: (B:5:0x0012, B:7:0x001a, B:9:0x0024, B:10:0x0033, B:11:0x0036), top: B:23:0x0012, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A02() {
                            Object obj;
                            if (this.A06 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0E;
                                c1ye.A02("messaging.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0A, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            C35641gK c35641gK2 = this.A0D;
                                            FbUserSession fbUserSession2 = this.A09;
                                            if (AbstractC37041ip.A00(fbUserSession2, c35641gK2)) {
                                                this.A03 = new com.facebook.messaging.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation(this.A08, fbUserSession2, this.A0B, this.A0C, c35641gK2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A06 = obj;
                                        }
                                    } catch (Exception e) {
                                        this.A06 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A06 != C1Y5.A03;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public ImmutableList Asn(String str2) {
                            long j;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
                            ImmutableList immutableListA00 = null;
                            try {
                                try {
                                    try {
                                        if (str2.equals("ARCHIVED_CHATS_HEADER") && A00()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.archivedchats.archive.archivedchatsheaderitemsupplier.ArchivedChatsHeaderItemSupplierImplementation", "getInboxItems");
                                            String strA0t = C18N.A0t(this.A01.A00, 2132018713);
                                            C673033k c673033k = new C673033k(null, C3F7.A00);
                                            c673033k.A00 = strA0t;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            immutableListA00 = ImmutableList.m411of((Object) c673033k);
                                            C24750yX.A0C(immutableListA00);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (C18N.A1Y(str2) && A01()) {
                                            C18O.A18(c1ye, "getInboxItems", atomicIntegerA15);
                                            immutableListA00 = this.A02.A0F();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (str2.equals("THREAD_LIST") && A02()) {
                                            C18O.A15(c1ye, "getInboxItems", atomicIntegerA15);
                                            immutableListA00 = this.A03.A00(this.A08);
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

                        /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        public String[] B1f() {
                            String[] strArr = this.A07;
                            if (strArr != null) {
                                return strArr;
                            }
                            int i = this.A00;
                            int i2 = i;
                            if (i == -1) {
                                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                int i3 = A1N;
                                if (A01()) {
                                    i3 = A1N + 1;
                                }
                                int i4 = i3;
                                if (A02()) {
                                    i4 = i3 + 1;
                                }
                                this.A00 = i4;
                                i2 = i4;
                            }
                            String[] strArr2 = new String[i2];
                            int i5 = 0;
                            if (A00()) {
                                strArr2[0] = "ARCHIVED_CHATS_HEADER";
                                i5 = 1;
                            }
                            if (A01()) {
                                strArr2[i5] = "MSYS_THREAD_LIST";
                                i5++;
                            }
                            if (A02()) {
                                strArr2[i5] = "THREAD_LIST";
                            }
                            this.A07 = strArr2;
                            return strArr2;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void BCN(C478428q c478428q) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, "getSecondaryData", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A02.A0M(c478428q);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                        C18P.A18(c1ye);
                                    }
                                }
                                if (A02()) {
                                    C18O.A15(c1ye, "getSecondaryData", atomicIntegerA15);
                                    this.A03.A04(c478428q);
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdk() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, "legacyOnFragmentInvisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A02.A0G();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdl() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, "legacyOnFragmentVisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A02.A0H();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdm(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
                            try {
                                try {
                                    try {
                                        if (!C18N.A1Y(str2) || !A01()) {
                                            if (str2.equals("THREAD_LIST") && A02()) {
                                                C18O.A15(c1ye, "legacyStartLoadMoreThreads", atomicIntegerA15);
                                                this.A03.A01();
                                            }
                                        }
                                        C18O.A18(c1ye, "legacyStartLoadMoreThreads", atomicIntegerA15);
                                        this.A02.A0I();
                                        C18P.A18(c1ye);
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CXX() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, "onSubscribe", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A02.A0J();
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                        C18P.A18(c1ye);
                                    }
                                }
                                if (A02()) {
                                    C18O.A15(c1ye, "onSubscribe", atomicIntegerA15);
                                    this.A03.A02();
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CcC() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
                            try {
                                if (A01()) {
                                    C18O.A18(c1ye, "onUnsubscribe", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A02.A0K();
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                        C18P.A18(c1ye);
                                    }
                                }
                                if (A02()) {
                                    C18O.A15(c1ye, "onUnsubscribe", atomicIntegerA15);
                                    this.A03.A03();
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Clw() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            String strA0u = C18N.A0u(c1ye);
                            try {
                                try {
                                    if (A01()) {
                                        C18O.A18(c1ye, strA0u, atomicIntegerA15);
                                        try {
                                            this.A02.A0L();
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A02()) {
                                        C18O.A15(c1ye, strA0u, atomicIntegerA15);
                                        com.facebook.messaging.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation threadListItemSupplierImplementation = this.A03;
                                        C56552fx c56552fx = (C56552fx) threadListItemSupplierImplementation.A06.get();
                                        C56552fx.A00(((C96544ff) C273418w.A0D(c56552fx.A03)).A00(C5RC.REFRESH_CONNECTION), threadListItemSupplierImplementation.A05, c56552fx);
                                        C18P.A18(c1ye);
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        public boolean[] DB7(C35641gK c35641gK2, C35641gK c35641gK3) {
                            C18N.A19();
                            C1YE c1ye = this.A0E;
                            C18N.A1E(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    int i3 = A1N;
                                    if (A01()) {
                                        i3 = A1N + 1;
                                    }
                                    int i4 = i3;
                                    if (A02()) {
                                        i4 = i3 + 1;
                                    }
                                    this.A00 = i4;
                                    i2 = i4;
                                }
                                return new boolean[i2];
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -924061313:
                if (str.equals("BubblesInbox")) {
                    s1r = new InterfaceC89644Gd(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK) { // from class: X.3Om
                        public ThreadListItemSupplierImplementation A01;
                        public ThreadListPresenceSupplier A02;
                        public Object A03;
                        public Object A04;
                        public String[] A05;
                        public final Context A06;
                        public final FbUserSession A07;
                        public final AbstractC90674Kz A09;
                        public final C35611gH A0A;
                        public final C35641gK A0B;
                        public final C4H2 A08 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0C = C1YE.A01;

                        {
                            this.A06 = context;
                            this.A07 = fbUserSession;
                            this.A09 = abstractC90674Kz;
                            this.A0A = c35611gH;
                            this.A0B = c35641gK;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[Catch: Exception -> 0x0036, all -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0036, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x0022, B:10:0x0030, B:11:0x0033), top: B:23:0x0010, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A00() {
                            Object obj;
                            if (this.A03 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.msys.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation");
                                try {
                                    try {
                                        if (C18Q.A0h(this.A08, c1ye, atomicIntegerA15)) {
                                            C35641gK c35641gK2 = this.A0B;
                                            FbUserSession fbUserSession2 = this.A07;
                                            if (ThreadListItemSupplierImplementation.A0E(fbUserSession2, c35641gK2)) {
                                                this.A01 = AbstractC68973Dv.A00(this.A06, fbUserSession2, this.A09, this.A0A, c35641gK2);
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

                        /* JADX WARN: Removed duplicated region for block: B:20:0x0062 A[Catch: Exception -> 0x0067, all -> 0x006d, TryCatch #0 {Exception -> 0x0067, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0034, B:17:0x004e, B:19:0x0056, B:21:0x0064, B:20:0x0062, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:33:0x0012, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A01() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A04 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("presence.threadlist.supplier.ThreadListPresenceSupplier");
                                try {
                                    try {
                                        Boolean boolBZU = this.A08.BZU("com.facebook.presence.plugins.threadlist.ThreadlistKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC37341jL.A00 != i || (bool = AbstractC37341jL.A01) == null) ? AbstractC37341jL.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C35641gK c35641gK2 = this.A0B;
                                            FbUserSession fbUserSession2 = this.A07;
                                            C24750yX.A0G(c35641gK2, 0);
                                            C24750yX.A0G(fbUserSession2, 1);
                                            if (((C35701gQ) C272118f.A01(163937)).A06(fbUserSession2, c35641gK2) || c35641gK2.A01() == EnumC28201Db.A02) {
                                                this.A02 = new ThreadListPresenceSupplier(fbUserSession2, this.A0A);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A04 = obj;
                                        }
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

                        @Override // p000X.InterfaceC89644Gd
                        public ImmutableList Asn(String str2) {
                            ImmutableList immutableListA00;
                            long j;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
                            try {
                                try {
                                    try {
                                        if (C18N.A1Y(str2) && A00()) {
                                            C18O.A18(c1ye, "getInboxItems", atomicIntegerA15);
                                            immutableListA00 = this.A01.A0F();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else {
                                            if (!str2.equals("PRESENCE") || !A01()) {
                                                return null;
                                            }
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("presence.threadlist.supplier.ThreadListPresenceSupplier", "getInboxItems");
                                            immutableListA00 = ThreadListPresenceSupplier.A00();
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

                        /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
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
                                if (A01()) {
                                    i3 = A1N + 1;
                                }
                                this.A00 = i3;
                                i2 = i3;
                            }
                            String[] strArr2 = new String[i2];
                            char c = 0;
                            if (A00()) {
                                strArr2[0] = "MSYS_THREAD_LIST";
                                c = 1;
                            }
                            if (A01()) {
                                strArr2[c] = "PRESENCE";
                            }
                            this.A05 = strArr2;
                            return strArr2;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void BCN(C478428q c478428q) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "getSecondaryData", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0M(c478428q);
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdk() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "legacyOnFragmentInvisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0G();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdl() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "legacyOnFragmentVisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0H();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdm(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
                            try {
                                if (C18N.A1Y(str2) && A00()) {
                                    C18O.A18(c1ye, "legacyStartLoadMoreThreads", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0I();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CXX() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
                            try {
                                try {
                                    if (A00()) {
                                        C18O.A18(c1ye, "onSubscribe", atomicIntegerA15);
                                        try {
                                            this.A01.A0J();
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A01()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("presence.threadlist.supplier.ThreadListPresenceSupplier", "onSubscribe");
                                        this.A02.A01();
                                        C18P.A18(c1ye);
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CcC() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
                            try {
                                try {
                                    if (A00()) {
                                        C18O.A18(c1ye, "onUnsubscribe", atomicIntegerA15);
                                        try {
                                            this.A01.A0K();
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A01()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("presence.threadlist.supplier.ThreadListPresenceSupplier", "onUnsubscribe");
                                        this.A02.A02();
                                        C18P.A18(c1ye);
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Clw() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            String strA0u = C18N.A0u(c1ye);
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, strA0u, atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0L();
                                            C18P.A18(c1ye);
                                        } catch (Throwable th) {
                                            C18P.A18(c1ye);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        public boolean[] DB7(C35641gK c35641gK2, C35641gK c35641gK3) {
                            C18N.A19();
                            C1YE c1ye = this.A0C;
                            C18N.A1E(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    int i3 = A1N;
                                    if (A01()) {
                                        i3 = A1N + 1;
                                    }
                                    this.A00 = i3;
                                    i2 = i3;
                                }
                                return new boolean[i2];
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -572235157:
                if (str.equals("InteropFolder")) {
                    s1r = new InterfaceC89644Gd(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK) { // from class: X.3Oi
                        public ThreadListItemSupplierImplementation A01;
                        public Object A02;
                        public String[] A03;
                        public final Context A04;
                        public final FbUserSession A05;
                        public final AbstractC90674Kz A07;
                        public final C35611gH A08;
                        public final C35641gK A09;
                        public final C4H2 A06 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0A = C1YE.A01;

                        {
                            this.A04 = context;
                            this.A05 = fbUserSession;
                            this.A07 = abstractC90674Kz;
                            this.A08 = c35611gH;
                            this.A09 = c35641gK;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[Catch: Exception -> 0x0036, all -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0036, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x0022, B:10:0x0030, B:11:0x0033), top: B:23:0x0010, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A00() {
                            Object obj;
                            if (this.A02 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0A;
                                c1ye.A02("messaging.msys.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation");
                                try {
                                    try {
                                        if (C18Q.A0h(this.A06, c1ye, atomicIntegerA15)) {
                                            C35641gK c35641gK2 = this.A09;
                                            FbUserSession fbUserSession2 = this.A05;
                                            if (ThreadListItemSupplierImplementation.A0E(fbUserSession2, c35641gK2)) {
                                                this.A01 = AbstractC68973Dv.A00(this.A04, fbUserSession2, this.A07, this.A08, c35641gK2);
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

                        @Override // p000X.InterfaceC89644Gd
                        public ImmutableList Asn(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
                            try {
                                if (!C18N.A1Y(str2) || !A00()) {
                                    return null;
                                }
                                C18O.A18(c1ye, "getInboxItems", atomicIntegerA15);
                                try {
                                    try {
                                        return this.A01.A0F();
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

                        /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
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
                                    strArr[0] = "MSYS_THREAD_LIST";
                                }
                                this.A03 = strArr;
                            }
                            return strArr;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void BCN(C478428q c478428q) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "getSecondaryData", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0M(c478428q);
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdk() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "legacyOnFragmentInvisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0G();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdl() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "legacyOnFragmentVisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0H();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdm(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
                            try {
                                if (C18N.A1Y(str2) && A00()) {
                                    C18O.A18(c1ye, "legacyStartLoadMoreThreads", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0I();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CXX() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "onSubscribe", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0J();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CcC() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "onUnsubscribe", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0K();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Clw() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            String strA0u = C18N.A0u(c1ye);
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, strA0u, atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0L();
                                            C18P.A18(c1ye);
                                        } catch (Throwable th) {
                                            C18P.A18(c1ye);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        public boolean[] DB7(C35641gK c35641gK2, C35641gK c35641gK3) {
                            C18N.A19();
                            C1YE c1ye = this.A0A;
                            C18N.A1E(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    this.A00 = A1N;
                                    i2 = A1N;
                                }
                                return new boolean[i2];
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -555589379:
                if (str.equals("SupportFolder")) {
                    s1r = new InterfaceC89644Gd(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK) { // from class: X.3Ok
                        public ThreadListItemSupplierImplementation A01;
                        public Object A02;
                        public String[] A03;
                        public final Context A04;
                        public final FbUserSession A05;
                        public final AbstractC90674Kz A07;
                        public final C35611gH A08;
                        public final C35641gK A09;
                        public final C4H2 A06 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0A = C1YE.A01;

                        {
                            this.A04 = context;
                            this.A05 = fbUserSession;
                            this.A07 = abstractC90674Kz;
                            this.A08 = c35611gH;
                            this.A09 = c35641gK;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[Catch: Exception -> 0x0036, all -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0036, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x0022, B:10:0x0030, B:11:0x0033), top: B:23:0x0010, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A00() {
                            Object obj;
                            if (this.A02 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0A;
                                c1ye.A02("messaging.msys.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation");
                                try {
                                    try {
                                        if (C18Q.A0h(this.A06, c1ye, atomicIntegerA15)) {
                                            C35641gK c35641gK2 = this.A09;
                                            FbUserSession fbUserSession2 = this.A05;
                                            if (ThreadListItemSupplierImplementation.A0E(fbUserSession2, c35641gK2)) {
                                                this.A01 = AbstractC68973Dv.A00(this.A04, fbUserSession2, this.A07, this.A08, c35641gK2);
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

                        @Override // p000X.InterfaceC89644Gd
                        public ImmutableList Asn(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
                            try {
                                if (!C18N.A1Y(str2) || !A00()) {
                                    return null;
                                }
                                C18O.A18(c1ye, "getInboxItems", atomicIntegerA15);
                                try {
                                    try {
                                        return this.A01.A0F();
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

                        /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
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
                                    strArr[0] = "MSYS_THREAD_LIST";
                                }
                                this.A03 = strArr;
                            }
                            return strArr;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void BCN(C478428q c478428q) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "getSecondaryData", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0M(c478428q);
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdk() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "legacyOnFragmentInvisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0G();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdl() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "legacyOnFragmentVisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0H();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdm(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
                            try {
                                if (C18N.A1Y(str2) && A00()) {
                                    C18O.A18(c1ye, "legacyStartLoadMoreThreads", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0I();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CXX() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "onSubscribe", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0J();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CcC() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "onUnsubscribe", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0K();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Clw() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            String strA0u = C18N.A0u(c1ye);
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, strA0u, atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0L();
                                            C18P.A18(c1ye);
                                        } catch (Throwable th) {
                                            C18P.A18(c1ye);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        public boolean[] DB7(C35641gK c35641gK2, C35641gK c35641gK3) {
                            C18N.A19();
                            C1YE c1ye = this.A0A;
                            C18N.A1E(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    this.A00 = A1N;
                                    i2 = A1N;
                                }
                                return new boolean[i2];
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -166298896:
                if (str.equals("PublicChannelInvites")) {
                    s1r = new InterfaceC89644Gd(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK) { // from class: X.3Oj
                        public PublicChannelInvitesItemSupplierImplementation A01;
                        public Object A02;
                        public String[] A03;
                        public final Context A04;
                        public final FbUserSession A05;
                        public final AbstractC90674Kz A07;
                        public final C35611gH A08;
                        public final C35641gK A09;
                        public final C4H2 A06 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0A = C1YE.A01;

                        {
                            this.A04 = context;
                            this.A05 = fbUserSession;
                            this.A07 = abstractC90674Kz;
                            this.A08 = c35611gH;
                            this.A09 = c35641gK;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[Catch: Exception -> 0x0089, all -> 0x008f, TryCatch #0 {Exception -> 0x0089, blocks: (B:5:0x0012, B:7:0x001a, B:17:0x0038, B:19:0x0049, B:20:0x0086, B:16:0x0035, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:32:0x0012, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A00() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A02 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0A;
                                c1ye.A02("messaging.publicchats.channelinvites.publicchannelinvitesitemsupplier.PublicChannelInvitesItemSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A06.BZU("com.facebook.messaging.publicchats.plugins.channelinvites.PublicchatsChannelinvitesKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC54062ay.A00 != i || (bool = AbstractC54062ay.A01) == null) ? AbstractC54062ay.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            Context context2 = this.A04;
                                            C35641gK c35641gK2 = this.A09;
                                            StaticUnitConfig staticUnitConfig = PublicChannelInvitesItemSupplierImplementation.A06;
                                            C24750yX.A0G(c35641gK2, 1);
                                            if (c35641gK2.A00() == EnumC28011By.A0W) {
                                                FbUserSession fbUserSession2 = this.A05;
                                                C35611gH c35611gH2 = this.A08;
                                                C24750yX.A0G(fbUserSession2, 1);
                                                C24750yX.A0J(c35611gH2, context2);
                                                PublicChannelInvitesItemSupplierImplementation publicChannelInvitesItemSupplierImplementation = new PublicChannelInvitesItemSupplierImplementation();
                                                publicChannelInvitesItemSupplierImplementation.A03 = c35611gH2;
                                                publicChannelInvitesItemSupplierImplementation.A00 = context2;
                                                publicChannelInvitesItemSupplierImplementation.A01 = AbstractC29061Hl.A02(fbUserSession2, 69422);
                                                C271918d.A00(67498).get();
                                                publicChannelInvitesItemSupplierImplementation.A05 = new C37221j9(context2, fbUserSession2, EnumC35341fo.A0F);
                                                publicChannelInvitesItemSupplierImplementation.A04 = new C69543Gg(publicChannelInvitesItemSupplierImplementation);
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A01 = publicChannelInvitesItemSupplierImplementation;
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

                        @Override // p000X.InterfaceC89644Gd
                        public ImmutableList Asn(String str2) {
                            List list;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
                            try {
                                if (!str2.equals("PUBLIC_CHANNEL_INVITES") || !A00()) {
                                    return null;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.publicchats.channelinvites.publicchannelinvitesitemsupplier.PublicChannelInvitesItemSupplierImplementation", "getInboxItems");
                                try {
                                    try {
                                        PublicChannelInvitesItemSupplierImplementation publicChannelInvitesItemSupplierImplementation = this.A01;
                                        ImmutableList.Builder builder = ImmutableList.builder();
                                        C22571Anq c22571Anq = publicChannelInvitesItemSupplierImplementation.A02;
                                        if (c22571Anq != null && (list = (List) c22571Anq.A00) != null) {
                                            Iterator it = list.iterator();
                                            while (it.hasNext()) {
                                                builder.add((Object) publicChannelInvitesItemSupplierImplementation.A05.A04(PublicChannelInvitesItemSupplierImplementation.A06, (ThreadSummary) it.next(), C4BY.A00));
                                            }
                                        }
                                        return C1C4.A01(builder);
                                    } finally {
                                        C18P.A18(c1ye);
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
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
                                    strArr[0] = "PUBLIC_CHANNEL_INVITES";
                                }
                                this.A03 = strArr;
                            }
                            return strArr;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void BCN(C478428q c478428q) {
                            C18N.A19();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
                            c1ye.A00();
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdk() {
                            C18N.A19();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
                            c1ye.A00();
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdl() {
                            C18N.A19();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
                            c1ye.A00();
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdm(String str2) {
                            C18N.A19();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
                            c1ye.A00();
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CXX() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
                            try {
                                if (A00()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.publicchats.channelinvites.publicchannelinvitesitemsupplier.PublicChannelInvitesItemSupplierImplementation", "onSubscribe");
                                    try {
                                        try {
                                            PublicChannelInvitesItemSupplierImplementation publicChannelInvitesItemSupplierImplementation = this.A01;
                                            C200709fg c200709fg = (C200709fg) C273418w.A0D(publicChannelInvitesItemSupplierImplementation.A01);
                                            C69543Gg c69543Gg = publicChannelInvitesItemSupplierImplementation.A04;
                                            C24750yX.A0G(c69543Gg, 0);
                                            c200709fg.A09.add(c69543Gg);
                                            C22571Anq c22571Anq = c200709fg.A06;
                                            if (c22571Anq != null) {
                                                PublicChannelInvitesItemSupplierImplementation publicChannelInvitesItemSupplierImplementation2 = c69543Gg.A00;
                                                publicChannelInvitesItemSupplierImplementation2.A02 = c22571Anq;
                                                publicChannelInvitesItemSupplierImplementation2.A03.A00("MSYS_THREAD_LIST", "public_channel_invites");
                                            }
                                            if (!c200709fg.A0A) {
                                                c200709fg.A0A = true;
                                                ((C1TG) C273418w.A0D(c200709fg.A04)).A00(c200709fg.A07, 0, "public_channel_invites", null, null, 0, 20, 0, true, false, false, false, false, false, true, false).D4A(new C187208rO(c200709fg, 22));
                                            }
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CcC() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
                            try {
                                if (A00()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.publicchats.channelinvites.publicchannelinvitesitemsupplier.PublicChannelInvitesItemSupplierImplementation", "onUnsubscribe");
                                    try {
                                        try {
                                            PublicChannelInvitesItemSupplierImplementation publicChannelInvitesItemSupplierImplementation = this.A01;
                                            C200709fg c200709fg = (C200709fg) C273418w.A0D(publicChannelInvitesItemSupplierImplementation.A01);
                                            C69543Gg c69543Gg = publicChannelInvitesItemSupplierImplementation.A04;
                                            C24750yX.A0G(c69543Gg, 0);
                                            c200709fg.A09.remove(c69543Gg);
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Clw() {
                            C18N.A19();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "refreshOnUserRequest");
                            c1ye.A00();
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        public boolean[] DB7(C35641gK c35641gK2, C35641gK c35641gK3) {
                            C18N.A19();
                            C1YE c1ye = this.A0A;
                            C18N.A1E(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    this.A00 = A1N;
                                    i2 = A1N;
                                }
                                return new boolean[i2];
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
                    s1r = new InterfaceC89644Gd(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK) { // from class: X.1i5
                        public InboxAdsItemSupplierImplementation A01;
                        public SuggestedCommunityChatItemSupplierImplementation A02;
                        public FriendRequestInboxItemSupplierImplementation A03;
                        public PeopleYouMayKnowItemSupplierImplementation A04;
                        public InboxSubtabsItemSupplierImplementation A05;
                        public MSplitConversationStartersItemSupplierImplementation A06;
                        public ThreadListItemSupplierImplementation A07;
                        public FilteredItemSupplierImplementation A08;
                        public FilterSegmentedControlItemSupplierImplementation A09;
                        public com.facebook.messaging.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation A0A;
                        public ThreadListPresenceSupplier A0B;
                        public Object A0C;
                        public Object A0D;
                        public Object A0E;
                        public Object A0F;
                        public Object A0G;
                        public Object A0H;
                        public Object A0I;
                        public Object A0J;
                        public Object A0K;
                        public Object A0L;
                        public Object A0M;
                        public String[] A0N;
                        public final Context A0O;
                        public final FbUserSession A0P;
                        public final AbstractC90674Kz A0R;
                        public final C35611gH A0S;
                        public final C35641gK A0T;
                        public final C4H2 A0Q = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0U = C1YE.A01;

                        {
                            this.A0O = context;
                            this.A0P = fbUserSession;
                            this.A0R = abstractC90674Kz;
                            this.A0S = c35611gH;
                            this.A0T = c35641gK;
                        }

                        private int A00() {
                            int i = this.A00;
                            if (i == -1) {
                                i = A0B() ? 1 : 0;
                                if (A07()) {
                                    i++;
                                }
                                if (A03()) {
                                    i++;
                                }
                                if (A09()) {
                                    i++;
                                }
                                if (A0C()) {
                                    i++;
                                }
                                if (A04()) {
                                    i++;
                                }
                                if (A0A()) {
                                    i++;
                                }
                                if (A0D()) {
                                    i++;
                                }
                                if (A05()) {
                                    i++;
                                }
                                if (A06()) {
                                    i++;
                                }
                                if (A08()) {
                                    i++;
                                }
                                this.A00 = i;
                            }
                            return i;
                        }

                        public static MSplitConversationStartersItemSupplierImplementation A01(Context context2, FbUserSession fbUserSession2, C35611gH c35611gH2) {
                            C24750yX.A0J(c35611gH2, context2);
                            MSplitConversationStartersItemSupplierImplementation mSplitConversationStartersItemSupplierImplementation = new MSplitConversationStartersItemSupplierImplementation();
                            mSplitConversationStartersItemSupplierImplementation.A01 = fbUserSession2;
                            mSplitConversationStartersItemSupplierImplementation.A05 = c35611gH2;
                            mSplitConversationStartersItemSupplierImplementation.A00 = context2;
                            mSplitConversationStartersItemSupplierImplementation.A07 = C18N.A0c();
                            mSplitConversationStartersItemSupplierImplementation.A03 = C273518x.A00(16414);
                            mSplitConversationStartersItemSupplierImplementation.A04 = AbstractC29061Hl.A02(fbUserSession2, 99157);
                            mSplitConversationStartersItemSupplierImplementation.A02 = C273318u.A00(98605);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return mSplitConversationStartersItemSupplierImplementation;
                        }

                        public static FilterSegmentedControlItemSupplierImplementation A02(Context context2, FbUserSession fbUserSession2, C35611gH c35611gH2) {
                            C18P.A1J(context2, c35611gH2);
                            FilterSegmentedControlItemSupplierImplementation filterSegmentedControlItemSupplierImplementation = new FilterSegmentedControlItemSupplierImplementation();
                            filterSegmentedControlItemSupplierImplementation.A00 = context2;
                            filterSegmentedControlItemSupplierImplementation.A01 = fbUserSession2;
                            filterSegmentedControlItemSupplierImplementation.A05 = c35611gH2;
                            filterSegmentedControlItemSupplierImplementation.A03 = C18N.A0L();
                            filterSegmentedControlItemSupplierImplementation.A04 = C273318u.A00(82369);
                            filterSegmentedControlItemSupplierImplementation.A02 = C273318u.A00(68092);
                            filterSegmentedControlItemSupplierImplementation.A06 = AnonymousClass016.A01(new C188458uW(filterSegmentedControlItemSupplierImplementation, 42));
                            filterSegmentedControlItemSupplierImplementation.A07 = AnonymousClass016.A01(new C188458uW(filterSegmentedControlItemSupplierImplementation, 43));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return filterSegmentedControlItemSupplierImplementation;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A03() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            long j;
                            if (this.A0C == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.business.inboxads.inboxads.itemsupplier.InboxAdsItemSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0Q.BZU("com.facebook.messaging.business.inboxads.plugins.inboxads.InboxAdsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC36741iH.A00 != i || (bool = AbstractC36741iH.A01) == null) ? AbstractC36741iH.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C35641gK c35641gK2 = this.A0T;
                                            FbUserSession fbUserSession2 = this.A0P;
                                            C24750yX.A0G(c35641gK2, 0);
                                            C24750yX.A0G(fbUserSession2, 1);
                                            EnumC28201Db enumC28201DbA01 = c35641gK2.A01();
                                            if (!enumC28201DbA01.equals(EnumC28201Db.A02)) {
                                                if (enumC28201DbA01.equals(EnumC28201Db.A0C) || enumC28201DbA01.equals(EnumC28201Db.A0P)) {
                                                    C272118f.A01(163937);
                                                    if (C18N.A1X(C1CO.A03(), 72341555801168963L)) {
                                                    }
                                                    this.A0C = obj;
                                                    j = c1ye.A00;
                                                    if (Systrace.A0F(j)) {
                                                        C0CT.A00(j, -1763805368);
                                                    }
                                                }
                                                obj = C1Y5.A03;
                                                this.A0C = obj;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                }
                                            }
                                            this.A01 = new InboxAdsItemSupplierImplementation(this.A0O, fbUserSession2, this.A0S);
                                            obj = C1Y5.A02;
                                            this.A0C = obj;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        } else {
                                            obj = C1Y5.A03;
                                            this.A0C = obj;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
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

                        /* JADX WARN: Removed duplicated region for block: B:22:0x005c A[Catch: Exception -> 0x0075, all -> 0x007b, TryCatch #2 {Exception -> 0x0075, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x004d, B:23:0x005f, B:25:0x0067, B:26:0x0072, B:21:0x005b, B:22:0x005c, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:42:0x0013, outer: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A04() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            long j;
                            if (this.A0D == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.communitymessaging.suggestedcommunitychats.suggestedcommunitychatitemsupplier.SuggestedCommunityChatItemSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0Q.BZU("com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychats.CommunitymessagingSuggestedcommunitychatsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC37331jK.A00 != i || (bool = AbstractC37331jK.A01) == null) ? AbstractC37331jK.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            Context context2 = this.A0O;
                                            C35641gK c35641gK2 = this.A0T;
                                            FbUserSession fbUserSession2 = this.A0P;
                                            C24750yX.A0G(c35641gK2, 1);
                                            C24750yX.A0G(fbUserSession2, 2);
                                            if (c35641gK2.A00() == EnumC28011By.A0M && c35641gK2.A01() == EnumC28201Db.A07) {
                                                if (((C35701gQ) C272118f.A01(163937)).A04(fbUserSession2)) {
                                                    this.A02 = new SuggestedCommunityChatItemSupplierImplementation(context2, fbUserSession2, this.A0S, c35641gK2);
                                                    obj = C1Y5.A02;
                                                }
                                                this.A0D = obj;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                }
                                            } else {
                                                obj = C1Y5.A03;
                                                this.A0D = obj;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, -1763805368);
                                                }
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

                        /* JADX WARN: Removed duplicated region for block: B:26:0x0107 A[Catch: Exception -> 0x0130, all -> 0x0136, TryCatch #0 {Exception -> 0x0130, blocks: (B:5:0x0015, B:7:0x001d, B:15:0x0037, B:17:0x004d, B:19:0x0055, B:21:0x0072, B:24:0x00e1, B:29:0x010f, B:31:0x0120, B:27:0x0109, B:33:0x012f, B:26:0x0107, B:8:0x0022, B:10:0x0028, B:12:0x002c, B:13:0x0031), top: B:47:0x0015, outer: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:42:0x0143  */
                        /* JADX WARN: Removed duplicated region for block: B:49:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A05() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            long j;
                            if (this.A0E == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.friending.friendrequestinboxunit.itemsupplier.FriendRequestInboxItemSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0Q.BZU("com.facebook.messaging.friending.plugins.friendrequestinboxunit.FriendingFriendrequestinboxunitKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC37361jO.A00 != i || (bool = AbstractC37361jO.A01) == null) ? AbstractC37361jO.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A0P;
                                            C35641gK c35641gK2 = this.A0T;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            C24750yX.A0G(c35641gK2, 1);
                                            if (c35641gK2.A00() == EnumC28011By.A0M && c35641gK2.A01() == EnumC28201Db.A02) {
                                                C37371jP c37371jP = (C37371jP) AbstractC272018e.A05(82502);
                                                C272118f.A01(66942);
                                                if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342543643386732L)) {
                                                    int[] iArr = {0, (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624018620155411L), (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624018620220948L), (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624018620286485L), (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624018620352022L), (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624018620417559L)};
                                                    C28061Ce c28061Ce = C37371jP.A08;
                                                    C273418w c273418w = c37371jP.A01;
                                                    int iAtr = C273418w.A0B(c273418w).Atr(C37371jP.A04, 0);
                                                    if (iAtr <= 0 || (iAtr < 6 && ((InterfaceC17960lN) c37371jP.A00.A00.get()).now() - C273418w.A0B(c273418w).AxM(C37371jP.A02, 0L) >= iArr[iAtr] * 86400000)) {
                                                        C272118f.A01(66942);
                                                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342543644304238L)) {
                                                            this.A03 = new FriendRequestInboxItemSupplierImplementation(this.A0O, fbUserSession2, this.A0S);
                                                            obj = C1Y5.A02;
                                                        }
                                                        this.A0E = obj;
                                                        j = c1ye.A00;
                                                        if (Systrace.A0F(j)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                obj = C1Y5.A03;
                                                this.A0E = obj;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, -1763805368);
                                                }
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

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0095, all -> 0x009b, TryCatch #1 {Exception -> 0x0095, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0052, B:21:0x005a, B:23:0x0069, B:25:0x006f, B:27:0x0087, B:28:0x0092, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:42:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A06() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0F == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.friending.inboxunit.itemsupplier.PeopleYouMayKnowItemSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0Q.BZU("com.facebook.messaging.friending.plugins.inboxunit.InboxPeopleYouMayKnowSectionKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC37581jm.A00 != i || (bool = AbstractC37581jm.A01) == null) ? AbstractC37581jm.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A0P;
                                            Context context2 = this.A0O;
                                            C35641gK c35641gK2 = this.A0T;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            C24750yX.A0G(context2, 1);
                                            C24750yX.A0G(c35641gK2, 2);
                                            if (c35641gK2.A00() != EnumC28011By.A0M || c35641gK2.A01() != EnumC28201Db.A02 || ((C37611jp) AbstractC272018e.A05(82504)).A03() || (AbstractC31971Xk.A00(context2) && !C18N.A1X(C37601jo.A00((C37601jo) C272118f.A01(66943)), 36322985099480710L))) {
                                                obj = C1Y5.A03;
                                            } else {
                                                this.A04 = new PeopleYouMayKnowItemSupplierImplementation(context2, fbUserSession2, this.A0S);
                                                obj = C1Y5.A02;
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

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0062, all -> 0x0068, TryCatch #1 {Exception -> 0x0062, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x004e, B:20:0x005f, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A07() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0G == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.inboxsubtabs.subtabs.itemsupplier.InboxSubtabsItemSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0Q.BZU("com.facebook.messaging.inboxsubtabs.plugins.subtabs.InboxSubtabsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC36731iG.A00 != i || (bool = AbstractC36731iG.A01) == null) ? AbstractC36731iG.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A0P;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            if (((C35701gQ) C272118f.A01(163937)).A02(fbUserSession2)) {
                                                this.A05 = new InboxSubtabsItemSupplierImplementation(this.A0O, fbUserSession2, this.A0R, this.A0S, this.A0T);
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

                        /* JADX WARN: Removed duplicated region for block: B:22:0x005c A[Catch: Exception -> 0x0074, all -> 0x007a, TryCatch #2 {Exception -> 0x0074, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x004d, B:23:0x005f, B:25:0x0067, B:26:0x0071, B:21:0x005b, B:22:0x005c, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:42:0x0013, outer: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:35:0x0087  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A08() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            long j;
                            if (this.A0H == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.msplit.conversationstarters.itemsupplier.MSplitConversationStartersItemSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0Q.BZU("com.facebook.messaging.msplit.plugins.conversationstarters.MsplitConversationstartersKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC37641jt.A00 != i || (bool = AbstractC37641jt.A01) == null) ? AbstractC37641jt.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            Context context2 = this.A0O;
                                            C35641gK c35641gK2 = this.A0T;
                                            FbUserSession fbUserSession2 = this.A0P;
                                            C24750yX.A0G(c35641gK2, 1);
                                            C24750yX.A0G(fbUserSession2, 2);
                                            if (c35641gK2.A00() == EnumC28011By.A0M && c35641gK2.A01() == EnumC28201Db.A02) {
                                                if (((C37651ju) C272118f.A01(68039)).A01()) {
                                                    this.A06 = A01(context2, fbUserSession2, this.A0S);
                                                    obj = C1Y5.A02;
                                                }
                                                this.A0H = obj;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                }
                                            } else {
                                                obj = C1Y5.A03;
                                                this.A0H = obj;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, -1763805368);
                                                }
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0H = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0H != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0054, all -> 0x005a, TryCatch #1 {Exception -> 0x0054, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0043, B:20:0x0051, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A09() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0I == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.msys.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0Q.BZU("com.facebook.messaging.msys.threadlist.plugins.core.CoreKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC37021im.A00 != i || (bool = AbstractC37021im.A01) == null) ? AbstractC37021im.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C35641gK c35641gK2 = this.A0T;
                                            FbUserSession fbUserSession2 = this.A0P;
                                            if (ThreadListItemSupplierImplementation.A0E(fbUserSession2, c35641gK2)) {
                                                this.A07 = AbstractC68973Dv.A00(this.A0O, fbUserSession2, this.A0R, this.A0S, c35641gK2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0I = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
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

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0060, all -> 0x0066, TryCatch #0 {Exception -> 0x0060, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0052, B:20:0x005d, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0A() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0J == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.nativepagereply.filters.filtereditemsupplier.FilteredItemSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0Q.BZU("com.facebook.messaging.nativepagereply.plugins.filters.BusinessInboxFiltersKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC36681iA.A00 != i || (bool = AbstractC36681iA.A01) == null) ? AbstractC36681iA.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C35641gK c35641gK2 = this.A0T;
                                            Context context2 = this.A0O;
                                            FbUserSession fbUserSession2 = this.A0P;
                                            C24750yX.A0G(c35641gK2, 0);
                                            EnumC28201Db enumC28201DbA01 = c35641gK2.A01();
                                            C24750yX.A0C(enumC28201DbA01);
                                            if (C35331fn.A05.contains(enumC28201DbA01)) {
                                                this.A08 = new FilteredItemSupplierImplementation(context2, fbUserSession2, this.A0S, c35641gK2);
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
                                    } catch (Exception e) {
                                        this.A0J = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0J != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0054, all -> 0x005a, TryCatch #1 {Exception -> 0x0054, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0047, B:20:0x0051, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0B() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0K == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.nativepagereply.filters.filtersegmentedcontrolitemsupplier.FilterSegmentedControlItemSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0Q.BZU("com.facebook.messaging.nativepagereply.plugins.filters.BusinessInboxFiltersKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC36681iA.A00 != i || (bool = AbstractC36681iA.A01) == null) ? AbstractC36681iA.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A0P;
                                            Context context2 = this.A0O;
                                            if (C18P.A0S(fbUserSession2).A06(fbUserSession2)) {
                                                this.A09 = A02(context2, fbUserSession2, this.A0S);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0K = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0K = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0K != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[Catch: Exception -> 0x0053, all -> 0x0059, TryCatch #1 {Exception -> 0x0053, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0037, B:17:0x0041, B:18:0x0050, B:14:0x0034, B:8:0x0020, B:10:0x0028, B:11:0x002d), top: B:32:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0C() {
                            boolean zBooleanValue;
                            Object obj;
                            if (this.A0L == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0Q.BZU("com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            Boolean boolA00 = AbstractC37031io.A00(i);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC37031io.A01(c1ye, atomicInteger, i);
                                        }
                                        if (zBooleanValue) {
                                            C35641gK c35641gK2 = this.A0T;
                                            FbUserSession fbUserSession2 = this.A0P;
                                            if (AbstractC37041ip.A00(fbUserSession2, c35641gK2)) {
                                                this.A0A = new com.facebook.messaging.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation(this.A0O, fbUserSession2, this.A0R, this.A0S, c35641gK2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0L = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0L = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0L != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:20:0x0063 A[Catch: Exception -> 0x0068, all -> 0x006e, TryCatch #0 {Exception -> 0x0068, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x004f, B:19:0x0057, B:21:0x0065, B:20:0x0063, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:35:0x0013, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0D() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0M == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("presence.threadlist.supplier.ThreadListPresenceSupplier");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0Q.BZU("com.facebook.presence.plugins.threadlist.ThreadlistKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC37341jL.A00 != i || (bool = AbstractC37341jL.A01) == null) ? AbstractC37341jL.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C35641gK c35641gK2 = this.A0T;
                                            FbUserSession fbUserSession2 = this.A0P;
                                            C24750yX.A0G(c35641gK2, 0);
                                            C24750yX.A0G(fbUserSession2, 1);
                                            if (((C35701gQ) C272118f.A01(163937)).A06(fbUserSession2, c35641gK2) || c35641gK2.A01() == EnumC28201Db.A02) {
                                                this.A0B = new ThreadListPresenceSupplier(fbUserSession2, this.A0S);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0M = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0M = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0M != C1Y5.A03;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public ImmutableList Asn(String str2) {
                            long j;
                            ThreadsCollection threadsCollection;
                            String str3;
                            Integer num;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0U;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
                            ImmutableList immutableListA02 = null;
                            try {
                                try {
                                    try {
                                        if (str2.equals("FILTER_SEGMENTED_CONTROL") && A0B()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.filters.filtersegmentedcontrolitemsupplier.FilterSegmentedControlItemSupplierImplementation", "getInboxItems");
                                            immutableListA02 = this.A09.A00();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (str2.equals("INBOX_SUBTABS") && A07()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.inboxsubtabs.subtabs.itemsupplier.InboxSubtabsItemSupplierImplementation", "getInboxItems");
                                            immutableListA02 = this.A05.A00();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (str2.equals("MESSENGER_ADS") && A03()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.business.inboxads.inboxads.itemsupplier.InboxAdsItemSupplierImplementation", "getInboxItems");
                                            InboxAdsItemSupplierImplementation inboxAdsItemSupplierImplementation = this.A01;
                                            C02M.A05("InboxAdsItemSupplierImplementation.<get-inboxItems>", -2106818424);
                                            try {
                                                immutableListA02 = inboxAdsItemSupplierImplementation.A01;
                                                C02M.A00(-800664119);
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            } catch (Throwable th) {
                                                C02M.A00(-1775025524);
                                                throw th;
                                            }
                                        } else if (str2.equals("MSYS_THREAD_LIST") && A09()) {
                                            C18O.A18(c1ye, "getInboxItems", atomicInteger);
                                            immutableListA02 = this.A07.A0F();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (str2.equals("THREAD_LIST") && A0C()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation", "getInboxItems");
                                            immutableListA02 = this.A0A.A00(this.A0O);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (str2.equals("SUGGESTED_COMMUNITY_CHATS") && A04()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.suggestedcommunitychats.suggestedcommunitychatitemsupplier.SuggestedCommunityChatItemSupplierImplementation", "getInboxItems");
                                            immutableListA02 = this.A02.A00();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (str2.equals("FILTERED_THREAD_LIST") && A0A()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.filters.filtereditemsupplier.FilteredItemSupplierImplementation", "getInboxItems");
                                            FilteredItemSupplierImplementation filteredItemSupplierImplementation = this.A08;
                                            FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult = filteredItemSupplierImplementation.A01;
                                            if (fetchVirtualFolderThreadsResult == null || (threadsCollection = fetchVirtualFolderThreadsResult.A01()) == null) {
                                                Parcelable.Creator creator = ThreadsCollection.CREATOR;
                                                threadsCollection = new ThreadsCollection(C18N.A0c(), false);
                                            }
                                            C69833Hq c69833Hq = (C69833Hq) filteredItemSupplierImplementation.A0C.getValue();
                                            EnumC37081iu enumC37081iu = filteredItemSupplierImplementation.A03;
                                            EnumC28201Db enumC28201DbA01 = filteredItemSupplierImplementation.A0A.A01();
                                            C24750yX.A0C(enumC28201DbA01);
                                            C24750yX.A0G(enumC37081iu, 1);
                                            ImmutableList.Builder builder = ImmutableList.builder();
                                            ImmutableList immutableList = threadsCollection.A01;
                                            switch (enumC28201DbA01.ordinal()) {
                                                case 4:
                                                    str3 = "825464661781841";
                                                    num = C0RG.A06;
                                                    break;
                                                case 5:
                                                    str3 = "116301638004304";
                                                    num = C0RG.A08;
                                                    break;
                                                case 6:
                                                    str3 = "1054204602248395";
                                                    num = C0RG.A09;
                                                    break;
                                                case 7:
                                                    str3 = "3666707480320082";
                                                    num = C0RG.A0A;
                                                    break;
                                                case 8:
                                                    str3 = "1524870008034652";
                                                    num = C0RG.A04;
                                                    break;
                                                case 9:
                                                    str3 = "1894108778000539";
                                                    num = C0RG.A0B;
                                                    break;
                                                case 10:
                                                    str3 = "809313796923709";
                                                    num = C0RG.A05;
                                                    break;
                                                default:
                                                    throw new IllegalArgumentException();
                                            }
                                            StaticUnitConfig staticUnitConfig = new StaticUnitConfig(num, str3, AbstractC35771gZ.A00(str3), true);
                                            C4GG c4ggA0e = C18N.A0e(immutableList);
                                            while (c4ggA0e.hasNext()) {
                                                ThreadSummary threadSummary = (ThreadSummary) c4ggA0e.next();
                                                C37221j9 c37221j9 = c69833Hq.A02;
                                                C24750yX.A0F(threadSummary);
                                                builder.add((Object) c37221j9.A04(staticUnitConfig, threadSummary, C4BY.A00));
                                            }
                                            C477428f c477428fA00 = ((C477228d) C273418w.A0D(c69833Hq.A00)).A00(staticUnitConfig, enumC37081iu);
                                            if (c477428fA00 != null) {
                                                builder.add((Object) c477428fA00);
                                            }
                                            immutableListA02 = C1C4.A01(builder);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (str2.equals("PRESENCE") && A0D()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("presence.threadlist.supplier.ThreadListPresenceSupplier", "getInboxItems");
                                            immutableListA02 = ThreadListPresenceSupplier.A00();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (str2.equals("FRIEND_REQUESTS") && A05()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.friending.friendrequestinboxunit.itemsupplier.FriendRequestInboxItemSupplierImplementation", "getInboxItems");
                                            immutableListA02 = this.A03.A01();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (str2.equals("PEOPLE_YOU_MAY_KNOW") && A06()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.friending.inboxunit.itemsupplier.PeopleYouMayKnowItemSupplierImplementation", "getInboxItems");
                                            immutableListA02 = this.A04.A04();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (str2.equals(AbstractC76793hO.A00(51)) && A08()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.msplit.conversationstarters.itemsupplier.MSplitConversationStartersItemSupplierImplementation", "getInboxItems");
                                            MSplitConversationStartersItemSupplierImplementation mSplitConversationStartersItemSupplierImplementation = this.A06;
                                            if (mSplitConversationStartersItemSupplierImplementation.A07.isEmpty()) {
                                                immutableListA02 = ImmutableList.m410of();
                                            } else {
                                                ImmutableList.Builder builder2 = new ImmutableList.Builder();
                                                builder2.add((Object) new C48U() { // from class: X.33v
                                                    public static final StaticUnitConfig A00;

                                                    static {
                                                        C5om c5om = new C5om();
                                                        c5om.A03 = "917579046992503";
                                                        c5om.A00 = C0RG.A0R;
                                                        A00 = new StaticUnitConfig(c5om);
                                                    }

                                                    {
                                                        StaticUnitConfig staticUnitConfig2 = A00;
                                                    }

                                                    @Override // p000X.InterfaceC877646s
                                                    public C29L Auj() {
                                                        return C29L.A0r;
                                                    }

                                                    @Override // p000X.InterfaceC877646s
                                                    public String BO4() {
                                                        return "MSPLIT_CONVERSATION_STARTERS_HEADER";
                                                    }

                                                    @Override // p000X.InterfaceC877646s
                                                    public boolean Baq(InterfaceC877646s interfaceC877646s) {
                                                        C24750yX.A0G(interfaceC877646s, 0);
                                                        if (!(interfaceC877646s instanceof C674133v)) {
                                                            return false;
                                                        }
                                                        "MSPLIT_CONVERSATION_STARTERS_HEADER".equals("MSPLIT_CONVERSATION_STARTERS_HEADER");
                                                        return true;
                                                    }
                                                });
                                                immutableListA02 = C1C4.A02(builder2, mSplitConversationStartersItemSupplierImplementation.A07);
                                            }
                                            C24750yX.A0C(immutableListA02);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        }
                                        return immutableListA02;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th2) {
                                    C18P.A18(c1ye);
                                    throw th2;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public String[] B1f() {
                            String[] strArr = this.A0N;
                            if (strArr != null) {
                                return strArr;
                            }
                            String[] strArr2 = new String[A00()];
                            int i = 0;
                            if (A0B()) {
                                strArr2[0] = "FILTER_SEGMENTED_CONTROL";
                                i = 1;
                            }
                            if (A07()) {
                                strArr2[i] = "INBOX_SUBTABS";
                                i++;
                            }
                            if (A03()) {
                                strArr2[i] = "MESSENGER_ADS";
                                i++;
                            }
                            if (A09()) {
                                strArr2[i] = "MSYS_THREAD_LIST";
                                i++;
                            }
                            if (A0C()) {
                                strArr2[i] = "THREAD_LIST";
                                i++;
                            }
                            if (A04()) {
                                strArr2[i] = "SUGGESTED_COMMUNITY_CHATS";
                                i++;
                            }
                            if (A0A()) {
                                strArr2[i] = "FILTERED_THREAD_LIST";
                                i++;
                            }
                            if (A0D()) {
                                strArr2[i] = "PRESENCE";
                                i++;
                            }
                            if (A05()) {
                                strArr2[i] = "FRIEND_REQUESTS";
                                i++;
                            }
                            if (A06()) {
                                strArr2[i] = "PEOPLE_YOU_MAY_KNOW";
                                i++;
                            }
                            if (A08()) {
                                strArr2[i] = AbstractC76793hO.A00(51);
                            }
                            this.A0N = strArr2;
                            return strArr2;
                        }

                        /* JADX WARN: Finally extract failed */
                        /* JADX WARN: Removed duplicated region for block: B:107:0x02a5  */
                        /* JADX WARN: Removed duplicated region for block: B:133:0x0343 A[Catch: Exception -> 0x03a4, all -> 0x03a6, TryCatch #2 {Exception -> 0x03a4, blocks: (B:6:0x001d, B:13:0x004a, B:20:0x006b, B:27:0x008c, B:34:0x00b9, B:37:0x00c6, B:44:0x00eb, B:46:0x00f9, B:48:0x0101, B:50:0x0109, B:52:0x0118, B:54:0x0121, B:71:0x01af, B:73:0x01b7, B:55:0x012a, B:57:0x0132, B:59:0x013a, B:61:0x0142, B:63:0x0152, B:65:0x015a, B:67:0x0169, B:68:0x0197, B:70:0x019f, B:82:0x01e4, B:84:0x01f8, B:86:0x020a, B:89:0x0221, B:91:0x0236, B:92:0x023c, B:94:0x024d, B:95:0x0250, B:97:0x0265, B:102:0x027b, B:104:0x0290, B:108:0x02a7, B:110:0x02bc, B:113:0x02c6, B:115:0x02d6, B:117:0x02de, B:119:0x02e4, B:121:0x02ee, B:125:0x0308, B:127:0x030e, B:129:0x0323, B:131:0x0334, B:133:0x0343, B:135:0x034d, B:137:0x0355, B:139:0x035b, B:141:0x0364, B:143:0x0374, B:144:0x0382, B:145:0x0388, B:100:0x0274), top: B:163:0x001d, outer: #0 }] */
                        @Override // p000X.InterfaceC89644Gd
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void BCN(C478428q c478428q) {
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0U;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
                            try {
                                try {
                                    if (A07()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.inboxsubtabs.subtabs.itemsupplier.InboxSubtabsItemSupplierImplementation", "getSecondaryData");
                                        try {
                                            InboxSubtabsItemSupplierImplementation inboxSubtabsItemSupplierImplementation = this.A05;
                                            C24750yX.A0G(c478428q, 0);
                                            c478428q.A01(EnumC28201Db.class, inboxSubtabsItemSupplierImplementation.A04.A01());
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A09()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.msys.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation", "getSecondaryData");
                                        this.A07.A0M(c478428q);
                                        long j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    }
                                    if (A0C()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation", "getSecondaryData");
                                        this.A0A.A04(c478428q);
                                        long j3 = c1ye.A00;
                                        if (Systrace.A0F(j3)) {
                                            C0CT.A00(j3, 820237276);
                                        }
                                    }
                                    if (A04()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.suggestedcommunitychats.suggestedcommunitychatitemsupplier.SuggestedCommunityChatItemSupplierImplementation", "getSecondaryData");
                                        SuggestedCommunityChatItemSupplierImplementation suggestedCommunityChatItemSupplierImplementation = this.A02;
                                        C24750yX.A0G(c478428q, 0);
                                        c478428q.A01(EnumC28201Db.class, suggestedCommunityChatItemSupplierImplementation.A0H.A01());
                                        long j4 = c1ye.A00;
                                        if (Systrace.A0F(j4)) {
                                            C0CT.A00(j4, 820237276);
                                        }
                                    }
                                    if (A0A()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.nativepagereply.filters.filtereditemsupplier.FilteredItemSupplierImplementation", "getSecondaryData");
                                        FilteredItemSupplierImplementation filteredItemSupplierImplementation = this.A08;
                                        C24750yX.A0G(c478428q, 0);
                                        c478428q.A04(Boolean.valueOf(filteredItemSupplierImplementation.A04 == EnumC37081iu.A02), "force_synchronous_item_list_render_key");
                                        long j5 = c1ye.A00;
                                        if (Systrace.A0F(j5)) {
                                            C0CT.A00(j5, 820237276);
                                        }
                                    }
                                    if (A05()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.friending.friendrequestinboxunit.itemsupplier.FriendRequestInboxItemSupplierImplementation", "getSecondaryData");
                                        FriendRequestInboxItemSupplierImplementation friendRequestInboxItemSupplierImplementation = this.A03;
                                        C24750yX.A0G(c478428q, 0);
                                        if (!FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation).A01 && !FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation).A03 && ((FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation).A02 && C18N.A1X(C1CO.A03(), 72342543643190123L)) || (!FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation).A02 && C18N.A1X(C1CO.A03(), 72342543644238701L)))) {
                                            if (friendRequestInboxItemSupplierImplementation.A0D.compareAndSet(false, true)) {
                                                FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation).A04(friendRequestInboxItemSupplierImplementation.A01);
                                            }
                                        }
                                        if (!friendRequestInboxItemSupplierImplementation.A0G.get() && !FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation).A03) {
                                            AtomicBoolean atomicBoolean = friendRequestInboxItemSupplierImplementation.A0H;
                                            if (!atomicBoolean.get()) {
                                                C0M4 c0m4 = friendRequestInboxItemSupplierImplementation.A05.A00;
                                                if (!((C21D) c0m4.get()).A0A() && !FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation).A02 && C18N.A1X(C1CO.A03(), 72342543644238701L)) {
                                                    atomicBoolean.set(true);
                                                    ((C21D) c0m4.get()).A04(friendRequestInboxItemSupplierImplementation.A01, friendRequestInboxItemSupplierImplementation.A0B, AbstractC22351AkC.A00(114), C18N.A08(C37601jo.A00((C37601jo) C273418w.A0D(friendRequestInboxItemSupplierImplementation.A06)), 36604460076506301L) + 1);
                                                }
                                            }
                                        }
                                        if (!FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation).A03) {
                                            c478428q.A04(Boolean.valueOf(FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation).A02), "is_low_count_key");
                                        }
                                        long j6 = c1ye.A00;
                                        if (Systrace.A0F(j6)) {
                                            C0CT.A00(j6, 820237276);
                                        }
                                    }
                                    if (A06()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.friending.inboxunit.itemsupplier.PeopleYouMayKnowItemSupplierImplementation", "getSecondaryData");
                                        PeopleYouMayKnowItemSupplierImplementation peopleYouMayKnowItemSupplierImplementation = this.A04;
                                        C24750yX.A0G(c478428q, 0);
                                        C37091iv c37091iv = (C37091iv) c478428q.A00().A02(null, C37091iv.class);
                                        if (c37091iv != null) {
                                            ThreadsCollection threadsCollection = c37091iv.A02;
                                            int size = threadsCollection.A01.size();
                                            boolean z = threadsCollection.A02;
                                            if (PeopleYouMayKnowItemSupplierImplementation.A01(peopleYouMayKnowItemSupplierImplementation).A04 || !((MobileConfigUnsafeContext) C37601jo.A00(PeopleYouMayKnowItemSupplierImplementation.A00(peopleYouMayKnowItemSupplierImplementation))).Ac4(36322985102757530L)) {
                                                boolean zA03 = ((MobileConfigUnsafeContext) C37601jo.A00(PeopleYouMayKnowItemSupplierImplementation.A00(peopleYouMayKnowItemSupplierImplementation))).Ac4(36322985102757530L) ? PeopleYouMayKnowItemSupplierImplementation.A01(peopleYouMayKnowItemSupplierImplementation).A06 : PeopleYouMayKnowItemSupplierImplementation.A03(peopleYouMayKnowItemSupplierImplementation, size);
                                                c478428q.A04(Boolean.valueOf(zA03), "is_low_count_key");
                                                AtomicInteger atomicInteger2 = peopleYouMayKnowItemSupplierImplementation.A0G;
                                                if (atomicInteger2.get() != size) {
                                                    atomicInteger2.set(size);
                                                }
                                                AtomicBoolean atomicBoolean2 = peopleYouMayKnowItemSupplierImplementation.A0D;
                                                atomicBoolean2.set(z);
                                                if (!((MobileConfigUnsafeContext) C37601jo.A00(PeopleYouMayKnowItemSupplierImplementation.A00(peopleYouMayKnowItemSupplierImplementation))).Ac4(36322985102757530L)) {
                                                    boolean z2 = atomicBoolean2.get();
                                                    if (size > PeopleYouMayKnowItemSupplierImplementation.A00(peopleYouMayKnowItemSupplierImplementation).A01() || z2 || ((MobileConfigUnsafeContext) C37601jo.A00(PeopleYouMayKnowItemSupplierImplementation.A00(peopleYouMayKnowItemSupplierImplementation))).Ac4(36322985101971092L) || !C18N.A1X(C37601jo.A00(PeopleYouMayKnowItemSupplierImplementation.A00(peopleYouMayKnowItemSupplierImplementation)), 36322985102102165L)) {
                                                        if ((zA03 || !((MobileConfigUnsafeContext) C37601jo.A00(PeopleYouMayKnowItemSupplierImplementation.A00(peopleYouMayKnowItemSupplierImplementation))).Ac4(36322985101381265L) || !peopleYouMayKnowItemSupplierImplementation.A0E.get()) && !((C37611jp) peopleYouMayKnowItemSupplierImplementation.A06.A00.get()).A03() && !PeopleYouMayKnowItemSupplierImplementation.A01(peopleYouMayKnowItemSupplierImplementation).A07 && c37091iv.A03 == EnumC37101iw.A03 && ((!C24750yX.areEqual(c37091iv.A01, DataFetchDisposition.A0C) || size != ((int) ((MobileConfigUnsafeContext) C37601jo.A00(PeopleYouMayKnowItemSupplierImplementation.A00(peopleYouMayKnowItemSupplierImplementation))).AxI(36604460077948103L))) && (zA03 || PeopleYouMayKnowItemSupplierImplementation.A02(peopleYouMayKnowItemSupplierImplementation)))) {
                                                            if (!((MobileConfigUnsafeContext) C37601jo.A00(PeopleYouMayKnowItemSupplierImplementation.A00(peopleYouMayKnowItemSupplierImplementation))).Ac4(36322985098890884L)) {
                                                                C37601jo c37601joA00 = PeopleYouMayKnowItemSupplierImplementation.A00(peopleYouMayKnowItemSupplierImplementation);
                                                                c37601joA00.A00.A00.get();
                                                                if (C469524r.A00() && C18N.A1X(C37601jo.A00(c37601joA00), 36322985099939465L)) {
                                                                    if (!PeopleYouMayKnowItemSupplierImplementation.A01(peopleYouMayKnowItemSupplierImplementation).A0A()) {
                                                                        AtomicBoolean atomicBoolean3 = peopleYouMayKnowItemSupplierImplementation.A0F;
                                                                        if (!atomicBoolean3.get()) {
                                                                            atomicBoolean3.set(true);
                                                                            String strA00 = zA03 ? AbstractC22351AkC.A00(114) : "PYMK_MESSENGER_INBOX_ALL_COUNT";
                                                                            C21D c21dA01 = PeopleYouMayKnowItemSupplierImplementation.A01(peopleYouMayKnowItemSupplierImplementation);
                                                                            Context context2 = peopleYouMayKnowItemSupplierImplementation.A01;
                                                                            InterfaceC90164Io interfaceC90164IoA00 = C37601jo.A00(PeopleYouMayKnowItemSupplierImplementation.A00(peopleYouMayKnowItemSupplierImplementation));
                                                                            c21dA01.A04(context2, peopleYouMayKnowItemSupplierImplementation.A0A, strA00, !zA03 ? ((int) ((MobileConfigUnsafeContext) interfaceC90164IoA00).AxI(36604460076506301L)) + 1 : (int) ((MobileConfigUnsafeContext) interfaceC90164IoA00).AxI(36604460075916473L));
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        long j7 = c1ye.A00;
                                        if (Systrace.A0F(j7)) {
                                            C0CT.A00(j7, 820237276);
                                        }
                                    }
                                } catch (Throwable th) {
                                    long j8 = c1ye.A00;
                                    if (Systrace.A0F(j8)) {
                                        C0CT.A00(j8, 820237276);
                                    }
                                    throw th;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdk() {
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0U;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
                            try {
                                if (A09()) {
                                    C18O.A18(c1ye, "legacyOnFragmentInvisible", atomicInteger);
                                    try {
                                        try {
                                            this.A07.A0G();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdl() {
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0U;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
                            try {
                                try {
                                    if (A09()) {
                                        C18O.A18(c1ye, "legacyOnFragmentVisible", atomicInteger);
                                        try {
                                            this.A07.A0H();
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A06()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.friending.inboxunit.itemsupplier.PeopleYouMayKnowItemSupplierImplementation", "legacyOnFragmentVisible");
                                        PeopleYouMayKnowItemSupplierImplementation peopleYouMayKnowItemSupplierImplementation = this.A04;
                                        if (PeopleYouMayKnowItemSupplierImplementation.A01(peopleYouMayKnowItemSupplierImplementation).A08) {
                                            PeopleYouMayKnowItemSupplierImplementation.A01(peopleYouMayKnowItemSupplierImplementation).A08 = false;
                                            peopleYouMayKnowItemSupplierImplementation.A0B.A00("PEOPLE_YOU_MAY_KNOW", "Refresh back from see more");
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdm(String str2) {
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0U;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
                            try {
                                try {
                                    try {
                                        if (str2.equals("MSYS_THREAD_LIST") && A09()) {
                                            C18O.A18(c1ye, "legacyStartLoadMoreThreads", atomicInteger);
                                            this.A07.A0I();
                                        } else {
                                            if (!str2.equals("THREAD_LIST") || !A0C()) {
                                                if (str2.equals("FILTERED_THREAD_LIST") && A0A()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.nativepagereply.filters.filtereditemsupplier.FilteredItemSupplierImplementation", "legacyStartLoadMoreThreads");
                                                    FilteredItemSupplierImplementation.A00(this.A08, C0RG.A01);
                                                }
                                            }
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation", "legacyStartLoadMoreThreads");
                                            this.A0A.A01();
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:117:0x049e A[Catch: Exception -> 0x054e, all -> 0x0550, TryCatch #2 {Exception -> 0x054e, blocks: (B:6:0x001e, B:8:0x0044, B:13:0x0060, B:20:0x0081, B:35:0x010a, B:70:0x0263, B:71:0x0269, B:44:0x012f, B:49:0x0145, B:56:0x0166, B:58:0x016c, B:60:0x01b0, B:63:0x01c5, B:67:0x0205, B:68:0x025b, B:76:0x027b, B:81:0x029b, B:88:0x02bc, B:95:0x0345, B:97:0x0367, B:98:0x0398, B:100:0x03c1, B:101:0x03ef, B:102:0x03f5, B:103:0x040f, B:105:0x0442, B:107:0x0465, B:108:0x0475, B:111:0x0484, B:119:0x04b1, B:121:0x04c4, B:122:0x04ce, B:118:0x04a8, B:116:0x0494, B:117:0x049e, B:131:0x050b), top: B:145:0x001e, outer: #0 }] */
                        /* JADX WARN: Removed duplicated region for block: B:121:0x04c4 A[Catch: Exception -> 0x054e, all -> 0x0550, TryCatch #2 {Exception -> 0x054e, blocks: (B:6:0x001e, B:8:0x0044, B:13:0x0060, B:20:0x0081, B:35:0x010a, B:70:0x0263, B:71:0x0269, B:44:0x012f, B:49:0x0145, B:56:0x0166, B:58:0x016c, B:60:0x01b0, B:63:0x01c5, B:67:0x0205, B:68:0x025b, B:76:0x027b, B:81:0x029b, B:88:0x02bc, B:95:0x0345, B:97:0x0367, B:98:0x0398, B:100:0x03c1, B:101:0x03ef, B:102:0x03f5, B:103:0x040f, B:105:0x0442, B:107:0x0465, B:108:0x0475, B:111:0x0484, B:119:0x04b1, B:121:0x04c4, B:122:0x04ce, B:118:0x04a8, B:116:0x0494, B:117:0x049e, B:131:0x050b), top: B:145:0x001e, outer: #0 }] */
                        /* JADX WARN: Removed duplicated region for block: B:127:0x04f7 A[Catch: all -> 0x0559, TryCatch #3 {all -> 0x0559, blocks: (B:3:0x0010, B:5:0x0016, B:9:0x004f, B:136:0x0551, B:137:0x0554, B:10:0x0052, B:12:0x0058, B:14:0x0065, B:16:0x006d, B:17:0x0073, B:19:0x0079, B:38:0x0116, B:40:0x011e, B:41:0x0124, B:43:0x012a, B:45:0x0134, B:46:0x0137, B:48:0x013d, B:50:0x014a, B:52:0x0152, B:53:0x0158, B:55:0x015e, B:72:0x026a, B:73:0x026d, B:75:0x0273, B:77:0x028a, B:78:0x028d, B:80:0x0293, B:82:0x02a0, B:84:0x02a8, B:85:0x02ae, B:87:0x02b4, B:89:0x0329, B:91:0x0331, B:92:0x0337, B:94:0x033d, B:125:0x04ef, B:127:0x04f7, B:128:0x04fd, B:130:0x0503, B:132:0x054a, B:6:0x001e, B:8:0x0044, B:134:0x054f, B:13:0x0060, B:20:0x0081, B:35:0x010a, B:70:0x0263, B:71:0x0269, B:44:0x012f, B:49:0x0145, B:56:0x0166, B:58:0x016c, B:60:0x01b0, B:63:0x01c5, B:67:0x0205, B:68:0x025b, B:76:0x027b, B:81:0x029b, B:88:0x02bc, B:95:0x0345, B:97:0x0367, B:98:0x0398, B:100:0x03c1, B:101:0x03ef, B:102:0x03f5, B:103:0x040f, B:105:0x0442, B:107:0x0465, B:108:0x0475, B:111:0x0484, B:119:0x04b1, B:121:0x04c4, B:122:0x04ce, B:118:0x04a8, B:116:0x0494, B:117:0x049e, B:131:0x050b), top: B:146:0x0010, inners: #0 }] */
                        /* JADX WARN: Removed duplicated region for block: B:62:0x01c4  */
                        /* JADX WARN: Type inference failed for: r1v29, types: [X.34Q] */
                        @Override // p000X.InterfaceC89644Gd
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void CXX() {
                            C28061Ce c28061Ce;
                            InterfaceC90164Io interfaceC90164IoA00;
                            long j;
                            int iAxI;
                            C48c c48cA0J;
                            long j2;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0U;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
                            try {
                                try {
                                    if (A0B()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.nativepagereply.filters.filtersegmentedcontrolitemsupplier.FilterSegmentedControlItemSupplierImplementation", "onSubscribe");
                                        try {
                                            FilterSegmentedControlItemSupplierImplementation filterSegmentedControlItemSupplierImplementation = this.A09;
                                            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(filterSegmentedControlItemSupplierImplementation.A03);
                                            C28051Cd c28051Cd = C23A.A0S;
                                            C24750yX.A0D(c28051Cd);
                                            fbSharedPreferencesA0B.CmX((C4GU) filterSegmentedControlItemSupplierImplementation.A06.getValue(), c28051Cd);
                                            if (!((C4EB) C18N.A0q(filterSegmentedControlItemSupplierImplementation.A07)).BaV()) {
                                                ((C4EB) C18N.A0q(filterSegmentedControlItemSupplierImplementation.A07)).Cm1();
                                            }
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A07()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.inboxsubtabs.subtabs.itemsupplier.InboxSubtabsItemSupplierImplementation", "onSubscribe");
                                        this.A05.A01();
                                        long j3 = c1ye.A00;
                                        if (Systrace.A0F(j3)) {
                                            C0CT.A00(j3, 820237276);
                                        }
                                    }
                                    if (A03()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.business.inboxads.inboxads.itemsupplier.InboxAdsItemSupplierImplementation", "onSubscribe");
                                        InboxAdsItemSupplierImplementation inboxAdsItemSupplierImplementation = this.A01;
                                        C02M.A05("InboxAdsItemSupplierImplementation.onSubscribe", -91710842);
                                        try {
                                            C36851iT c36851iT = inboxAdsItemSupplierImplementation.A0B;
                                            C36981ii c36981ii = inboxAdsItemSupplierImplementation.A0A;
                                            c36851iT.A06 = c36981ii;
                                            C4EB c4eb = c36851iT.A02;
                                            if (c36981ii != null) {
                                                c4eb.Cm1();
                                            } else {
                                                c4eb.DGl();
                                            }
                                            C36901iY c36901iY = inboxAdsItemSupplierImplementation.A07;
                                            FbUserSession fbUserSession2 = inboxAdsItemSupplierImplementation.A03;
                                            C4EB c4ebA02 = c36901iY.A00;
                                            if (c4ebA02 == null) {
                                                C62222rs c62222rs = new C62222rs(c36901iY, 4);
                                                C62222rs c62222rs2 = new C62222rs(c36901iY, 3);
                                                C62222rs c62222rs3 = new C62222rs(c36901iY, 5);
                                                C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) c36901iY.A02.A00.get()));
                                                c1Dq.A05(c62222rs, "com.facebook.orca.ACTION_MESSENGER_ADS_SERVER_FETCH_REQUEST");
                                                c1Dq.A05(c62222rs2, "com.facebook.orca.ACTION_MESSENGER_ADS_CHANGED");
                                                c1Dq.A05(c62222rs3, "com.facebook.orca.ACTION_MESSENGER_ADS_HIDDEN");
                                                c4ebA02 = c1Dq.A02();
                                                c36901iY.A00 = c4ebA02;
                                            }
                                            if (c4ebA02 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            c4ebA02.Cm1();
                                            ((AnonymousClass280) AbstractC29061Hl.A06(fbUserSession2, 16752)).A03 = inboxAdsItemSupplierImplementation.A00;
                                            boolean z = false;
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310731572774178L) && !inboxAdsItemSupplierImplementation.A02) {
                                                z = true;
                                                inboxAdsItemSupplierImplementation.A02 = true;
                                            }
                                            InboxAdsItemSupplierImplementation.A01(inboxAdsItemSupplierImplementation, z);
                                            C02M.A00(-2092478269);
                                            long j4 = c1ye.A00;
                                            if (Systrace.A0F(j4)) {
                                                C0CT.A00(j4, 820237276);
                                            }
                                        } catch (Throwable th) {
                                            C02M.A00(52014358);
                                            throw th;
                                        }
                                    }
                                    if (A09()) {
                                        C18O.A18(c1ye, "onSubscribe", atomicInteger);
                                        this.A07.A0J();
                                        C18P.A18(c1ye);
                                    }
                                    if (A0C()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation", "onSubscribe");
                                        this.A0A.A02();
                                        long j5 = c1ye.A00;
                                        if (Systrace.A0F(j5)) {
                                            C0CT.A00(j5, 820237276);
                                        }
                                    }
                                    if (A04()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.suggestedcommunitychats.suggestedcommunitychatitemsupplier.SuggestedCommunityChatItemSupplierImplementation", "onSubscribe");
                                        SuggestedCommunityChatItemSupplierImplementation suggestedCommunityChatItemSupplierImplementation = this.A02;
                                        if (!suggestedCommunityChatItemSupplierImplementation.A0K) {
                                            throw AnonymousClass001.A0P("Valid folder config not found");
                                        }
                                        C273418w.A0G(suggestedCommunityChatItemSupplierImplementation.A0A);
                                        FbUserSession fbUserSession3 = suggestedCommunityChatItemSupplierImplementation.A04;
                                        int iA08 = C18N.A08(C1CO.A08(), 36601732772272019L);
                                        C0M4 c0m4 = suggestedCommunityChatItemSupplierImplementation.A0A.A00;
                                        int iA082 = C18N.A08(C1CO.A09(c0m4), 36601732772075410L);
                                        int iA083 = C18N.A08(C273418w.A09(suggestedCommunityChatItemSupplierImplementation.A0B), 36601732773648278L);
                                        if (!C18N.A1X(C1CO.A09(c0m4), 36320257795768460L)) {
                                            boolean z2 = C18N.A1V(C1DO.A0A, C273418w.A08(suggestedCommunityChatItemSupplierImplementation.A0E), 36318990783232819L);
                                            boolean zA1X = C18N.A1X(C1CO.A09(c0m4), 36320257796554899L);
                                            suggestedCommunityChatItemSupplierImplementation.A02 = true;
                                            C0M4 c0m42 = suggestedCommunityChatItemSupplierImplementation.A0F.A00;
                                            ((EE3) c0m42.get()).A00 = suggestedCommunityChatItemSupplierImplementation.A0J;
                                            ((C2RU) C273418w.A0D(suggestedCommunityChatItemSupplierImplementation.A09)).A0M("chats_you_should_join_list");
                                            ((EE3) c0m42.get()).A02(fbUserSession3, 1 - C0RG.A0N.intValue() != 0 ? 3 : 1, iA082, iA083, true, false, zA1X);
                                            final C52742Wq c52742Wq = (C52742Wq) C273418w.A0D(suggestedCommunityChatItemSupplierImplementation.A08);
                                            Integer numValueOf = Integer.valueOf(iA08);
                                            Boolean boolValueOf = Boolean.valueOf(z2);
                                            PrivacyContext privacyContextA00 = ((C48272Au) C273418w.A0D(suggestedCommunityChatItemSupplierImplementation.A0D)).A00("991633732198011");
                                            C72023Sn c72023Sn = new MailboxCallback() { // from class: X.3Sn
                                                @Override // com.facebook.msys.mca.MailboxCallback
                                                public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                                                }
                                            };
                                            final InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, 0);
                                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59041ThG(new AbstractC89134Dp(interfaceExecutorC879147rA0P) { // from class: X.34Q
                                                @Override // p000X.AbstractC89134Dp
                                                public C4AO A00() {
                                                    C52742Wq c52742Wq2 = c52742Wq;
                                                    L7B l7b = C52742Wq.A00;
                                                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742Wq2.mMailboxApiHandleMetaProvider.ARm(0);
                                                    MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                                                    if (!EDN.A00(interfaceExecutorC879147rARm, mailboxFutureImplA042, c52742Wq2, this, 8)) {
                                                        mailboxFutureImplA042.cancel(false);
                                                    }
                                                    return mailboxFutureImplA042;
                                                }
                                            }, c52742Wq, c72023Sn, mailboxFutureImplA04, privacyContextA00, boolValueOf, numValueOf), false);
                                            mailboxFutureImplA04.addResultCallback((ExecutorService) C273418w.A0D(suggestedCommunityChatItemSupplierImplementation.A0C), new C64182vV(suggestedCommunityChatItemSupplierImplementation, 2));
                                            C18P.A18(c1ye);
                                        }
                                    }
                                    if (A0A()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.nativepagereply.filters.filtereditemsupplier.FilteredItemSupplierImplementation", "onSubscribe");
                                        FilteredItemSupplierImplementation filteredItemSupplierImplementation = this.A08;
                                        filteredItemSupplierImplementation.A00 = 0;
                                        filteredItemSupplierImplementation.A02.A00();
                                        FilteredItemSupplierImplementation.A00(filteredItemSupplierImplementation, C0RG.A00);
                                    }
                                    if (A0D()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("presence.threadlist.supplier.ThreadListPresenceSupplier", "onSubscribe");
                                        this.A0B.A01();
                                        long j6 = c1ye.A00;
                                        if (Systrace.A0F(j6)) {
                                            C0CT.A00(j6, 820237276);
                                        }
                                    }
                                    if (A05()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.friending.friendrequestinboxunit.itemsupplier.FriendRequestInboxItemSupplierImplementation", "onSubscribe");
                                        final FriendRequestInboxItemSupplierImplementation friendRequestInboxItemSupplierImplementation = this.A03;
                                        C477828k c477828kA00 = FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation);
                                        InterfaceC76173ec interfaceC76173ec = friendRequestInboxItemSupplierImplementation.A09;
                                        C24750yX.A0G(interfaceC76173ec, 0);
                                        c477828kA00.A09.add(interfaceC76173ec);
                                        C477828k c477828kA002 = FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation);
                                        InterfaceC76173ec interfaceC76173ec2 = friendRequestInboxItemSupplierImplementation.A08;
                                        C24750yX.A0G(interfaceC76173ec2, 0);
                                        c477828kA002.A07.add(interfaceC76173ec2);
                                        C477828k c477828kA003 = FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation);
                                        InterfaceC30065E7c interfaceC30065E7c = friendRequestInboxItemSupplierImplementation.A07;
                                        C24750yX.A0G(interfaceC30065E7c, 0);
                                        c477828kA003.A08.add(interfaceC30065E7c);
                                        ((C21D) friendRequestInboxItemSupplierImplementation.A05.A00.get()).A08(friendRequestInboxItemSupplierImplementation.A0A);
                                        C1IT c1it = (C1IT) friendRequestInboxItemSupplierImplementation.A04.A00.get();
                                        C1I7 c1i7 = (C1I7) friendRequestInboxItemSupplierImplementation.A03.A00.get();
                                        c1i7.A01 = new Runnable() { // from class: X.2Ac
                                            public static final String __redex_internal_original_name = "FriendRequestInboxItemSupplierImplementation$onSubscribe$1";

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                FriendRequestInboxItemSupplierImplementation friendRequestInboxItemSupplierImplementation2 = friendRequestInboxItemSupplierImplementation;
                                                int iAxI2 = (int) ((MobileConfigUnsafeContext) ((InterfaceC90164Io) C273518x.A00(131091).A00.get())).AxI(36604460076113084L);
                                                if (FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation2).A03) {
                                                    return;
                                                }
                                                C477828k c477828kA004 = FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation2);
                                                c477828kA004.A03 = true;
                                                GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                                                graphQlQueryParamSet.A05("int", Integer.valueOf(iAxI2));
                                                C84783ws c84783ws = new C84783ws(C120535mA.class, null, "MsgrFriendingInboxQuery", null, "fbandroid", null, 273975556, 0, 3046526897L, 3046526897L, false, true);
                                                c84783ws.A00 = graphQlQueryParamSet;
                                                C1E6.A0E(new C63782um(c477828kA004, 1), C1O9.A02(c477828kA004.A05).A06(C84793wt.A00(c84783ws)), c477828kA004.A0B);
                                            }
                                        };
                                        c1i7.A03("InboxFriendRequestRender");
                                        c1i7.A02(ServerW3CShippingAddressConstants.DEFAULT);
                                        friendRequestInboxItemSupplierImplementation.A00 = c1it.A03(c1i7.A01(), "KeepExisting");
                                        long j7 = c1ye.A00;
                                        if (Systrace.A0F(j7)) {
                                            C0CT.A00(j7, 820237276);
                                        }
                                    }
                                    if (A06()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.friending.inboxunit.itemsupplier.PeopleYouMayKnowItemSupplierImplementation", "onSubscribe");
                                        final PeopleYouMayKnowItemSupplierImplementation peopleYouMayKnowItemSupplierImplementation = this.A04;
                                        PeopleYouMayKnowItemSupplierImplementation.A01(peopleYouMayKnowItemSupplierImplementation).A08(peopleYouMayKnowItemSupplierImplementation.A08);
                                        C21D c21dA01 = PeopleYouMayKnowItemSupplierImplementation.A01(peopleYouMayKnowItemSupplierImplementation);
                                        InterfaceC88664Bi interfaceC88664Bi = peopleYouMayKnowItemSupplierImplementation.A09;
                                        C24750yX.A0G(interfaceC88664Bi, 0);
                                        c21dA01.A0C.add(interfaceC88664Bi);
                                        if (!peopleYouMayKnowItemSupplierImplementation.A0C.get()) {
                                            C1IT c1it2 = (C1IT) peopleYouMayKnowItemSupplierImplementation.A05.A00.get();
                                            C1I7 c1i72 = (C1I7) peopleYouMayKnowItemSupplierImplementation.A04.A00.get();
                                            c1i72.A01 = new Runnable() { // from class: X.2Ad
                                                public static final String __redex_internal_original_name = "PeopleYouMayKnowItemSupplierImplementation$onSubscribe$1";

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    peopleYouMayKnowItemSupplierImplementation.A0C.set(true);
                                                }
                                            };
                                            c1i72.A03("InboxPymkRender");
                                            c1i72.A02(ServerW3CShippingAddressConstants.DEFAULT);
                                            peopleYouMayKnowItemSupplierImplementation.A00 = c1it2.A03(c1i72.A01(), "KeepExisting");
                                        }
                                        AtomicBoolean atomicBoolean = peopleYouMayKnowItemSupplierImplementation.A0E;
                                        C37611jp c37611jp = (C37611jp) peopleYouMayKnowItemSupplierImplementation.A06.A00.get();
                                        C37601jo c37601jo = (C37601jo) C272118f.A01(66943);
                                        boolean z3 = false;
                                        if (((MobileConfigUnsafeContext) C37601jo.A00(c37601jo)).Ac4(36322985100398220L)) {
                                            C28061Ce c28061Ce2 = C37611jp.A08;
                                            C48c c48cA0J2 = C18O.A0J(c37611jp);
                                            c48cA0J2.CkB(C37611jp.A02, 0L);
                                            c48cA0J2.commit();
                                            C48c c48cA0J3 = C18O.A0J(c37611jp);
                                            c48cA0J3.Ck8(C37611jp.A06, 0);
                                            c48cA0J3.commit();
                                            C48c c48cA0J4 = C18O.A0J(c37611jp);
                                            c48cA0J4.CkB(C37611jp.A05, 0L);
                                            c48cA0J4.commit();
                                            c48cA0J = C18O.A0J(c37611jp);
                                            c28061Ce = C37611jp.A09;
                                        } else {
                                            FbSharedPreferences fbSharedPreferencesA00 = C37611jp.A00(c37611jp);
                                            c28061Ce = C37611jp.A06;
                                            fbSharedPreferencesA00.Atr(c28061Ce, 0);
                                            FbSharedPreferences fbSharedPreferencesA002 = C37611jp.A00(c37611jp);
                                            C28061Ce c28061Ce3 = C37611jp.A02;
                                            fbSharedPreferencesA002.AxM(c28061Ce3, 0L);
                                            FbSharedPreferences fbSharedPreferencesA003 = C37611jp.A00(c37611jp);
                                            C28061Ce c28061Ce4 = C37611jp.A09;
                                            fbSharedPreferencesA003.Atr(c28061Ce4, 0);
                                            FbSharedPreferences fbSharedPreferencesA004 = C37611jp.A00(c37611jp);
                                            C28061Ce c28061Ce5 = C37611jp.A05;
                                            fbSharedPreferencesA004.AxM(c28061Ce5, 0L);
                                            if (C37611jp.A00(c37611jp).Atr(c28061Ce, 0) <= 0) {
                                                int iAtr = C37611jp.A00(c37611jp).Atr(c28061Ce4, 0);
                                                if (iAtr < 0) {
                                                    interfaceC90164IoA00 = C37601jo.A00(c37601jo);
                                                    j = 36604460078406860L;
                                                    iAxI = (int) ((MobileConfigUnsafeContext) interfaceC90164IoA00).AxI(j);
                                                    if (C37611jp.A00(c37611jp).Atr(c28061Ce4, 0) > 100) {
                                                        C48c c48cA0J5 = C18O.A0J(c37611jp);
                                                        c48cA0J5.Ck8(c28061Ce4, 17);
                                                        c48cA0J5.commit();
                                                    }
                                                    if (((InterfaceC17960lN) c37611jp.A00.A00.get()).now() - C37611jp.A00(c37611jp).AxM(c28061Ce5, 0L) < iAxI * 86400000) {
                                                    }
                                                    atomicBoolean.set(z3);
                                                    peopleYouMayKnowItemSupplierImplementation.A0H.set(((InterfaceC17960lN) peopleYouMayKnowItemSupplierImplementation.A03.A00.get()).now());
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                } else {
                                                    if (iAtr < 4) {
                                                        interfaceC90164IoA00 = C37601jo.A00(c37601jo);
                                                        j = 36604460078275786L;
                                                    } else if (iAtr < 7) {
                                                        interfaceC90164IoA00 = C37601jo.A00(c37601jo);
                                                        j = 36604460078341323L;
                                                    } else if (iAtr < 17) {
                                                        interfaceC90164IoA00 = C37601jo.A00(c37601jo);
                                                        j = 36604460078144712L;
                                                    }
                                                    iAxI = (int) ((MobileConfigUnsafeContext) interfaceC90164IoA00).AxI(j);
                                                    if (C37611jp.A00(c37611jp).Atr(c28061Ce4, 0) > 100) {
                                                    }
                                                    if (((InterfaceC17960lN) c37611jp.A00.A00.get()).now() - C37611jp.A00(c37611jp).AxM(c28061Ce5, 0L) < iAxI * 86400000) {
                                                    }
                                                    atomicBoolean.set(z3);
                                                    peopleYouMayKnowItemSupplierImplementation.A0H.set(((InterfaceC17960lN) peopleYouMayKnowItemSupplierImplementation.A03.A00.get()).now());
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                    }
                                                }
                                            } else if (C273418w.A00(c37611jp.A00) - C37611jp.A00(c37611jp).AxM(c28061Ce3, 0L) >= C18N.A08(C37601jo.A00(c37601jo), 36604460078210249L) * 86400000) {
                                                C48c c48cA0J6 = C18O.A0J(c37611jp);
                                                c48cA0J6.CkB(c28061Ce3, 0L);
                                                c48cA0J6.commit();
                                                c48cA0J = C18O.A0J(c37611jp);
                                            }
                                            z3 = true;
                                            atomicBoolean.set(z3);
                                            peopleYouMayKnowItemSupplierImplementation.A0H.set(((InterfaceC17960lN) peopleYouMayKnowItemSupplierImplementation.A03.A00.get()).now());
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                            }
                                        }
                                        c48cA0J.Ck8(c28061Ce, 0);
                                        c48cA0J.commit();
                                        atomicBoolean.set(z3);
                                        peopleYouMayKnowItemSupplierImplementation.A0H.set(((InterfaceC17960lN) peopleYouMayKnowItemSupplierImplementation.A03.A00.get()).now());
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                        }
                                    }
                                    if (A08()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.msplit.conversationstarters.itemsupplier.MSplitConversationStartersItemSupplierImplementation", "onSubscribe");
                                        MSplitConversationStartersItemSupplierImplementation mSplitConversationStartersItemSupplierImplementation = this.A06;
                                        final C34O c34o = new C34O((C4GJ) AbstractC29061Hl.A06(mSplitConversationStartersItemSupplierImplementation.A01, 16585));
                                        final InterfaceExecutorC879147r interfaceExecutorC879147rARm = c34o.mMailboxApiHandleMetaProvider.ARm(0);
                                        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                                        C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm, new C62942t2(4, mailboxFutureImplA042, c34o, new AbstractC89134Dp(interfaceExecutorC879147rARm) { // from class: X.34R
                                            @Override // p000X.AbstractC89134Dp
                                            public C4AO A00() {
                                                C34O c34o2 = c34o;
                                                MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                                                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c34o2.mMailboxApiHandleMetaProvider.ARm(0);
                                                MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                                                if (!EDN.A00(interfaceExecutorC879147rARm2, mailboxFutureImplA043, c34o2, this, 45)) {
                                                    mailboxFutureImplA043.cancel(false);
                                                }
                                                return mailboxFutureImplA043;
                                            }
                                        }), false);
                                        mSplitConversationStartersItemSupplierImplementation.A06 = (C4AO) mailboxFutureImplA042.addResultCallback((ExecutorService) C273418w.A0D(mSplitConversationStartersItemSupplierImplementation.A03), new C64182vV(mSplitConversationStartersItemSupplierImplementation, 4));
                                        C18P.A18(c1ye);
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:89:0x0289 A[Catch: Exception -> 0x02ed, all -> 0x02ef, TryCatch #1 {Exception -> 0x02ed, blocks: (B:6:0x001d, B:8:0x0043, B:13:0x005f, B:20:0x0080, B:27:0x00ba, B:29:0x00c2, B:30:0x00c8, B:37:0x00e0, B:42:0x00f6, B:49:0x0117, B:51:0x012a, B:52:0x012d, B:57:0x0140, B:62:0x015d, B:69:0x017e, B:71:0x01bf, B:72:0x01c3, B:79:0x01e1, B:81:0x01ff, B:82:0x0203, B:84:0x0221, B:86:0x0231, B:87:0x0249, B:88:0x0261, B:89:0x0289, B:91:0x0295, B:93:0x02a5, B:100:0x02e0, B:102:0x02e6), top: B:116:0x001d, outer: #3 }] */
                        /* JADX WARN: Removed duplicated region for block: B:96:0x02cc A[Catch: all -> 0x02f8, TryCatch #2 {all -> 0x02f8, blocks: (B:3:0x000f, B:5:0x0015, B:9:0x004e, B:107:0x02f0, B:108:0x02f3, B:10:0x0051, B:12:0x0057, B:14:0x0064, B:16:0x006c, B:17:0x0072, B:19:0x0078, B:31:0x00c9, B:33:0x00d1, B:34:0x00d7, B:36:0x00dd, B:38:0x00e5, B:39:0x00e8, B:41:0x00ee, B:43:0x00fb, B:45:0x0103, B:46:0x0109, B:48:0x010f, B:53:0x012f, B:54:0x0132, B:56:0x0138, B:58:0x014c, B:59:0x014f, B:61:0x0155, B:63:0x0162, B:65:0x016a, B:66:0x0170, B:68:0x0176, B:73:0x01c5, B:75:0x01cd, B:76:0x01d3, B:78:0x01d9, B:94:0x02c4, B:96:0x02cc, B:97:0x02d2, B:99:0x02d8, B:103:0x02e9, B:6:0x001d, B:8:0x0043, B:105:0x02ee, B:13:0x005f, B:20:0x0080, B:27:0x00ba, B:29:0x00c2, B:30:0x00c8, B:37:0x00e0, B:42:0x00f6, B:49:0x0117, B:51:0x012a, B:52:0x012d, B:57:0x0140, B:62:0x015d, B:69:0x017e, B:71:0x01bf, B:72:0x01c3, B:79:0x01e1, B:81:0x01ff, B:82:0x0203, B:84:0x0221, B:86:0x0231, B:87:0x0249, B:88:0x0261, B:89:0x0289, B:91:0x0295, B:93:0x02a5, B:100:0x02e0, B:102:0x02e6), top: B:117:0x000f, inners: #3 }] */
                        @Override // p000X.InterfaceC89644Gd
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void CcC() {
                            long j;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0U;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
                            try {
                                try {
                                    if (A0B()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.nativepagereply.filters.filtersegmentedcontrolitemsupplier.FilterSegmentedControlItemSupplierImplementation", "onUnsubscribe");
                                        try {
                                            FilterSegmentedControlItemSupplierImplementation filterSegmentedControlItemSupplierImplementation = this.A09;
                                            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(filterSegmentedControlItemSupplierImplementation.A03);
                                            C28051Cd c28051Cd = C23A.A0S;
                                            C24750yX.A0D(c28051Cd);
                                            fbSharedPreferencesA0B.DH1((C4GU) filterSegmentedControlItemSupplierImplementation.A06.getValue(), c28051Cd);
                                            if (((C4EB) C18N.A0q(filterSegmentedControlItemSupplierImplementation.A07)).BaV()) {
                                                ((C4EB) C18N.A0q(filterSegmentedControlItemSupplierImplementation.A07)).DGl();
                                            }
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A07()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.inboxsubtabs.subtabs.itemsupplier.InboxSubtabsItemSupplierImplementation", "onUnsubscribe");
                                        this.A05.A02();
                                        long j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    }
                                    if (A03()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.business.inboxads.inboxads.itemsupplier.InboxAdsItemSupplierImplementation", "onUnsubscribe");
                                        InboxAdsItemSupplierImplementation inboxAdsItemSupplierImplementation = this.A01;
                                        C02M.A05("InboxAdsItemSupplierImplementation.onUnsubscribe", -827049033);
                                        try {
                                            C4EB c4eb = inboxAdsItemSupplierImplementation.A07.A00;
                                            if (c4eb != null) {
                                                c4eb.DGl();
                                            }
                                            ((AnonymousClass280) AbstractC29061Hl.A06(inboxAdsItemSupplierImplementation.A03, 16752)).A03 = null;
                                            inboxAdsItemSupplierImplementation.A09.AEA();
                                            C36851iT c36851iT = inboxAdsItemSupplierImplementation.A0B;
                                            c36851iT.A06 = null;
                                            c36851iT.A02.DGl();
                                            C36941id c36941id = inboxAdsItemSupplierImplementation.A06;
                                            InterfaceC140006gt interfaceC140006gt = c36941id.A00;
                                            if (interfaceC140006gt != null) {
                                                interfaceC140006gt.Bdj("user_left_surface");
                                                c36941id.A00 = null;
                                            }
                                            C02M.A00(-1248086581);
                                            long j3 = c1ye.A00;
                                            if (Systrace.A0F(j3)) {
                                                C0CT.A00(j3, 820237276);
                                            }
                                        } catch (Throwable th) {
                                            C02M.A00(1322147411);
                                            throw th;
                                        }
                                    }
                                    if (A09()) {
                                        C18O.A18(c1ye, "onUnsubscribe", atomicInteger);
                                        this.A07.A0K();
                                        C18P.A18(c1ye);
                                    }
                                    if (A0C()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation", "onUnsubscribe");
                                        this.A0A.A03();
                                        long j4 = c1ye.A00;
                                        if (Systrace.A0F(j4)) {
                                            C0CT.A00(j4, 820237276);
                                        }
                                    }
                                    if (A04()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.suggestedcommunitychats.suggestedcommunitychatitemsupplier.SuggestedCommunityChatItemSupplierImplementation", "onUnsubscribe");
                                        SuggestedCommunityChatItemSupplierImplementation suggestedCommunityChatItemSupplierImplementation = this.A02;
                                        suggestedCommunityChatItemSupplierImplementation.A02 = false;
                                        ((EE3) C273418w.A0D(suggestedCommunityChatItemSupplierImplementation.A0F)).A00 = null;
                                        C34Q c34q = suggestedCommunityChatItemSupplierImplementation.A00;
                                        if (c34q != null) {
                                            c34q.DGk();
                                        }
                                        suggestedCommunityChatItemSupplierImplementation.A00 = null;
                                        C18P.A18(c1ye);
                                    }
                                    if (A0A()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.nativepagereply.filters.filtereditemsupplier.FilteredItemSupplierImplementation", "onUnsubscribe");
                                        FilteredItemSupplierImplementation filteredItemSupplierImplementation = this.A08;
                                        filteredItemSupplierImplementation.A02.A01();
                                        filteredItemSupplierImplementation.A0B.AEA();
                                    }
                                    if (A0D()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("presence.threadlist.supplier.ThreadListPresenceSupplier", "onUnsubscribe");
                                        this.A0B.A02();
                                        long j5 = c1ye.A00;
                                        if (Systrace.A0F(j5)) {
                                            C0CT.A00(j5, 820237276);
                                        }
                                    }
                                    if (A05()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.friending.friendrequestinboxunit.itemsupplier.FriendRequestInboxItemSupplierImplementation", "onUnsubscribe");
                                        FriendRequestInboxItemSupplierImplementation friendRequestInboxItemSupplierImplementation = this.A03;
                                        C477828k c477828kA00 = FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation);
                                        C07260Aa.A00(c477828kA00.A09).remove(friendRequestInboxItemSupplierImplementation.A09);
                                        C477828k c477828kA002 = FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation);
                                        InterfaceC76173ec interfaceC76173ec = friendRequestInboxItemSupplierImplementation.A08;
                                        C24750yX.A0G(interfaceC76173ec, 0);
                                        c477828kA002.A07.remove(interfaceC76173ec);
                                        C477828k c477828kA003 = FriendRequestInboxItemSupplierImplementation.A00(friendRequestInboxItemSupplierImplementation);
                                        InterfaceC30065E7c interfaceC30065E7c = friendRequestInboxItemSupplierImplementation.A07;
                                        C24750yX.A0G(interfaceC30065E7c, 0);
                                        c477828kA003.A08.remove(interfaceC30065E7c);
                                        ((C21D) friendRequestInboxItemSupplierImplementation.A05.A00.get()).A09(friendRequestInboxItemSupplierImplementation.A0A);
                                        ListenableFuture listenableFuture = friendRequestInboxItemSupplierImplementation.A00;
                                        if (listenableFuture != null) {
                                            listenableFuture.cancel(true);
                                        }
                                        friendRequestInboxItemSupplierImplementation.A00 = null;
                                        long j6 = c1ye.A00;
                                        if (Systrace.A0F(j6)) {
                                            C0CT.A00(j6, 820237276);
                                        }
                                    }
                                    if (A06()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.friending.inboxunit.itemsupplier.PeopleYouMayKnowItemSupplierImplementation", "onUnsubscribe");
                                        PeopleYouMayKnowItemSupplierImplementation peopleYouMayKnowItemSupplierImplementation = this.A04;
                                        PeopleYouMayKnowItemSupplierImplementation.A01(peopleYouMayKnowItemSupplierImplementation).A09(peopleYouMayKnowItemSupplierImplementation.A08);
                                        C21D c21dA01 = PeopleYouMayKnowItemSupplierImplementation.A01(peopleYouMayKnowItemSupplierImplementation);
                                        InterfaceC88664Bi interfaceC88664Bi = peopleYouMayKnowItemSupplierImplementation.A09;
                                        C24750yX.A0G(interfaceC88664Bi, 0);
                                        c21dA01.A0C.remove(interfaceC88664Bi);
                                        ListenableFuture listenableFuture2 = peopleYouMayKnowItemSupplierImplementation.A00;
                                        if (listenableFuture2 != null) {
                                            listenableFuture2.cancel(true);
                                        }
                                        peopleYouMayKnowItemSupplierImplementation.A00 = null;
                                        C37611jp c37611jp = (C37611jp) peopleYouMayKnowItemSupplierImplementation.A06.A00.get();
                                        AtomicLong atomicLong = peopleYouMayKnowItemSupplierImplementation.A0H;
                                        long j7 = atomicLong.get();
                                        FbSharedPreferences fbSharedPreferencesA00 = C37611jp.A00(c37611jp);
                                        C28061Ce c28061Ce = C37611jp.A06;
                                        if (fbSharedPreferencesA00.Atr(c28061Ce, 0) > 0) {
                                            long j8 = 0;
                                            if (C37611jp.A00(c37611jp).AxM(C37611jp.A02, 0L) > j7) {
                                                C48c c48cA0J = C18O.A0J(c37611jp);
                                                c48cA0J.CkB(C37611jp.A05, 0L);
                                                c48cA0J.commit();
                                                C48c c48cA0J2 = C18O.A0J(c37611jp);
                                                c48cA0J2.Ck8(C37611jp.A09, 0);
                                                c48cA0J2.commit();
                                            } else {
                                                if (C37611jp.A00(c37611jp).Atr(C37611jp.A08, 0) > 0) {
                                                    j8 = 0;
                                                    if (C37611jp.A00(c37611jp).AxM(C37611jp.A04, 0L) > j7) {
                                                        C18P.A13(c37611jp.A00.A00, C18O.A0J(c37611jp), C37611jp.A05);
                                                        C48c c48cA0J3 = C18O.A0J(c37611jp);
                                                        C28061Ce c28061Ce2 = C37611jp.A09;
                                                        C18O.A1H(c48cA0J3, c28061Ce2, C37611jp.A00(c37611jp).Atr(c28061Ce2, 0));
                                                    }
                                                }
                                                C37611jp.A00(c37611jp).Atr(c28061Ce, 0);
                                                C37611jp.A00(c37611jp).AxM(C37611jp.A02, 0L);
                                                C37611jp.A00(c37611jp).Atr(C37611jp.A09, 0);
                                                C37611jp.A00(c37611jp).AxM(C37611jp.A05, 0L);
                                                atomicLong.set(0L);
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            }
                                            C48c c48cA0J4 = C18O.A0J(c37611jp);
                                            c48cA0J4.CkB(C37611jp.A04, j8);
                                            c48cA0J4.commit();
                                            C48c c48cA0J5 = C18O.A0J(c37611jp);
                                            c48cA0J5.Ck8(C37611jp.A08, 0);
                                            c48cA0J5.commit();
                                            C37611jp.A00(c37611jp).Atr(c28061Ce, 0);
                                            C37611jp.A00(c37611jp).AxM(C37611jp.A02, 0L);
                                            C37611jp.A00(c37611jp).Atr(C37611jp.A09, 0);
                                            C37611jp.A00(c37611jp).AxM(C37611jp.A05, 0L);
                                            atomicLong.set(0L);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        }
                                    }
                                    if (A08()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.msplit.conversationstarters.itemsupplier.MSplitConversationStartersItemSupplierImplementation", "onUnsubscribe");
                                        C4AO c4ao = this.A06.A06;
                                        if (c4ao != null) {
                                            c4ao.removeAllResultCallbacks();
                                        }
                                        C18P.A18(c1ye);
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Clw() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0U;
                            String strA0u = C18N.A0u(c1ye);
                            try {
                                if (A03()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.business.inboxads.inboxads.itemsupplier.InboxAdsItemSupplierImplementation", strA0u);
                                    try {
                                        try {
                                            InboxAdsItemSupplierImplementation inboxAdsItemSupplierImplementation = this.A01;
                                            if (!C18N.A1X(C1CO.A08(), 36310731573495080L)) {
                                                InboxAdsItemSupplierImplementation.A01(inboxAdsItemSupplierImplementation, true);
                                            }
                                            C18P.A18(c1ye);
                                        } finally {
                                            C18P.A18(c1ye);
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                if (A09()) {
                                    C18O.A18(c1ye, strA0u, atomicIntegerA15);
                                    this.A07.A0L();
                                }
                                if (A0C()) {
                                    C18O.A15(c1ye, strA0u, atomicIntegerA15);
                                    com.facebook.messaging.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation threadListItemSupplierImplementation = this.A0A;
                                    C56552fx c56552fx = (C56552fx) threadListItemSupplierImplementation.A06.get();
                                    C56552fx.A00(((C96544ff) C273418w.A0D(c56552fx.A03)).A00(C5RC.REFRESH_CONNECTION), threadListItemSupplierImplementation.A05, c56552fx);
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public boolean[] DB7(C35641gK c35641gK2, C35641gK c35641gK3) {
                            C18N.A19();
                            C1YE c1ye = this.A0U;
                            C18N.A1E(c1ye);
                            try {
                                return new boolean[A00()];
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1029719587:
                if (str.equals("ThreadManagerInbox")) {
                    s1r = new InterfaceC89644Gd(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK) { // from class: X.3Ol
                        public ThreadListItemSupplierImplementation A01;
                        public Object A02;
                        public String[] A03;
                        public final Context A04;
                        public final FbUserSession A05;
                        public final AbstractC90674Kz A07;
                        public final C35611gH A08;
                        public final C35641gK A09;
                        public final C4H2 A06 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0A = C1YE.A01;

                        {
                            this.A04 = context;
                            this.A05 = fbUserSession;
                            this.A07 = abstractC90674Kz;
                            this.A08 = c35611gH;
                            this.A09 = c35641gK;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[Catch: Exception -> 0x0036, all -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0036, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x0022, B:10:0x0030, B:11:0x0033), top: B:23:0x0010, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A00() {
                            Object obj;
                            if (this.A02 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0A;
                                c1ye.A02("messaging.msys.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation");
                                try {
                                    try {
                                        if (C18Q.A0h(this.A06, c1ye, atomicIntegerA15)) {
                                            C35641gK c35641gK2 = this.A09;
                                            FbUserSession fbUserSession2 = this.A05;
                                            if (ThreadListItemSupplierImplementation.A0E(fbUserSession2, c35641gK2)) {
                                                this.A01 = AbstractC68973Dv.A00(this.A04, fbUserSession2, this.A07, this.A08, c35641gK2);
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

                        @Override // p000X.InterfaceC89644Gd
                        public ImmutableList Asn(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
                            try {
                                if (!C18N.A1Y(str2) || !A00()) {
                                    return null;
                                }
                                C18O.A18(c1ye, "getInboxItems", atomicIntegerA15);
                                try {
                                    try {
                                        return this.A01.A0F();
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

                        /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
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
                                    strArr[0] = "MSYS_THREAD_LIST";
                                }
                                this.A03 = strArr;
                            }
                            return strArr;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void BCN(C478428q c478428q) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "getSecondaryData", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0M(c478428q);
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdk() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "legacyOnFragmentInvisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0G();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdl() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "legacyOnFragmentVisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0H();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdm(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
                            try {
                                if (C18N.A1Y(str2) && A00()) {
                                    C18O.A18(c1ye, "legacyStartLoadMoreThreads", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0I();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CXX() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "onSubscribe", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0J();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CcC() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "onUnsubscribe", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0K();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Clw() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            String strA0u = C18N.A0u(c1ye);
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, strA0u, atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0L();
                                            C18P.A18(c1ye);
                                        } catch (Throwable th) {
                                            C18P.A18(c1ye);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        public boolean[] DB7(C35641gK c35641gK2, C35641gK c35641gK3) {
                            C18N.A19();
                            C1YE c1ye = this.A0A;
                            C18N.A1E(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    this.A00 = A1N;
                                    i2 = A1N;
                                }
                                return new boolean[i2];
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
                    s1r = new S1R(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK);
                    break;
                }
                throw C18P.A0h(str);
            case 1751035174:
                if (str.equals("ActiveNowTray")) {
                    s1r = new InterfaceC89644Gd(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK) { // from class: X.1gN
                        public FriendsInboxUnitItemSupplierImplementation A01;
                        public Object A02;
                        public String[] A03;
                        public final Context A04;
                        public final FbUserSession A05;
                        public final AbstractC90674Kz A07;
                        public final C35611gH A08;
                        public final C35641gK A09;
                        public final C4H2 A06 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0A = C1YE.A01;

                        {
                            this.A04 = context;
                            this.A05 = fbUserSession;
                            this.A07 = abstractC90674Kz;
                            this.A08 = c35611gH;
                            this.A09 = c35641gK;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0053, all -> 0x0059, TryCatch #1 {Exception -> 0x0053, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0043, B:20:0x0050, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A00() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A02 == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0A;
                                c1ye.A02("messaging.friendsinboxunit.inboxunit.itemsupplier.FriendsInboxUnitItemSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A06.BZU("com.facebook.messaging.friendsinboxunit.plugins.inboxunit.FriendsInboxUnitKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC35691gP.A00 != i || (bool = AbstractC35691gP.A01) == null) ? AbstractC35691gP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C35641gK c35641gK2 = this.A09;
                                            FbUserSession fbUserSession2 = this.A05;
                                            if (A01(fbUserSession2, c35641gK2)) {
                                                this.A01 = new FriendsInboxUnitItemSupplierImplementation(this.A04, fbUserSession2, this.A08);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A02 = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A02 = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A02 != C1Y5.A03;
                        }

                        public static final boolean A01(FbUserSession fbUserSession2, C35641gK c35641gK2) {
                            C24750yX.A0G(c35641gK2, 0);
                            C24750yX.A0G(fbUserSession2, 1);
                            EnumC28201Db enumC28201DbA01 = c35641gK2.A01();
                            C24750yX.A0C(enumC28201DbA01);
                            return ((C35701gQ) C272118f.A01(163937)).A06(fbUserSession2, c35641gK2) || enumC28201DbA01 == EnumC28201Db.A02;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public ImmutableList Asn(String str2) {
                            ImmutableList immutableListA0c;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
                            try {
                                if (!str2.equals("FRIENDS_INBOX_UNIT") || !A00()) {
                                    return null;
                                }
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.friendsinboxunit.inboxunit.itemsupplier.FriendsInboxUnitItemSupplierImplementation", "getInboxItems");
                                try {
                                    try {
                                        FriendsInboxUnitItemSupplierImplementation friendsInboxUnitItemSupplierImplementation = this.A01;
                                        C02M.A05("FriendsInboxUnitItemSupplierImplementation.<get-inboxItems>", -1321187121);
                                        try {
                                            C35721gT c35721gT = friendsInboxUnitItemSupplierImplementation.A03.A00.A00;
                                            atomicInteger.getAndIncrement();
                                            C1YE c1ye2 = c35721gT.A02;
                                            c1ye2.A05("messaging.tray.itemsupplierstrategy.TrayItemSupplierStrategyInterfaceSpec", "getItems");
                                            try {
                                                if (C35721gT.A00(c35721gT)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye2.A04("messaging.tray.strategy.itemsupplier.PlatformedTrayInboxUnitItemSupplierStrategyImpl", "getItems");
                                                    try {
                                                        try {
                                                            immutableListA0c = ImmutableList.m411of((Object) c35721gT.A00.A00);
                                                            C24750yX.A0C(immutableListA0c);
                                                            long j = c1ye2.A00;
                                                            if (Systrace.A0F(j)) {
                                                                C0CT.A00(j, 820237276);
                                                            }
                                                            c1ye2.A00();
                                                        } catch (Throwable th) {
                                                            C18P.A18(c1ye2);
                                                            throw th;
                                                        }
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                } else {
                                                    c1ye2.A00();
                                                    immutableListA0c = C18N.A0c();
                                                }
                                                C02M.A00(-471402756);
                                                long j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                                return immutableListA0c;
                                            } catch (Throwable th2) {
                                                c1ye2.A00();
                                                throw th2;
                                            }
                                        } catch (Throwable th3) {
                                            C02M.A00(-387616111);
                                            throw th3;
                                        }
                                    } catch (Exception e2) {
                                        throw e2;
                                    }
                                } catch (Throwable th4) {
                                    C18P.A18(c1ye);
                                    throw th4;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public String[] B1f() {
                            String[] strArr = this.A03;
                            if (strArr == null) {
                                int i = this.A00;
                                if (i == -1) {
                                    i = A00() ? 1 : 0;
                                    this.A00 = i;
                                }
                                strArr = new String[i];
                                if (A00()) {
                                    strArr[0] = "FRIENDS_INBOX_UNIT";
                                }
                                this.A03 = strArr;
                            }
                            return strArr;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void BCN(C478428q c478428q) {
                            C1Y5.A04.getAndIncrement();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
                            c1ye.A00();
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdk() {
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
                            try {
                                if (A00()) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.friendsinboxunit.inboxunit.itemsupplier.FriendsInboxUnitItemSupplierImplementation", "legacyOnFragmentInvisible");
                                    try {
                                        try {
                                            this.A01.A03.A00(false);
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdl() {
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
                            try {
                                if (A00()) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.friendsinboxunit.inboxunit.itemsupplier.FriendsInboxUnitItemSupplierImplementation", "legacyOnFragmentVisible");
                                    try {
                                        try {
                                            this.A01.A03.A00(true);
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdm(String str2) {
                            C1Y5.A04.getAndIncrement();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
                            c1ye.A00();
                        }

                        /* JADX WARN: Removed duplicated region for block: B:38:0x0172 A[Catch: all -> 0x0261, TRY_LEAVE, TryCatch #2 {all -> 0x0261, blocks: (B:25:0x00d9, B:26:0x00e3, B:28:0x00eb, B:29:0x00ec, B:31:0x012a, B:33:0x013a, B:35:0x013e, B:36:0x0152, B:38:0x0172, B:47:0x01a2, B:27:0x00e4), top: B:162:0x00d9, inners: #0 }] */
                        @Override // p000X.InterfaceC89644Gd
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void CXX() {
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
                            try {
                                if (A00()) {
                                    try {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.friendsinboxunit.inboxunit.itemsupplier.FriendsInboxUnitItemSupplierImplementation", "onSubscribe");
                                        try {
                                            FriendsInboxUnitItemSupplierImplementation friendsInboxUnitItemSupplierImplementation = this.A01;
                                            C02M.A05("FriendsInboxUnitItemSupplierImplementation.onSubscribe", -437427925);
                                            try {
                                                friendsInboxUnitItemSupplierImplementation.A01.Cm1();
                                                C35721gT c35721gT = friendsInboxUnitItemSupplierImplementation.A03.A00.A00;
                                                atomicInteger.getAndIncrement();
                                                C1YE c1ye2 = c35721gT.A02;
                                                c1ye2.A05("messaging.tray.itemsupplierstrategy.TrayItemSupplierStrategyInterfaceSpec", "onSubscribe");
                                                try {
                                                    if (C35721gT.A00(c35721gT)) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye2.A04("messaging.tray.strategy.itemsupplier.PlatformedTrayInboxUnitItemSupplierStrategyImpl", "onSubscribe");
                                                        try {
                                                            try {
                                                                PlatformedTrayInboxUnitItemSupplierStrategyImpl platformedTrayInboxUnitItemSupplierStrategyImpl = c35721gT.A00;
                                                                C35831gh c35831gh = (C35831gh) platformedTrayInboxUnitItemSupplierStrategyImpl.A04.A00.get();
                                                                FbUserSession fbUserSession2 = platformedTrayInboxUnitItemSupplierStrategyImpl.A02;
                                                                C36531hv c36531hv = (C36531hv) ((C36491hr) c35831gh.A03.A00.get()).A06.A00.get();
                                                                boolean z = c36531hv.A00;
                                                                C0M4 c0m4 = c36531hv.A01.A00;
                                                                if (z != ((C31991Xn) c0m4.get()).A03(fbUserSession2)) {
                                                                    c36531hv.A00 = ((C31991Xn) c0m4.get()).A03(fbUserSession2);
                                                                    c36531hv.A01(fbUserSession2);
                                                                }
                                                                C35911gp c35911gp = ((C35871gl) c35831gh.A02.A00.get()).A01;
                                                                if (c35911gp == null) {
                                                                    C24750yX.A0O("trayListItemLoaderInterface");
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                C35901go c35901go = c35911gp.A00.A00;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye3 = c35901go.A0K;
                                                                c1ye3.A05("messaging.tray.loader.TrayListItemLoaderInterfaceSpec", "start");
                                                                try {
                                                                    try {
                                                                        if (C35901go.A01(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.closeconnections.TrayCloseConnectionsLoaderImpl", "start");
                                                                            try {
                                                                                TrayCloseConnectionsLoaderImpl trayCloseConnectionsLoaderImpl = c35901go.A02;
                                                                                if (!trayCloseConnectionsLoaderImpl.A05.get()) {
                                                                                    C35961gv c35961gv = trayCloseConnectionsLoaderImpl.A04;
                                                                                    C02M.A05("CloseConnectionsLoader.start", -594458080);
                                                                                    try {
                                                                                        C31941Xh c31941Xh = (C31941Xh) c35961gv.A0B.A00.get();
                                                                                        synchronized (c31941Xh) {
                                                                                            C31941Xh.A01(c31941Xh, "close_connection_load_start", "close_connection_contact_load_start");
                                                                                        }
                                                                                        C1ON.A00().Cjl(new CloseConnectionContactLoadStart());
                                                                                        AnonymousClass266 anonymousClass266 = (AnonymousClass266) c35961gv.A0D.A00.get();
                                                                                        FbUserSession fbUserSession3 = c35961gv.A04;
                                                                                        anonymousClass266.A01(fbUserSession3, c35961gv.A0G);
                                                                                        C273418w c273418wA00 = AbstractC29061Hl.A00(c35961gv.A03, fbUserSession3, 67950);
                                                                                        c35961gv.A07.A00.get();
                                                                                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340009619951490L)) {
                                                                                            C0M4 c0m42 = c273418wA00.A00;
                                                                                            if (((C57072h1) c0m42.get()).A01.isEmpty()) {
                                                                                                ((C57072h1) c0m42.get()).A00 = new C69633Gr(c35961gv);
                                                                                                if (C18N.A1X(C31991Xn.A00(c35961gv.A09.A00), 72340009616215924L)) {
                                                                                                    C35961gv.A02(c35961gv);
                                                                                                }
                                                                                            } else {
                                                                                                C1h0 c1h0 = c35961gv.A01;
                                                                                                if (c1h0 != null) {
                                                                                                    c1h0.A00(C35961gv.A00(c35961gv, C35961gv.A01(((C57072h1) c0m42.get()).A01)));
                                                                                                }
                                                                                            }
                                                                                            C02M.A00(-1716832586);
                                                                                            C1RX c1rx = (C1RX) trayCloseConnectionsLoaderImpl.A02.A00.get();
                                                                                            if (c1rx.A07) {
                                                                                                User user = (User) C273418w.A0D(c1rx.A0D);
                                                                                                if (user != null) {
                                                                                                    c1rx.A0P("logged_in_user_friends_count", user.A0H);
                                                                                                }
                                                                                                c1rx.A0I("inbox_tray/close_connections/start");
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th) {
                                                                                        C02M.A00(1870113095);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                                long j = c1ye3.A00;
                                                                                if (Systrace.A0F(j)) {
                                                                                    C0CT.A00(j, 820237276);
                                                                                }
                                                                            } catch (Exception e) {
                                                                                throw e;
                                                                            }
                                                                        }
                                                                        if (C35901go.A06(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.presence.TrayPresenceLoaderImpl", "start");
                                                                            c35901go.A07.A04.A05.A04(true);
                                                                            long j2 = c1ye3.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                        }
                                                                        if (C35901go.A05(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.notes.TrayNotesLoaderImpl", "start");
                                                                            TrayNotesLoaderImpl trayNotesLoaderImpl = c35901go.A06;
                                                                            final C36221hO c36221hO = (C36221hO) trayNotesLoaderImpl.A04.A00.get();
                                                                            final FbUserSession fbUserSession4 = trayNotesLoaderImpl.A02;
                                                                            final C3HV c3hv = trayNotesLoaderImpl.A00;
                                                                            if (c3hv == null) {
                                                                                C24750yX.A0O("notesCallback");
                                                                                throw C0RU.createAndThrow();
                                                                            }
                                                                            c36221hO.A00 = new HOJ() { // from class: X.3T4
                                                                                @Override // p000X.HOJ
                                                                                public final void CHq(List list) {
                                                                                    C36221hO c36221hO2 = c36221hO;
                                                                                    FbUserSession fbUserSession5 = fbUserSession4;
                                                                                    C3HV c3hv2 = c3hv;
                                                                                    if (list != null) {
                                                                                        C36221hO.A01(fbUserSession5, c3hv2, c36221hO2, list);
                                                                                    } else {
                                                                                        C36221hO.A00(fbUserSession5, c3hv2, c36221hO2);
                                                                                    }
                                                                                }
                                                                            };
                                                                            C31941Xh c31941Xh2 = (C31941Xh) C1C7.A01(null, null, fbUserSession4, 67406);
                                                                            synchronized (c31941Xh2) {
                                                                                try {
                                                                                    C31941Xh.A01(c31941Xh2, "rich_status_load_start", "load_status_start");
                                                                                } catch (Throwable th2) {
                                                                                    throw th2;
                                                                                }
                                                                            }
                                                                            C1ON.A00().Cjl(new NoteLoadStart());
                                                                            EB7 eb7 = (EB7) C1C7.A01(null, null, fbUserSession4, 65623);
                                                                            C273418w.A0G(c36221hO.A06);
                                                                            if (C18N.A1X(C1CO.A03(), 72340576556226092L)) {
                                                                                ((ExecutorService) C273418w.A0D(c36221hO.A03)).execute(new Runnable() { // from class: X.3YU
                                                                                    public static final String __redex_internal_original_name = "NotesLoader$start$2";

                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        C36221hO c36221hO2 = c36221hO;
                                                                                        FbUserSession fbUserSession5 = fbUserSession4;
                                                                                        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession5, 100763);
                                                                                        C1I7 c1i7A0M = C18P.A0M();
                                                                                        HDL hdl = new HDL(fbUserSession5, c273418wA02);
                                                                                        C1IT c1it = (C1IT) C273418w.A0D(c36221hO2.A05);
                                                                                        c1i7A0M.A01 = hdl;
                                                                                        c1it.A03(C1I7.A00(c1i7A0M, "NoteDeletionSubscription"), "None");
                                                                                    }
                                                                                });
                                                                            }
                                                                            HOJ hoj = c36221hO.A00;
                                                                            if (hoj != null) {
                                                                                eb7.CmL(hoj);
                                                                            }
                                                                            C36221hO.A00(fbUserSession4, c3hv, c36221hO);
                                                                            long j3 = c1ye3.A00;
                                                                            if (Systrace.A0F(j3)) {
                                                                                C0CT.A00(j3, 820237276);
                                                                            }
                                                                        }
                                                                        if (C35901go.A04(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.noteprompts.TrayNotePromptsLoaderImpl", "start");
                                                                            TrayNotePromptsLoaderImpl trayNotePromptsLoaderImpl = c35901go.A05;
                                                                            NotePromptsLoader notePromptsLoader = (NotePromptsLoader) C273418w.A0D(trayNotePromptsLoaderImpl.A02);
                                                                            Context context2 = trayNotePromptsLoaderImpl.A01;
                                                                            C1I7 c1i7 = (C1I7) C273418w.A0D(C273318u.A00(67032));
                                                                            c1i7.A01 = new HDK(context2, notePromptsLoader);
                                                                            notePromptsLoader.A08 = ((C1IT) C273418w.A0D(notePromptsLoader.A03)).A03(C1I7.A00(c1i7, "NotePromptsInboxTrayLoader"), "ReplaceExisting");
                                                                        }
                                                                        if (C35901go.A03(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.montage.TrayMontageLoaderImpl", "start");
                                                                            TrayMontageLoaderImpl trayMontageLoaderImpl = c35901go.A04;
                                                                            trayMontageLoaderImpl.A05.A00.get();
                                                                            C476327u c476327u = new C476327u(trayMontageLoaderImpl.A01, EnumC476227t.A04, false, true);
                                                                            C36301hX c36301hX = trayMontageLoaderImpl.A07;
                                                                            ((C476427v) c36301hX.A01.A00.get()).A01(c36301hX);
                                                                            ((AnonymousClass266) c36301hX.A03.A00.get()).A01(c36301hX.A00, new C63562uH(c36301hX, 2));
                                                                            ((C4KW) trayMontageLoaderImpl.A03.A00.get()).DCN(c476327u);
                                                                            long j4 = c1ye3.A00;
                                                                            if (Systrace.A0F(j4)) {
                                                                                C0CT.A00(j4, 820237276);
                                                                            }
                                                                        }
                                                                        if (C35901go.A02(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.memories.TrayMemoriesLoaderImpl", "start");
                                                                            TrayMemoriesLoaderImpl trayMemoriesLoaderImpl = c35901go.A03;
                                                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322525539159089L)) {
                                                                                final C36381hg c36381hg = trayMemoriesLoaderImpl.A04;
                                                                                C1I7 c1i72 = (C1I7) C273418w.A0D(C273318u.A00(67032));
                                                                                c1i72.A01 = new Runnable() { // from class: X.27z
                                                                                    public static final String __redex_internal_original_name = "MsysMemoriesListLoader$startWithCriticalPathAware$criticalPathTask$1";

                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() throws NumberFormatException {
                                                                                        C36381hg c36381hg2 = c36381hg;
                                                                                        FbUserSession fbUserSession5 = c36381hg2.A04;
                                                                                        final C119675ka c119675ka = (C119675ka) AbstractC29061Hl.A04(c36381hg2.A03, fbUserSession5, 82000);
                                                                                        long j5 = Long.parseLong(((FbUserSessionImpl) fbUserSession5).A02);
                                                                                        final InterfaceExecutorC879147r interfaceExecutorC879147rARm = c119675ka.mMailboxApiHandleMetaProvider.ARm(0);
                                                                                        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                                                                                        if (!interfaceExecutorC879147rARm.CtE(new EG6(4, j5, c119675ka, new AbstractC89134Dp(interfaceExecutorC879147rARm) { // from class: X.5kb
                                                                                            @Override // p000X.AbstractC89134Dp
                                                                                            public C4AO A00() {
                                                                                                C119675ka c119675ka2 = c119675ka;
                                                                                                MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                                                                                                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c119675ka2.mMailboxApiHandleMetaProvider.ARm(0);
                                                                                                MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
                                                                                                if (!interfaceExecutorC879147rARm2.CtE(new EGD(0, c119675ka2, mailboxFutureImpl2, this))) {
                                                                                                    mailboxFutureImpl2.cancel(false);
                                                                                                }
                                                                                                return mailboxFutureImpl2;
                                                                                            }
                                                                                        }, mailboxFutureImpl))) {
                                                                                            mailboxFutureImpl.cancel(false);
                                                                                        }
                                                                                        mailboxFutureImpl.addResultCallback(new C64182vV(c36381hg2, 3));
                                                                                    }
                                                                                };
                                                                                c36381hg.A02 = ((C1IT) C273418w.A0D(c36381hg.A05)).A03(C1I7.A00(c1i72, "ANTrayMemoriesLoader"), "ReplaceExisting");
                                                                            }
                                                                            if (C18N.A1X(C1CO.A08(), 36322525540142132L)) {
                                                                                C36401hi c36401hi = trayMemoriesLoaderImpl.A03;
                                                                                C1I7 c1i73 = (C1I7) C273418w.A0D(C273318u.A00(67032));
                                                                                c1i73.A01 = new RunnableC28606Ddh(c36401hi);
                                                                                c36401hi.A02 = ((C1IT) C273418w.A0D(c36401hi.A04)).A03(C1I7.A00(c1i73, "ANTrayMemoriesConsentStatusLoader"), "ReplaceExisting");
                                                                            }
                                                                            long j5 = c1ye3.A00;
                                                                            if (Systrace.A0F(j5)) {
                                                                                C0CT.A00(j5, 820237276);
                                                                            }
                                                                        }
                                                                        if (C35901go.A07(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.unreadreels.TrayUnreadReelsLoaderImpl", "start");
                                                                            final MsysUnreadReelsLoader msysUnreadReelsLoader = c35901go.A08.A02;
                                                                            C1I7 c1i74 = (C1I7) C273318u.A00(67032).A00.get();
                                                                            c1i74.A01 = new Runnable() { // from class: X.3lh
                                                                                public static final String __redex_internal_original_name = "MsysUnreadReelsLoader$startWithCriticalPathAware$criticalPathTask$1";

                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    MsysUnreadReelsLoader msysUnreadReelsLoader2 = msysUnreadReelsLoader;
                                                                                    msysUnreadReelsLoader2.A06.set(AbstractC42681u7.A02(null, null, new C22411AlB(msysUnreadReelsLoader2, null, 17), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3));
                                                                                }
                                                                            };
                                                                            c1i74.A03("ANTrayUnreadReelsLoader");
                                                                            c1i74.A02("DefaultIdle");
                                                                            msysUnreadReelsLoader.A07.getAndSet(((C1IT) msysUnreadReelsLoader.A03.A00.get()).A03(c1i74.A01(), "KeepExisting"));
                                                                            long j6 = c1ye3.A00;
                                                                            if (Systrace.A0F(j6)) {
                                                                                C0CT.A00(j6, 820237276);
                                                                            }
                                                                        }
                                                                        if (C35901go.A00(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.ainotes.TrayAiNotesLoaderImpl", "start");
                                                                            AiNotesLoader aiNotesLoader = (AiNotesLoader) C273418w.A0D(c35901go.A01.A02);
                                                                            AbstractC42681u7.A02(null, new AiNotesLoader$start$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new C22689App(aiNotesLoader, null, 12), AbstractC43031uk.A06(C0RG.A00), 2);
                                                                            C18P.A18(c1ye3);
                                                                        }
                                                                        c1ye3.A00();
                                                                        long j7 = c1ye2.A00;
                                                                        if (Systrace.A0F(j7)) {
                                                                            C0CT.A00(j7, 820237276);
                                                                        }
                                                                    } finally {
                                                                        C18P.A18(c1ye3);
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    c1ye3.A00();
                                                                    throw th3;
                                                                }
                                                            } catch (Exception e2) {
                                                                throw e2;
                                                            }
                                                        } catch (Throwable th4) {
                                                            C18P.A18(c1ye2);
                                                            throw th4;
                                                        }
                                                    }
                                                    C02M.A00(466014673);
                                                    long j8 = c1ye.A00;
                                                    if (Systrace.A0F(j8)) {
                                                        C0CT.A00(j8, 820237276);
                                                    }
                                                } finally {
                                                    c1ye2.A00();
                                                }
                                            } catch (Throwable th5) {
                                                C02M.A00(-662833270);
                                                throw th5;
                                            }
                                        } catch (Exception e3) {
                                            throw e3;
                                        }
                                    } catch (Throwable th6) {
                                        C18P.A18(c1ye);
                                        throw th6;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CcC() {
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
                            try {
                                if (A00()) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.friendsinboxunit.inboxunit.itemsupplier.FriendsInboxUnitItemSupplierImplementation", "onUnsubscribe");
                                    try {
                                        try {
                                            FriendsInboxUnitItemSupplierImplementation friendsInboxUnitItemSupplierImplementation = this.A01;
                                            C02M.A05("FriendsInboxUnitItemSupplierImplementation.onUnsubscribe", 63707947);
                                            try {
                                                friendsInboxUnitItemSupplierImplementation.A01.DGl();
                                                C35721gT c35721gT = friendsInboxUnitItemSupplierImplementation.A03.A00.A00;
                                                atomicInteger.getAndIncrement();
                                                C1YE c1ye2 = c35721gT.A02;
                                                c1ye2.A05("messaging.tray.itemsupplierstrategy.TrayItemSupplierStrategyInterfaceSpec", "onUnsubscribe");
                                                try {
                                                    if (C35721gT.A00(c35721gT)) {
                                                        try {
                                                            atomicInteger.getAndIncrement();
                                                            c1ye2.A04("messaging.tray.strategy.itemsupplier.PlatformedTrayInboxUnitItemSupplierStrategyImpl", "onUnsubscribe");
                                                            try {
                                                                C35911gp c35911gp = ((C35871gl) ((C35831gh) c35721gT.A00.A04.A00.get()).A02.A00.get()).A01;
                                                                if (c35911gp == null) {
                                                                    C24750yX.A0O("trayListItemLoaderInterface");
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                C35901go c35901go = c35911gp.A00.A00;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye3 = c35901go.A0K;
                                                                c1ye3.A05("messaging.tray.loader.TrayListItemLoaderInterfaceSpec", "stop");
                                                                try {
                                                                    try {
                                                                        if (C35901go.A01(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.closeconnections.TrayCloseConnectionsLoaderImpl", "stop");
                                                                            try {
                                                                                C35961gv c35961gv = c35901go.A02.A04;
                                                                                C36051h5 c36051h5 = c35961gv.A00;
                                                                                if (c36051h5 != null) {
                                                                                    c36051h5.AEA();
                                                                                }
                                                                                ((AnonymousClass266) c35961gv.A0D.A00.get()).A00();
                                                                                c35961gv.A07.A00.get();
                                                                                FbUserSession fbUserSession2 = c35961gv.A04;
                                                                                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340009619885953L)) {
                                                                                    ((C57072h1) AbstractC29061Hl.A04(c35961gv.A03, fbUserSession2, 67950)).A00 = null;
                                                                                }
                                                                                long j = c1ye3.A00;
                                                                                if (Systrace.A0F(j)) {
                                                                                    C0CT.A00(j, 820237276);
                                                                                }
                                                                            } catch (Exception e) {
                                                                                throw e;
                                                                            }
                                                                        }
                                                                        if (C35901go.A06(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.presence.TrayPresenceLoaderImpl", "stop");
                                                                            C36141hF c36141hF = c35901go.A07.A04;
                                                                            c36141hF.A05.A04(false);
                                                                            if (((C35991gy) c36141hF.A03.A00.get()).A00()) {
                                                                                C58502jj c58502jj = (C58502jj) c36141hF.A04.A00.get();
                                                                                C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "messenger_active_now_and_stories_inventory");
                                                                                if (c62112rgA00.isSampled()) {
                                                                                    synchronized (c58502jj.A03) {
                                                                                        c62112rgA00.A6X("number_of_inbox_active_now_item", Long.valueOf(c58502jj.A00));
                                                                                        c62112rgA00.A6X("number_of_inbox_story_item", 0L);
                                                                                        c62112rgA00.A6X("number_of_inbox_story_and_active_now_item", 0L);
                                                                                        c62112rgA00.A6X("number_of_people_tab_active_now_item", Long.valueOf(c58502jj.A01));
                                                                                        c62112rgA00.A6X("number_of_people_tab_story_item", Long.valueOf(c58502jj.A02));
                                                                                        c62112rgA00.Beo();
                                                                                        c58502jj.A02 = 0;
                                                                                        c58502jj.A01 = 0;
                                                                                        c58502jj.A00 = 0;
                                                                                    }
                                                                                }
                                                                            }
                                                                            long j2 = c1ye3.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                        }
                                                                        if (C35901go.A05(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.notes.TrayNotesLoaderImpl", "stop");
                                                                            TrayNotesLoaderImpl trayNotesLoaderImpl = c35901go.A06;
                                                                            C36221hO c36221hO = (C36221hO) trayNotesLoaderImpl.A04.A00.get();
                                                                            FbUserSession fbUserSession3 = trayNotesLoaderImpl.A02;
                                                                            EB7 eb7 = (EB7) C1C7.A01(null, null, fbUserSession3, 65623);
                                                                            HOJ hoj = c36221hO.A00;
                                                                            if (hoj != null) {
                                                                                eb7.DGu(hoj);
                                                                            }
                                                                            c36221hO.A00 = null;
                                                                            ListenableFuture listenableFuture = c36221hO.A01;
                                                                            if (listenableFuture != null) {
                                                                                listenableFuture.cancel(true);
                                                                            }
                                                                            c36221hO.A01 = null;
                                                                            c36221hO.A06.A00.get();
                                                                            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340576556226092L)) {
                                                                                C32722Fa7 c32722Fa7 = (C32722Fa7) C1C7.A01(null, null, fbUserSession3, 100763);
                                                                                C118805ie c118805ie = c32722Fa7.A00;
                                                                                if (c118805ie != null) {
                                                                                    c118805ie.A00();
                                                                                }
                                                                                c32722Fa7.A00 = null;
                                                                            }
                                                                            long j3 = c1ye3.A00;
                                                                            if (Systrace.A0F(j3)) {
                                                                                C0CT.A00(j3, 820237276);
                                                                            }
                                                                        }
                                                                        if (C35901go.A04(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.noteprompts.TrayNotePromptsLoaderImpl", "stop");
                                                                            NotePromptsLoader notePromptsLoader = (NotePromptsLoader) C273418w.A0D(c35901go.A05.A02);
                                                                            FYI fyi = (FYI) C273418w.A0D(notePromptsLoader.A04);
                                                                            C118805ie c118805ie2 = fyi.A00;
                                                                            if (c118805ie2 != null) {
                                                                                c118805ie2.A00();
                                                                            }
                                                                            fyi.A00 = null;
                                                                            ListenableFuture listenableFuture2 = notePromptsLoader.A08;
                                                                            if (listenableFuture2 != null) {
                                                                                listenableFuture2.cancel(true);
                                                                            }
                                                                            notePromptsLoader.A08 = null;
                                                                        }
                                                                        if (C35901go.A03(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.montage.TrayMontageLoaderImpl", "stop");
                                                                            TrayMontageLoaderImpl trayMontageLoaderImpl = c35901go.A04;
                                                                            C36301hX c36301hX = trayMontageLoaderImpl.A07;
                                                                            ((C476427v) c36301hX.A01.A00.get()).A02(c36301hX);
                                                                            ((AnonymousClass266) c36301hX.A03.A00.get()).A00();
                                                                            ((C4KW) trayMontageLoaderImpl.A03.A00.get()).AEA();
                                                                            long j4 = c1ye3.A00;
                                                                            if (Systrace.A0F(j4)) {
                                                                                C0CT.A00(j4, 820237276);
                                                                            }
                                                                        }
                                                                        if (C35901go.A02(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.memories.TrayMemoriesLoaderImpl", "stop");
                                                                            TrayMemoriesLoaderImpl trayMemoriesLoaderImpl = c35901go.A03;
                                                                            C36401hi c36401hi = trayMemoriesLoaderImpl.A03;
                                                                            ListenableFuture listenableFuture3 = c36401hi.A02;
                                                                            if (listenableFuture3 != null) {
                                                                                listenableFuture3.cancel(true);
                                                                            }
                                                                            C6FA c6fa = c36401hi.A01;
                                                                            if (c6fa != null) {
                                                                                c6fa.DGk();
                                                                            }
                                                                            C36381hg c36381hg = trayMemoriesLoaderImpl.A04;
                                                                            ListenableFuture listenableFuture4 = c36381hg.A02;
                                                                            if (listenableFuture4 != null) {
                                                                                listenableFuture4.cancel(true);
                                                                            }
                                                                            C119685kb c119685kb = c36381hg.A00;
                                                                            if (c119685kb != null) {
                                                                                c119685kb.DGk();
                                                                            }
                                                                            F8F f8f = trayMemoriesLoaderImpl.A02.A00;
                                                                            if (f8f != null) {
                                                                                f8f.DGk();
                                                                            }
                                                                            long j5 = c1ye3.A00;
                                                                            if (Systrace.A0F(j5)) {
                                                                                C0CT.A00(j5, 820237276);
                                                                            }
                                                                        }
                                                                        if (C35901go.A07(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.unreadreels.TrayUnreadReelsLoaderImpl", "stop");
                                                                            MsysUnreadReelsLoader msysUnreadReelsLoader = c35901go.A08.A02;
                                                                            Future future = (Future) msysUnreadReelsLoader.A07.getAndSet(null);
                                                                            if (future != null) {
                                                                                future.cancel(true);
                                                                            }
                                                                            C0M4 c0m4 = msysUnreadReelsLoader.A05.A00;
                                                                            C124915uM c124915uM = (C124915uM) c0m4.get();
                                                                            C6FA c6fa2 = c124915uM.A04;
                                                                            if (c6fa2 != null) {
                                                                                c6fa2.DGk();
                                                                            }
                                                                            c124915uM.A04 = null;
                                                                            C124915uM c124915uM2 = (C124915uM) c0m4.get();
                                                                            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c124915uM2.A00.A00.get();
                                                                            String strA01 = C28061Ce.A01.A03(C124935uO.A04, ((FbUserSessionImpl) ((C124935uO) c124915uM2.A02.A00.get()).A00).A00).A01();
                                                                            C24750yX.A0C(strA01);
                                                                            DUF duf = c124915uM2.A05;
                                                                            C24750yX.A0G(duf, 1);
                                                                            C19H c19h = ((C19F) fbSharedPreferences).A08;
                                                                            if (duf instanceof C4GU) {
                                                                                c19h.A00.A01(new C28051Cd(strA01), duf);
                                                                            }
                                                                            InterfaceC880948m interfaceC880948m = (InterfaceC880948m) msysUnreadReelsLoader.A06.getAndSet(null);
                                                                            if (interfaceC880948m != null) {
                                                                                interfaceC880948m.ADv(null);
                                                                            }
                                                                            long j6 = c1ye3.A00;
                                                                            if (Systrace.A0F(j6)) {
                                                                                C0CT.A00(j6, 820237276);
                                                                            }
                                                                        }
                                                                        if (C35901go.A00(c35901go)) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.ainotes.TrayAiNotesLoaderImpl", "stop");
                                                                            ((AiNotesLoader) C273418w.A0D(c35901go.A01.A02)).A04 = null;
                                                                            C18P.A18(c1ye3);
                                                                        }
                                                                        c1ye3.A00();
                                                                        long j7 = c1ye2.A00;
                                                                        if (Systrace.A0F(j7)) {
                                                                            C0CT.A00(j7, 820237276);
                                                                        }
                                                                    } finally {
                                                                        C18P.A18(c1ye3);
                                                                    }
                                                                } catch (Throwable th) {
                                                                    c1ye3.A00();
                                                                    throw th;
                                                                }
                                                            } catch (Exception e2) {
                                                                throw e2;
                                                            }
                                                        } catch (Throwable th2) {
                                                            C18P.A18(c1ye2);
                                                            throw th2;
                                                        }
                                                    }
                                                    C02M.A00(1036551626);
                                                    long j8 = c1ye.A00;
                                                    if (Systrace.A0F(j8)) {
                                                        C0CT.A00(j8, 820237276);
                                                    }
                                                } finally {
                                                    c1ye2.A00();
                                                }
                                            } catch (Throwable th3) {
                                                C02M.A00(1829417179);
                                                throw th3;
                                            }
                                        } catch (Exception e3) {
                                            throw e3;
                                        }
                                    } catch (Throwable th4) {
                                        C18P.A18(c1ye);
                                        throw th4;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:74:0x01f6 A[Catch: Exception -> 0x0200, all -> 0x0206, TRY_ENTER, TryCatch #6 {Exception -> 0x0200, blocks: (B:60:0x01ae, B:62:0x01b6, B:70:0x01d0, B:72:0x01eb, B:75:0x01f9, B:76:0x01fd, B:74:0x01f6, B:63:0x01bb, B:65:0x01c1, B:67:0x01c5, B:68:0x01ca), top: B:125:0x01ae, outer: #2 }] */
                        @Override // p000X.InterfaceC89644Gd
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void Clw() {
                            long j;
                            int i;
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            String strA0u = C18N.A0u(c1ye);
                            try {
                                if (A00()) {
                                    try {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.friendsinboxunit.inboxunit.itemsupplier.FriendsInboxUnitItemSupplierImplementation", strA0u);
                                        try {
                                            C35721gT c35721gT = this.A01.A03.A00.A00;
                                            atomicIntegerA15.getAndIncrement();
                                            C1YE c1ye2 = c35721gT.A02;
                                            c1ye2.A05("messaging.tray.itemsupplierstrategy.TrayItemSupplierStrategyInterfaceSpec", strA0u);
                                            try {
                                                if (C35721gT.A00(c35721gT)) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye2.A04("messaging.tray.strategy.itemsupplier.PlatformedTrayInboxUnitItemSupplierStrategyImpl", strA0u);
                                                    try {
                                                        try {
                                                            C35911gp c35911gp = ((C35871gl) C273418w.A0D(((C35831gh) C273418w.A0D(c35721gT.A00.A04)).A02)).A01;
                                                            if (c35911gp == null) {
                                                                C24750yX.A0O("trayListItemLoaderInterface");
                                                                throw C0RU.createAndThrow();
                                                            }
                                                            C35901go c35901go = c35911gp.A00.A00;
                                                            atomicIntegerA15.getAndIncrement();
                                                            C1YE c1ye3 = c35901go.A0K;
                                                            c1ye3.A05("messaging.tray.loader.TrayListItemLoaderInterfaceSpec", strA0u);
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (C35901go.A06(c35901go)) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.presence.TrayPresenceLoaderImpl", strA0u);
                                                                            C36141hF c36141hF = c35901go.A07.A04;
                                                                            EnumEntries enumEntries = C28E.A00;
                                                                            C31941Xh c31941Xh = (C31941Xh) c36141hF.A02.get();
                                                                            synchronized (c31941Xh) {
                                                                                try {
                                                                                    C31941Xh.A00(c31941Xh).markEventBuilder(800143006, "active_now_ptr_refresh").setLevel(7).annotate("active_now_ptr_refresh", "active_now_refresh").report();
                                                                                } catch (Throwable th) {
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                            C36161hH c36161hH = c36141hF.A05;
                                                                            C46M c46m = (C46M) c36161hH.A0F.get();
                                                                            FbUserSession fbUserSession2 = c36161hH.A09;
                                                                            DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) c46m;
                                                                            C24750yX.A0G(fbUserSession2, 0);
                                                                            if (DefaultPresenceManager.A07(defaultPresenceManager) != C0RG.A0Y) {
                                                                                Integer num = C0RG.A1O;
                                                                                DefaultPresenceManager.A01(defaultPresenceManager).A01();
                                                                                ScheduledFuture scheduledFuture = defaultPresenceManager.A04;
                                                                                if (scheduledFuture != null) {
                                                                                    scheduledFuture.cancel(false);
                                                                                    defaultPresenceManager.A04 = null;
                                                                                }
                                                                                if (defaultPresenceManager.A0o.AE8(num)) {
                                                                                    defaultPresenceManager.A0Y(EnumC32091Xz.A05);
                                                                                }
                                                                                DefaultPresenceManager.A0S(fbUserSession2, defaultPresenceManager);
                                                                                DefaultPresenceManager.A0N(defaultPresenceManager, true);
                                                                            } else if (defaultPresenceManager.A0f.A00.A4i) {
                                                                                DefaultPresenceManager.A02(defaultPresenceManager).A02("DefaultPresenceManager", "[presence] Pull-to-refresh enabled, sending additional contacts", new Object[0]);
                                                                                defaultPresenceManager.A0X();
                                                                            }
                                                                            C18P.A18(c1ye3);
                                                                        }
                                                                        if (C35901go.A05(c35901go)) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.notes.TrayNotesLoaderImpl", strA0u);
                                                                            TrayNotesLoaderImpl trayNotesLoaderImpl = c35901go.A06;
                                                                            AbstractC272018e.A05(68418);
                                                                            final FbUserSession fbUserSession3 = trayNotesLoaderImpl.A02;
                                                                            if (C18N.A1X(C1CO.A03(), 72340576553801239L)) {
                                                                                final C36221hO c36221hO = (C36221hO) C273418w.A0D(trayNotesLoaderImpl.A04);
                                                                                C31941Xh c31941Xh2 = (C31941Xh) C1C7.A01(null, null, fbUserSession3, 67406);
                                                                                synchronized (c31941Xh2) {
                                                                                    try {
                                                                                        C31941Xh.A00(c31941Xh2).markEventBuilder(800143006, "rich_status_refresh").setLevel(7).annotate("rich_status_refresh", "status_refresh").report();
                                                                                    } catch (Throwable th2) {
                                                                                        throw th2;
                                                                                    }
                                                                                }
                                                                                final EB7 eb7 = (EB7) C1C7.A01(null, null, fbUserSession3, 65623);
                                                                                C1I7 c1i7A0M = C18P.A0M();
                                                                                Runnable runnable = new Runnable() { // from class: X.3ZJ
                                                                                    public static final String __redex_internal_original_name = "NotesLoader$fetchNotesOnDemand$runnable$1";

                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        AbstractC42681u7.A02(null, new C0206x6906caf3(CoroutineExceptionHandler.Key, fbUserSession3), new C22416AlG(eb7, c36221hO, null, 1), AbstractC43031uk.A06(C0RG.A00), 2);
                                                                                    }
                                                                                };
                                                                                C1IT c1it = (C1IT) C273418w.A0D(c36221hO.A05);
                                                                                c1i7A0M.A01 = runnable;
                                                                                c1it.A03(C1I7.A00(c1i7A0M, "NotesOnDemandFetch"), "None");
                                                                            }
                                                                            C18P.A18(c1ye3);
                                                                        }
                                                                        if (C35901go.A03(c35901go)) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye3.A04("messaging.tray.loader.montage.TrayMontageLoaderImpl", strA0u);
                                                                            c35901go.A04.A07.A00("pull_to_refresh", true);
                                                                            C18P.A18(c1ye3);
                                                                        }
                                                                        if (c35901go.A09 == null) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye3.A02("messaging.quicksnap.quicksnaprefresh.InboxTrayMsgrQuicksnapLoaderImpl");
                                                                            try {
                                                                                try {
                                                                                    Boolean boolBZU = c35901go.A0J.BZU("com.facebook.messaging.quicksnap.plugins.QuicksnapKillSwitch");
                                                                                    if (boolBZU != null) {
                                                                                        zA00 = boolBZU.booleanValue();
                                                                                    } else {
                                                                                        int i2 = C1Y5.A00;
                                                                                        zA00 = (AbstractC58312T8z.A00 != i2 || (bool = AbstractC58312T8z.A01) == null) ? AbstractC58312T8z.A00(c1ye3, atomicIntegerA15, i2) : bool.booleanValue();
                                                                                    }
                                                                                    if (zA00) {
                                                                                        FbUserSession fbUserSession4 = c35901go.A0I;
                                                                                        C24750yX.A0G(fbUserSession4, 0);
                                                                                        C272118f.A01(68148);
                                                                                        if (C18N.A1X(C1CO.A03(), 72342990320248205L)) {
                                                                                            InboxTrayMsgrQuicksnapLoaderImpl inboxTrayMsgrQuicksnapLoaderImpl = new InboxTrayMsgrQuicksnapLoaderImpl();
                                                                                            inboxTrayMsgrQuicksnapLoaderImpl.A00 = fbUserSession4;
                                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                            c35901go.A00 = inboxTrayMsgrQuicksnapLoaderImpl;
                                                                                            obj = C1Y5.A02;
                                                                                        } else {
                                                                                            obj = C1Y5.A03;
                                                                                        }
                                                                                        c35901go.A09 = obj;
                                                                                        C18P.A17(c1ye3);
                                                                                    }
                                                                                } catch (Exception e) {
                                                                                    c35901go.A09 = C1Y5.A03;
                                                                                    throw e;
                                                                                }
                                                                            } catch (Throwable th3) {
                                                                                th = th3;
                                                                                j = c1ye3.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c35901go.A09 != C1Y5.A03) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye3.A04("messaging.quicksnap.quicksnaprefresh.InboxTrayMsgrQuicksnapLoaderImpl", strA0u);
                                                                            InboxTrayMsgrQuicksnapLoaderImpl inboxTrayMsgrQuicksnapLoaderImpl2 = c35901go.A00;
                                                                            AbstractC272018e.A05(164230);
                                                                            FbUserSession fbUserSession5 = inboxTrayMsgrQuicksnapLoaderImpl2.A00;
                                                                            C24750yX.A0G(fbUserSession5, 1);
                                                                            Integer num2 = C1C7.A00;
                                                                            ((C27788D4f) new C29931Lm(fbUserSession5, 82734).get()).A02();
                                                                            C18P.A18(c1ye3);
                                                                        }
                                                                        c1ye3.A00();
                                                                        C18P.A18(c1ye2);
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        j = c1ye3.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                            throw th;
                                                                        }
                                                                        i = 820237276;
                                                                    }
                                                                } catch (Exception e2) {
                                                                    throw e2;
                                                                }
                                                            } catch (Throwable th5) {
                                                                c1ye3.A00();
                                                                throw th5;
                                                            }
                                                        } catch (Exception e3) {
                                                            throw e3;
                                                        }
                                                    } catch (Throwable th6) {
                                                        C18P.A18(c1ye2);
                                                        throw th6;
                                                    }
                                                }
                                                C18P.A18(c1ye);
                                            } finally {
                                                c1ye2.A00();
                                            }
                                        } catch (Exception e4) {
                                            throw e4;
                                        }
                                    } catch (Throwable th7) {
                                        C18P.A18(c1ye);
                                        throw th7;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
                        /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public boolean[] DB7(C35641gK c35641gK2, C35641gK c35641gK3) {
                            int i;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0A;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "skipRecreation");
                            try {
                                int i2 = this.A00;
                                int i3 = i2;
                                if (i2 == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    this.A00 = A1N;
                                    i3 = A1N;
                                }
                                boolean[] zArr = new boolean[i3];
                                if (A00()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.friendsinboxunit.inboxunit.itemsupplier.FriendsInboxUnitItemSupplierImplementation", "skipRecreation");
                                    try {
                                        try {
                                            FriendsInboxUnitItemSupplierImplementation friendsInboxUnitItemSupplierImplementation = this.A01;
                                            C18O.A1K(c35641gK2, 0, c35641gK3);
                                            C02M.A05("FriendsInboxUnitItemSupplierImplementation.skipRecreation", -514792128);
                                            boolean z = true;
                                            if (c35641gK2 == c35641gK3) {
                                                i = -1497161759;
                                            } else {
                                                try {
                                                    FbUserSession fbUserSession2 = friendsInboxUnitItemSupplierImplementation.A00;
                                                    if (A01(fbUserSession2, c35641gK2)) {
                                                        if (!A01(fbUserSession2, c35641gK3)) {
                                                            z = false;
                                                        }
                                                        i = -453551301;
                                                    }
                                                } catch (Throwable th) {
                                                    C02M.A00(1541017405);
                                                    throw th;
                                                }
                                            }
                                            C02M.A00(i);
                                            zArr[0] = z;
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th2) {
                                        C18P.A18(c1ye);
                                        throw th2;
                                    }
                                }
                                return zArr;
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
                    s1r = new InterfaceC89644Gd(context, fbUserSession, abstractC90674Kz, c35611gH, c35641gK) { // from class: X.3Op
                        public ThreadListItemSupplierImplementation A01;
                        public NewFriendBumpOverflowFolderHeaderItemSupplierImplementation A02;
                        public Object A03;
                        public Object A04;
                        public String[] A05;
                        public final Context A06;
                        public final FbUserSession A07;
                        public final AbstractC90674Kz A09;
                        public final C35611gH A0A;
                        public final C35641gK A0B;
                        public final C4H2 A08 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0C = C1YE.A01;

                        {
                            this.A06 = context;
                            this.A07 = fbUserSession;
                            this.A09 = abstractC90674Kz;
                            this.A0A = c35611gH;
                            this.A0B = c35641gK;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[Catch: Exception -> 0x0036, all -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0036, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x0022, B:10:0x0030, B:11:0x0033), top: B:23:0x0010, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A00() {
                            Object obj;
                            if (this.A03 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.msys.threadlist.core.itemsupplier.ThreadListItemSupplierImplementation");
                                try {
                                    try {
                                        if (C18Q.A0h(this.A08, c1ye, atomicIntegerA15)) {
                                            C35641gK c35641gK2 = this.A0B;
                                            FbUserSession fbUserSession2 = this.A07;
                                            if (ThreadListItemSupplierImplementation.A0E(fbUserSession2, c35641gK2)) {
                                                this.A01 = AbstractC68973Dv.A00(this.A06, fbUserSession2, this.A09, this.A0A, c35641gK2);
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

                        /* JADX WARN: Removed duplicated region for block: B:20:0x0063 A[Catch: Exception -> 0x0068, all -> 0x006e, TryCatch #0 {Exception -> 0x0068, blocks: (B:5:0x0012, B:7:0x001a, B:15:0x0034, B:17:0x004f, B:19:0x005e, B:21:0x0065, B:20:0x0063, B:8:0x001f, B:10:0x0025, B:12:0x0029, B:13:0x002e), top: B:33:0x0012, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A01() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A04 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.newfriendbump.inboxfolder.header.NewFriendBumpOverflowFolderHeaderItemSupplierImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A08.BZU("com.facebook.messaging.newfriendbump.plugins.inboxfolder.NewfriendbumpInboxfolderKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC69443Ft.A00 != i || (bool = AbstractC69443Ft.A01) == null) ? AbstractC69443Ft.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C24750yX.A0G(this.A07, 0);
                                            C272118f.A01(66945);
                                            if (C18N.A1X(C1CO.A03(), 72341349642935107L)) {
                                                Context context2 = this.A06;
                                                C24750yX.A0G(context2, 1);
                                                NewFriendBumpOverflowFolderHeaderItemSupplierImplementation newFriendBumpOverflowFolderHeaderItemSupplierImplementation = new NewFriendBumpOverflowFolderHeaderItemSupplierImplementation();
                                                newFriendBumpOverflowFolderHeaderItemSupplierImplementation.A00 = context2;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A02 = newFriendBumpOverflowFolderHeaderItemSupplierImplementation;
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A04 = obj;
                                        }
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

                        @Override // p000X.InterfaceC89644Gd
                        public ImmutableList Asn(String str2) {
                            long j;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getInboxItems");
                            ImmutableList immutableListA0F = null;
                            try {
                                try {
                                    try {
                                        if (str2.equals("NFB_OVERFLOW_FOLDER_HEADER") && A01()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.newfriendbump.inboxfolder.header.NewFriendBumpOverflowFolderHeaderItemSupplierImplementation", "getInboxItems");
                                            String strA0t = C18N.A0t(this.A02.A00, 2132029083);
                                            C673333n c673333n = new C673333n(null, C3FI.A00);
                                            c673333n.A00 = strA0t;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            immutableListA0F = ImmutableList.m411of((Object) c673333n);
                                            C24750yX.A0C(immutableListA0F);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (C18N.A1Y(str2) && A00()) {
                                            C18O.A18(c1ye, "getInboxItems", atomicIntegerA15);
                                            immutableListA0F = this.A01.A0F();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        }
                                        return immutableListA0F;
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

                        /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        public String[] B1f() {
                            String[] strArr = this.A05;
                            if (strArr != null) {
                                return strArr;
                            }
                            int i = this.A00;
                            int i2 = i;
                            if (i == -1) {
                                ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
                                int i3 = A1N;
                                if (A00()) {
                                    i3 = A1N + 1;
                                }
                                this.A00 = i3;
                                i2 = i3;
                            }
                            String[] strArr2 = new String[i2];
                            char c = 0;
                            if (A01()) {
                                strArr2[0] = "NFB_OVERFLOW_FOLDER_HEADER";
                                c = 1;
                            }
                            if (A00()) {
                                strArr2[c] = "MSYS_THREAD_LIST";
                            }
                            this.A05 = strArr2;
                            return strArr2;
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void BCN(C478428q c478428q) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "getSecondaryData");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "getSecondaryData", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0M(c478428q);
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdk() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentInvisible");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "legacyOnFragmentInvisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0G();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdl() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyOnFragmentVisible");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "legacyOnFragmentVisible", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0H();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Bdm(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "legacyStartLoadMoreThreads");
                            try {
                                if (C18N.A1Y(str2) && A00()) {
                                    C18O.A18(c1ye, "legacyStartLoadMoreThreads", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0I();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CXX() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onSubscribe");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "onSubscribe", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0J();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void CcC() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.inbox.itemsupplier.ItemSupplierInterfaceSpec", "onUnsubscribe");
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, "onUnsubscribe", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0K();
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC89644Gd
                        public void Clw() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            String strA0u = C18N.A0u(c1ye);
                            try {
                                if (A00()) {
                                    C18O.A18(c1ye, strA0u, atomicIntegerA15);
                                    try {
                                        try {
                                            this.A01.A0L();
                                            C18P.A18(c1ye);
                                        } catch (Throwable th) {
                                            C18P.A18(c1ye);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        @Override // p000X.InterfaceC89644Gd
                        public boolean[] DB7(C35641gK c35641gK2, C35641gK c35641gK3) {
                            C18N.A19();
                            C1YE c1ye = this.A0C;
                            C18N.A1E(c1ye);
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
                                    int i3 = A1N;
                                    if (A00()) {
                                        i3 = A1N + 1;
                                    }
                                    this.A00 = i3;
                                    i2 = i3;
                                }
                                return new boolean[i2];
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        this.A00 = s1r;
    }
}
