package p000X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.perf.events.events.ShowThread;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.filters.inboxnavigationlistener.FilteredInboxNavigationListenerImplementation;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadlist.events.OnThreadListOpenThread;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1y5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44851y5 implements InterfaceC88804Cb {
    public final Context A00;
    public final RecyclerView A01;
    public final FbUserSession A02;
    public final AbstractC90674Kz A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C44871y7 A09;
    public final C4D8 A0A;
    public final InterfaceC875945w A0B;

    public C44851y5(Context context, RecyclerView recyclerView, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C4D8 c4d8, InterfaceC875945w interfaceC875945w) {
        C24750yX.A0G(c4d8, 5);
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A03 = abstractC90674Kz;
        this.A01 = recyclerView;
        this.A0A = c4d8;
        this.A0B = interfaceC875945w;
        this.A06 = C273318u.A01(context, 67794);
        this.A07 = C273518x.A00(66918);
        this.A08 = C273518x.A00(66652);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66002);
        this.A05 = C273518x.A00(83029);
        AbstractC272018e.A05(67409);
        if (abstractC90674Kz == null) {
            throw AnonymousClass001.A0O();
        }
        this.A09 = new C44871y7(context, fbUserSession, abstractC90674Kz);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc A[Catch: all -> 0x0408, TRY_LEAVE, TryCatch #2 {all -> 0x0408, blocks: (B:12:0x0060, B:14:0x0064, B:36:0x00b8, B:38:0x00c0, B:33:0x00ab, B:60:0x015d, B:61:0x0160, B:39:0x00c6, B:41:0x00cc, B:53:0x014b, B:57:0x0152, B:42:0x00d4, B:44:0x00df, B:46:0x00ed, B:48:0x00fc, B:50:0x0125, B:52:0x012b, B:55:0x0150, B:15:0x006e, B:17:0x0076, B:27:0x0094, B:28:0x00a1, B:26:0x0091, B:18:0x007b, B:20:0x0081, B:22:0x0085, B:23:0x008a, B:30:0x00a5, B:31:0x00a9), top: B:150:0x0060, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(ThreadSummary threadSummary, C29B c29b, C1736889c c1736889c, ThreadViewParams threadViewParams) throws ClassNotFoundException {
        Integer num;
        C2M9 c2m9;
        C1736989d c1736989d;
        C189508wH c189508wH;
        Integer num2;
        HashMap map;
        ThreadParticipant threadParticipantA07;
        ThreadKey threadKey;
        boolean zA15;
        C35221fa c35221fa;
        long j;
        int i;
        EnumC28201Db enumC28201Db;
        boolean zA00;
        Boolean bool;
        Object obj;
        ThreadViewParams threadViewParams2 = threadViewParams;
        if (threadSummary != null && ((int) threadViewParams2.A07) == 0) {
            ThreadSummary threadSummaryA05 = ((C36611i3) C1C7.A04(((C142136ks) AbstractC29061Hl.A04(this.A00, this.A02, 49551)).A00, 16671)).A05(threadSummary.A0i);
            long j2 = threadSummaryA05 != null ? threadSummaryA05.A0O : 0L;
            C141006ie c141006ie = new C141006ie();
            c141006ie.A01(threadViewParams2);
            c141006ie.A07 = j2;
            c141006ie.A01 = threadSummary.A1B.size();
            threadViewParams2 = new ThreadViewParams(c141006ie);
        }
        C44891y9 c44891y9 = this.A09.A00.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c44891y9.A05;
        c1ye.A05("messaging.inbox.fragment.navigationlistener.NavigationListenerInterfaceSpec", "onOpenThread");
        try {
            if (c44891y9.A01 != null) {
                if (c44891y9.A01 != C1Y5.A03) {
                }
                if (c1736889c == null) {
                }
                if (threadSummary != null) {
                    C35211fZ c35211fZ = (C35211fZ) this.A06.A00.get();
                    FbUserSession fbUserSession = this.A02;
                    int iIntValue = num.intValue();
                    int childCount = iIntValue / this.A01.getChildCount();
                    map = new HashMap();
                    threadParticipantA07 = ((C2NJ) C1C7.A01(null, null, fbUserSession, 16774)).A07(threadSummary);
                    if (threadParticipantA07 != null) {
                    }
                    threadKey = threadSummary.A0i;
                    C24750yX.A0C(threadKey);
                    zA15 = threadKey.A15();
                    if (zA15) {
                    }
                    c35211fZ.A04.A00.get();
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317410232709621L)) {
                    }
                    map.put("thread_key", threadKey.toString());
                    c35221fa = c35211fZ.A02;
                    c35221fa.A06("thread_key", threadKey.toString());
                    if (!zA15) {
                        C2M9 c2m92 = threadKey.A06;
                        map.put("thread_type", String.valueOf(ThreadKey.A00(c2m92)));
                        c35221fa.A06("thread_type", String.valueOf(ThreadKey.A00(c2m92)));
                        String strValueOf = String.valueOf(iIntValue);
                        map.put("row_index", strValueOf);
                        c35221fa.A06("row_index", strValueOf);
                        String strValueOf2 = String.valueOf(childCount);
                        map.put("page_index", strValueOf2);
                        c35221fa.A06("page_index", strValueOf2);
                        String strValueOf3 = String.valueOf(((C142136ks) C1C7.A01(null, null, fbUserSession, 49551)).A00(threadSummary));
                        map.put("unread", strValueOf3);
                        c35221fa.A06("unread", strValueOf3);
                        String strValueOf4 = String.valueOf(threadSummary.A0N);
                        map.put("last_msg_ts", strValueOf4);
                        c35221fa.A06("last_msg_ts", strValueOf4);
                        C2M9 c2m93 = threadKey.A06;
                        C2M9 c2m94 = C2M9.A0M;
                        map.put("canonical", String.valueOf(c2m93 == c2m94));
                        c35221fa.A06("canonical", String.valueOf(c2m93 == c2m94));
                        String strValueOf5 = String.valueOf(threadSummary.A0F);
                        map.put("expiration_thread_state", strValueOf5);
                        c35221fa.A06("expiration_thread_state", strValueOf5);
                        Boolean boolValueOf = Boolean.valueOf(threadSummary.A2W);
                        Capabilities capabilities = threadSummary.A13;
                        c35211fZ.A06(fbUserSession, "thread_list", AbstractC140986ic.A00(threadKey, boolValueOf, capabilities == null ? Boolean.valueOf(capabilities.A00(223)) : null, Integer.valueOf(threadSummary.A1B.size())), map);
                    }
                }
                if (!threadViewParams2.A0k) {
                }
                C141566jn c141566jn = (C141566jn) this.A08.A00.get();
                ThreadKey threadKey2 = threadViewParams2.A08;
                C24750yX.A0G(threadKey2, 1);
                String strA0U = ThreadKey.A0U(threadKey2);
                C24750yX.A0C(strA0U);
                c141566jn.A02 = C141566jn.A00(c141566jn, strA0U, 60491673);
                c2m9 = threadKey2.A06;
                if (c2m9 != null) {
                }
                this.A0A.Cg8(threadViewParams2);
                if (threadSummary != null) {
                }
                this.A0B.Cjl(new OnThreadListOpenThread(c1736989d));
                return;
            }
            atomicInteger.getAndIncrement();
            c1ye.A02("messaging.nativepagereply.filters.inboxnavigationlistener.FilteredInboxNavigationListenerImplementation");
            try {
                try {
                    Boolean boolBZU = c44891y9.A04.BZU("com.facebook.messaging.nativepagereply.plugins.filters.BusinessInboxFiltersKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i2 = C1Y5.A00;
                        zA00 = (AbstractC36681iA.A00 != i2 || (bool = AbstractC36681iA.A01) == null) ? AbstractC36681iA.A00(c1ye, atomicInteger, i2) : bool.booleanValue();
                    }
                    if (zA00) {
                        c44891y9.A00 = new FilteredInboxNavigationListenerImplementation(c44891y9.A03, c44891y9.A02);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c44891y9.A01 = obj;
                    long j3 = c1ye.A00;
                    if (Systrace.A0F(j3)) {
                        C0CT.A00(j3, -1763805368);
                    }
                    if (c44891y9.A01 != C1Y5.A03) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.filters.inboxnavigationlistener.FilteredInboxNavigationListenerImplementation", "onOpenThread");
                        try {
                            try {
                                FilteredInboxNavigationListenerImplementation filteredInboxNavigationListenerImplementation = c44891y9.A00;
                                C271918d c271918dA00 = C271918d.A00(68092);
                                if (c29b != null) {
                                    C36711iD c36711iD = (C36711iD) c271918dA00.get();
                                    FbUserSession fbUserSession2 = filteredInboxNavigationListenerImplementation.A00;
                                    if (c36711iD.A02(fbUserSession2) && (enumC28201Db = ((C35331fn) AbstractC29061Hl.A06(fbUserSession2, 69567)).A00) == EnumC28201Db.A06) {
                                        AbstractC272018e.A05(69162);
                                        String str = ((FbUserSessionImpl) fbUserSession2).A00;
                                        String strValueOf6 = String.valueOf(threadViewParams2.A08.A02);
                                        long j4 = c29b.AxD().A01;
                                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_inbox_filter_thread_click");
                                        String strA00 = C3MG.A00(enumC28201Db);
                                        if (strA00 != null && c62112rgA0A.isSampled()) {
                                            C62112rg.A06(c62112rgA0A, "business_inbox_filter");
                                            C66542zi c66542zi = new C66542zi();
                                            c66542zi.A07("filter_type", strA00);
                                            c66542zi.A07("thread_id", strValueOf6);
                                            c66542zi.A06("thread_position", Long.valueOf(j4));
                                            C62112rg.A04(c66542zi, c62112rgA0A, str);
                                        }
                                    }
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
                    num = c1736889c == null ? c1736889c.A02 : null;
                    if (threadSummary != null && num != null) {
                        C35211fZ c35211fZ2 = (C35211fZ) this.A06.A00.get();
                        FbUserSession fbUserSession3 = this.A02;
                        int iIntValue2 = num.intValue();
                        int childCount2 = iIntValue2 / this.A01.getChildCount();
                        map = new HashMap();
                        threadParticipantA07 = ((C2NJ) C1C7.A01(null, null, fbUserSession3, 16774)).A07(threadSummary);
                        if (threadParticipantA07 != null) {
                            UserKey userKey = threadParticipantA07.A05.A0G;
                            C24750yX.A0B(userKey);
                            String str2 = userKey.f3830id;
                            map.put("contact_id", str2);
                            c35211fZ2.A02.A06("contact_id", str2);
                        }
                        threadKey = threadSummary.A0i;
                        C24750yX.A0C(threadKey);
                        zA15 = threadKey.A15();
                        if (zA15) {
                            map.put("chat_device_seq_no", String.valueOf(threadKey.A0x()));
                            c35211fZ2.A02.A06("chat_device_seq_no", String.valueOf(threadKey.A0x()));
                        }
                        c35211fZ2.A04.A00.get();
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317410232709621L)) {
                            String strValueOf7 = String.valueOf(threadKey.A04);
                            map.put("server_thread_key", strValueOf7);
                            c35211fZ2.A02.A06("server_thread_key", strValueOf7);
                        }
                        map.put("thread_key", threadKey.toString());
                        c35221fa = c35211fZ2.A02;
                        c35221fa.A06("thread_key", threadKey.toString());
                        if (!zA15 || threadKey.A1T()) {
                            C2M9 c2m922 = threadKey.A06;
                            map.put("thread_type", String.valueOf(ThreadKey.A00(c2m922)));
                            c35221fa.A06("thread_type", String.valueOf(ThreadKey.A00(c2m922)));
                        }
                        String strValueOf8 = String.valueOf(iIntValue2);
                        map.put("row_index", strValueOf8);
                        c35221fa.A06("row_index", strValueOf8);
                        String strValueOf22 = String.valueOf(childCount2);
                        map.put("page_index", strValueOf22);
                        c35221fa.A06("page_index", strValueOf22);
                        String strValueOf32 = String.valueOf(((C142136ks) C1C7.A01(null, null, fbUserSession3, 49551)).A00(threadSummary));
                        map.put("unread", strValueOf32);
                        c35221fa.A06("unread", strValueOf32);
                        String strValueOf42 = String.valueOf(threadSummary.A0N);
                        map.put("last_msg_ts", strValueOf42);
                        c35221fa.A06("last_msg_ts", strValueOf42);
                        C2M9 c2m932 = threadKey.A06;
                        C2M9 c2m942 = C2M9.A0M;
                        map.put("canonical", String.valueOf(c2m932 == c2m942));
                        c35221fa.A06("canonical", String.valueOf(c2m932 == c2m942));
                        String strValueOf52 = String.valueOf(threadSummary.A0F);
                        map.put("expiration_thread_state", strValueOf52);
                        c35221fa.A06("expiration_thread_state", strValueOf52);
                        Boolean boolValueOf2 = Boolean.valueOf(threadSummary.A2W);
                        Capabilities capabilities2 = threadSummary.A13;
                        c35211fZ2.A06(fbUserSession3, "thread_list", AbstractC140986ic.A00(threadKey, boolValueOf2, capabilities2 == null ? Boolean.valueOf(capabilities2.A00(223)) : null, Integer.valueOf(threadSummary.A1B.size())), map);
                    }
                    if (!threadViewParams2.A0k) {
                        int iIntValue3 = (c1736889c == null || (num2 = c1736889c.A02) == null) ? -1 : num2.intValue();
                        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C273418w.A0D(this.A07);
                        FbUserSession fbUserSession4 = this.A02;
                        ThreadKey threadKey3 = threadViewParams2.A08;
                        ((C21O) C273418w.A0D(this.A04)).A00(threadKey3);
                        EnumC28021Bz enumC28021Bz = threadViewParams2.A0E;
                        String strName = enumC28021Bz.name();
                        messagingPerformanceLogger.A0U(fbUserSession4, threadKey3, strName, c1736889c != null ? c1736889c.A04 : null, iIntValue3);
                        if (!threadKey3.A15() && enumC28021Bz != EnumC28021Bz.A1o) {
                            if (!((C41201r9) C272118f.A01(100097)).A07(threadKey3)) {
                                ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(36317294270361889L);
                                Context context = this.A00;
                                C25W.A00(fbUserSession4, context);
                                C80113nm c80113nmA00 = AbstractC79973nY.A00();
                                ShowThread showThread = new ShowThread(threadViewParams2, null, null, null, C18O.A03(threadKey3), (c80113nmA00 == null || (c189508wH = (C189508wH) ((C80023nd) c80113nmA00.getState()).A00(C189508wH.class)) == null) ? false : c189508wH.A02);
                                C140056gy c140056gyA00 = AbstractC141026ih.A00();
                                c140056gyA00.A00 = context;
                                c140056gyA00.A0C = threadKey3.A06.toString();
                                c140056gyA00.A09 = strName;
                                c140056gyA00.A0B = c1736889c != null ? c1736889c.A04 : null;
                                c140056gyA00.A05 = Integer.valueOf(iIntValue3);
                                c140056gyA00.A06 = Long.valueOf(threadViewParams2.A04);
                                C25W.A01(c140056gyA00, showThread);
                            }
                        }
                    }
                    C141566jn c141566jn2 = (C141566jn) this.A08.A00.get();
                    ThreadKey threadKey22 = threadViewParams2.A08;
                    C24750yX.A0G(threadKey22, 1);
                    String strA0U2 = ThreadKey.A0U(threadKey22);
                    C24750yX.A0C(strA0U2);
                    c141566jn2.A02 = C141566jn.A00(c141566jn2, strA0U2, 60491673);
                    c2m9 = threadKey22.A06;
                    if (c2m9 != null) {
                        int iOrdinal = c2m9.ordinal();
                        if (iOrdinal == 3 || iOrdinal == 9) {
                            c141566jn2.A04 = C141566jn.A00(c141566jn2, strA0U2, 60503818);
                        } else if (iOrdinal == 13) {
                            c141566jn2.A00 = C141566jn.A00(c141566jn2, strA0U2, 60493549);
                        } else if (iOrdinal == 12) {
                            c141566jn2.A01 = C141566jn.A00(c141566jn2, strA0U2, 60501237);
                        } else if (iOrdinal == 1) {
                            c141566jn2.A03 = C141566jn.A00(c141566jn2, strA0U2, 60490750);
                        }
                    }
                    this.A0A.Cg8(threadViewParams2);
                    if (threadSummary != null) {
                        c1736989d = null;
                    } else {
                        ThreadKey threadKey4 = threadSummary.A0i;
                        C24750yX.A0C(threadKey4);
                        c1736989d = new C1736989d(threadKey4, Boolean.valueOf(C2P5.A0H(threadSummary)), Long.valueOf(threadSummary.A0O), threadSummary.A0N);
                    }
                    this.A0B.Cjl(new OnThreadListOpenThread(c1736989d));
                    return;
                } catch (Exception e2) {
                    c44891y9.A01 = C1Y5.A03;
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

    @Override // p000X.InterfaceC88804Cb
    public void C6a(EnumC77733jJ enumC77733jJ, boolean z) {
        C4D8 c4d8;
        BRJ brjA00;
        C24750yX.A0G(enumC77733jJ, 0);
        EnumC77733jJ enumC77733jJ2 = EnumC77733jJ.A02;
        if (enumC77733jJ != enumC77733jJ2 && enumC77733jJ != EnumC77733jJ.A03 && enumC77733jJ != EnumC77733jJ.A04 && enumC77733jJ != EnumC77733jJ.A05) {
            throw C18N.A0k();
        }
        int iOrdinal = enumC77733jJ.ordinal();
        if (iOrdinal == 1) {
            c4d8 = this.A0A;
            brjA00 = AbstractC33448Fpn.A00(this.A00, this.A02, CKX.A0E);
        } else if (iOrdinal == 2) {
            c4d8 = this.A0A;
            Context context = this.A00;
            CKX ckx = CKX.A0I;
            FolderNameDrawerFolderKey folderNameDrawerFolderKey = new FolderNameDrawerFolderKey(EnumC28011By.A0R);
            brjA00 = new BRJ(null, ckx, new C52(EnumC34131dQ.A3p, EnumC25945CKr.A03.iconColor), folderNameDrawerFolderKey, HeterogeneousMap.A02, null, C18N.A0t(context, 2132029084), null);
        } else if (iOrdinal != 3) {
            AbstractC90674Kz abstractC90674Kz = this.A03;
            if (abstractC90674Kz == null) {
                throw AnonymousClass001.A0O();
            }
            if (((C37311jI) abstractC90674Kz.A00(68240)).A01) {
                return;
            }
            C0M4 c0m4 = this.A05.A00;
            if (!((C41121qz) c0m4.get()).A00() || !((C41121qz) c0m4.get()).A03()) {
                this.A0A.CgA(enumC77733jJ2);
                return;
            } else {
                c4d8 = this.A0A;
                brjA00 = AbstractC33143Fkg.A00(this.A00, this.A02, CKX.A0I, z);
            }
        } else {
            c4d8 = this.A0A;
            brjA00 = AbstractC33388Foh.A00(this.A00, this.A02, CKX.A0E);
        }
        c4d8.CfY(brjA00);
    }

    @Override // p000X.InterfaceC88804Cb
    public void CFh(long j, boolean z) {
        this.A0A.CFi(this.A02, j, z);
    }

    @Override // p000X.InterfaceC88804Cb
    public void CfY(BRJ brj) {
        this.A0A.CfY(brj);
    }

    @Override // p000X.InterfaceC88804Cb
    public void Cg9(C29B c29b, ThreadViewParams threadViewParams) throws ClassNotFoundException {
        C1736889c c1736889c;
        C24750yX.A0G(threadViewParams, 0);
        ThreadSummary threadSummary = null;
        if (c29b != null) {
            EnumC35341fo enumC35341fo = c29b.A02;
            ThreadSummary threadSummary2 = c29b.A01;
            Long lValueOf = threadSummary2 != null ? Long.valueOf(threadSummary2.A06) : null;
            InboxTrackableItem inboxTrackableItemAxD = c29b.AxD();
            c1736889c = new C1736889c(enumC35341fo, null, inboxTrackableItemAxD != null ? Integer.valueOf(inboxTrackableItemAxD.A01) : null, lValueOf, c29b.A03());
            threadSummary = threadSummary2;
        } else {
            c1736889c = null;
        }
        A00(threadSummary, c29b, c1736889c, threadViewParams);
    }

    @Override // p000X.InterfaceC88804Cb
    public void CgD(ThreadSummary threadSummary, C1736889c c1736889c, ThreadViewParams threadViewParams) throws ClassNotFoundException {
        A00(threadSummary, null, c1736889c, threadViewParams);
    }

    @Override // p000X.InterfaceC88804Cb
    public void DAV(C70203Jt c70203Jt) {
        this.A0A.DAV(c70203Jt);
    }
}
