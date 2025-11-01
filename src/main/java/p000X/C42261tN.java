package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.PublicChannelsInvitesDrawerFolderKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1tN */
/* loaded from: classes2.dex */
public final class C42261tN extends C4C0 {
    public BroadcastReceiver A00;
    public ListenableFuture A01;
    public Runnable A02;
    public List A03;
    public C124385tO A04;
    public final Context A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final AtomicBoolean A0B;

    public C42261tN(Context context) {
        C24750yX.A0G(context, 1);
        this.A05 = context;
        this.A09 = C27791Ba.A00(context, 82674);
        this.A08 = C27791Ba.A00(context, 82511);
        this.A0A = C273318u.A00(67731);
        this.A0B = new AtomicBoolean(false);
        this.A07 = C273518x.A00(147528);
        this.A06 = C273518x.A00(16424);
    }

    public static final void A00(final FbUserSession fbUserSession, final C42261tN c42261tN) {
        if (c42261tN.A0B.getAndSet(true)) {
            return;
        }
        c42261tN.A02 = new Runnable() { // from class: X.5tQ
            public static final String __redex_internal_original_name = "HomeDrawerBadgeController$scheduleBadging$1";

            public static int A00(Object obj, Object obj2, int i, int i2, int i3) {
                return i3 + C124085sn.A00(new C22490AmU(i, obj, obj2), i2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x0101  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x01c8  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x024f  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x025a  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x025f  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x026f  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0272  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x0282  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x0285 A[PHI: r2
              0x0285: PHI (r2v3 int) = (r2v13 int), (r2v13 int), (r2v14 int) binds: [B:18:0x005b, B:20:0x0061, B:16:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                int iMax;
                C194979Hm c194979Hm;
                C42261tN c42261tN2 = c42261tN;
                c42261tN2.A0B.set(false);
                C124085sn c124085sn = (C124085sn) c42261tN2.A09.A00.get();
                FbUserSession fbUserSession2 = fbUserSession;
                List list = c42261tN2.A03;
                C124375tN c124375tN = c124085sn.A0A;
                DrawerFolderKey drawerFolderKey = c124375tN != null ? c124375tN.A02 : null;
                if (list != null) {
                    c124085sn.A0B = list;
                }
                int i = ((C4C0) AbstractC29061Hl.A04(c124085sn.A00, fbUserSession2, 99138)).A00.A00;
                if (C24750yX.areEqual(drawerFolderKey, C124085sn.A0G)) {
                    i = 0;
                }
                int i2 = C24750yX.areEqual(drawerFolderKey, C124085sn.A0D) ? 0 : ((C4C0) AbstractC29061Hl.A04(c124085sn.A00, fbUserSession2, 99140)).A00.A00;
                c124085sn.A03.A00.get();
                if (!C124205t1.A01(fbUserSession2)) {
                    C5t2 c5t2 = (C5t2) AbstractC29061Hl.A04(c124085sn.A00, fbUserSession2, 82638);
                    iMax = ((C4C0) c5t2).A00.A00;
                    if (drawerFolderKey != null && CommunityDrawerFolderKey.class.isInstance(drawerFolderKey)) {
                        long j = ((CommunityDrawerFolderKey) drawerFolderKey).A00;
                        Map map = (Map) c5t2.A01.get();
                        iMax = Math.max(iMax - ((map == null || (c194979Hm = (C194979Hm) map.get(Long.valueOf(j))) == null) ? 0 : c194979Hm.A01), 0);
                    }
                    int i3 = (drawerFolderKey.equals(C124085sn.A0E) && C124085sn.A01(fbUserSession2)) ? ((C4C0) C273418w.A0D(c124085sn.A04)).A00.A00 : 0;
                    c124085sn.A05.A00.get();
                    int i4 = (!C34821em.A01(fbUserSession2) || C24750yX.areEqual(drawerFolderKey, C124085sn.A0I)) ? 0 : ((C4C0) c124085sn.A06.A00.get()).A00.A00;
                    int i5 = !C24750yX.areEqual(drawerFolderKey, C124085sn.A0H) ? 0 : ((C4C0) C1C7.A02(null, fbUserSession2, 99137)).A00.A00;
                    int i6 = C24750yX.areEqual(drawerFolderKey, C124085sn.A0F) ? 0 : ((C4C0) AbstractC29061Hl.A04(c124085sn.A00, fbUserSession2, 99560)).A00.A00;
                    int i7 = ((C4C0) c124085sn.A07.A00.get()).A00.A00;
                    int i8 = (((MobileConfigUnsafeContext) C53222Yx.A00((C53222Yx) c124085sn.A02.A00.get())).Ac4(36318990787492691L) || PublicChannelsInvitesDrawerFolderKey.class.isInstance(drawerFolderKey)) ? 0 : ((C4C0) AbstractC29061Hl.A04(c124085sn.A00, fbUserSession2, 131338)).A00.A00;
                    c124085sn.A01.A00.get();
                    int i9 = C34781ei.A0c(fbUserSession2) ? 0 : ((C4C0) C1C7.A02(null, fbUserSession2, 82860)).A00.A00;
                    int i10 = i + i2 + iMax + i3 + i4 + i5 + i6 + i7 + i8 + i9;
                    LinkedHashMap linkedHashMapA07 = C05A.A07(new C03R("message_requests", String.valueOf(i)), new C03R("pending", String.valueOf(i2)), new C03R("community", String.valueOf(iMax)), new C03R("inbox", String.valueOf(i3)), new C03R("marketplace", String.valueOf(i4)), new C03R("support", String.valueOf(i5)), new C03R("interop", String.valueOf(i6)), new C03R("account_switcher", String.valueOf(i7)), new C03R("channel_invites", String.valueOf(i8)), new C03R("create_ai", String.valueOf(i9)));
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326511267044491L)) {
                        List list2 = c124085sn.A0B;
                        int iA00 = list2 != null ? A00(c124085sn, list2, 11, i9, A00(c124085sn, list2, 10, i8, A00(c124085sn, list2, 9, i6, A00(c124085sn, list2, 8, i5, A00(c124085sn, list2, 7, i4, A00(c124085sn, list2, 6, i3, A00(c124085sn, list2, 5, iMax, A00(c124085sn, list2, 4, i2, A00(c124085sn, list2, 3, i, i7))))))))) : i10;
                        boolean z = false;
                        if (i10 != iA00) {
                            z = true;
                            C18960nH.A0E("HomeDrawerBadgeCountProvider", AbstractC10760Rg.A0g("Total badge count with drawer folders (", ") is different from total badge count (", ')', iA00, i10));
                        }
                        AbstractC93744aC.A1P("badge_count_difference_detected", z, linkedHashMapA07);
                        linkedHashMapA07.put("drawer_folders_aware_total_badge_count", String.valueOf(iA00));
                        i10 = iA00;
                    }
                    C1C7.A02(null, fbUserSession2, 101296);
                    C140096h2.A02("impression", "inbox_ia", "ia_hamburger_badge_set", "inbox_ia_screen", linkedHashMapA07, i10);
                    c42261tN2.A05(new C42271tO(i10, !((C57172hF) c42261tN2.A0A.A00.get()).A00() ? "RED_DOT" : "RED_WITH_TEXT"));
                }
                iMax = 0;
                if (drawerFolderKey != null) {
                    if (drawerFolderKey.equals(C124085sn.A0E)) {
                    }
                }
                c124085sn.A05.A00.get();
                if (C34821em.A01(fbUserSession2)) {
                }
                if (!C24750yX.areEqual(drawerFolderKey, C124085sn.A0H)) {
                }
                if (C24750yX.areEqual(drawerFolderKey, C124085sn.A0F)) {
                }
                int i72 = ((C4C0) c124085sn.A07.A00.get()).A00.A00;
                if (((MobileConfigUnsafeContext) C53222Yx.A00((C53222Yx) c124085sn.A02.A00.get())).Ac4(36318990787492691L)) {
                }
                c124085sn.A01.A00.get();
                if (C34781ei.A0c(fbUserSession2)) {
                }
                int i102 = i + i2 + iMax + i3 + i4 + i5 + i6 + i72 + i8 + i9;
                LinkedHashMap linkedHashMapA072 = C05A.A07(new C03R("message_requests", String.valueOf(i)), new C03R("pending", String.valueOf(i2)), new C03R("community", String.valueOf(iMax)), new C03R("inbox", String.valueOf(i3)), new C03R("marketplace", String.valueOf(i4)), new C03R("support", String.valueOf(i5)), new C03R("interop", String.valueOf(i6)), new C03R("account_switcher", String.valueOf(i72)), new C03R("channel_invites", String.valueOf(i8)), new C03R("create_ai", String.valueOf(i9)));
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326511267044491L)) {
                }
                C1C7.A02(null, fbUserSession2, 101296);
                C140096h2.A02("impression", "inbox_ia", "ia_hamburger_badge_set", "inbox_ia_screen", linkedHashMapA072, i102);
                c42261tN2.A05(new C42271tO(i102, !((C57172hF) c42261tN2.A0A.A00.get()).A00() ? "RED_DOT" : "RED_WITH_TEXT"));
            }
        };
        c42261tN.A01 = ((InterfaceC88614Az) C273418w.A0D(c42261tN.A07)).DDo(C0RG.A0N, C0RG.A01, new Runnable() { // from class: X.3Wg
            public static final String __redex_internal_original_name = "HomeDrawerBadgeController$scheduleBadging$2";

            @Override // java.lang.Runnable
            public final void run() {
                C42261tN c42261tN2 = this.A00;
                C273418w.A07(c42261tN2.A06).A06(c42261tN2.A02);
            }
        }, "home_drawer_badging");
    }

    @Override // p000X.C4C0
    public void A06(final FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C124385tO c124385tO = new C124385tO(fbUserSession, this);
        this.A04 = c124385tO;
        C0M4 c0m4 = this.A09.A00;
        C124085sn c124085sn = (C124085sn) c0m4.get();
        Set set = c124085sn.A0C;
        boolean zIsEmpty = set.isEmpty();
        set.add(c124385tO);
        if (zIsEmpty) {
            FbUserSession fbUserSession2 = C19p.A07;
            FbUserSession fbUserSessionA04 = C273418w.A04(c124085sn.A08);
            Context context = c124085sn.A00;
            C4C0 c4c0 = (C4C0) AbstractC29061Hl.A04(context, fbUserSessionA04, 99138);
            C4FL c4fl = c124085sn.A09;
            c4c0.A04(fbUserSessionA04, c4fl);
            ((C4C0) AbstractC29061Hl.A04(context, fbUserSessionA04, 99140)).A04(fbUserSessionA04, c4fl);
            ((C4C0) AbstractC29061Hl.A06(fbUserSessionA04, 99137)).A04(fbUserSessionA04, c4fl);
            C273418w.A0G(c124085sn.A03);
            if (!C124205t1.A01(fbUserSessionA04)) {
                ((C4C0) AbstractC29061Hl.A04(context, fbUserSessionA04, 82638)).A04(fbUserSessionA04, c4fl);
            }
            if (C18N.A1X(C273418w.A08(c124085sn.A02), 36318990787492691L)) {
                C65T c65t = (C65T) AbstractC29061Hl.A04(context, fbUserSessionA04, 131338);
                if (c65t.A02 == null) {
                    c65t.A02 = (C65U) AbstractC29061Hl.A06(c65t.A00, 82759);
                }
                c65t.A04(fbUserSessionA04, c4fl);
            }
            if (C124085sn.A01(fbUserSessionA04)) {
                ((C4C0) C273418w.A0D(c124085sn.A04)).A04(fbUserSessionA04, c4fl);
            }
            ((C4C0) C273418w.A0D(c124085sn.A06)).A04(fbUserSessionA04, c4fl);
            ((C4C0) AbstractC29061Hl.A04(context, fbUserSessionA04, 99560)).A04(fbUserSessionA04, c4fl);
            ((C4C0) C273418w.A0D(c124085sn.A07)).A04(fbUserSessionA04, c4fl);
            C273418w.A0G(c124085sn.A01);
            if (C34781ei.A0c(fbUserSessionA04)) {
                ((C4C0) AbstractC29061Hl.A06(fbUserSessionA04, 82860)).A04(fbUserSessionA04, c4fl);
            }
        }
        C124085sn c124085sn2 = (C124085sn) c0m4.get();
        C0M4 c0m42 = this.A08.A00;
        c124085sn2.A0A = (C124375tN) c0m42.get();
        ((C124375tN) c0m42.get()).A01 = new C7YE(fbUserSession, this);
        if (this.A00 == null) {
            final InterfaceC09600Lq[] interfaceC09600LqArr = new InterfaceC09600Lq[0];
            C0OQ c0oq = new C0OQ(interfaceC09600LqArr) { // from class: X.5tP
                @Override // p000X.C0L5, p000X.AbstractC09270Ju, android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    int iA01 = C0DX.A01(-1754619261);
                    C24750yX.A0I(context2, intent);
                    C42261tN c42261tN = this;
                    c42261tN.A03 = intent.getParcelableArrayListExtra("home_drawer_folder_keys");
                    C42261tN.A00(fbUserSession, c42261tN);
                    C0DX.A0D(1874259360, iA01, intent);
                }
            };
            C28291Dn.A00(this.A05).A01.A01(c0oq, new IntentFilter("com.facebook.orca.ACTION_HOME_DRAWER_CONTENT_REFRESHED"));
            this.A00 = c0oq;
        }
        A00(fbUserSession, this);
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        ((C124375tN) C273418w.A0D(this.A08)).A01 = null;
        C0M4 c0m4 = this.A09.A00;
        ((C124085sn) c0m4.get()).A0A = null;
        C124385tO c124385tO = this.A04;
        if (c124385tO != null) {
            C124085sn c124085sn = (C124085sn) c0m4.get();
            Set set = c124085sn.A0C;
            if (set.remove(c124385tO) && set.isEmpty()) {
                FbUserSession fbUserSession2 = C19p.A07;
                FbUserSession fbUserSessionA04 = C273418w.A04(c124085sn.A08);
                Context context = c124085sn.A00;
                C4C0 c4c0 = (C4C0) AbstractC29061Hl.A04(context, fbUserSessionA04, 99138);
                C4FL c4fl = c124085sn.A09;
                c4c0.A03(fbUserSessionA04, c4fl);
                ((C4C0) AbstractC29061Hl.A04(context, fbUserSessionA04, 99140)).A03(fbUserSessionA04, c4fl);
                ((C4C0) AbstractC29061Hl.A06(fbUserSessionA04, 99137)).A03(fbUserSessionA04, c4fl);
                C273418w.A0G(c124085sn.A03);
                if (!C124205t1.A01(fbUserSessionA04)) {
                    ((C4C0) AbstractC29061Hl.A04(context, fbUserSessionA04, 82638)).A03(fbUserSessionA04, c4fl);
                }
                if (C18N.A1X(C273418w.A08(c124085sn.A02), 36318990787492691L)) {
                    ((C4C0) AbstractC29061Hl.A04(context, fbUserSessionA04, 131338)).A03(fbUserSessionA04, c4fl);
                }
                if (C124085sn.A01(fbUserSessionA04)) {
                    ((C4C0) C273418w.A0D(c124085sn.A04)).A03(fbUserSessionA04, c4fl);
                }
                ((C4C0) C273418w.A0D(c124085sn.A06)).A03(fbUserSessionA04, c4fl);
                ((C4C0) AbstractC29061Hl.A04(context, fbUserSessionA04, 99560)).A03(fbUserSessionA04, c4fl);
                ((C4C0) C273418w.A0D(c124085sn.A07)).A03(fbUserSessionA04, c4fl);
                C273418w.A0G(c124085sn.A01);
                if (C34781ei.A0c(fbUserSessionA04)) {
                    ((C4C0) AbstractC29061Hl.A06(fbUserSessionA04, 82860)).A03(fbUserSessionA04, c4fl);
                }
            }
        }
        this.A04 = null;
        BroadcastReceiver broadcastReceiver = this.A00;
        if (broadcastReceiver != null) {
            C28291Dn.A00(this.A05).A01(broadcastReceiver);
            this.A00 = null;
        }
        ListenableFuture listenableFuture = this.A01;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
        }
        this.A01 = null;
        Runnable runnable = this.A02;
        if (runnable != null) {
            C273418w.A07(this.A06).A05(runnable);
        }
        this.A02 = null;
        this.A0B.getAndSet(false);
    }
}
