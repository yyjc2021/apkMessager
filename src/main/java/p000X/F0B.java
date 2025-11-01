package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.contactstab.intf.FriendsSubTabTag;
import com.facebook.messaging.graph.plugins.indexrail.full.IndexRailFullImplementation;
import com.facebook.messaging.graph.plugins.indexrail.truncated.IndexRailTruncatedImplementation;
import com.facebook.messaging.graph.plugins.lifecycle.contactmanagement.ContactManagementObserverImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F0B extends EWK {
    public static final String __redex_internal_original_name = "AllContactsFragment";
    public View A00;
    public FbUserSession A01;
    public C4EB A02;
    public C4EB A03;
    public C0NH A04;
    public LithoView A05;
    public LithoView A06;
    public InterfaceC78153k7 A07;
    public InterfaceC36282HMi A09;
    public C30299EHe A0A;
    public C34116G7o A0B;
    public Fh4 A0C;
    public C32841Fd8 A0D;
    public C43961wV A0F;
    public C43961wV A0G;
    public C43961wV A0H;
    public String A0K;
    public HashSet A0L;
    public HashSet A0M;
    public Map A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public Context A0S;
    public C36051h5 A0T;
    public final C33757FvB A0h = new C33757FvB(this);
    public final Runnable A0f = new RunnableC35975H9v(this);
    public final C273418w A0W = C273318u.A00(83059);
    public final C273418w A0Z = C273318u.A00(16396);
    public final C273418w A0Y = AbstractC165607oQ.A0L();
    public final C273418w A0V = C27791Ba.A01(this, 65619);
    public final C273418w A0U = C273318u.A00(16772);
    public final C273418w A0X = ECG.A0I();
    public List A0N = C17700kr.A00;
    public String A0J = "A";
    public ImmutableList A0I = C18N.A0c();
    public final InterfaceC09450Kv A0d = new EGR(this, 6);
    public final InterfaceC09450Kv A0c = new EGR(this, 5);
    public C36061h6 A08 = C36061h6.A0F;
    public MigColorScheme A0E = LightColorScheme.A00();
    public final C4GZ A0i = new GwR(this, 1);
    public final C32125EzP A0b = new C32125EzP();
    public final Runnable A0e = new RunnableC35974H9u(this);
    public final InterfaceC75733dX A0g = new EE8(this, 1);
    public final FriendsSubTabTag A0a = FriendsSubTabTag.A03;

    /* JADX WARN: Removed duplicated region for block: B:204:0x021f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(F0B f0b) {
        C43961wV c43961wV;
        ImmutableList immutableListM410of;
        long j;
        C32023Exj c32023Exj;
        long j2;
        String str;
        if (f0b.getContext() == null || f0b.A0N == null || (c43961wV = f0b.A0F) == null) {
            return;
        }
        View viewA01 = c43961wV.A01();
        C24750yX.A0C(viewA01);
        LithoView lithoView = (LithoView) viewA01;
        C41681s6 c41681s6 = lithoView.A0A;
        FbUserSession fbUserSession = f0b.A01;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            Context contextRequireContext = f0b.requireContext();
            MigColorScheme migColorScheme = f0b.A0E;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) f0b.A0N);
            LithoView lithoView2 = f0b.A05;
            if (lithoView2 != null) {
                GJG gjg = ((C33650FtE) C1Y5.A00("com_facebook_messaging_graph_plugins_interfaces_indexrail_IndexRailInterfaceSpec", "IndexRail", new Object[]{fbUserSession, contextRequireContext, c41681s6, migColorScheme, immutableListCopyOf, Integer.valueOf(lithoView2.getHeight()), true, f0b.A0B})).A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = gjg.A08;
                c1ye.A05("messaging.graph.indexrail.IndexRailInterfaceSpec", "generateList");
                try {
                    try {
                        try {
                            if (GJG.A00(gjg)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.graph.indexrail.full.IndexRailFullImplementation", "generateList");
                                IndexRailFullImplementation indexRailFullImplementation = gjg.A06;
                                ImmutableList.Builder builder = ImmutableList.builder();
                                C4GG c4ggA0e = C18N.A0e(indexRailFullImplementation.A04);
                                while (c4ggA0e.hasNext()) {
                                    String strA0h = AnonymousClass001.A0h(c4ggA0e);
                                    float f = D8C.A01;
                                    C24750yX.A0F(strA0h);
                                    MigColorScheme migColorScheme2 = indexRailFullImplementation.A03;
                                    C34116G7o c34116G7o = indexRailFullImplementation.A02;
                                    C24750yX.A0G(strA0h, 0);
                                    C24750yX.A0G(migColorScheme2, 1);
                                    ViewOnClickListenerC34481GaB viewOnClickListenerC34481GaB = c34116G7o == null ? null : new ViewOnClickListenerC34481GaB(strA0h, c34116G7o, 0);
                                    C1088359e c1088359e = new C1088359e();
                                    c1088359e.A02 = strA0h;
                                    c1088359e.A01 = migColorScheme2;
                                    c1088359e.A00 = viewOnClickListenerC34481GaB;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    builder.add((Object) c1088359e);
                                }
                                immutableListM410of = C1C4.A01(builder);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } else if (GJG.A01(gjg)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.graph.indexrail.truncated.IndexRailTruncatedImplementation", "generateList");
                                IndexRailTruncatedImplementation indexRailTruncatedImplementation = gjg.A07;
                                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                boolean z = indexRailTruncatedImplementation.A06;
                                ImmutableList immutableList = indexRailTruncatedImplementation.A05;
                                int size = immutableList.size();
                                if (z) {
                                    size--;
                                }
                                for (int i = 0; i < size; i += 3) {
                                    float f2 = D8C.A01;
                                    String str2 = (String) AbstractC93744aC.A0g(immutableList, i);
                                    MigColorScheme migColorScheme3 = indexRailTruncatedImplementation.A04;
                                    C34116G7o c34116G7o2 = indexRailTruncatedImplementation.A03;
                                    C24750yX.A0G(str2, 0);
                                    C24750yX.A0G(migColorScheme3, 1);
                                    ViewOnClickListenerC34481GaB viewOnClickListenerC34481GaB2 = c34116G7o2 == null ? null : new ViewOnClickListenerC34481GaB(str2, c34116G7o2, 0);
                                    C1088359e c1088359e2 = new C1088359e();
                                    c1088359e2.A02 = str2;
                                    c1088359e2.A01 = migColorScheme3;
                                    c1088359e2.A00 = viewOnClickListenerC34481GaB2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    builderA0x.add((Object) c1088359e2);
                                    if (i + 1 < size) {
                                        String str3 = (String) AbstractC93744aC.A0g(immutableList, i + 1);
                                        String strA0w = i + 2 < size ? C18N.A0w(immutableList, i + 2) : null;
                                        C24750yX.A0G(str3, 0);
                                        ViewOnClickListenerC34481GaB viewOnClickListenerC34481GaB3 = c34116G7o2 == null ? null : new ViewOnClickListenerC34481GaB(str3, c34116G7o2, 0);
                                        C1088559g c1088559g = new C1088559g();
                                        c1088559g.A02 = "\u2022";
                                        ((C1088359e) c1088559g).A01 = migColorScheme3;
                                        ((C1088359e) c1088559g).A00 = viewOnClickListenerC34481GaB3;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c1088559g.A00 = str3;
                                        c1088559g.A01 = strA0w;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        builderA0x.add((Object) c1088559g);
                                    }
                                }
                                immutableListM410of = C1C4.A01(builderA0x);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } else {
                                c1ye.A00();
                                immutableListM410of = ImmutableList.m410of();
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye = gjg.A08;
                            c1ye.A05("messaging.graph.indexrail.IndexRailInterfaceSpec", "render");
                            try {
                                try {
                                    try {
                                        if (GJG.A00(gjg)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.graph.indexrail.full.IndexRailFullImplementation", "render");
                                            IndexRailFullImplementation indexRailFullImplementation2 = gjg.A06;
                                            C31798EtZ c31798EtZA05 = C32023Exj.A05(indexRailFullImplementation2.A01);
                                            FbUserSession fbUserSession2 = indexRailFullImplementation2.A00;
                                            C32023Exj c32023Exj2 = c31798EtZA05.A01;
                                            c32023Exj2.A00 = fbUserSession2;
                                            BitSet bitSet = c31798EtZA05.A02;
                                            bitSet.set(0);
                                            c32023Exj2.A02 = immutableListM410of;
                                            bitSet.set(2);
                                            c32023Exj2.A01 = indexRailFullImplementation2.A02;
                                            bitSet.set(1);
                                            AbstractC88894Cm.A03(bitSet, c31798EtZA05.A03);
                                            c31798EtZA05.A0D();
                                            c32023Exj = c31798EtZA05.A01;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                            if (c32023Exj != null) {
                                                ComponentTree componentTree = lithoView.A00;
                                                if (componentTree == null) {
                                                    ECI.A1N(c32023Exj, c41681s6, lithoView);
                                                    return;
                                                } else {
                                                    componentTree.A0L(c32023Exj);
                                                    return;
                                                }
                                            }
                                        } else if (GJG.A01(gjg)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.graph.indexrail.truncated.IndexRailTruncatedImplementation", "render");
                                            IndexRailTruncatedImplementation indexRailTruncatedImplementation2 = gjg.A07;
                                            C31798EtZ c31798EtZA052 = C32023Exj.A05(indexRailTruncatedImplementation2.A02);
                                            FbUserSession fbUserSession3 = indexRailTruncatedImplementation2.A01;
                                            C32023Exj c32023Exj3 = c31798EtZA052.A01;
                                            c32023Exj3.A00 = fbUserSession3;
                                            BitSet bitSet2 = c31798EtZA052.A02;
                                            bitSet2.set(0);
                                            c32023Exj3.A02 = immutableListM410of;
                                            bitSet2.set(2);
                                            c32023Exj3.A01 = indexRailTruncatedImplementation2.A03;
                                            bitSet2.set(1);
                                            AbstractC88894Cm.A03(bitSet2, c31798EtZA052.A03);
                                            c31798EtZA052.A0D();
                                            c32023Exj = c31798EtZA052.A01;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                            if (c32023Exj != null) {
                                            }
                                        }
                                        f0b.A0F = null;
                                        f0b.A0B = null;
                                        f0b.A0N = C17700kr.A00;
                                        f0b.A0b.A01 = null;
                                        return;
                                    } finally {
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } finally {
                    }
                } finally {
                }
            }
            str = "contactsListView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(F0B f0b) {
        FbUserSession fbUserSession;
        ImmutableList immutableListM410of;
        Name name;
        String strA00;
        String strA002;
        Context context;
        Resources resources;
        C32014Exa c32014Exa;
        LithoView lithoView;
        LithoView lithoView2 = f0b.A05;
        if (lithoView2 != null) {
            C41681s6 c41681s6 = lithoView2.A0A;
            boolean zA1T = AnonymousClass001.A1T(f0b.A08.A02);
            C32841Fd8 c32841Fd8 = f0b.A0D;
            if (c32841Fd8 != null) {
                C34071G3h c34071G3h = c32841Fd8.A00.A00;
                C18N.A19();
                C1YE c1ye = c34071G3h.A03;
                c1ye.A05("messaging.graph.contactmanagement.ContactManagementLifeCycleInterfaceSpec", "onRenderStart");
                c1ye.A00();
            }
            if (f0b.A0R && zA1T) {
                FbUserSession fbUserSession2 = f0b.A01;
                if (fbUserSession2 != null) {
                    MigColorScheme migColorScheme = f0b.A0E;
                    C24750yX.A0G(migColorScheme, 2);
                    Ev6 ev6 = new Ev6();
                    ev6.A00 = fbUserSession2;
                    ev6.A01 = migColorScheme;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c32014Exa = ev6;
                    lithoView = f0b.A05;
                    if (lithoView != null) {
                    }
                    C24750yX.A0O("contactsListView");
                }
                C24750yX.A0O("fbUserSession");
            } else {
                C0M4 c0m4 = f0b.A0Y.A00;
                C18N.A0W(c0m4).markerPoint(5511668, "contacts_render_start");
                f0b.A0I = ImmutableList.m410of();
                if (zA1T) {
                    C31881Euy c31881EuyA05 = C32014Exa.A05(c41681s6);
                    fbUserSession = f0b.A01;
                    if (fbUserSession != null) {
                        c31881EuyA05.A2R(fbUserSession);
                        c31881EuyA05.A2S(f0b.A0I);
                        c31881EuyA05.A01.A04 = f0b.A0b;
                        c31881EuyA05.A0K();
                        C32014Exa c32014ExaA2N = c31881EuyA05.A2N();
                        C18N.A0W(c0m4).markerPoint(5511668, "contacts_render_end");
                        c32014Exa = c32014ExaA2N;
                        lithoView = f0b.A05;
                        if (lithoView != null) {
                            ComponentTree componentTree = lithoView.A00;
                            if (componentTree != null) {
                                componentTree.A0L(c32014Exa);
                                return;
                            }
                            ECI.A1N(c32014Exa, c41681s6, lithoView);
                            InterfaceC78153k7 interfaceC78153k7 = f0b.A07;
                            if (interfaceC78153k7 == null) {
                                return;
                            }
                            LithoView lithoView3 = f0b.A05;
                            if (lithoView3 != null) {
                                lithoView3.A15(interfaceC78153k7);
                                return;
                            }
                        }
                        C24750yX.A0O("contactsListView");
                    }
                    C24750yX.A0O("fbUserSession");
                } else {
                    if (f0b.A0P && f0b.getContext() != null && (context = f0b.getContext()) != null && (resources = context.getResources()) != null && resources.getBoolean(R.bool._name_removed__res_0x7f050002)) {
                        f0b.A0b.A01 = f0b;
                        if (f0b.A0O == null) {
                            f0b.A0O = AnonymousClass001.A0w();
                        }
                    }
                    f0b.A0b.A00 = f0b;
                    G28 g28 = (G28) C273418w.A0D(f0b.A0W);
                    FbUserSession fbUserSession3 = f0b.A01;
                    if (fbUserSession3 != null) {
                        ImmutableList immutableList = f0b.A08.A02;
                        HashSet hashSetA0x = f0b.A0M;
                        if (hashSetA0x == null) {
                            hashSetA0x = AnonymousClass001.A0x();
                        }
                        HashSet hashSetA0x2 = f0b.A0L;
                        if (hashSetA0x2 == null) {
                            hashSetA0x2 = AnonymousClass001.A0x();
                        }
                        Map map = f0b.A0O;
                        MigColorScheme migColorScheme2 = f0b.A0E;
                        C33757FvB c33757FvB = f0b.A0h;
                        AbstractC93754aD.A1M(migColorScheme2, c33757FvB);
                        if (immutableList == null || immutableList.isEmpty()) {
                            immutableListM410of = ImmutableList.m410of();
                        } else {
                            ImmutableList immutableListA00 = ((C34362GJx) AbstractC272018e.A05(99448)).A00(fbUserSession3, immutableList);
                            ImmutableList.Builder builder = ImmutableList.builder();
                            Iterator<E> it = immutableListA00.iterator();
                            int size = 0;
                            while (it.hasNext()) {
                                FUf fUf = (FUf) it.next();
                                String strA10 = ECI.A10(fUf.A01, "#");
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                C4GG c4ggA0e = C18N.A0e(fUf.A00);
                                while (c4ggA0e.hasNext()) {
                                    User user = (User) c4ggA0e.next();
                                    AbstractC93754aD.A1J(user);
                                    if (!hashSetA0x.contains(user) && (strA00 = (name = user.A0a).A00()) != null && !AbstractC18130li.A0Q(strA00)) {
                                        String str = user.A17;
                                        if (!hashSetA0x2.contains(str) && user.A02() == C2MA.NOT_BLOCKED) {
                                            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                                            c1083656wA0c.A08 = ((C36571hz) C1C7.A05(fbUserSession3, 67147)).A0Q(user);
                                            c1083656wA0c.A08(name.A00());
                                            C0M4 c0m42 = g28.A02.A00;
                                            if (c0m42.get() == null || !((C469524r) c0m42.get()).A03(fbUserSession3) || (strA002 = user.A1T) == null || strA002.length() == 0) {
                                                strA002 = ((C34117G7p) C273418w.A0D(g28.A00)).A00(user);
                                            }
                                            c1083656wA0c.A07(strA002);
                                            c1083656wA0c.A05(migColorScheme2);
                                            Gv2.A00(c1083656wA0c, c33757FvB, user, 11);
                                            c1083656wA0c.A05 = new Gv8(c33757FvB, user, 1);
                                            InterfaceC163557ke interfaceC163557keA0W = AbstractC22353AkE.A0W(c1083656wA0c);
                                            C24750yX.A0C(str);
                                            C1088159c c1088159c = new C1088159c();
                                            c1088159c.A00 = interfaceC163557keA0W;
                                            c1088159c.A01 = strA10;
                                            c1088159c.A02 = str;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            builder2.add((Object) c1088159c);
                                        }
                                    }
                                }
                                ImmutableList immutableListA01 = C1C4.A01(builder2);
                                if (!immutableListA01.isEmpty()) {
                                    EMK emk = (EMK) C273418w.A0D(g28.A01);
                                    emk.A07 = strA10;
                                    emk.A04 = migColorScheme2;
                                    builder.add((Object) emk.A01());
                                    if (map != null) {
                                        C18N.A1N(strA10, map, size);
                                    }
                                    builder.addAll(immutableListA01);
                                    size = size + 1 + immutableListA01.size();
                                }
                            }
                            immutableListM410of = builder.build();
                        }
                        C24750yX.A0C(immutableListM410of);
                        f0b.A0I = immutableListM410of;
                        C31881Euy c31881EuyA052 = C32014Exa.A05(c41681s6);
                        fbUserSession = f0b.A01;
                        if (fbUserSession != null) {
                        }
                    }
                    C24750yX.A0O("fbUserSession");
                }
            }
        } else {
            C24750yX.A0O("contactsListView");
        }
        throw C0RU.createAndThrow();
    }

    public static final void A03(F0B f0b) {
        LithoView lithoView;
        Fh4 fh4;
        if (!f0b.A0Q || (lithoView = f0b.A06) == null || (fh4 = f0b.A0C) == null) {
            return;
        }
        lithoView.setVisibility(fh4.A04.A02 == FKL.A02 ? 8 : 0);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A01 = fbUserSessionA0L;
        if (fbUserSessionA0L != null) {
            C33649FtD c33649FtD = (C33649FtD) C1Y5.A00(C18M.A00(1170), "All", new Object[]{fbUserSessionA0L});
            C32841Fd8 c32841Fd8 = new C32841Fd8();
            c32841Fd8.A00 = c33649FtD;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0D = c32841Fd8;
            this.A0Q = requireArguments().getBoolean("should_update_search_bar_visibility");
            this.A0P = requireArguments().getBoolean("should_show_index_rail");
            this.A0K = requireArguments().getString("thread_nav_trigger", null);
            this.A0S = new ContextThemeWrapper(getContext(), C01942._name_removed__res_0x7f1f035a);
            C272118f.A01(99344);
            C273418w.A0C(this.A0Y).markerStart(5511668);
            if (this.A01 != null) {
                EnumSet enumSetOf = EnumSet.of(EnumC36031h3.A02);
                C24750yX.A0C(enumSetOf);
                C36051h5 c36051h5A02 = C36021h2.A02(enumSetOf, -1, true);
                this.A0T = c36051h5A02;
                c36051h5A02.A05 = true;
                c36051h5A02.A04 = true;
                c36051h5A02.A01 = new C34692Gdk(this, 2);
                this.A0M = AnonymousClass001.A0x();
                C0M4 c0m4 = this.A0V.A00;
                C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(c0m4.get()), this.A0d, "REMOVED_CONTACT_IN_INFO_DIALOG");
                this.A03 = c28301DrA0N;
                c28301DrA0N.Cm1();
                this.A0L = AnonymousClass001.A0x();
                C28301Dr c28301DrA0N2 = AbstractC93734aB.A0N(C1Dq.A00(c0m4.get()), this.A0c, "com.facebook.orca.users.ACTION_USERS_UPDATED");
                this.A02 = c28301DrA0N2;
                c28301DrA0N2.Cm1();
                ECI.A0a().A01(this, this.A0i);
                this.A0A = (C30299EHe) AbstractC165617oR.A0l(this, 66697);
                this.A04 = C18P.A0O();
                this.A07 = new C1071651o(C0RG.A00);
                AbstractC35081fI.A00(this, new C30444ENj(this, 0));
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC89534Fq
    public boolean Baz() {
        return this.A0b.A02;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-1254637985);
        super.onActivityCreated(bundle);
        AbstractC93754aD.A0I(this.A0Z).postDelayed(this.A0f, 500L);
        C273418w.A0C(this.A0Y).markerPoint(5511668, "contacts_load_start");
        C32841Fd8 c32841Fd8 = this.A0D;
        if (c32841Fd8 != null) {
            C34071G3h c34071G3h = c32841Fd8.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34071G3h.A03;
            c1ye.A05("messaging.graph.contactmanagement.ContactManagementLifeCycleInterfaceSpec", "onContactLoadingStart");
            try {
                if (C34071G3h.A00(c34071G3h)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.graph.lifecycle.contactmanagement.ContactManagementObserverImplementation", "onContactLoadingStart");
                    try {
                        try {
                            ContactManagementObserverImplementation.A00(c34071G3h.A02).A00("contact_load_start", null);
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
        C36051h5 c36051h5 = this.A0T;
        if (c36051h5 != null) {
            c36051h5.A0A();
        }
        C0DX.A08(-188367653, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0053  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        int iA02 = C0DX.A02(1303227730);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.cloneInContext(this.A0S).inflate(C01932._name_removed__res_0x7f1e014a, viewGroup, false);
        this.A00 = viewInflate;
        if (viewInflate != null) {
            this.A05 = (LithoView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0580);
            View view2 = this.A00;
            if (view2 != null) {
                this.A0G = AbstractC93754aD.A0e(view2, R.id._name_removed__res_0x7f0b00fc);
                if (requireArguments().getBoolean("should_show_title_bar")) {
                    View view3 = this.A00;
                    if (view3 != null) {
                        this.A0H = AbstractC93754aD.A0e(view3, R.id._name_removed__res_0x7f0b170a);
                        view = this.A00;
                        if (view != null) {
                        }
                    }
                } else {
                    view = this.A00;
                    if (view != null) {
                        C18P.A11(view, this.A0E);
                        View view4 = this.A00;
                        if (view4 != null) {
                            C0DX.A08(2007808427, iA02);
                            return view4;
                        }
                    }
                }
            }
        }
        C24750yX.A0O("rootView");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1200778032);
        super.onDestroy();
        C32841Fd8 c32841Fd8 = this.A0D;
        if (c32841Fd8 != null) {
            C34071G3h c34071G3h = c32841Fd8.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34071G3h.A03;
            c1ye.A05("messaging.graph.contactmanagement.ContactManagementLifeCycleInterfaceSpec", "onDestroy");
            try {
                if (C34071G3h.A00(c34071G3h)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.graph.lifecycle.contactmanagement.ContactManagementObserverImplementation", "onDestroy");
                    try {
                        try {
                            G9Q g9qA00 = ContactManagementObserverImplementation.A00(c34071G3h.A02);
                            if (g9qA00.A00 != 0) {
                                AbstractC93744aC.A0O(g9qA00.A01).flowEndCancel(g9qA00.A00, "Contact Management Dismissed");
                                g9qA00.A00 = 0L;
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
        C36051h5 c36051h5 = this.A0T;
        if (c36051h5 != null) {
            c36051h5.AEA();
        }
        AbstractC93754aD.A0I(this.A0Z).removeCallbacks(this.A0f);
        HashSet hashSet = this.A0M;
        if (hashSet != null) {
            hashSet.clear();
        }
        HashSet hashSet2 = this.A0L;
        if (hashSet2 != null) {
            hashSet2.clear();
        }
        C4EB c4eb = this.A03;
        if (c4eb != null) {
            c4eb.DGl();
        }
        C4EB c4eb2 = this.A02;
        if (c4eb2 != null) {
            c4eb2.DGl();
        }
        C0DX.A08(-838864756, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        C34662GdG c34662GdG;
        int iA02 = C0DX.A02(-96050328);
        super.onPause();
        C32841Fd8 c32841Fd8 = this.A0D;
        if (c32841Fd8 != null) {
            C34071G3h c34071G3h = c32841Fd8.A00.A00;
            C18N.A19();
            C1YE c1ye = c34071G3h.A03;
            c1ye.A05("messaging.graph.contactmanagement.ContactManagementLifeCycleInterfaceSpec", "onPause");
            c1ye.A00();
        }
        Fh4 fh4 = this.A0C;
        if (fh4 != null && (c34662GdG = fh4.A03.A02) != null) {
            c34662GdG.A01();
        }
        C0DX.A08(-1523961239, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-650073672);
        super.onResume();
        C32841Fd8 c32841Fd8 = this.A0D;
        if (c32841Fd8 != null) {
            C34071G3h c34071G3h = c32841Fd8.A00.A00;
            C18N.A19();
            C1YE c1ye = c34071G3h.A03;
            c1ye.A05("messaging.graph.contactmanagement.ContactManagementLifeCycleInterfaceSpec", "onResume");
            c1ye.A00();
        }
        A03(this);
        LithoView lithoView = this.A05;
        if (lithoView == null) {
            C24750yX.A0O("contactsListView");
            throw C0RU.createAndThrow();
        }
        lithoView.A03 = this.A0g;
        C0DX.A08(-829553058, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A0R = false;
        C32841Fd8 c32841Fd8 = this.A0D;
        if (c32841Fd8 != null) {
            C34071G3h c34071G3h = c32841Fd8.A00.A00;
            C18N.A19();
            C1YE c1ye = c34071G3h.A03;
            c1ye.A05("messaging.graph.contactmanagement.ContactManagementLifeCycleInterfaceSpec", "onViewCreated");
            c1ye.A00();
        }
        getParentFragmentManager().A1J(new C34546GbJ(this, 2));
        A1Y();
    }
}
