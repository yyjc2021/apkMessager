package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.netchecker.NetChecker;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.util.TriState;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.badging.logging.ThreadReadStats;
import com.facebook.messaging.contacts.cache.ContactsServiceListener;
import com.facebook.messaging.ipc.MessengerUserUtilsCacheInvalidator;
import com.facebook.messaging.media.prefetch.XMACacheData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.shortcuts.updatereciever.CurrentAccountInboxBadgeUpdateReceiver;
import com.facebook.messaging.pagesurface.about.params.PageAboutInputParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.quickpromotion.event.QuickPromotionEventManager;
import com.facebook.zero.easydogfooding.ZeroEasyDogfoodController;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.ECu */
/* loaded from: classes7.dex */
public final class C30201ECu implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f1610$t;
    public final Object A00;

    @NeverInline
    public C30201ECu(Object obj, int i) {
        this.f1610$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:429:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x06a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:622:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:666:0x07ba  */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CO9(Context context, Intent intent, C0NL c0nl) throws Throwable {
        int iA04;
        int i;
        Integer num;
        int iA00;
        int i2;
        int i3;
        String str;
        boolean z;
        InterfaceC36281HMh interfaceC36281HMh;
        XMACacheData xMACacheData;
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        String str2;
        C138126dU c138126dU;
        VideoAttachmentData videoAttachmentData;
        MediaResource mediaResource;
        Message message;
        C48c c48cEdit;
        ArrayList parcelableArrayListExtra;
        InterfaceC36395HQu interfaceC36395HQu;
        InterfaceC36395HQu interfaceC36395HQu2;
        switch (this.f1610$t) {
            case 0:
                iA00 = C0D8.A00(-637383498);
                ReqContext reqContextA04 = C03H.A04("NetChecker", 0);
                NetChecker netChecker = (NetChecker) this.A00;
                try {
                    netChecker.A03();
                    netChecker.A02();
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    i3 = -675407545;
                    C0D8.A01(i3, iA00);
                    return;
                } catch (Throwable th) {
                    try {
                        C0D8.A01(59031367, iA00);
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                        C0GM.A00(reqContextA04, th);
                        i2 = -1187560455;
                        C0D8.A01(i2, iA00);
                        throw th;
                    }
                }
            case 1:
                iA00 = C0D8.A00(835965634);
                C100454mZ c100454mZ = (C100454mZ) this.A00;
                synchronized (c100454mZ) {
                    try {
                        c100454mZ.A03.clear();
                    } catch (Throwable th3) {
                        th = th3;
                        i2 = 1979368148;
                        C0D8.A01(i2, iA00);
                        throw th;
                    }
                }
                i3 = 1772756719;
                C0D8.A01(i3, iA00);
                return;
            case 2:
                iA00 = C18P.A04(intent, 1721052406);
                ContactsServiceListener contactsServiceListener = (ContactsServiceListener) this.A00;
                if (!AnonymousClass001.A1W(C18M.A00(1131), intent)) {
                    str = AnonymousClass001.A1W(AbstractC93724aA.A00(134), intent) ? "contacts_deleted" : "contacts_updated";
                    i3 = 420034492;
                    C0D8.A01(i3, iA00);
                    return;
                }
                C33739Fuo c33739Fuo = (C33739Fuo) C273418w.A0D(contactsServiceListener.A04);
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("user_ids");
                C35291fi c35291fiA08 = ECH.A08(c33739Fuo.A00);
                if (EPQ.A00 == null) {
                    synchronized (EPQ.class) {
                        if (EPQ.A00 == null) {
                            EPQ.A00 = new EPQ(c35291fiA08);
                        }
                    }
                }
                AbstractC62122ri abstractC62122riA0G = ECF.A0G(EPQ.A00, "contacts_changed");
                if (abstractC62122riA0G.A0C()) {
                    abstractC62122riA0G.A09("type", str);
                    abstractC62122riA0G.A05(stringArrayListExtra, "contact_fbids");
                    abstractC62122riA0G.A03();
                }
                i3 = 420034492;
                C0D8.A01(i3, iA00);
                return;
            case 3:
                iA04 = C18P.A04(intent, -45094942);
                C475027a c475027a = (C475027a) AbstractC29061Hl.A06(C18P.A0K(), 81952);
                if (AnonymousClass001.A1W(AbstractC93724aA.A00(315), intent) && ((ContactsServiceListener) this.A00).A02.BYw()) {
                    synchronized (c475027a) {
                        c475027a.A00 = null;
                    }
                }
                i = 1860768795;
                C0D8.A01(i, iA04);
                return;
            case 4:
                iA00 = C0D8.A00(-2097397626);
                C24750yX.A0G(intent, 1);
                ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("multiple_thread_keys");
                if (parcelableArrayListExtra2 != null) {
                    Iterator it = parcelableArrayListExtra2.iterator();
                    C24750yX.A0C(it);
                    while (it.hasNext()) {
                        Object next = it.next();
                        C24750yX.A0C(next);
                        if (ThreadKey.A0p((ThreadKey) next)) {
                            z = true;
                            if (("com.facebook.orca.ACTION_MONTAGE_THREAD_LIST_UPDATED_FOR_UI".equals(intent.getAction()) || z) && (interfaceC36281HMh = ((C124045sj) this.A00).A01) != null) {
                                interfaceC36281HMh.COw();
                            }
                            i3 = -706952639;
                        }
                    }
                    z = false;
                    if ("com.facebook.orca.ACTION_MONTAGE_THREAD_LIST_UPDATED_FOR_UI".equals(intent.getAction())) {
                        interfaceC36281HMh.COw();
                        i3 = -706952639;
                    } else {
                        interfaceC36281HMh.COw();
                        i3 = -706952639;
                    }
                } else {
                    z = false;
                    if ("com.facebook.orca.ACTION_MONTAGE_THREAD_LIST_UPDATED_FOR_UI".equals(intent.getAction())) {
                    }
                }
                C0D8.A01(i3, iA00);
                return;
            case 5:
                iA00 = C0D8.A00(-1354490858);
                Map map = ((GQM) ((MessengerUserUtilsCacheInvalidator) this.A00).A02.get()).A0D;
                synchronized (map) {
                    map.clear();
                }
                i3 = 1713001679;
                C0D8.A01(i3, iA00);
                return;
            case 6:
                CurrentAccountInboxBadgeUpdateReceiver currentAccountInboxBadgeUpdateReceiver = (CurrentAccountInboxBadgeUpdateReceiver) this.A00;
                FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
                int intExtra = intent.getIntExtra("EXTRA_BADGE_COUNT", 0);
                ViewerContext viewerContextA02 = C1CL.A02(fbUserSessionA02);
                if (viewerContextA02.mIsPageContext && ECG.A1Z(C18N.A0Q(currentAccountInboxBadgeUpdateReceiver.A00), C1DM.A3A)) {
                    ((C1080755n) currentAccountInboxBadgeUpdateReceiver.A01.get()).A05(fbUserSessionA02, viewerContextA02.mUserId, intExtra);
                    return;
                }
                return;
            case 7:
                iA04 = C0D8.A00(1283251323);
                if (ECI.A0q(intent).intValue() == 1) {
                    ((C117575fp) C1C7.A04(C18O.A0C().A02(), 49297)).A05();
                }
                i = -359438215;
                C0D8.A01(i, iA04);
                return;
            case 8:
                iA00 = C0D8.A00(569656257);
                C5QQ c5qq = (C5QQ) this.A00;
                if (ECI.A0q(intent).intValue() == 1) {
                    C5QQ.A03(c5qq).A00();
                    synchronized (c5qq.A15) {
                        C2U7 c2u7 = c5qq.A0s;
                        if (Collections.unmodifiableCollection(c2u7.A00.values()) != null) {
                            Iterator it2 = Collections.unmodifiableCollection(c2u7.A00.values()).iterator();
                            while (it2.hasNext()) {
                                ((C2UC) it2.next()).A07 = 0L;
                            }
                        }
                    }
                    C5QQ.A0E(c5qq);
                }
                i3 = -515580165;
                C0D8.A01(i3, iA00);
                return;
            case 9:
                iA00 = C0D8.A00(-1623950804);
                C5QQ.A0E((C5QQ) this.A00);
                i3 = 400632517;
                C0D8.A01(i3, iA00);
                return;
            case 10:
                iA00 = C0D8.A00(-1882501520);
                ThreadKey threadKey = (ThreadKey) intent.getParcelableExtra("thread_key");
                ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra(C18M.A00(1933));
                if (stringArrayListExtra2 != null) {
                    C5QQ c5qq2 = (C5QQ) this.A00;
                    Preconditions.checkNotNull(threadKey);
                    if (!stringArrayListExtra2.isEmpty()) {
                        synchronized (c5qq2.A15) {
                            Iterator it3 = c5qq2.A0w.AWR(threadKey).iterator();
                            boolean z2 = false;
                            while (it3.hasNext()) {
                                Message messageA0h = AbstractC93734aB.A0h(it3);
                                c5qq2.A0P.get();
                                ImmutableList immutableList = C2A7.A06;
                                String str3 = messageA0h.A1q;
                                if ((!AbstractC29281Ij.A0A(str3)) && stringArrayListExtra2.contains(str3)) {
                                    it3.remove();
                                    z2 = true;
                                }
                            }
                            if (z2) {
                                ECF.A0e(c5qq2.A0Q).A09(c5qq2.A01, threadKey, C5QQ.__redex_internal_original_name);
                            }
                        }
                    }
                    synchronized (c5qq2.A15) {
                        for (C2U8 c2u8 : C2U8.values()) {
                            PendingSendQueueKey pendingSendQueueKey = new PendingSendQueueKey(c2u8, threadKey);
                            C2UC c2uc = (C2UC) c5qq2.A0s.A00.get(pendingSendQueueKey);
                            if (c2uc != null) {
                                Iterator<String> it4 = stringArrayListExtra2.iterator();
                                while (it4.hasNext()) {
                                    String strA0h = AnonymousClass001.A0h(it4);
                                    if (Objects.equal(c5qq2.A0y, strA0h)) {
                                        c5qq2.A13 = true;
                                    } else if (C5QQ.A0I(c5qq2, strA0h)) {
                                        c5qq2.A11.add(strA0h);
                                    } else if (c2uc.A04(strA0h)) {
                                        ((C70573Ma) c5qq2.A0f.get()).A05(strA0h, 204);
                                        if (c2uc.A03()) {
                                            c5qq2.A0s.A00.remove(pendingSendQueueKey);
                                        }
                                    }
                                    ((HRG) c5qq2.A0J.get()).AEJ(strA0h);
                                }
                            }
                        }
                    }
                }
                i3 = 789216427;
                C0D8.A01(i3, iA00);
                return;
            case 11:
                iA00 = C0D8.A00(-574564879);
                C24750yX.A0G(intent, 1);
                if (C24750yX.areEqual(EnumC28011By.A09.dbName, intent.getStringExtra("folder_name"))) {
                    C124165sx.A00((C124165sx) this.A00);
                }
                i3 = -392223011;
                C0D8.A01(i3, iA00);
                return;
            case 12:
                iA00 = C0D8.A00(-1999361958);
                C24750yX.A0G(intent, 1);
                C60O c60o = (C60O) this.A00;
                ArrayList parcelableArrayListExtra3 = intent.getParcelableArrayListExtra("multiple_thread_keys");
                if (parcelableArrayListExtra3 != null && !parcelableArrayListExtra3.isEmpty()) {
                    Bundle bundleExtra = intent.getBundleExtra("broadcast_extras");
                    if ((bundleExtra != null ? bundleExtra.getSerializable("broadcast_cause") : null) == EnumC114065Wr.MESSAGE_QUEUED && ((ThreadKey) parcelableArrayListExtra3.get(0)).A1Q()) {
                        c60o.A09();
                    }
                }
                i3 = 960475308;
                C0D8.A01(i3, iA00);
                return;
            case 13:
                iA04 = C0D8.A00(497821361);
                C6UC c6uc = (C6UC) this.A00;
                PageAboutInputParams pageAboutInputParams = (PageAboutInputParams) intent.getParcelableExtra("page_about_input_params_extra");
                c6uc.A03.Cfe(EDJ.A02(pageAboutInputParams, null, EnumC32436FKd.A03, EnumC32538FOo.A0L, c6uc.A04.BIw(), null, pageAboutInputParams == null ? null : pageAboutInputParams.A02, -1, R.drawable.empty_page_profile_60, 2132029995, false, true, true));
                i = -1121122179;
                C0D8.A01(i, iA04);
                return;
            case 14:
                iA00 = C0D8.A00(486820769);
                C24750yX.A0G(intent, 1);
                XMACacheData xMACacheData2 = (XMACacheData) intent.getParcelableExtra(AbstractC93724aA.A00(1726));
                String stringExtra = intent.getStringExtra(TraceFieldType.VideoId);
                if (xMACacheData2 != null && stringExtra != null) {
                    C138126dU c138126dU2 = (C138126dU) this.A00;
                    CallerContext callerContext = C138126dU.A1h;
                    VideoAttachmentData videoAttachmentData2 = c138126dU2.A0S;
                    if (videoAttachmentData2 != null && stringExtra.equals(videoAttachmentData2.A0K) && ((xMACacheData = c138126dU2.A0X) == null || !xMACacheData.equals(xMACacheData2))) {
                        c138126dU2.A0X = xMACacheData2;
                        C138126dU.A0M(c138126dU2, true);
                    }
                }
                i3 = -1586860776;
                C0D8.A01(i3, iA00);
                return;
            case 15:
                iA00 = C18P.A04(intent, 396968210);
                C273418w c273418w = C138126dU.A1i;
                C273418w.A0C(c273418w).markerStart(238950334);
                MediaResource mediaResource2 = (MediaResource) intent.getParcelableExtra("resource");
                if (mediaResource2 == null || (videoAttachmentData = (c138126dU = (C138126dU) this.A00).A0S) == null || (mediaResource = videoAttachmentData.A0I) == null || (message = c138126dU.A0Z) == null || !C2A7.A0n(message)) {
                    quickPerformanceLoggerA0C = C273418w.A0C(c273418w);
                    str2 = "video_is_null_or_not_pending";
                } else {
                    if (C24750yX.areEqual(GLD.A01(mediaResource2), GLD.A01(mediaResource))) {
                        C138126dU.A0D(c138126dU);
                        if (C138126dU.A0S(c138126dU)) {
                            C138126dU.A0I(c138126dU);
                        }
                        i3 = -659101979;
                        C0D8.A01(i3, iA00);
                        return;
                    }
                    quickPerformanceLoggerA0C = C273418w.A0C(c273418w);
                    str2 = "video_shoudlnt_update";
                }
                quickPerformanceLoggerA0C.markerPoint(238950334, str2);
                C273418w.A0C(c273418w).markerEnd(238950334, (short) 2);
                i3 = -659101979;
                C0D8.A01(i3, iA00);
                return;
            case 16:
                iA00 = C0D8.A00(-36920865);
                C138126dU.A0I((C138126dU) this.A00);
                i3 = 1451805795;
                C0D8.A01(i3, iA00);
                return;
            case 17:
                iA00 = C18P.A04(intent, 1305242331);
                Message message2 = (Message) intent.getParcelableExtra(AbstractC93724aA.A00(191));
                String str4 = message2 != null ? message2.A1q : null;
                C138126dU c138126dU3 = (C138126dU) this.A00;
                CallerContext callerContext2 = C138126dU.A1h;
                Message message3 = c138126dU3.A0Z;
                if (AbstractC18140lj.A0c(str4, message3 != null ? message3.A1q : null, false)) {
                    if ((message2 != null ? message2.A04() : null) != (message3 != null ? message3.A04() : null)) {
                        c138126dU3.A0X(message2);
                    }
                }
                i3 = 2008110665;
                C0D8.A01(i3, iA00);
                return;
            case 18:
                iA00 = C0D8.A00(-1834358564);
                intent.getAction();
                C41361rQ c41361rQ = (C41361rQ) this.A00;
                if (((C1GO) c41361rQ.A05.get()).A0J()) {
                    C0M4 c0m4 = c41361rQ.A0A;
                    if (!((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac4(36322044501248535L) || ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac4(36322044501314072L)) {
                        synchronized (c41361rQ) {
                            int intExtra2 = intent.getIntExtra("EXTRA_BADGE_COUNT_TO_DISPLAY", 0);
                            int intExtra3 = intent.getIntExtra("EXTRA_BADGE_COUNT", 0);
                            int intExtra4 = intent.getIntExtra("EXTRA_BADGE_COUNT_OPEN", 0);
                            int intExtra5 = intent.getIntExtra("EXTRA_BADGE_COUNT_E2EE", 0);
                            ThreadReadStats threadReadStats = (ThreadReadStats) intent.getParcelableExtra("EXTRA_BADGE_COUNT_STATS");
                            if (threadReadStats == null) {
                                threadReadStats = new ThreadReadStats();
                            }
                            String stringExtra2 = intent.getStringExtra("badge_count_update_trigger");
                            C117755gG c117755gG = (C117755gG) c41361rQ.A08.get();
                            synchronized (c117755gG) {
                                try {
                                    Map map2 = c117755gG.A03;
                                    long jNow = ((InterfaceC17960lN) c117755gG.A01.A00.get()).now();
                                    C117765gH c117765gH = new C117765gH();
                                    c117765gH.A00 = intExtra3;
                                    c117765gH.A01 = jNow;
                                    map2.put("launcher", c117765gH);
                                } catch (Throwable th4) {
                                    throw th4;
                                }
                            }
                            try {
                                if (((Boolean) AbstractC272018e.A05(69576)).booleanValue()) {
                                    int iA002 = c41361rQ.A00();
                                    if (intExtra3 != iA002) {
                                        ((C117785gJ) c41361rQ.A09.get()).A00(c41361rQ.A01, intExtra2);
                                        C41371rR c41371rR = (C41371rR) c41361rQ.A04.get();
                                        C48c c48cEdit2 = C41371rR.A00(c41371rR).edit();
                                        c48cEdit2.Ck8(AbstractC41381rS.A00, intExtra3);
                                        c48cEdit2.commit();
                                        C48c c48cEdit3 = C41371rR.A00(c41371rR).edit();
                                        c48cEdit3.Ck8(AbstractC41381rS.A02, intExtra4);
                                        c48cEdit3.commit();
                                        C48c c48cEdit4 = C41371rR.A00(c41371rR).edit();
                                        c48cEdit4.Ck8(AbstractC41381rS.A01, intExtra5);
                                        c48cEdit4.commit();
                                    }
                                    C117775gI c117775gI = (C117775gI) c41361rQ.A03.get();
                                    C24750yX.A0G(c41361rQ.A01, 0);
                                    c117775gI.A01.A00.get();
                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311998572597643L) && (iA002 != intExtra3 || C18M.A00(350).equals(stringExtra2))) {
                                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), C18M.A00(1628));
                                        if (c62112rgA0A.isSampled()) {
                                            Integer numValueOf = Integer.valueOf(intExtra3);
                                            c62112rgA0A.A69("badge_setting", Integer.valueOf(ECH.A00(((C40331pT) C273418w.A0D(c117775gI.A04)).A03() ? 1 : 0)));
                                            c62112rgA0A.A69("c_ts_log", Integer.valueOf((int) (C273418w.A00(c117775gI.A02) / 1000)));
                                            c62112rgA0A.A69("client_count_int", numValueOf);
                                            c62112rgA0A.A69("set_count", numValueOf);
                                            HashMap mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put("sms_read", Integer.valueOf(threadReadStats.A02));
                                            mapA0w.put("sms_unread", Integer.valueOf(threadReadStats.A03));
                                            mapA0w.put("tincan_read", Integer.valueOf(threadReadStats.A04));
                                            mapA0w.put("tincan_unread", Integer.valueOf(threadReadStats.A05));
                                            mapA0w.put("pinned_read", Integer.valueOf(threadReadStats.A00));
                                            mapA0w.put("pinned_unread", Integer.valueOf(threadReadStats.A01));
                                            c62112rgA0A.A6Z("detail_count", mapA0w);
                                            if (C18M.A00(350).equals(stringExtra2)) {
                                                c62112rgA0A.A69("c_ts_fg", Integer.valueOf((int) (((C102084ph) C273418w.A0D(c117775gI.A03)).A01 / 1000)));
                                                c62112rgA0A.A69("count_on_fg", Integer.valueOf(((C102084ph) C273418w.A0D(c117775gI.A03)).A00));
                                            }
                                            c62112rgA0A.Beo();
                                        }
                                    }
                                    C4A1 c4a1 = (C4A1) c41361rQ.A0B.get();
                                    if (C4A1.A00(c4a1).A02()) {
                                        C4HD c4hdA00 = C4A1.A00(c4a1);
                                        if (C4HD.A00(c4hdA00).isOngoingFlow(c4hdA00.A01)) {
                                            UserFlowLogger userFlowLoggerA00 = C4HD.A00(c4hdA00);
                                            long j = c4hdA00.A01;
                                            BT1 bt1 = AbstractC92344Tl.A01;
                                            userFlowLoggerA00.flowMarkPoint(j, bt1.A01);
                                            if (c4hdA00.A00 == 0) {
                                                C4HD.A00(c4hdA00).flowAnnotate(j, "badge_count", String.valueOf(intExtra3));
                                            }
                                            C4HD.A00(c4hdA00).flowAnnotateWithCrucialData(j, "c", bt1.A00);
                                        }
                                    }
                                    TriState triState = ((C117785gJ) c41361rQ.A09.get()).A0B;
                                    if (triState != TriState.UNSET) {
                                        boolean z3 = triState == TriState.YES;
                                        C0M4 c0m42 = c41361rQ.A04;
                                        FbSharedPreferences fbSharedPreferencesA00 = C41371rR.A00((C41371rR) c0m42.get());
                                        C28051Cd c28051Cd = AbstractC41381rS.A03;
                                        if (z3 != fbSharedPreferencesA00.Ac7(c28051Cd, false)) {
                                            c48cEdit = C41371rR.A00((C41371rR) c0m42.get()).edit().putBoolean(c28051Cd, z3);
                                            c48cEdit.commit();
                                        }
                                    }
                                    C48c c48cEdit5 = ((FbSharedPreferences) c41361rQ.A07.get()).edit();
                                    c48cEdit5.Ck8(C1DM.A0J, intExtra3);
                                    c48cEdit5.commit();
                                } else {
                                    if (c41361rQ.A02 == C02P.A0Q) {
                                        C0M4 c0m43 = c41361rQ.A04;
                                        C41371rR c41371rR2 = (C41371rR) c0m43.get();
                                        FbUserSession fbUserSession = c41361rQ.A01;
                                        FbSharedPreferences fbSharedPreferencesA002 = C41371rR.A00(c41371rR2);
                                        C28051Cd c28051Cd2 = AbstractC41381rS.A00;
                                        if (fbSharedPreferencesA002.BRj(c28051Cd2)) {
                                            ((C117785gJ) c41361rQ.A09.get()).A00(fbUserSession, 0);
                                            C41371rR c41371rR3 = (C41371rR) c0m43.get();
                                            C48c c48cEdit6 = C41371rR.A00(c41371rR3).edit();
                                            c48cEdit6.Co4(c28051Cd2);
                                            c48cEdit6.commit();
                                            c48cEdit = C41371rR.A00(c41371rR3).edit();
                                            c48cEdit.Co4(AbstractC41381rS.A03);
                                            c48cEdit.commit();
                                        }
                                    }
                                    C48c c48cEdit52 = ((FbSharedPreferences) c41361rQ.A07.get()).edit();
                                    c48cEdit52.Ck8(C1DM.A0J, intExtra3);
                                    c48cEdit52.commit();
                                }
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                    }
                    i3 = 1798608781;
                }
                C0D8.A01(i3, iA00);
                return;
            case 19:
                iA04 = C0D8.A00(1246899565);
                QuickPromotionEventManager quickPromotionEventManager = (QuickPromotionEventManager) this.A00;
                FbNetworkManager fbNetworkManager = quickPromotionEventManager.A04;
                if (fbNetworkManager.A0R()) {
                    try {
                        num = fbNetworkManager.A0Q() ? C0RG.A01 : C0RG.A0C;
                    } catch (NoSuchMethodError unused) {
                        num = C0RG.A00;
                    }
                    Integer num2 = quickPromotionEventManager.A02;
                    if (num2 != C0RG.A00 && num2 != num) {
                        quickPromotionEventManager.A00 = C273418w.A00(quickPromotionEventManager.A05);
                    }
                    quickPromotionEventManager.A02 = num;
                    i = -321128474;
                } else {
                    i = -921527014;
                }
                C0D8.A01(i, iA04);
                return;
            case 20:
                iA00 = C18P.A04(intent, 383073411);
                C60K c60k = (C60K) this.A00;
                if (!ThreadKey.A0s(c60k.A00) && (parcelableArrayListExtra = intent.getParcelableArrayListExtra("multiple_thread_keys")) != null) {
                    ImmutableList immutableListA0d = C18N.A0d(parcelableArrayListExtra);
                    ThreadKey threadKey2 = c60k.A00;
                    if (threadKey2 != null && immutableListA0d.contains(threadKey2) && (interfaceC36395HQu = c60k.A01) != null) {
                        interfaceC36395HQu.COK();
                    }
                }
                i3 = 1126024064;
                C0D8.A01(i3, iA00);
                return;
            case 21:
                iA00 = C18P.A04(intent, -837161450);
                C60K c60k2 = (C60K) this.A00;
                if (C24750yX.areEqual(c60k2.A00, intent.getParcelableExtra("thread_key")) && (interfaceC36395HQu2 = c60k2.A01) != null) {
                    String stringExtra3 = intent.getStringExtra("offline_threading_id");
                    intent.getBooleanExtra("is_sent_payment_message", false);
                    interfaceC36395HQu2.CF2(stringExtra3);
                }
                i3 = 651932819;
                C0D8.A01(i3, iA00);
                return;
            case 22:
                iA04 = C18P.A04(intent, -330294623);
                C60K c60k3 = (C60K) this.A00;
                if (c60k3.A00 != null) {
                    if (C24750yX.areEqual(c60k3.A00, intent.getParcelableExtra("thread_key"))) {
                        InterfaceC36395HQu interfaceC36395HQu3 = c60k3.A01;
                        if (interfaceC36395HQu3 != null) {
                            String stringExtra4 = intent.getStringExtra("message_id");
                            ThreadKey threadKey3 = (ThreadKey) intent.getParcelableExtra("thread_key");
                            String stringExtra5 = intent.getStringExtra("offline_threading_id");
                            String stringExtra6 = intent.getStringExtra("error_message");
                            int intExtra6 = intent.getIntExtra("error_number", 0);
                            intent.getBooleanExtra("is_sent_payment_message", false);
                            C32767FbE c32767FbE = new C32767FbE();
                            c32767FbE.A03 = stringExtra4;
                            c32767FbE.A01 = threadKey3;
                            c32767FbE.A04 = stringExtra5;
                            c32767FbE.A02 = stringExtra6;
                            c32767FbE.A00 = intExtra6;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            interfaceC36395HQu3.CF1(c32767FbE);
                        }
                    }
                    i = 2007159059;
                }
                C0D8.A01(i, iA04);
                return;
            case 23:
                iA00 = C18P.A04(intent, 843974759);
                InterfaceC36395HQu interfaceC36395HQu4 = ((C60K) this.A00).A01;
                if (interfaceC36395HQu4 != null) {
                    interfaceC36395HQu4.CNg();
                }
                i3 = 787953708;
                C0D8.A01(i3, iA00);
                return;
            default:
                iA00 = C0D8.A00(1354013121);
                ZeroEasyDogfoodController.A00((ZeroEasyDogfoodController) this.A00, "zero_rating_state_changed");
                i3 = 736815784;
                C0D8.A01(i3, iA00);
                return;
        }
    }
}
