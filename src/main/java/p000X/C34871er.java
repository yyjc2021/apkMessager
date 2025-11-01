package p000X;

import android.content.Context;
import android.os.Bundle;
import android.text.format.DateUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentResume;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxDataRenderStart;
import com.facebook.messaging.inbox.fragment.gesture.VerticalSwipeGestureHandlingLayout;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.neue.nullstate.RecentsTabEmptyView;
import com.facebook.messaging.professionalservices.booking.activities.AppointmentActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.facebook.widget.listview.EmptyListViewItem;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.facebook.xapp.messaging.events.common.data.RequestLoadMoreData;
import com.facebook.xapp.messaging.events.common.lifecycle.OnActivityResult;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterChanged;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.1er */
/* loaded from: classes2.dex */
public final class C34871er extends C62082rd implements InterfaceC83863v3, InterfaceC876245z, InterfaceC89534Fq, CallerContextable {
    public static final CallerContext A1R = CallerContext.A08(C34871er.class, "messages");
    public static final String __redex_internal_original_name = "InboxFragment";
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Context A05;
    public View A06;
    public ViewGroup A07;
    public ViewGroup A08;
    public FbUserSession A09;
    public C4EB A0A;
    public C61612qq A0B;
    public C44291x3 A0C;
    public C35211fZ A0D;
    public C35331fn A0E;
    public C35401fu A0F;
    public C44591xc A0G;
    public VerticalSwipeGestureHandlingLayout A0H;
    public C44791xx A0I;
    public C35241fd A0J;
    public C35311fl A0K;
    public C44941yE A0L;
    public C4KC A0N;
    public C35521g8 A0O;
    public C33931d2 A0P;
    public C33941d3 A0Q;
    public RecentsTabEmptyView A0R;
    public C35421fw A0T;
    public C35251fe A0U;
    public C37841kI A0V;
    public C35321fm A0W;
    public C35301fk A0X;
    public MigColorScheme A0Y;
    public EmptyListViewItem A0Z;
    public BetterRecyclerView A0a;
    public InterfaceC875945w A0b;
    public boolean A0c;
    public View A0e;
    public AbstractC10740Re A0f;
    public LithoView A0g;
    public C44101wk A0h;
    public C44481xR A0i;
    public C44661xj A0j;
    public InterfaceC88804Cb A0k;
    public boolean A0l;
    public final C273418w A0p;
    public final C35161fQ A1H;
    public final C35101fK A1I;
    public final C0K4 A1J;
    public final C0WC A1K;
    public final C0WC A1L;
    public final C4KZ A1O;
    public final C0K4 A1Q;
    public final C273418w A0q = C273518x.A00(16567);
    public final C273418w A0o = C273518x.A00(16424);
    public final C34911ev A1M = (C34911ev) C272118f.A01(67673);
    public final C273418w A12 = C27791Ba.A01(this, 131209);
    public final C273418w A0r = C273318u.A02(this, 49310);
    public final C273418w A13 = C273318u.A00(16839);
    public final C273418w A15 = C273518x.A00(67347);
    public final C273418w A16 = C273518x.A00(67348);
    public final C273418w A14 = C273518x.A00(66919);
    public final C273418w A17 = C273518x.A00(66920);
    public final C273418w A1A = C273318u.A00(67230);
    public final C273418w A1F = C273518x.A00(16792);
    public final C273418w A0x = C273318u.A00(67960);
    public final C273418w A1G = C273318u.A02(this, 66203);
    public final C273418w A1D = C273318u.A00(100896);
    public final C273418w A0w = C273318u.A00(65897);
    public final C273418w A0u = C273318u.A00(67973);
    public final C273418w A0y = C273318u.A00(67972);
    public final C273418w A0v = C273318u.A00(67966);
    public final C273418w A1N = C273518x.A00(66918);
    public final C273418w A19 = C273518x.A00(67333);
    public final C273418w A10 = C273518x.A00(163937);
    public final C273418w A11 = C273518x.A00(68327);
    public final C273418w A1C = C273318u.A00(67747);
    public final C273418w A18 = C273318u.A00(100098);
    public final C273418w A1B = C273318u.A00(131137);
    public final C273418w A0t = C273518x.A00(66011);
    public final C273418w A1E = C27791Ba.A01(this, 49668);
    public final C273418w A0z = C273318u.A00(67986);
    public final C273418w A0s = C273518x.A00(65663);
    public final C34921ew A0n = new C34921ew(this, __redex_internal_original_name);
    public final Object A1P = new Object();
    public boolean A0m = true;
    public boolean A0d = true;
    public C4DF A0S = new C34961f5();
    public C4D8 A0M = new C34981f7();

    public C34871er() {
        Integer num = C0RG.A0C;
        this.A1Q = AnonymousClass016.A00(num, new C2r6(this, 44));
        this.A0p = C273518x.A00(16433);
        this.A1O = new C4KZ() { // from class: X.1f8
            public C34991f8() {
            }

            @Override // p000X.C4KZ
            public final void CRb() {
                String str;
                String str2;
                C34871er c34871er = this.A00;
                CallerContext callerContext = C34871er.A1R;
                MigColorScheme migColorSchemeA0T = C18P.A0T(c34871er.requireContext());
                MigColorScheme migColorScheme = c34871er.A0Y;
                if (migColorScheme == null) {
                    str2 = "colorScheme";
                } else {
                    if (migColorScheme.equals(migColorSchemeA0T)) {
                        return;
                    }
                    c34871er.A0Y = migColorSchemeA0T;
                    C18P.A11(c34871er.requireView(), C34871er.A03(c34871er));
                    C35521g8 c35521g8 = c34871er.A0O;
                    if (c35521g8 == null) {
                        throw C18N.A0j();
                    }
                    C34871er.A0B(c34871er, c35521g8.A00(), "UpdateColorScheme", false);
                    RecentsTabEmptyView recentsTabEmptyView = c34871er.A0R;
                    if (recentsTabEmptyView != null) {
                        recentsTabEmptyView.A05(C34871er.A03(c34871er));
                    }
                    C44591xc c44591xc = c34871er.A0G;
                    if (c44591xc != null) {
                        MigColorScheme migColorSchemeA03 = C34871er.A03(c34871er);
                        SwipeRefreshLayout swipeRefreshLayout = c44591xc.A01;
                        swipeRefreshLayout.A0A.setBackgroundColor(migColorSchemeA03.AeB());
                        swipeRefreshLayout.A09(migColorSchemeA03.B7L());
                    }
                    C43971wW c43971wW = (C43971wW) C273418w.A0D(c34871er.A1A);
                    if (c34871er.A09 != null) {
                        C24750yX.A0G(migColorSchemeA0T, 1);
                        Preconditions.checkState(AnonymousClass001.A1S(c43971wW.A00), C3c8.A00);
                        c43971wW.A04 = migColorSchemeA0T;
                        if (C43971wW.A02(c43971wW) && (str = c43971wW.A06) != null) {
                            C43971wW.A01(c43971wW, str, c43971wW.A07);
                        }
                        C34871er.A0D(c34871er, false);
                        return;
                    }
                    str2 = "fbUserSession";
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            }
        };
        this.A1I = AbstractC35081fI.A00(this, new C62212rr(this, 0));
        this.A1H = new C35161fQ();
        this.A1L = new C0VW(true);
        this.A1K = new C0VW(false);
        this.A1J = AnonymousClass016.A00(num, new C2r6(this, 45));
    }

    private final int A01() {
        return ((Number) this.A1Q.getValue()).intValue();
    }

    public static final MessagingPerformanceLogger A02(C34871er c34871er) {
        return (MessagingPerformanceLogger) c34871er.A1N.A00.get();
    }

    public static final MigColorScheme A03(C34871er c34871er) {
        MigColorScheme migColorScheme = c34871er.A0Y;
        if (migColorScheme != null) {
            return migColorScheme;
        }
        C24750yX.A0O("colorScheme");
        throw C0RU.createAndThrow();
    }

    public static final BetterRecyclerView A04(C34871er c34871er) {
        BetterRecyclerView betterRecyclerView = c34871er.A0a;
        if (betterRecyclerView != null) {
            return betterRecyclerView;
        }
        throw C18N.A0j();
    }

    public static final void A05(ViewGroup viewGroup, C34871er c34871er) {
        if (c34871er.A0L == null || c34871er.A0e != null) {
            return;
        }
        C41681s6 c41681s6 = new C41681s6(c34871er.requireContext());
        C34921ew c34921ew = c34871er.A0n;
        C24750yX.A0G(c34921ew, 1);
        C37311jI c37311jI = (C37311jI) c34921ew.A00(68240);
        C45051yQ c45051yQ = (C45051yQ) c34871er.A1J.getValue();
        MigColorScheme migColorSchemeA03 = c34871er.A0Y;
        if (migColorSchemeA03 == null) {
            migColorSchemeA03 = A03(c34871er);
        }
        C35521g8 c35521g8 = c34871er.A0O;
        if (c35521g8 == null) {
            throw C18N.A0j();
        }
        c34871er.A0e = LithoView.A04(c41681s6, ComponentTree.A01(c45051yQ.A00(c41681s6, c35521g8.A01(), migColorSchemeA03, c37311jI.A01), c41681s6).A00());
        viewGroup.addView(c34871er.A0e, new ViewGroup.LayoutParams(-1, -2));
    }

    public static final void A06(C34871er c34871er) {
        if (c34871er.A0m) {
            c34871er.A0m = false;
            ((C30041Ly) c34871er.A0q.A00.get()).A02(c34871er.A1P);
            ((C37851kJ) c34871er.A0y.A00.get()).A01();
        }
    }

    public static final void A07(C34871er c34871er) {
        ViewGroup viewGroup = c34871er.A08;
        if (viewGroup != null) {
            View view = c34871er.A06;
            A08(c34871er);
            if (view != null) {
                viewGroup.removeView(view);
                c34871er.A06 = null;
                c34871er.A0R = null;
            }
            C44591xc c44591xc = c34871er.A0G;
            if (c44591xc != null) {
                SwipeRefreshLayout swipeRefreshLayout = c44591xc.A01;
                if (swipeRefreshLayout.getVisibility() != 0) {
                    swipeRefreshLayout.setVisibility(0);
                }
            }
        }
    }

    public static final void A08(C34871er c34871er) {
        View view;
        ViewGroup viewGroup = c34871er.A08;
        if (viewGroup == null || (view = c34871er.A0e) == null) {
            return;
        }
        viewGroup.removeView(view);
        c34871er.A0e = null;
    }

    public static final void A09(C34871er c34871er) {
        if (c34871er.mUserVisibleHint && c34871er.isVisible()) {
            Fragment fragment = c34871er.mParentFragment;
            if (fragment == null || !fragment.isHidden()) {
                C35211fZ c35211fZ = c34871er.A0D;
                if (c35211fZ != null) {
                    C81163pn c81163pn = c35211fZ.A03.A00;
                    if (c81163pn != null) {
                        c81163pn.A03("thread_list");
                    }
                    C35521g8 c35521g8 = c34871er.A0O;
                    if (c35521g8 == null) {
                        throw C18N.A0j();
                    }
                    C37091iv c37091iv = (C37091iv) c35521g8.A00().A00.A02(null, C37091iv.class);
                    if (c37091iv == null) {
                        return;
                    }
                    C35211fZ c35211fZ2 = c34871er.A0D;
                    if (c35211fZ2 != null) {
                        c35211fZ2.A07("data_fetch_disposition", c37091iv.A01);
                        return;
                    }
                }
                C24750yX.A0O("messagingAnalyticsLogger");
                throw C0RU.createAndThrow();
            }
        }
    }

    public static final void A0A(C34871er c34871er) {
        LinearLayoutManager linearLayoutManager;
        C44481xR c44481xR;
        BetterRecyclerView betterRecyclerViewA04 = c34871er.A0a;
        if (betterRecyclerViewA04 == null) {
            betterRecyclerViewA04 = A04(c34871er);
        }
        AbstractC882949k abstractC882949k = ((RecyclerView) betterRecyclerViewA04).A0K;
        if (!(abstractC882949k instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) abstractC882949k) == null || (c44481xR = c34871er.A0i) == null) {
            return;
        }
        c44481xR.A0O(linearLayoutManager.A1r(), linearLayoutManager.A1t(), linearLayoutManager.A1q(), linearLayoutManager.A1s(), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x00b7 A[PHI: r9
      0x00b7: PHI (r9v1 java.lang.String) = 
      (r9v0 java.lang.String)
      (r9v0 java.lang.String)
      (r9v0 java.lang.String)
      (r9v3 java.lang.String)
      (r9v4 java.lang.String)
     binds: [B:89:0x000c, B:91:0x001d, B:108:0x0077, B:123:0x00c5, B:117:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0B(C34871er c34871er, C35581gE c35581gE, String str, boolean z) {
        C44661xj c44661xj;
        C44481xR c44481xR = c34871er.A0i;
        if (c44481xR != null) {
            MessagingPerformanceLogger messagingPerformanceLoggerA02 = A02(c34871er);
            String str2 = "fbUserSession";
            if (c34871er.A09 != null) {
                messagingPerformanceLoggerA02.A0i("InboxFragment_updateSectionTree");
                Object obj = c34871er.A15.A00.get();
                if (c34871er.A09 != null) {
                    synchronized (obj) {
                    }
                    synchronized (c34871er.A16.A00.get()) {
                    }
                    C33901cz c33901cz = c35581gE.A00;
                    String str3 = (String) c33901cz.A02("data_instance_key", null);
                    if (str3 != null) {
                        C1ON.A00().Cjl(new OnInboxDataRenderStart(z, str, str3));
                    }
                    C44791xx c44791xx = c34871er.A0I;
                    if (c44791xx != null) {
                        c44791xx.A04(c35581gE.A01);
                    }
                    ImmutableList immutableList = c35581gE.A01;
                    int i = 0;
                    if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                        Iterator<E> it = immutableList.iterator();
                        while (it.hasNext()) {
                            if ((it.next() instanceof C29B) && (i = i + 1) < 0) {
                                AbstractC16250gj.A1K();
                                break;
                            }
                        }
                    }
                    c34871er.A00 = i;
                    C34921ew c34921ew = c34871er.A0n;
                    C24750yX.A0G(c34921ew, 1);
                    C37311jI c37311jI = (C37311jI) c34921ew.A00(68240);
                    C45011yM c45011yM = new C45011yM();
                    C45021yN c45021yN = new C45021yN();
                    FbUserSession fbUserSession = c34871er.A09;
                    if (fbUserSession != null) {
                        c45021yN.A00 = fbUserSession;
                        c45021yN.A09 = immutableList;
                        C4KC c4kc = c34871er.A0N;
                        if (c4kc == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c45021yN.A05 = c4kc;
                        c45021yN.A01 = c34871er.A0I;
                        C44941yE c44941yE = c34871er.A0L;
                        if (c44941yE == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c45021yN.A02 = c44941yE;
                        C35521g8 c35521g8 = c34871er.A0O;
                        if (c35521g8 == null) {
                            throw C18N.A0j();
                        }
                        c45021yN.A06 = c35521g8.A01();
                        c45021yN.A04 = (C45051yQ) c34871er.A1J.getValue();
                        c45021yN.A03 = ((C43971wW) c34871er.A1A.A00.get()).A0H;
                        MigColorScheme migColorScheme = c34871er.A0Y;
                        if (migColorScheme == null) {
                            str2 = "colorScheme";
                        } else {
                            c45021yN.A07 = migColorScheme;
                            InterfaceC875945w interfaceC875945w = c34871er.A0b;
                            if (interfaceC875945w != null) {
                                c45021yN.A08 = interfaceC875945w;
                                c45021yN.A0B = c37311jI.A01;
                                c45021yN.A0A = (String) c33901cz.A02("data_instance_key", null);
                                c45011yM.A00 = c45021yN;
                                MigColorScheme migColorSchemeA03 = c34871er.A0Y;
                                if (migColorSchemeA03 == null) {
                                    migColorSchemeA03 = A03(c34871er);
                                }
                                c45011yM.A01 = migColorSchemeA03;
                                if (z) {
                                    c44481xR.A0S(c45011yM);
                                } else {
                                    c44481xR.A0R(c45011yM);
                                }
                                C4GG it2 = immutableList.iterator();
                                C24750yX.A0C(it2);
                                while (it2.hasNext()) {
                                    InterfaceC877646s interfaceC877646s = (InterfaceC877646s) it2.next();
                                    if ((interfaceC877646s instanceof C29B) && (c44661xj = c34871er.A0j) != null) {
                                        c44661xj.A0f(((C29B) interfaceC877646s).A01);
                                    }
                                }
                                return;
                            }
                            str2 = "publisher";
                        }
                    }
                    C24750yX.A0O(str2);
                } else {
                    C24750yX.A0O(str2);
                }
            }
            throw C0RU.createAndThrow();
        }
    }

    public static final void A0C(C34871er c34871er, EnumC28201Db enumC28201Db) {
        C35521g8 c35521g8 = c34871er.A0O;
        if (c35521g8 == null) {
            throw C18N.A0j();
        }
        EnumC28201Db enumC28201Db2 = EnumC28201Db.A0I;
        EnumC28011By enumC28011By = enumC28201Db == enumC28201Db2 ? EnumC28011By.A0V : EnumC28011By.A0M;
        C35541gA c35541gA = c35521g8.A07;
        if (enumC28201Db == enumC28201Db2) {
            enumC28011By = EnumC28011By.A0V;
        }
        C02M.A05("InboxLoaderCoordinator.setFolderAndFilter", 623176977);
        try {
            C35651gL c35651gL = c35541gA.A01;
            if (c35651gL == null) {
                C24750yX.A0O("itemSupplierPluginLifecycle");
                throw C0RU.createAndThrow();
            }
            C35641gK c35641gKA00 = C35651gL.A00(c35651gL);
            Long l = c35641gKA00.A04;
            String str = c35641gKA00.A05;
            HeterogeneousMap heterogeneousMap = c35641gKA00.A03;
            ThreadKey threadKey = c35641gKA00.A02;
            HashSet hashSetA0y = C18N.A0y(c35641gKA00.A06);
            HashSet hashSetA0s = C18P.A0s("threadTypeFilter", hashSetA0y, hashSetA0y);
            if (!hashSetA0s.contains("folderName")) {
                hashSetA0s = C18O.A0s("folderName", hashSetA0s);
            }
            c35651gL.A05(new C35641gK(enumC28011By, enumC28201Db, threadKey, heterogeneousMap, l, str, hashSetA0s, true));
            C02M.A00(1060649396);
        } catch (Throwable th) {
            C02M.A00(-1917624660);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0D(final C34871er c34871er, boolean z) {
        boolean z2;
        FbUserSession fbUserSession;
        C271818c c271818c = new C271818c(67327);
        if (!z) {
            c271818c.get();
            if (c34871er.A09 != null) {
                if (C34781ei.A0O() && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342164061598729420L)) {
                    c271818c.get();
                    if (c34871er.A09 != null) {
                        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052383134911L);
                        C50932Nd c50932Nd = (C50932Nd) c271818c.get();
                        if (c34871er.A09 != null) {
                            int i = c34871er.A04;
                            int i2 = c34871er.A03;
                            boolean zAc42 = false;
                            if (i >= ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624387987605089L)) && i <= ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624387987736163L)) && i2 >= ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624387987670626L)) && i2 <= ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624387987801700L))) {
                                C45401z8 c45401z8 = c50932Nd.A00;
                                if ((!DateUtils.isToday(C45401z8.A03(c45401z8).AxM(C45401z8.A05(c45401z8).A00("inbox_summary_fab_flyout_impression_timestamp"), 0L)) ? 0 : C45401z8.A03(c45401z8).Atr(C45401z8.A05(c45401z8).A00("inbox_summary_fab_flyout_impression_count"), 0)) <= ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624387987932773L))) {
                                    zAc42 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342913010705672L);
                                }
                            }
                            c271818c.get();
                            if (c34871er.A09 != null) {
                                boolean zAc43 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052386608344L);
                                if (zAc42) {
                                    C35161fQ c35161fQ = c34871er.A1H;
                                    String strA0t = C18N.A0t(c34871er.requireContext(), 2132018273);
                                    String strA0t2 = C18N.A0t(c34871er.requireContext(), 2132018274);
                                    C0WC c0wc = c35161fQ.A00;
                                    c0wc.D60(new C35171fR(((C35171fR) c0wc.getValue()).A00, C2OO.SUMMARIZE_INBOX_FNF_MESSAGES, strA0t, strA0t2, "2263850177381379"));
                                } else {
                                    if (zAc43) {
                                        final String string = c34871er.requireContext().getString(2132018275);
                                        C24750yX.A0C(string);
                                        Runnable runnable = new Runnable() { // from class: X.42c
                                            public static final String __redex_internal_original_name = "InboxFragment$addAiFabIfYouCan$qpMetaAiFabTextRunnable$1";

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                final C34871er c34871er2 = this.A00;
                                                CallerContext callerContext = C34871er.A1R;
                                                FbUserSession fbUserSession2 = c34871er2.A09;
                                                if (fbUserSession2 == null) {
                                                    C24750yX.A0O("fbUserSession");
                                                    throw C0RU.createAndThrow();
                                                }
                                                final C23Q c23q = (C23Q) C1C7.A02(null, fbUserSession2, 115545);
                                                ListenableFuture listenableFutureA02 = c23q.A02(new InterstitialTrigger(21, (String) null), 12858);
                                                final String str = string;
                                                C273418w.A0J(c34871er2.A0p, new C4LW() { // from class: X.3VB
                                                    @Override // p000X.C4LW
                                                    public void onFailure(Throwable th) {
                                                        C24750yX.A0G(th, 0);
                                                        C18960nH.A0N(C34871er.__redex_internal_original_name, th.getMessage(), "Failed to fetch Msys Interstitial");
                                                        C34871er c34871er3 = c34871er2;
                                                        CallerContext callerContext2 = C34871er.A1R;
                                                        c34871er3.A1H.A00(str);
                                                        c34871er3.A1K.D60(true);
                                                    }

                                                    @Override // p000X.C4LW
                                                    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                                                        ECS ecs = (ECS) obj;
                                                        if (ecs == null || C18N.A04(ecs) == 0) {
                                                            C34871er c34871er3 = c34871er2;
                                                            CallerContext callerContext2 = C34871er.A1R;
                                                            c34871er3.A1H.A00(str);
                                                        } else {
                                                            String string2 = ecs.mResultSet.getString(0, 4);
                                                            Long nullableLong = ecs.mResultSet.getNullableLong(0, 9);
                                                            String string3 = ecs.mResultSet.getString(0, 10);
                                                            c23q.A04(null, null, ecs.mResultSet.getLong(0, 0));
                                                            if (string2 != null && string2.length() != 0 && string3 != null && string3.length() != 0) {
                                                                C34871er c34871er4 = c34871er2;
                                                                CallerContext callerContext3 = C34871er.A1R;
                                                                C35161fQ c35161fQ2 = c34871er4.A1H;
                                                                BTP btp = new BTP(EnumC198429Yx.META_AI_FAB_HINT, nullableLong);
                                                                C0WC c0wc2 = c35161fQ2.A00;
                                                                C35171fR c35171fR = (C35171fR) c0wc2.getValue();
                                                                c0wc2.D60(new C35171fR(btp, c35171fR.A01, string2, string3, c35171fR.A02));
                                                            }
                                                        }
                                                        C34871er c34871er5 = c34871er2;
                                                        CallerContext callerContext4 = C34871er.A1R;
                                                        c34871er5.A1K.D60(AnonymousClass001.A0K());
                                                    }
                                                }, listenableFutureA02);
                                            }
                                        };
                                        C1IT c1it = (C1IT) C272118f.A01(67028);
                                        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
                                        c1i7.A01 = runnable;
                                        c1i7.A03("MetaAiFabInbox");
                                        c1i7.A02("ForUiThread");
                                        c1it.A03(c1i7.A01(), "ReplaceExisting");
                                    } else if (zAc4) {
                                        C35161fQ c35161fQ2 = c34871er.A1H;
                                        String string2 = c34871er.requireContext().getString(2132018275);
                                        C24750yX.A0C(string2);
                                        c35161fQ2.A00(string2);
                                    }
                                    z2 = false;
                                    C50952Nf c50952Nf = C50952Nf.A00;
                                    C41681s6 c41681s6 = new C41681s6(c34871er.requireContext());
                                    MigColorScheme migColorSchemeA03 = A03(c34871er);
                                    fbUserSession = c34871er.A09;
                                    if (fbUserSession != null) {
                                        C0X0 c0x0 = c34871er.mFragmentManager;
                                        C24750yX.A0C(c0x0);
                                        C26u c26uA01 = c50952Nf.A01(c0x0, fbUserSession, c41681s6, (C50932Nd) c271818c.get(), EnumC28021Bz.A0B, migColorSchemeA03, c34871er.A1H.A01, zAc43 ? c34871er.A1K : null, c34871er.A1L, z2);
                                        if (c34871er.A0g == null) {
                                            View viewA02 = AbstractC07540Bh.A02(c34871er.mView, R.id._name_removed__res_0x7f0b07fb);
                                            C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
                                            c34871er.A0g = (LithoView) C43961wV.A00((ViewStub) viewA02).A01();
                                        }
                                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                                        layoutParams.addRule(21);
                                        layoutParams.addRule(11);
                                        layoutParams.addRule(12);
                                        layoutParams.setMarginEnd((int) c34871er.requireContext().getResources().getDimension(2132344832));
                                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) c34871er.requireContext().getResources().getDimension(2132344832);
                                        LithoView lithoView = c34871er.A0g;
                                        if (lithoView != null) {
                                            lithoView.A10(c26uA01.A00);
                                        }
                                        LithoView lithoView2 = c34871er.A0g;
                                        if (lithoView2 != null) {
                                            lithoView2.setLayoutParams(layoutParams);
                                        }
                                        LithoView lithoView3 = c34871er.A0g;
                                        if (lithoView3 != null) {
                                            lithoView3.setVisibility(0);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                z2 = true;
                                C50952Nf c50952Nf2 = C50952Nf.A00;
                                C41681s6 c41681s62 = new C41681s6(c34871er.requireContext());
                                MigColorScheme migColorSchemeA032 = A03(c34871er);
                                fbUserSession = c34871er.A09;
                                if (fbUserSession != null) {
                                }
                            }
                        }
                    }
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        LithoView lithoView4 = c34871er.A0g;
        if (lithoView4 != null) {
            lithoView4.setVisibility(8);
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1A() {
        super.A1A();
        MessagingPerformanceLogger messagingPerformanceLoggerA02 = A02(this);
        if (this.A09 != null) {
            messagingPerformanceLoggerA02.A0i("InboxFragment_onResume_end");
            C2B0 c2b0 = (C2B0) this.A19.A00.get();
            FbUserSession fbUserSession = this.A09;
            if (fbUserSession != null) {
                c2b0.A01(fbUserSession);
                AbstractC272018e.A05(67335);
                C2B8 c2b8 = C2B8.A0O;
                FbUserSession fbUserSession2 = this.A09;
                if (fbUserSession2 != null) {
                    new C2BJ(requireContext().getApplicationContext(), fbUserSession2, c2b8).A04();
                    return;
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1B() {
        super.A1B();
        MessagingPerformanceLogger messagingPerformanceLoggerA02 = A02(this);
        if (this.A09 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        messagingPerformanceLoggerA02.A0i("InboxFragment_onStart_end");
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1H() {
        super.A1H();
        C35441fy c35441fy = (C35441fy) this.A1C.A00.get();
        if (this.A09 != null) {
            InterfaceC875945w interfaceC875945w = (InterfaceC875945w) c35441fy.A01.getValue();
            String str = c35441fy.A00;
            C24750yX.A0G(str, 1);
            interfaceC875945w.Cjl(new FragmentResume(AbstractC10760Rg.A0Z(str, "/fragment/resume"), "_start"));
            MessagingPerformanceLogger messagingPerformanceLoggerA02 = A02(this);
            if (this.A09 != null) {
                messagingPerformanceLoggerA02.A0i("InboxFragment_onResume_begin");
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1I() {
        super.A1I();
        MessagingPerformanceLogger messagingPerformanceLoggerA02 = A02(this);
        if (this.A09 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        messagingPerformanceLoggerA02.A0i("InboxFragment_onStart_begin");
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1M(Bundle bundle) {
        super.A1M(bundle);
        MessagingPerformanceLogger messagingPerformanceLoggerA02 = A02(this);
        if (this.A09 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        messagingPerformanceLoggerA02.A0i("InboxFragment_onCreate_begin");
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        C0X0 c0x0;
        Fragment fragment;
        super.A1P(z, z2);
        A09(this);
        boolean z3 = z && ((fragment = this.mParentFragment) == null || !fragment.isHidden());
        C44791xx c44791xx = this.A0I;
        if (c44791xx != null) {
            c44791xx.A06(z3);
        }
        if (z) {
            return;
        }
        C35311fl c35311fl = this.A0K;
        if (c35311fl == null) {
            C24750yX.A0O("inboxItemTypeLoggingHelper");
            throw C0RU.createAndThrow();
        }
        c35311fl.A01.A08();
        c35311fl.A00.A08();
        if (!z2 || (c0x0 = this.mFragmentManager) == null) {
            return;
        }
        Fragment fragmentA0a = c0x0.A0a("ignore_messages_dialog_fragment");
        if (fragmentA0a instanceof C09Z) {
            ((C09Z) fragmentA0a).A0z();
        }
        Fragment fragmentA0a2 = c0x0.A0a("deleteThreadDialog");
        if (fragmentA0a2 instanceof C09Z) {
            ((C09Z) fragmentA0a2).A0z();
        }
        Fragment fragmentA0a3 = c0x0.A0a("notificationSettingsDialog");
        if (fragmentA0a3 instanceof C09Z) {
            ((C09Z) fragmentA0a3).A0z();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0142  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        String str;
        AbstractC272018e.A05(67414);
        Context context = this.A05;
        if (context == null) {
            str = "themedContext";
        } else {
            FbUserSession fbUserSession = this.A09;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                C34921ew c34921ew = this.A0n;
                ImmutableList immutableListM412of = ImmutableList.m412of((Object) EnumC35341fo.A02, (Object) EnumC35341fo.A0A);
                InterfaceC875945w interfaceC875945w = this.A0b;
                if (interfaceC875945w != null) {
                    C35521g8 c35521g8 = new C35521g8(context, fbUserSession, this, c34921ew, interfaceC875945w, immutableListM412of);
                    this.A0O = c35521g8;
                    c35521g8.A07.observe(this, new ECN(new C61792r9(this, 18), 3));
                    C35521g8 c35521g82 = this.A0O;
                    if (c35521g82 == null) {
                        throw C18N.A0j();
                    }
                    c35521g82.A09.observe(this, new ECN(new C61792r9(this, 19), 3));
                    C35521g8 c35521g83 = this.A0O;
                    if (c35521g83 == null) {
                        throw C18N.A0j();
                    }
                    C37691jz c37691jz = c35521g83.A08;
                    C35101fK c35101fK = this.A1I;
                    c37691jz.observe(c35101fK, new C63522uB(this, 1));
                    C35521g8 c35521g84 = this.A0O;
                    if (c35521g84 == null) {
                        throw C18N.A0j();
                    }
                    C24750yX.A0G(c35101fK, 0);
                    AbstractC272018e.A05(67379);
                    new C37741k8(c35521g84.A02, c35521g84.A01).A00(c35101fK);
                    super.setUserVisibleHint(false);
                    this.A0N = new C4KC() { // from class: X.1kE
                        public C37801kE() {
                        }

                        @Override // p000X.C4KC
                        public void CUE() {
                            C34871er c34871er = this.A00;
                            CallerContext callerContext = C34871er.A1R;
                            C37851kJ c37851kJ = (C37851kJ) c34871er.A0y.A00.get();
                            if (c34871er.A09 != null) {
                                if (!c37851kJ.A02.A00()) {
                                    InterfaceC875945w interfaceC875945w2 = c37851kJ.A01;
                                    if (interfaceC875945w2 == null) {
                                        C24750yX.A0O("publisher");
                                    } else {
                                        interfaceC875945w2.Cjl(RequestLoadMoreData.A00);
                                    }
                                }
                                C35521g8 c35521g85 = c34871er.A0O;
                                if (c35521g85 == null) {
                                    throw C18N.A0j();
                                }
                                c35521g85.A04();
                                return;
                            }
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                    };
                    A02(this).A02 = new C37811kF(this);
                    A02(this).A0Q(5505045, A01(), "onFragmentCreate");
                    A02(this).A0R(5505045, A01(), (short) 44);
                    C35301fk c35301fk = this.A0X;
                    if (c35301fk != null) {
                        c35301fk.A00(this.A1O);
                        Context context2 = this.A05;
                        if (context2 != null) {
                            FbUserSession fbUserSession2 = this.A09;
                            str = "fbUserSession";
                            if (fbUserSession2 != null) {
                                this.A0V = new C37841kI((C37821kG) C1Y5.A00("com_facebook_messaging_threadlist_plugins_interfaces_listobserver_ThreadListObserverInterfaceSpec", "Observers", new Object[]{context2, fbUserSession2}));
                                C37851kJ c37851kJ = (C37851kJ) this.A0y.A00.get();
                                Context context3 = this.A05;
                                if (context3 != null) {
                                    InterfaceC875945w interfaceC875945w2 = this.A0b;
                                    if (interfaceC875945w2 != null) {
                                        FbUserSession fbUserSession3 = this.A09;
                                        if (fbUserSession3 != null) {
                                            c37851kJ.A02(context3, fbUserSession3, this, c34921ew, new C4B2() { // from class: X.1kK
                                                public C37861kK() {
                                                }

                                                @Override // p000X.C4B2
                                                public final void AEV(EnumC28201Db enumC28201Db) {
                                                    C34871er c34871er = this.A00;
                                                    C34871er.A0C(c34871er, enumC28201Db);
                                                    C33941d3 c33941d3 = c34871er.A0Q;
                                                    if (c33941d3 != null) {
                                                        C33891cx c33891cx = c33941d3.A00;
                                                        if (c33891cx.A0B != null) {
                                                            C33891cx.A0G(c33891cx);
                                                        }
                                                    }
                                                }
                                            }, interfaceC875945w2);
                                            C35401fu c35401fu = this.A0F;
                                            if (c35401fu == null) {
                                                str = "inboxFilterTypeHandler";
                                            } else {
                                                c35401fu.A00 = new AnonymousClass489() { // from class: X.1kO
                                                    public C37901kO() {
                                                    }

                                                    @Override // p000X.AnonymousClass489
                                                    public void AEW(EnumC28201Db enumC28201Db) {
                                                        C34871er c34871er = this.A00;
                                                        CallerContext callerContext = C34871er.A1R;
                                                        C35521g8 c35521g85 = c34871er.A0O;
                                                        if (c35521g85 == null) {
                                                            throw C18N.A0j();
                                                        }
                                                        c35521g85.A06(enumC28201Db);
                                                        InterfaceC875945w interfaceC875945w3 = c34871er.A0b;
                                                        if (interfaceC875945w3 == null) {
                                                            C24750yX.A0O("publisher");
                                                            throw C0RU.createAndThrow();
                                                        }
                                                        OnThreadTypeFilterChanged onThreadTypeFilterChanged = new OnThreadTypeFilterChanged();
                                                        onThreadTypeFilterChanged.A00 = enumC28201Db;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        interfaceC875945w3.Cjl(onThreadTypeFilterChanged);
                                                        C48c c48cA0A = C273418w.A0A(c34871er.A0s);
                                                        c48cA0A.Ck8(C1DM.A4w, enumC28201Db.value);
                                                        c48cA0A.commit();
                                                    }
                                                };
                                                if (A1W()) {
                                                    this.A0f = C09a.A00().A05().A08(new C0NP() { // from class: X.1kP
                                                        public C37911kP() {
                                                        }

                                                        @Override // p000X.C0NP
                                                        public /* bridge */ /* synthetic */ void Bnz(Object obj) {
                                                            ActivityResult activityResult = (ActivityResult) obj;
                                                            C34871er c34871er = this.A00;
                                                            CallerContext callerContext = C34871er.A1R;
                                                            InterfaceC875945w interfaceC875945w3 = c34871er.A0b;
                                                            if (interfaceC875945w3 == null) {
                                                                C24750yX.A0O("publisher");
                                                                throw C0RU.createAndThrow();
                                                            }
                                                            C24750yX.A0F(activityResult);
                                                            interfaceC875945w3.Cjl(new OnActivityResult(activityResult));
                                                        }
                                                    }, this, new C069708t());
                                                }
                                                MessagingPerformanceLogger messagingPerformanceLoggerA02 = A02(this);
                                                if (this.A09 != null) {
                                                    if (messagingPerformanceLoggerA02.A0b) {
                                                        messagingPerformanceLoggerA02.A0i("InboxFragment_onCreate_end");
                                                        return;
                                                    }
                                                    return;
                                                }
                                            }
                                        }
                                    } else {
                                        str = "publisher";
                                    }
                                }
                            }
                        }
                        C24750yX.A0O("themedContext");
                        throw C0RU.createAndThrow();
                    }
                    str = "migColorSchemeUpdateAnnouncer";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        String str = A1R.A02;
        return str == null ? XplatRemoteAsset.UNKNOWN : str;
    }

    @Override // p000X.InterfaceC89534Fq
    public boolean Baz() {
        BetterRecyclerView betterRecyclerView = this.A0a;
        return betterRecyclerView == null || !betterRecyclerView.canScrollVertically(-1);
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        return false;
    }

    @Override // p000X.InterfaceC89534Fq
    public void CuF() {
        C44291x3 c44291x3 = this.A0C;
        if (c44291x3 != null) {
            int iAUL = c44291x3.A0T.AUL();
            int iAUP = ((c44291x3.A0T.AUP() - iAUL) + 1) * 2;
            if (iAUL > iAUP) {
                A04(this).A0w(iAUP);
            }
            A04(this).A0z(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-1494632642);
        super.onActivityCreated(bundle);
        setHasOptionsMenu(true);
        A02(this).A0R(5505045, A01(), (short) 46);
        C0DX.A08(-657689276, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        if (this.A05 == null) {
            Context contextRequireContext = requireContext();
            C35191fX.A00.getValue();
            this.A05 = new ContextThemeWrapper(contextRequireContext, C01942._name_removed__res_0x7f1f0368);
            C34921ew c34921ew = this.A0n;
            c34921ew.A00 = contextRequireContext;
            C02M.A05("InboxFragment.injectMe", 1731580920);
            try {
                this.A0Y = (MigColorScheme) this.A1G.A00.get();
                this.A09 = ((C19p) this.A0t.A00.get()).A02();
                this.A0D = (C35211fZ) AbstractC272018e.A05(67794);
                this.A0B = (C61612qq) AbstractC272018e.A05(16922);
                this.A0J = (C35241fd) AbstractC272018e.A05(65895);
                FbUserSession fbUserSession = this.A09;
                String str = "fbUserSession";
                if (fbUserSession != null) {
                    this.A0U = (C35251fe) C1C7.A01(null, null, fbUserSession, 68122);
                    FbUserSession fbUserSession2 = this.A09;
                    if (fbUserSession2 != null) {
                        this.A0X = (C35301fk) C1C7.A01(null, null, fbUserSession2, 68397);
                        FbUserSession fbUserSession3 = this.A09;
                        if (fbUserSession3 != null) {
                            this.A0K = (C35311fl) C1C7.A01(null, null, fbUserSession3, 67964);
                            FbUserSession fbUserSession4 = this.A09;
                            if (fbUserSession4 != null) {
                                this.A0W = (C35321fm) C1C7.A01(null, null, fbUserSession4, 68260);
                                FbUserSession fbUserSession5 = this.A09;
                                if (fbUserSession5 != null) {
                                    this.A0E = (C35331fn) C1C7.A01(null, null, fbUserSession5, 69567);
                                    FbUserSession fbUserSession6 = this.A09;
                                    if (fbUserSession6 != null) {
                                        this.A0b = AbstractC35351fp.A00(contextRequireContext, fbUserSession6, c34921ew, null, EnumC35341fo.A0A);
                                        if (this.A05 == null) {
                                            str = "themedContext";
                                        } else {
                                            this.A0F = (C35401fu) c34921ew.A00(69568);
                                            this.A0A = AbstractC35411fv.A00(contextRequireContext, new C61792r9(this, 17));
                                            FbUserSession fbUserSession7 = this.A09;
                                            if (fbUserSession7 != null) {
                                                this.A0T = (C35421fw) C1C7.A01(null, null, fbUserSession7, 67433);
                                                C02M.A00(1720892014);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            } catch (Throwable th) {
                C02M.A00(-320397241);
                throw th;
            }
        }
        C35441fy c35441fy = (C35441fy) this.A1C.A00.get();
        A1T(c35441fy);
        c35441fy.A00 = "inbox";
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i, boolean z, int i2) {
        FbUserSession fbUserSession = this.A09;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) ((C79553mp) C1C7.A01(null, null, fbUserSession, 68591)).A00;
        if (!mobileConfigUnsafeContext.Ac4(72343239427892998L)) {
            return null;
        }
        long jAxI = mobileConfigUnsafeContext.AxI(72624714404988616L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
        alphaAnimation.setDuration(jAxI);
        return alphaAnimation;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2099102906);
        C24750yX.A0G(layoutInflater, 0);
        this.A0Y = (MigColorScheme) this.A1G.A00.get();
        MessagingPerformanceLogger messagingPerformanceLoggerA02 = A02(this);
        String str = "fbUserSession";
        if (this.A09 == null) {
            C24750yX.A0O(str);
        } else {
            if (messagingPerformanceLoggerA02.A0b) {
                messagingPerformanceLoggerA02.A0i("InboxFragment_onCreateView");
            }
            A02(this).A0Q(5505045, A01(), "onCreateView");
            C41001qk c41001qk = (C41001qk) C272118f.A01(65930);
            Context context = this.A05;
            if (context == null) {
                str = "themedContext";
            } else {
                LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(context);
                C35251fe c35251fe = this.A0U;
                if (c35251fe == null) {
                    str = "simpleBackgroundInflater";
                } else if (layoutInflaterCloneInContext == null) {
                    C24750yX.A08();
                } else {
                    View viewA00 = c35251fe.A00(layoutInflaterCloneInContext, viewGroup, c41001qk);
                    A02(this).A0R(5505045, A01(), (short) 45);
                    this.A11.A00.get();
                    if (this.A09 != null) {
                        C0DX.A08(476882540, iA02);
                        return viewA00;
                    }
                }
            }
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        String str;
        int iA02 = C0DX.A02(-284797909);
        super.onDestroy();
        C35401fu c35401fu = this.A0F;
        if (c35401fu == null) {
            str = "inboxFilterTypeHandler";
        } else {
            c35401fu.A00 = null;
            ((C40391pZ) C272118f.A01(66962)).A00 = null;
            C35331fn c35331fn = this.A0E;
            str = "inboxFilterStatusManager";
            if (c35331fn != null) {
                c35331fn.A00 = EnumC28201Db.A02;
                c35331fn.A01 = false;
                ((C30041Ly) C273418w.A0D(this.A0q)).A02(this.A1P);
                C35301fk c35301fk = this.A0X;
                if (c35301fk != null) {
                    c35301fk.A01(this.A1O);
                    A02(this).A02 = null;
                    C44941yE c44941yE = this.A0L;
                    if (c44941yE != null) {
                        C44961yG c44961yG = c44941yE.A00.A00.A00;
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        C1YE c1ye = c44961yG.A1O;
                        c1ye.A05("messaging.inbox.itemviewbinder.ItemViewBinderInterfaceSpec", "onFragmentDestroy");
                        try {
                            if (C44961yG.A0M(c44961yG)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.inboxsubtabs.subtabs.itemviewbinder.InboxSubtabsItemViewBinderImplementation", "onFragmentDestroy");
                                try {
                                    try {
                                        C0K4 c0k4 = c44961yG.A0K.A0I;
                                        if (c0k4.isInitialized()) {
                                            ((C4EB) c0k4.getValue()).DGl();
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
                    A1U((AbstractC90684La) C273418w.A0D(this.A1C));
                    C0DX.A08(-1039716023, iA02);
                    return;
                }
                str = "migColorSchemeUpdateAnnouncer";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1525897469);
        this.A0G = null;
        LithoView lithoView = this.A0g;
        if (lithoView != null) {
            lithoView.A0y();
        }
        LithoView lithoView2 = this.A0g;
        if (lithoView2 != null) {
            lithoView2.A0m();
        }
        LithoView lithoView3 = this.A0g;
        if (lithoView3 != null) {
            lithoView3.A13(null);
        }
        View view = this.A0e;
        if (view instanceof LithoView) {
            C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.litho.LithoView");
            ((BaseMountingView) view).A0m();
            View view2 = this.A0e;
            C24750yX.A0K(view2, "null cannot be cast to non-null type com.facebook.litho.LithoView");
            ((LithoView) view2).A13(null);
        }
        this.A0e = null;
        C44291x3 c44291x3 = this.A0C;
        if (c44291x3 != null) {
            c44291x3.AO1();
        }
        C44481xR c44481xR = this.A0i;
        if (c44481xR != null) {
            c44481xR.A0N();
        }
        BetterRecyclerView betterRecyclerView = this.A0a;
        if (betterRecyclerView != null) {
            betterRecyclerView.A03 = null;
        }
        C35421fw c35421fw = this.A0T;
        if (c35421fw == null) {
            C24750yX.A0O("groupCreationObserver");
            throw C0RU.createAndThrow();
        }
        requireContext();
        C273418w c273418wA02 = AbstractC29061Hl.A02(c35421fw.A01, 16585);
        AbstractC63362tn abstractC63362tn = c35421fw.A00;
        if (abstractC63362tn != null) {
            AbstractC45281yp.A01(abstractC63362tn, (C4GJ) C273418w.A0D(c273418wA02));
            c35421fw.A00 = null;
        }
        this.A0g = null;
        this.A0H = null;
        super.onDestroyView();
        C0DX.A08(-1608649476, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            return;
        }
        FbUserSession fbUserSession = this.A09;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C5UK c5uk = (C5UK) ((C5TV) C1C7.A01(null, null, fbUserSession, 49281)).A0E.get();
        c5uk.A0I = null;
        c5uk.A03 = null;
        c5uk.A0E = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0077  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPause() {
        C44791xx c44791xx;
        C35521g8 c35521g8;
        String str;
        int iA02 = C0DX.A02(-39443108);
        C35251fe c35251fe = this.A0U;
        if (c35251fe == null) {
            str = "simpleBackgroundInflater";
        } else {
            c35251fe.A01();
            super.onPause();
            MessagingPerformanceLogger messagingPerformanceLoggerA02 = A02(this);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            messagingPerformanceLoggerA02.A0j("thread list fragment pause");
            C44791xx c44791xx2 = this.A0I;
            if (c44791xx2 == null) {
                c44791xx = this.A0I;
                if (c44791xx != null) {
                    c44791xx.A06(false);
                }
                c35521g8 = this.A0O;
                if (c35521g8 != null) {
                    throw C18N.A0j();
                }
                c35521g8.A02();
                C35311fl c35311fl = this.A0K;
                if (c35311fl != null) {
                    c35311fl.A01.A08();
                    c35311fl.A00.A08();
                    C44941yE c44941yE = this.A0L;
                    if (c44941yE != null) {
                        c44941yE.A00();
                    }
                    C44591xc c44591xc = this.A0G;
                    if (c44591xc != null) {
                        c44591xc.A01.setEnabled(false);
                    }
                    C0DX.A08(-1195166003, iA02);
                    return;
                }
                str = "inboxItemTypeLoggingHelper";
            } else if (this.A09 == null) {
                str = "fbUserSession";
            } else {
                c44791xx2.A05(false);
                c44791xx = this.A0I;
                if (c44791xx != null) {
                }
                c35521g8 = this.A0O;
                if (c35521g8 != null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0089  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResume() {
        C44791xx c44791xx;
        Fragment fragment;
        int iA02 = C0DX.A02(-1306388207);
        super.onResume();
        A09(this);
        MessagingPerformanceLogger.A09(A02(this)).markerEnd(5505045, A01(), (short) 42);
        boolean z = true;
        boolean z2 = this.mUserVisibleHint && ((fragment = this.mParentFragment) == null || !fragment.isHidden());
        C44791xx c44791xx2 = this.A0I;
        String str = "fbUserSession";
        if (c44791xx2 == null) {
            c44791xx = this.A0I;
            if (c44791xx != null) {
                c44791xx.A06(z2);
            }
            if (!A02(this).A0t() || A02(this).A0u()) {
                ((C30041Ly) this.A0q.A00.get()).A03(this.A1P);
                this.A0m = true;
                ((C1CI) this.A0o.A00.get()).A08(new Runnable() { // from class: X.264
                    public static final String __redex_internal_original_name = "InboxFragment$onResume$1";

                    public AnonymousClass264() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C34871er.A06(this.A00);
                    }
                }, 2000L);
            }
            this.A10.A00.get();
            if (this.A09 != null) {
                boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343230837958401L);
                C44591xc c44591xc = this.A0G;
                if (zAc4) {
                    if (c44591xc != null) {
                        C35401fu c35401fu = this.A0F;
                        if (c35401fu == null) {
                            str = "inboxFilterTypeHandler";
                        } else {
                            z = c35401fu.A01;
                            c44591xc.A01.setEnabled(z);
                        }
                    }
                } else if (c44591xc != null) {
                    c44591xc.A01.setEnabled(z);
                }
                C35521g8 c35521g8 = this.A0O;
                if (c35521g8 == null) {
                    throw C18N.A0j();
                }
                c35521g8.A03();
                C44941yE c44941yE = this.A0L;
                if (c44941yE != null) {
                    c44941yE.A01();
                }
                C0DX.A08(-431659787, iA02);
                return;
            }
        } else if (this.A09 != null) {
            c44791xx2.A05(true);
            c44791xx = this.A0I;
            if (c44791xx != null) {
            }
            if (!A02(this).A0t()) {
                ((C30041Ly) this.A0q.A00.get()).A03(this.A1P);
                this.A0m = true;
                ((C1CI) this.A0o.A00.get()).A08(new Runnable() { // from class: X.264
                    public static final String __redex_internal_original_name = "InboxFragment$onResume$1";

                    public AnonymousClass264() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C34871er.A06(this.A00);
                    }
                }, 2000L);
                this.A10.A00.get();
                if (this.A09 != null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        C35521g8 c35521g8 = this.A0O;
        if (c35521g8 == null) {
            throw C18N.A0j();
        }
        bundle.putSerializable("m4ThreadTypeFilter", c35521g8.A01());
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(2133039714);
        A02(this).A0Q(5505045, A01(), "onStart");
        super.onStart();
        InterfaceC45301ys interfaceC45301ys = (InterfaceC45301ys) CkN(InterfaceC45301ys.class);
        if (interfaceC45301ys != null) {
            AppointmentActivity appointmentActivity = (AppointmentActivity) interfaceC45301ys;
            String string = appointmentActivity.getString(2132034197);
            C42691KHj c42691KHj = appointmentActivity.A04;
            Preconditions.checkNotNull(string);
            c42691KHj.D5Z(string);
            appointmentActivity.A04.Cwm(ImmutableList.m410of());
            appointmentActivity.A04.A01 = null;
        }
        A02(this).A0R(5505045, A01(), (short) 47);
        C0DX.A08(-1789710906, iA02);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.1xh.<init>(X.1xQ, X.1er, X.1xg):void, class status: NOT_LOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:194)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:64)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0156 A[Catch: all -> 0x05bf, TryCatch #10 {all -> 0x05bf, blocks: (B:248:0x0032, B:250:0x0069, B:251:0x006d, B:253:0x00a7, B:259:0x00ce, B:261:0x00dd, B:263:0x0129, B:265:0x0134, B:271:0x0178, B:257:0x00c9, B:258:0x00cd, B:266:0x0146, B:268:0x0156, B:270:0x016b, B:272:0x017d, B:256:0x00c6), top: B:478:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x02e1 A[Catch: all -> 0x05cc, TryCatch #8 {all -> 0x05cc, blocks: (B:247:0x002a, B:274:0x0183, B:276:0x018a, B:441:0x05cb, B:277:0x0191, B:279:0x01af, B:281:0x01b6, B:283:0x01ba, B:294:0x01e3, B:296:0x01ed, B:301:0x0220, B:304:0x025c, B:306:0x02d4, B:308:0x02e1, B:310:0x02e9, B:312:0x0303, B:314:0x0314, B:316:0x0318, B:320:0x0331, B:319:0x0329, B:321:0x0337, B:323:0x034e, B:324:0x0355, B:326:0x0359, B:328:0x0377, B:334:0x039f, B:336:0x03af, B:339:0x03c2, B:345:0x0403, B:347:0x040a, B:349:0x0414, B:361:0x0430, B:363:0x0434, B:367:0x0441, B:369:0x0461, B:371:0x046b, B:373:0x0473, B:375:0x047b, B:376:0x047d, B:378:0x0485, B:380:0x048d, B:382:0x0491, B:387:0x04a0, B:389:0x04c5, B:390:0x04d6, B:392:0x04da, B:402:0x0538, B:440:0x05c8, B:404:0x053d, B:406:0x0547, B:407:0x0549, B:419:0x055c, B:420:0x055e, B:422:0x0568, B:424:0x056c, B:429:0x05a3, B:430:0x05a8, B:383:0x0494, B:431:0x05ad, B:425:0x057f, B:427:0x0583, B:428:0x059e, B:438:0x05c3, B:366:0x043c, B:297:0x0207, B:299:0x020b, B:286:0x01c0, B:288:0x01d1, B:432:0x05b2, B:435:0x05bb, B:393:0x04ee, B:395:0x04f4, B:399:0x052a, B:401:0x0532, B:414:0x0553, B:415:0x0556, B:396:0x04fc, B:398:0x051f, B:412:0x0551, B:317:0x0325, B:278:0x0194), top: B:476:0x002a, inners: #3, #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x05b2 A[Catch: all -> 0x05cc, TRY_LEAVE, TryCatch #8 {all -> 0x05cc, blocks: (B:247:0x002a, B:274:0x0183, B:276:0x018a, B:441:0x05cb, B:277:0x0191, B:279:0x01af, B:281:0x01b6, B:283:0x01ba, B:294:0x01e3, B:296:0x01ed, B:301:0x0220, B:304:0x025c, B:306:0x02d4, B:308:0x02e1, B:310:0x02e9, B:312:0x0303, B:314:0x0314, B:316:0x0318, B:320:0x0331, B:319:0x0329, B:321:0x0337, B:323:0x034e, B:324:0x0355, B:326:0x0359, B:328:0x0377, B:334:0x039f, B:336:0x03af, B:339:0x03c2, B:345:0x0403, B:347:0x040a, B:349:0x0414, B:361:0x0430, B:363:0x0434, B:367:0x0441, B:369:0x0461, B:371:0x046b, B:373:0x0473, B:375:0x047b, B:376:0x047d, B:378:0x0485, B:380:0x048d, B:382:0x0491, B:387:0x04a0, B:389:0x04c5, B:390:0x04d6, B:392:0x04da, B:402:0x0538, B:440:0x05c8, B:404:0x053d, B:406:0x0547, B:407:0x0549, B:419:0x055c, B:420:0x055e, B:422:0x0568, B:424:0x056c, B:429:0x05a3, B:430:0x05a8, B:383:0x0494, B:431:0x05ad, B:425:0x057f, B:427:0x0583, B:428:0x059e, B:438:0x05c3, B:366:0x043c, B:297:0x0207, B:299:0x020b, B:286:0x01c0, B:288:0x01d1, B:432:0x05b2, B:435:0x05bb, B:393:0x04ee, B:395:0x04f4, B:399:0x052a, B:401:0x0532, B:414:0x0553, B:415:0x0556, B:396:0x04fc, B:398:0x051f, B:412:0x0551, B:317:0x0325, B:278:0x0194), top: B:476:0x002a, inners: #3, #4, #6 }] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(android.view.View r36, android.os.Bundle r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1603
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C34871er.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
