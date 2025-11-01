package p000X;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.bubbles.settings.BubblesSettingsManager;
import com.facebook.messaging.inbox.impressiontracker.model.InboxSourceLoggingData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.facebook.widget.listview.EmptyListViewItem;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadlist.events.OnThreadListAfterDraw;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.30c */
/* loaded from: classes2.dex */
public final class C667430c extends C62082rd implements CallerContextable {
    public static final String __redex_internal_original_name = "MessengerBubblesInboxFragment";
    public Context A00;
    public View A01;
    public ViewGroup A02;
    public AbstractC10740Re A03;
    public FbUserSession A04;
    public C44101wk A05;
    public C44481xR A06;
    public C35211fZ A07;
    public C44791xx A08;
    public C44941yE A09;
    public C35521g8 A0B;
    public C37841kI A0C;
    public MigColorScheme A0D;
    public EmptyListViewItem A0E;
    public BetterRecyclerView A0F;
    public InterfaceC875945w A0G;
    public ViewGroup A0J;
    public C35251fe A0K;
    public C35301fk A0L;
    public static final EnumC35341fo A0R = EnumC35341fo.A04;
    public static final CallerContext A0Q = CallerContext.A06(C667430c.class);
    public final C34921ew A0M = new C34921ew(this, __redex_internal_original_name);
    public boolean A0H = true;
    public boolean A0I = true;
    public C4D8 A0A = new C34981f7();
    public final C273418w A0O = C273518x.A00(67333);
    public final C273418w A0N = C273318u.A00(67972);
    public final C4KZ A0P = new GwQ(this, 1);

    public static final void A01(C667430c c667430c) {
        View view;
        ViewGroup viewGroup = c667430c.A0J;
        if (viewGroup == null || (view = c667430c.A01) == null) {
            return;
        }
        viewGroup.removeView(view);
        c667430c.A01 = null;
    }

    public static final void A02(C667430c c667430c, C35581gE c35581gE) {
        String str;
        C44481xR c44481xR = c667430c.A06;
        if (c44481xR != null) {
            C44791xx c44791xx = c667430c.A08;
            String str2 = "inboxImpressionTracker";
            if (c44791xx != null) {
                ImmutableList immutableList = c35581gE.A01;
                c44791xx.A04(immutableList);
                C71743Rj c71743Rj = new C71743Rj(c667430c, 0);
                str = "sectionContext";
                if (c667430c.A05 != null) {
                    C45011yM c45011yM = new C45011yM();
                    if (c667430c.A05 != null) {
                        C45151ya c45151ya = new C45151ya();
                        str = "fbUserSession";
                        FbUserSession fbUserSession = c667430c.A04;
                        if (fbUserSession != null) {
                            c45151ya.A00 = fbUserSession;
                            c45151ya.A09 = immutableList;
                            c45151ya.A03 = c71743Rj;
                            C44791xx c44791xx2 = c667430c.A08;
                            if (c44791xx2 != null) {
                                c45151ya.A01 = c44791xx2;
                                C44941yE c44941yE = c667430c.A09;
                                if (c44941yE == null) {
                                    str = "inboxItemViewBinder";
                                } else {
                                    c45151ya.A02 = c44941yE;
                                    MigColorScheme migColorScheme = c667430c.A0D;
                                    str2 = "colorScheme";
                                    if (migColorScheme != null) {
                                        c45151ya.A06 = migColorScheme;
                                        InterfaceC875945w interfaceC875945w = c667430c.A0G;
                                        if (interfaceC875945w != null) {
                                            c45151ya.A07 = interfaceC875945w;
                                            c45011yM.A00 = c45151ya;
                                            c45011yM.A01 = migColorScheme;
                                            c44481xR.A0S(c45011yM);
                                            return;
                                        }
                                        str = "publisher";
                                    }
                                }
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
        str = "sectionTree";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1A() {
        super.A1A();
        C2B0 c2b0 = (C2B0) C273418w.A0D(this.A0O);
        FbUserSession fbUserSession = this.A04;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c2b0.A01(fbUserSession);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        C44791xx c44791xx = this.A08;
        if (c44791xx == null) {
            C24750yX.A0O("inboxImpressionTracker");
            throw C0RU.createAndThrow();
        }
        c44791xx.A06(z);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        C03R c03r;
        String str;
        int i;
        String str2;
        AbstractC272018e.A05(67414);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A04;
        if (fbUserSession == null) {
            str2 = "fbUserSession";
        } else {
            C34921ew c34921ew = this.A0M;
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) A0R);
            InterfaceC875945w interfaceC875945w = this.A0G;
            if (interfaceC875945w != null) {
                C35521g8 c35521g8 = new C35521g8(contextRequireContext, fbUserSession, this, c34921ew, interfaceC875945w, immutableListM411of);
                C35541gA c35541gA = c35521g8.A07;
                c35541gA.observe(this, new C34570Gbh(this, 0));
                c35521g8.A05(EnumC28011By.A0A);
                if (Build.VERSION.SDK_INT < 29 || ((BubblesSettingsManager) C272118f.A01(98885)).A00() != 1) {
                    c03r = new C03R(null, null);
                } else {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator<E> it = ((C5RF) C272118f.A01(69035)).A07().iterator();
                    while (it.hasNext()) {
                        C03R c03r2 = (C03R) it.next();
                        String str3 = (String) c03r2.first;
                        Object obj = c03r2.second;
                        C24750yX.A0G(str3, 0);
                        switch (C2M9.valueOf(str3).ordinal()) {
                            case 0:
                            case 1:
                            case 2:
                            case 7:
                            case 16:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 23:
                            case 24:
                            case 25:
                                i = 0;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 17:
                            case 26:
                            default:
                                i = 1024;
                                break;
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 22:
                            case 27:
                                i = 4096;
                                break;
                        }
                        arrayListA0t.add(obj);
                        AnonymousClass001.A1J(arrayListA0t2, i);
                    }
                    c03r = C18N.A17(arrayListA0t, arrayListA0t2);
                }
                ArrayList arrayList = (ArrayList) c03r.first;
                ArrayList arrayList2 = (ArrayList) c03r.second;
                if (arrayList != null && arrayList2 != null) {
                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                    C35821gg c35821ggA00 = C35811gf.A00();
                    AnonymousClass289 anonymousClass289 = C672032n.A02;
                    C672032n c672032n = new C672032n();
                    c672032n.A00 = arrayList;
                    c672032n.A01 = arrayList2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c35821ggA00.A01(anonymousClass289, c672032n);
                    HeterogeneousMap heterogeneousMapA00 = c35821ggA00.A00();
                    C02M.A05("InboxLoaderCoordinator.setMetadata", 785260968);
                    try {
                        C35651gL c35651gL = c35541gA.A01;
                        if (c35651gL == null) {
                            C24750yX.A0O("itemSupplierPluginLifecycle");
                            throw C0RU.createAndThrow();
                        }
                        C35641gK c35641gKA00 = C35651gL.A00(c35651gL);
                        Long l = c35641gKA00.A04;
                        EnumC28011By enumC28011By = c35641gKA00.A00;
                        String str4 = c35641gKA00.A05;
                        ThreadKey threadKey = c35641gKA00.A02;
                        EnumC28201Db enumC28201Db = c35641gKA00.A01;
                        HashSet hashSetA0y = C18N.A0y(c35641gKA00.A06);
                        C2N6.A07(heterogeneousMapA00, "metadata");
                        c35651gL.A05(new C35641gK(enumC28011By, enumC28201Db, threadKey, heterogeneousMapA00, l, str4, C18P.A0s("metadata", hashSetA0y, hashSetA0y), true));
                        C02M.A00(-1819617415);
                    } catch (Throwable th) {
                        C02M.A00(-1148636538);
                        throw th;
                    }
                }
                this.A0B = c35521g8;
                C35301fk c35301fk = this.A0L;
                if (c35301fk != null) {
                    c35301fk.A00(this.A0P);
                    Context context = this.A00;
                    if (context != null) {
                        FbUserSession fbUserSession2 = this.A04;
                        str = "fbUserSession";
                        if (fbUserSession2 != null) {
                            this.A0C = new C37841kI((C37821kG) C1Y5.A00("com_facebook_messaging_threadlist_plugins_interfaces_listobserver_ThreadListObserverInterfaceSpec", "Observers", new Object[]{context, fbUserSession2}));
                            C37851kJ c37851kJ = (C37851kJ) C273418w.A0D(this.A0N);
                            Context context2 = this.A00;
                            if (context2 != null) {
                                InterfaceC875945w interfaceC875945w2 = this.A0G;
                                if (interfaceC875945w2 == null) {
                                    str = "publisher";
                                } else {
                                    FbUserSession fbUserSession3 = this.A04;
                                    if (fbUserSession3 != null) {
                                        c37851kJ.A02(context2, fbUserSession3, this, c34921ew, new C4B2() { // from class: X.3Rf
                                            @Override // p000X.C4B2
                                            public final void AEV(EnumC28201Db enumC28201Db2) {
                                                C667430c c667430c = this.A00;
                                                EnumC35341fo enumC35341fo = C667430c.A0R;
                                                C35521g8 c35521g82 = c667430c.A0B;
                                                if (c35521g82 == null) {
                                                    C24750yX.A0O("inboxViewData");
                                                    throw C0RU.createAndThrow();
                                                }
                                                c35521g82.A06(enumC28201Db2);
                                            }
                                        }, interfaceC875945w2);
                                        if (A1W()) {
                                            this.A03 = C18O.A0M().A08(new C34529Gb1(this, 0), this, new C069708t());
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O("themedContext");
                    throw C0RU.createAndThrow();
                }
                str = "migColorSchemeUpdateAnnouncer";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            str2 = "publisher";
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        if (this.A00 == null) {
            C35191fX.A00.getValue();
            this.A00 = new ContextThemeWrapper(requireContext(), C01942._name_removed__res_0x7f1f0368);
            FbUserSession fbUserSessionA0L = C18P.A0L(this);
            this.A04 = fbUserSessionA0L;
            if (fbUserSessionA0L != null) {
                this.A0K = (C35251fe) C1C7.A01(null, null, fbUserSessionA0L, 68122);
                FbUserSession fbUserSession = this.A04;
                if (fbUserSession != null) {
                    this.A0L = (C35301fk) C1C7.A01(null, null, fbUserSession, 68397);
                    this.A07 = (C35211fZ) AbstractC272018e.A05(67794);
                    C34921ew c34921ew = this.A0M;
                    c34921ew.A00 = context;
                    FbUserSession fbUserSession2 = this.A04;
                    if (fbUserSession2 != null) {
                        this.A0G = AbstractC35351fp.A00(context, fbUserSession2, c34921ew, null, A0R);
                        return;
                    }
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(33788338);
        C24750yX.A0G(layoutInflater, 0);
        this.A0D = (MigColorScheme) AbstractC272018e.A08(requireContext(), null, 66203);
        C41001qk c41001qk = (C41001qk) C272118f.A01(65930);
        Context context = this.A00;
        if (context == null) {
            str = "themedContext";
        } else {
            LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(context);
            C35251fe c35251fe = this.A0K;
            if (c35251fe != null) {
                C24750yX.A0F(layoutInflaterCloneInContext);
                View viewA00 = c35251fe.A00(layoutInflaterCloneInContext, viewGroup, c41001qk);
                C0DX.A08(-19124483, iA02);
                return viewA00;
            }
            str = "simpleBackgroundInflater";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(113450734);
        super.onDestroy();
        C35301fk c35301fk = this.A0L;
        if (c35301fk == null) {
            C24750yX.A0O("migColorSchemeUpdateAnnouncer");
            throw C0RU.createAndThrow();
        }
        c35301fk.A01(this.A0P);
        C0DX.A08(-1755318739, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-310951592);
        this.A0J = null;
        this.A02 = null;
        this.A0F = null;
        this.A01 = null;
        this.A0E = null;
        super.onDestroyView();
        C0DX.A08(1957758274, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        String str;
        int iA02 = C0DX.A02(1785050522);
        super.onPause();
        C35251fe c35251fe = this.A0K;
        if (c35251fe != null) {
            c35251fe.A01();
            C44791xx c44791xx = this.A08;
            String str2 = "inboxImpressionTracker";
            if (c44791xx != null) {
                if (this.A04 == null) {
                    str2 = "fbUserSession";
                } else {
                    c44791xx.A05(false);
                    C44791xx c44791xx2 = this.A08;
                    if (c44791xx2 != null) {
                        c44791xx2.A06(false);
                        C35521g8 c35521g8 = this.A0B;
                        if (c35521g8 == null) {
                            str = "inboxViewData";
                        } else {
                            c35521g8.A02();
                            C44941yE c44941yE = this.A09;
                            if (c44941yE != null) {
                                c44941yE.A00();
                                C0DX.A08(-593761539, iA02);
                                return;
                            }
                            str = "inboxItemViewBinder";
                        }
                    }
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
        str = "simpleBackgroundInflater";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1677045099);
        super.onResume();
        C44791xx c44791xx = this.A08;
        String str = "inboxImpressionTracker";
        if (c44791xx != null) {
            if (this.A04 == null) {
                str = "fbUserSession";
            } else {
                c44791xx.A05(true);
                C44791xx c44791xx2 = this.A08;
                if (c44791xx2 != null) {
                    c44791xx2.A06(this.mUserVisibleHint);
                    C35521g8 c35521g8 = this.A0B;
                    if (c35521g8 == null) {
                        str = "inboxViewData";
                    } else {
                        c35521g8.A03();
                        C44941yE c44941yE = this.A09;
                        if (c44941yE != null) {
                            c44941yE.A01();
                            C0DX.A08(-2031949662, iA02);
                            return;
                        }
                        str = "inboxItemViewBinder";
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01bb  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        FbUserSession fbUserSession;
        String strAYw;
        C24750yX.A0G(view, 0);
        MigColorScheme migColorScheme = this.A0D;
        if (migColorScheme != null) {
            C18P.A11(view, migColorScheme);
            Context context = this.A00;
            if (context != null) {
                final C44101wk c44101wk = new C44101wk(context, null, null, null, 6);
                this.A05 = c44101wk;
                final C273418w c273418wA00 = C273518x.A00(16792);
                C44121wm c44121wm = new C44121wm();
                c44121wm.A03 = new C44141wo(c44101wk.A0C, 1, false, false);
                C44261x0 c44261x0 = new C44261x0(C44241wy.A0F);
                c44261x0.A03 = new InterfaceC78163k8() { // from class: X.3RJ
                    @Override // p000X.InterfaceC78163k8
                    public C2Rl AKr() {
                        C44101wk c44101wk2 = c44101wk;
                        C273418w c273418w = c273418wA00;
                        EnumC35341fo enumC35341fo = C667430c.A0R;
                        return new C2Rl((C51832Rj) C273418w.A0D(c273418w), c44101wk2);
                    }
                };
                C44241wy c44241wyA00 = c44261x0.A00();
                C24750yX.A0G(c44241wyA00, 0);
                c44121wm.A05 = c44241wyA00;
                C44471xQ c44471xQ = new C44471xQ(c44121wm.A00(c44101wk), false);
                C44101wk c44101wk2 = this.A05;
                if (c44101wk2 == null) {
                    str = "sectionContext";
                } else {
                    String strA0Y = AnonymousClass001.A0Y(this);
                    if (strA0Y == null) {
                        strA0Y = "";
                    }
                    this.A06 = new C44481xR(c44101wk2, c44471xQ, null, strA0Y, false, false, false);
                    this.A0J = (ViewGroup) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b16eb);
                    this.A02 = (ViewGroup) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b0a46);
                    this.A0F = (BetterRecyclerView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b16cf);
                    this.A0E = (EmptyListViewItem) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b16ce);
                    final BetterRecyclerView betterRecyclerView = this.A0F;
                    if (betterRecyclerView != null) {
                        betterRecyclerView.A0Y = true;
                        betterRecyclerView.A0x(0);
                        betterRecyclerView.A1D(null);
                        betterRecyclerView.A1R();
                        betterRecyclerView.setOverScrollMode(2);
                        C0SN c0sn = betterRecyclerView.A0E.A00;
                        synchronized (c0sn) {
                            c0sn.clear();
                        }
                        AbstractC272018e.A05(67963);
                        Context context2 = this.A00;
                        if (context2 != null) {
                            C34921ew c34921ew = this.A0M;
                            FbUserSession fbUserSession2 = this.A04;
                            if (fbUserSession2 == null) {
                                str = "fbUserSession";
                            } else {
                                betterRecyclerView.A1J(new C44701xn(context2, betterRecyclerView, fbUserSession2, this, c34921ew));
                                betterRecyclerView.A1J(new C30471EOy(this, 0));
                                betterRecyclerView.A1S(new InterfaceC876045x(this) { // from class: X.3U8
                                    public final /* synthetic */ C667430c A00;

                                    {
                                        this.A00 = this;
                                    }

                                    @Override // p000X.InterfaceC876045x
                                    public boolean BoX() {
                                        String str2;
                                        if (betterRecyclerView.getChildCount() > 0) {
                                            C667430c c667430c = this.A00;
                                            EnumC35341fo enumC35341fo = C667430c.A0R;
                                            C35211fZ c35211fZ = c667430c.A07;
                                            if (c35211fZ == null) {
                                                str2 = "messagingAnalyticsLogger";
                                            } else {
                                                FbUserSession fbUserSession3 = c667430c.A04;
                                                if (fbUserSession3 == null) {
                                                    str2 = "fbUserSession";
                                                } else {
                                                    c35211fZ.A03(fbUserSession3, "thread_list");
                                                    InterfaceC875945w interfaceC875945w = c667430c.A0G;
                                                    if (interfaceC875945w == null) {
                                                        str2 = "publisher";
                                                    } else {
                                                        interfaceC875945w.Cjl(new OnThreadListAfterDraw());
                                                        if (c667430c.A0H) {
                                                            c667430c.A0H = false;
                                                            ((C37851kJ) C273418w.A0D(c667430c.A0N)).A01();
                                                        }
                                                        if (c667430c.A0I) {
                                                            c667430c.A0I = false;
                                                            ((C37851kJ) C273418w.A0D(c667430c.A0N)).A00();
                                                        }
                                                    }
                                                }
                                            }
                                            C24750yX.A0O(str2);
                                            throw C0RU.createAndThrow();
                                        }
                                        return false;
                                    }
                                });
                                C62082rd.A0U(this, R.id._name_removed__res_0x7f0b16e9).setEnabled(false);
                                AbstractC272018e.A05(65895);
                                fbUserSession = this.A04;
                                if (fbUserSession == null) {
                                    C44751xt c44751xt = new C44751xt(fbUserSession, new InboxSourceLoggingData("MESSENGER_INBOX2", C0RG.A00, null));
                                    AbstractC272018e.A05(65897);
                                    AbstractC272018e.A05(65896);
                                    EnumC35341fo enumC35341fo = A0R;
                                    Context contextRequireContext = requireContext();
                                    FbUserSession fbUserSession3 = this.A04;
                                    String str2 = "fbUserSession";
                                    if (fbUserSession3 != null) {
                                        C44771xv c44771xv = new C44771xv(contextRequireContext, fbUserSession3, c44751xt, enumC35341fo);
                                        FbUserSession fbUserSession4 = this.A04;
                                        if (fbUserSession4 != null) {
                                            this.A08 = new C44791xx(fbUserSession4, c44771xv, c44751xt);
                                            AbstractC272018e.A05(67960);
                                            AbstractC272018e.A05(67410);
                                            Context contextRequireContext2 = requireContext();
                                            FbUserSession fbUserSession5 = this.A04;
                                            if (fbUserSession5 != null) {
                                                C34921ew c34921ew2 = this.A0M;
                                                BetterRecyclerView betterRecyclerView2 = this.A0F;
                                                if (betterRecyclerView2 == null) {
                                                    throw AnonymousClass001.A0O();
                                                }
                                                C4D8 c4d8 = this.A0A;
                                                InterfaceC875945w interfaceC875945w = this.A0G;
                                                if (interfaceC875945w != null) {
                                                    C44851y5 c44851y5 = new C44851y5(contextRequireContext2, betterRecyclerView2, fbUserSession5, c34921ew2, c4d8, interfaceC875945w);
                                                    Context context3 = this.A00;
                                                    if (context3 == null) {
                                                        str2 = "themedContext";
                                                    } else {
                                                        CallerContext callerContext = A0Q;
                                                        ComponentCallbacks2 componentCallbacks2A1Q = A1Q();
                                                        if (!(componentCallbacks2A1Q instanceof InterfaceC83863v3) || (strAYw = ((InterfaceC83863v3) componentCallbacks2A1Q).AYw()) == null) {
                                                            strAYw = XplatRemoteAsset.UNKNOWN;
                                                        }
                                                        C44791xx c44791xx = this.A08;
                                                        if (c44791xx == null) {
                                                            str2 = "inboxImpressionTracker";
                                                        } else {
                                                            C0X0 childFragmentManager = getChildFragmentManager();
                                                            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                                                            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                                                            FbUserSession fbUserSession6 = this.A04;
                                                            if (fbUserSession6 != null) {
                                                                InterfaceC875945w interfaceC875945w2 = this.A0G;
                                                                if (interfaceC875945w2 != null) {
                                                                    this.A09 = new C44941yE(context3, this.A03, childFragmentManager, viewLifecycleOwner, fbUserSession6, callerContext, c34921ew2, interfaceC875145mA00, c44791xx, c44751xt, c44851y5, enumC35341fo, interfaceC875945w2, strAYw);
                                                                    C35521g8 c35521g8 = this.A0B;
                                                                    if (c35521g8 != null) {
                                                                        A02(this, c35521g8.A00());
                                                                        c44471xQ.A00.Bka(this.A0F);
                                                                        return;
                                                                    }
                                                                    str = "inboxViewData";
                                                                }
                                                                str2 = "publisher";
                                                            }
                                                            str2 = "fbUserSession";
                                                        }
                                                    }
                                                } else {
                                                    str2 = "publisher";
                                                }
                                            } else {
                                                str2 = "fbUserSession";
                                            }
                                        }
                                    }
                                    C24750yX.A0O(str2);
                                }
                            }
                        } else {
                            str = "themedContext";
                        }
                    } else {
                        C62082rd.A0U(this, R.id._name_removed__res_0x7f0b16e9).setEnabled(false);
                        AbstractC272018e.A05(65895);
                        fbUserSession = this.A04;
                        if (fbUserSession == null) {
                        }
                    }
                }
            }
            throw C0RU.createAndThrow();
        }
        str = "colorScheme";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
