package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.aistudiotab.plugins.tab.tabcontent.AiStudioTabContentImplementation;
import com.facebook.messaging.aibot.aitab.plugins.tabcontent.AiTabContentImplementation;
import com.facebook.messaging.aibot.nux.AiBotNuxBottomsheetFragment;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.contactstab.tab.plugins.tabcontent.MontageTabContentImplementation;
import com.facebook.messaging.fbtab.plugins.core.tabcontent.FbTabContentImplementation;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.messaging.inbox.jewel.jeweltab.plugins.core.tabcontent.JewelTabContentImplementation;
import com.facebook.messaging.inbox.tab.plugins.core.tabcontent.InboxTabContentImplementation;
import com.facebook.messaging.moretab.plugins.core.tabcontent.MoreTabContentImplementation;
import com.facebook.messaging.nativepagereply.plugins.privatereplytab.tabcontent.PrivateReplyTabContentImplementation;
import com.facebook.messaging.nativepagereply.plugins.toolstab.tabcontent.BusinessToolsTabContentImplementation;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.peopletab.plugins.tab.tabcontent.PeopleTabContentImplementation;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.DarkColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1cx */
/* loaded from: classes2.dex */
public final class C33891cx extends C62082rd implements HRL {
    public static final String __redex_internal_original_name = "M4TabNavigationFragment";
    public int A00;
    public int A01;
    public View A02;
    public C46221Lu6 A03;
    public C42261tN A04;
    public C40171pA A05;
    public C34701ea A06;
    public C34851ep A07;
    public C42301tT A08;
    public C34761eg A09;
    public C34551e9 A0A;
    public C42251tM A0B;
    public MultiSelectBroadcastReceiver$BulkActionsConfig A0C;
    public C33901cz A0D;
    public ListenableFuture A0E;
    public String A0F;
    public boolean A0G;
    public boolean A0H;
    public int A0I;
    public C4EB A0J;
    public C4EB A0K;
    public C4EB A0L;
    public List A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0V;
    public final C273418w A0Y;
    public final C273418w A0e;
    public final C4FL A0g;
    public final C4Hf A0h;
    public final C0K4 A0i;
    public final C0K4 A0j;
    public final C33961d5 A0k;
    public final C33951d4 A0l;
    public final C33931d2 A0m;
    public final C33941d3 A0n;
    public final C4GU A0o;
    public final List A0p;
    public final Set A0q;
    public final C273418w A0c = C273318u.A00(65907);
    public final C273418w A0b = C273518x.A00(65969);
    public final C273418w A0f = C273318u.A00(65910);
    public final C273418w A0d = C273318u.A00(67442);
    public final C273418w A0a = C273318u.A00(67441);
    public final C273418w A0X = C273518x.A00(16730);
    public final C273418w A0W = C273518x.A00(101295);
    public final C273418w A0Z = C273518x.A00(67444);

    public C33891cx() {
        Integer num = C0RG.A0C;
        this.A0j = AnonymousClass016.A00(num, new C61812rB(this, 13));
        this.A0S = C273518x.A00(67028);
        this.A0Y = C273518x.A00(83206);
        this.A0T = C273518x.A00(65727);
        this.A0U = C273518x.A00(83029);
        this.A0R = C273318u.A00(68082);
        this.A0Q = C273318u.A00(98404);
        this.A0e = C273318u.A00(67447);
        this.A0N = C273518x.A00(67762);
        this.A0P = C273518x.A00(66034);
        this.A0V = C273318u.A00(67974);
        this.A0O = C273518x.A00(67779);
        String string = AbstractC066106z.A00().toString();
        C24750yX.A0C(string);
        this.A0F = string;
        this.A0H = true;
        this.A0C = new MultiSelectBroadcastReceiver$BulkActionsConfig(0, false, false, false, false, false, false);
        C17700kr c17700kr = C17700kr.A00;
        this.A0p = c17700kr;
        this.A0i = AnonymousClass016.A00(num, new C61812rB(this, 12));
        this.A0D = C33901cz.A01;
        this.A0q = new HashSet(c17700kr);
        this.A0h = new C4Hf() { // from class: X.1d0
            public C33911d0() {
            }

            @Override // p000X.InterfaceC883249o
            public boolean Bhy(EnumC34711eb enumC34711eb) {
                boolean zA00;
                long j;
                C33891cx c33891cx = this.A00;
                C34551e9 c34551e9 = c33891cx.A0A;
                if (c34551e9 == null) {
                    C24750yX.A0O("tabContentInterface");
                    throw C0RU.createAndThrow();
                }
                String str = enumC34711eb.tabFinderKey;
                C0X0 childFragmentManager = c33891cx.getChildFragmentManager();
                C34541e8 c34541e8 = c34551e9.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c34541e8.A0O;
                c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "onLongClickTabIcon");
                try {
                    try {
                        try {
                            if (str.equals("more") && C34541e8.A08(c34541e8)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.moretab.core.tabcontent.MoreTabContentImplementation", "onLongClickTabIcon");
                                MoreTabContentImplementation moreTabContentImplementation = c34541e8.A07;
                                C24750yX.A0G(childFragmentManager, 0);
                                zA00 = C3E1.A00(moreTabContentImplementation.A00, childFragmentManager, moreTabContentImplementation.A01);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } else {
                                if (!str.equals("ai_studio") || !C34541e8.A02(c34541e8)) {
                                    return false;
                                }
                                C18O.A14(c1ye, "onLongClickTabIcon", atomicIntegerA15);
                                C23061AwO c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c34541e8.A01.A01);
                                c23061AwOA04.A0P("Select Mode (restart your app)");
                                c23061AwOA04.A0N(new DialogInterface.OnClickListener() { // from class: X.3My
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        Function0 function0;
                                        String str2;
                                        if (i == 0) {
                                            function0 = C55276Reb.A00;
                                            str2 = "text-only";
                                        } else if (i == 1) {
                                            function0 = C55277Rec.A00;
                                            str2 = "text+voice+embodiment";
                                        } else {
                                            if (i != 2) {
                                                return;
                                            }
                                            function0 = C55278Red.A00;
                                            str2 = "not_selected";
                                        }
                                        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                                        C1Cv c1Cv = new C1Cv(function0);
                                        C28051Cd c28051Cd = C3F5.A00;
                                        fbSharedPreferencesA0W.CmX(c1Cv, c28051Cd);
                                        C48c c48cEdit = fbSharedPreferencesA0W.edit();
                                        c48cEdit.CkF(c28051Cd, str2);
                                        c48cEdit.commitImmediately();
                                    }
                                }, new String[]{"text-only", "text+voice+embodiment", "reset"});
                                c23061AwOA04.A03();
                                zA00 = true;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            }
                            return zA00;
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

            @Override // p000X.InterfaceC883249o
            public void Cg4(EnumC34711eb enumC34711eb) {
                C24750yX.A0G(enumC34711eb, 0);
                this.A00.A1b(null, enumC34711eb);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:202:0x001c  */
            @Override // p000X.InterfaceC883249o
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void Cg6(EnumC34711eb enumC34711eb, Integer num2) {
                boolean z;
                String str;
                Fragment fragmentA0a;
                C22560Anf c22560Anf;
                C24750yX.A0G(num2, 1);
                C33891cx c33891cx = this.A00;
                C02M.A05("M4TabNavigationFragment.showTabOrScrollToTop", 33183788);
                try {
                    if (c33891cx.A1X() == enumC34711eb) {
                        z = C33891cx.A0K(c33891cx) ? false : true;
                    }
                    Integer num3 = C0RG.A00;
                    C34551e9 c34551e9A06 = c33891cx.A0A;
                    if (c34551e9A06 == null) {
                        c34551e9A06 = C33891cx.A06(c33891cx);
                    }
                    String str2 = enumC34711eb.tabFinderKey;
                    C34541e8 c34541e8 = c34551e9A06.A00.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = c34541e8.A0O;
                    c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "onClickTabIconStart");
                    try {
                        if (str2.equals("ai_studio") && C34541e8.A02(c34541e8)) {
                            C18O.A14(c1ye, "onClickTabIconStart", atomicInteger);
                            try {
                                try {
                                    AiStudioTabContentImplementation aiStudioTabContentImplementation = c34541e8.A01;
                                    if (!z) {
                                        C34801ek c34801ek = (C34801ek) C273418w.A0D(aiStudioTabContentImplementation.A04);
                                        FbUserSession fbUserSession = aiStudioTabContentImplementation.A02;
                                        if (!c34801ek.A02(fbUserSession)) {
                                            C81093pf c81093pf = (C81093pf) C273418w.A0D(aiStudioTabContentImplementation.A06);
                                            String string2 = C2ON.A0B.toString();
                                            C273418w.A0G(aiStudioTabContentImplementation.A03);
                                            boolean zA0X = C34781ei.A0X(fbUserSession);
                                            C24750yX.A0G(string2, 0);
                                            C81093pf.A00(c81093pf).markerStart(283774581, true);
                                            c81093pf.A0E(AbstractC76793hO.A00(226), string2);
                                            c81093pf.A0E(AbstractC76793hO.A00(535), String.valueOf(zA0X));
                                        }
                                    }
                                    C18P.A18(c1ye);
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                            }
                        }
                        c1ye.A00();
                        if (z) {
                            C34701ea c34701ea = c33891cx.A06;
                            if (c34701ea == null) {
                                str = "fragmentPresenter";
                                C24750yX.A0O(str);
                            }
                            C0X0 childFragmentManager = c33891cx.getChildFragmentManager();
                            C24750yX.A0C(childFragmentManager);
                            EnumC34711eb enumC34711ebA1X = c33891cx.A1X();
                            InterfaceC76553fX interfaceC76553fXA04 = C33891cx.A04(c33891cx);
                            C24750yX.A0G(enumC34711ebA1X, 1);
                            String strName = enumC34711ebA1X.name();
                            if (childFragmentManager.A0a(strName) != null && !c34701ea.A02(childFragmentManager, interfaceC76553fXA04, enumC34711ebA1X) && (fragmentA0a = childFragmentManager.A0a(strName)) != 0 && !(fragmentA0a instanceof C45411z9)) {
                                if (c34701ea.A01.contains(enumC34711ebA1X.tabFinderKey)) {
                                    C34551e9 c34551e9 = c34701ea.A00;
                                    String str3 = enumC34711ebA1X.tabFinderKey;
                                    C34541e8 c34541e82 = c34551e9.A00.A00;
                                    atomicInteger.getAndIncrement();
                                    c1ye = c34541e82.A0O;
                                    c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "scrollToTopOfPage");
                                    try {
                                        try {
                                            try {
                                                if (str3.equals("inbox") && C34541e8.A07(c34541e82)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.inbox.tab.core.tabcontent.InboxTabContentImplementation", "scrollToTopOfPage");
                                                    ((C34871er) fragmentA0a).CuF();
                                                } else if (str3.equals("montage") && C34541e8.A04(c34541e82)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.contactstab.tab.tabcontent.MontageTabContentImplementation", "scrollToTopOfPage");
                                                    ((InterfaceC89534Fq) fragmentA0a).CuF();
                                                } else if (str3.equals("more") && C34541e8.A08(c34541e82)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.moretab.core.tabcontent.MoreTabContentImplementation", "scrollToTopOfPage");
                                                    if ((fragmentA0a instanceof C22560Anf) && (c22560Anf = (C22560Anf) fragmentA0a) != null) {
                                                        c22560Anf.A0B.A05(0, true);
                                                    }
                                                } else if (str3.equals("jewel") && C34541e8.A06(c34541e82)) {
                                                    C18O.A19(c1ye, "scrollToTopOfPage", atomicInteger);
                                                    if (fragmentA0a instanceof C23378B5z) {
                                                        Fragment fragmentA0X = ((C23378B5z) fragmentA0a).getChildFragmentManager().A0X(R.id._name_removed__res_0x7f0b0c12);
                                                        if (fragmentA0X instanceof B4V) {
                                                            B4V b4v = (B4V) fragmentA0X;
                                                            if (!((List) ((BTN) ((C23148Ay0) b4v.A0K.getValue()).A0A.getValue()).A00).isEmpty()) {
                                                                C120855mo c120855mo = b4v.A02;
                                                                if (c120855mo == null) {
                                                                    C24750yX.A0O("jewelListController");
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                c120855mo.A02(num3, 0, 0);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    if (str3.equals("people") && C34541e8.A0B(c34541e82)) {
                                                        C18O.A1B(c1ye, "scrollToTopOfPage", atomicInteger);
                                                    }
                                                    c1ye.A00();
                                                }
                                                c1ye.A00();
                                            } finally {
                                            }
                                        } catch (Exception e2) {
                                            throw e2;
                                        }
                                    } catch (Throwable th) {
                                        c1ye.A00();
                                        throw th;
                                    }
                                } else {
                                    if (interfaceC76553fXA04 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    interfaceC76553fXA04.CuG(fragmentA0a);
                                }
                            }
                        } else {
                            c33891cx.A0F = AbstractC066106z.A00().toString();
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("is_from_tab_bar", true);
                            c33891cx.A1b(bundle, enumC34711eb);
                        }
                        C34851ep c34851ep = c33891cx.A07;
                        str = "tabConfiguration";
                        if (c34851ep != null) {
                            if (c34851ep.A00.contains(enumC34711eb) && enumC34711eb != EnumC34711eb.A02) {
                                if (C33891cx.A0O(c33891cx, enumC34711eb)) {
                                    C34551e9 c34551e9A062 = c33891cx.A0A;
                                    if (c34551e9A062 == null) {
                                        c34551e9A062 = C33891cx.A06(c33891cx);
                                    }
                                    String str4 = enumC34711eb.tabFinderKey;
                                    C34541e8 c34541e83 = c34551e9A062.A00.A00;
                                    atomicInteger.getAndIncrement();
                                    c1ye = c34541e83.A0O;
                                    c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "onClickTabIconEnd");
                                    try {
                                        try {
                                            try {
                                                if (str4.equals("inbox") && C34541e8.A07(c34541e83)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.inbox.tab.core.tabcontent.InboxTabContentImplementation", "onClickTabIconEnd");
                                                    InboxTabContentImplementation inboxTabContentImplementation = c34541e83.A06;
                                                    if (C18N.A1X((InterfaceC90164Io) C273418w.A0D(((C57172hF) C273418w.A0D(inboxTabContentImplementation.A05)).A00), 36322177645103737L) && z) {
                                                        inboxTabContentImplementation.A09.CfZ(AbstractC26426CdH.A00(inboxTabContentImplementation.A01, inboxTabContentImplementation.A02), EnumC680738j.TAB_BAR);
                                                        inboxTabContentImplementation.A03.A02(AnonymousClass001.A08("navigate_to_inbox_tab"));
                                                    } else if (((C41121qz) C273418w.A0D(inboxTabContentImplementation.A04)).A00() && z) {
                                                        inboxTabContentImplementation.A09.CfX(C0RG.A01);
                                                    }
                                                } else if (str4.equals("business_tools") && C34541e8.A0A(c34541e83)) {
                                                    C18O.A16(c1ye, "onClickTabIconEnd", atomicInteger);
                                                    BusinessToolsTabContentImplementation businessToolsTabContentImplementation = c34541e83.A09;
                                                    C273418w.A0G(businessToolsTabContentImplementation.A03);
                                                    FbUserSession fbUserSession2 = businessToolsTabContentImplementation.A01;
                                                    C32150Ezq c32150Ezq = businessToolsTabContentImplementation.A04;
                                                    Integer numValueOf = c32150Ezq != null ? Integer.valueOf(c32150Ezq.A00) : null;
                                                    C24750yX.A0G(fbUserSession2, 0);
                                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_tools_tab_tab_button_click");
                                                    if (c62112rgA0A.isSampled()) {
                                                        C62112rg.A06(c62112rgA0A, "biim_tools_tab");
                                                        C66602zo c66602zo = new C66602zo();
                                                        c66602zo.A06("badge_number", numValueOf != null ? C18O.A0b(numValueOf) : null);
                                                        C62112rg.A03(c66602zo, c62112rgA0A, fbUserSession2);
                                                    }
                                                } else if (str4.equals("more") && C34541e8.A08(c34541e83)) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.moretab.core.tabcontent.MoreTabContentImplementation", "onClickTabIconEnd");
                                                    ((C140096h2) AbstractC29061Hl.A06(c34541e83.A07.A01, 101296)).A03("tap", "hamburger");
                                                } else if (str4.equals("jewel") && C34541e8.A06(c34541e83)) {
                                                    C18O.A19(c1ye, "onClickTabIconEnd", atomicInteger);
                                                    AbstractC122415pY.A00(C2KL.SINGLE_CLICK, Long.valueOf(((JewelDataProvider) C273418w.A0D(c34541e83.A05.A02)).A07()));
                                                } else {
                                                    if (str4.equals("people") && C34541e8.A0B(c34541e83)) {
                                                        C18O.A1B(c1ye, "onClickTabIconEnd", atomicInteger);
                                                    }
                                                    c1ye.A00();
                                                }
                                                long j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                c1ye.A00();
                                            } finally {
                                            }
                                        } catch (Exception e3) {
                                            throw e3;
                                        }
                                    } catch (Throwable th2) {
                                        c1ye.A00();
                                        throw th2;
                                    }
                                } else {
                                    ((C40151p8) C273418w.A0D(c33891cx.A0b)).A00(enumC34711eb).BvZ(C18O.A0B(c33891cx), z);
                                }
                                C33891cx.A0H(c33891cx, 1);
                            }
                            C02M.A00(197210249);
                            return;
                        }
                        C24750yX.A0O(str);
                    } catch (Throwable th3) {
                        c1ye.A00();
                    }
                } catch (Throwable th4) {
                    C02M.A00(-87001636);
                    throw th4;
                }
            }
        };
        this.A0g = new C65002wy(this, 1);
        this.A0m = new C33931d2(this);
        this.A0n = new C33941d3(this);
        this.A0o = new C63152tP(this, 2);
        this.A0l = new C33951d4(this);
        this.A0k = new C33961d5(this);
    }

    private final C1z1 A01() {
        Long lValueOf;
        String str;
        C1z1 c1z1 = new C1z1();
        C34851ep c34851ep = this.A07;
        if (c34851ep == null) {
            C24750yX.A0O("tabConfiguration");
            throw C0RU.createAndThrow();
        }
        for (EnumC34711eb enumC34711eb : c34851ep.A00) {
            C4C0 c4c0A02 = A02(enumC34711eb);
            if (c4c0A02 != null) {
                long j = c4c0A02.A00.A00;
                C1z3 c1z3 = C1z3.$redex_init_class;
                switch (enumC34711eb.ordinal()) {
                    case 0:
                        lValueOf = Long.valueOf(j);
                        str = "chats";
                        c1z1.A06(str, lValueOf);
                        break;
                    case 3:
                    case 4:
                        lValueOf = Long.valueOf(j);
                        str = "people";
                        c1z1.A06(str, lValueOf);
                        break;
                    case 6:
                        lValueOf = Long.valueOf(j);
                        str = "stories";
                        c1z1.A06(str, lValueOf);
                        break;
                    case 11:
                        lValueOf = Long.valueOf(j);
                        str = "meta_ai";
                        c1z1.A06(str, lValueOf);
                        break;
                    case 14:
                        lValueOf = Long.valueOf(j);
                        str = "jewel";
                        c1z1.A06(str, lValueOf);
                        break;
                }
            }
        }
        return c1z1;
    }

    private final C4C0 A02(EnumC34711eb enumC34711eb) {
        if (A0O(this, enumC34711eb)) {
            return A06(this).A00(enumC34711eb.tabFinderKey);
        }
        ((C40151p8) C273418w.A0D(this.A0b)).A00(enumC34711eb);
        requireContext();
        this.A0i.getValue();
        C4C0 c4c0 = AnonymousClass200.A00;
        C24750yX.A0D(c4c0);
        return c4c0;
    }

    public static final DrawerFolderKey A03(C33891cx c33891cx) {
        if (A0K(c33891cx)) {
            LifecycleOwner lifecycleOwnerA0a = c33891cx.getChildFragmentManager().A0a("show_folder_in_menu_tab");
            if (lifecycleOwnerA0a instanceof C4IY) {
                return ((C4IY) lifecycleOwnerA0a).Akf();
            }
        }
        return null;
    }

    public static final InterfaceC76553fX A04(C33891cx c33891cx) {
        if (A0O(c33891cx, c33891cx.A1X())) {
            return null;
        }
        return ((C40151p8) C273418w.A0D(c33891cx.A0b)).A00(c33891cx.A1X());
    }

    @NeverInline
    private final EnumC34711eb A05() {
        C34851ep c34851ep = this.A07;
        if (c34851ep != null) {
            return (EnumC34711eb) c34851ep.A00.get(this.A0I);
        }
        C273418w.A06(this.A0T).DBI(__redex_internal_original_name, "Tab configuration hasn't been initialized yet");
        return EnumC34711eb.A0H;
    }

    public static final C34551e9 A06(C33891cx c33891cx) {
        C34551e9 c34551e9 = c33891cx.A0A;
        if (c34551e9 != null) {
            return c34551e9;
        }
        C24750yX.A0O("tabContentInterface");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final MigColorScheme A07(boolean z) {
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A08(requireContext(), null, 66203);
        if (!z) {
            EnumC34711eb enumC34711ebA1X = A1X();
            EnumC34711eb enumC34711eb = EnumC34711eb.A03;
            if (enumC34711ebA1X == enumC34711eb) {
                C273418w.A0G(this.A0N);
                if (!C34781ei.A0Y(C18O.A0B(this))) {
                    if (A0J()) {
                        migColorScheme = DarkColorScheme.A00;
                        if (migColorScheme == null) {
                            DarkColorScheme darkColorScheme = new DarkColorScheme();
                            DarkColorScheme.A00 = darkColorScheme;
                            return darkColorScheme;
                        }
                    } else if (A1X() == enumC34711eb) {
                        C34801ek c34801ek = (C34801ek) C273418w.A0D(this.A0P);
                        C0K4 c0k4 = this.A0i;
                        if (c34801ek.A02((AnonymousClass473) c0k4.getValue())) {
                            C0M4 c0m4 = this.A0N.A00;
                            if (((C34781ei) c0m4.get()).A1G((FbUserSession) c0k4.getValue()) && !C24750yX.areEqual(((C34781ei) c0m4.get()).A0m((FbUserSession) c0k4.getValue()), "list_native")) {
                            }
                        }
                    }
                }
            }
        }
        return migColorScheme;
    }

    private final void A08() {
        if (this.A07 == null) {
            this.A07 = ((C34771eh) C273418w.A0D(this.A0c)).A05(getContext());
        }
    }

    private final void A09() {
        C34761eg c34761eg = this.A09;
        if (c34761eg != null) {
            c34761eg.A01();
        }
        Object value = this.A0i.getValue();
        if (value == null) {
            throw AnonymousClass001.A0O();
        }
        this.A09 = new C34761eg((C34741ee) C1Y5.A00("com_facebook_messaging_navigation_home_tabs_plugins_interfaces_secondarydata_TabToolbarSecondaryDataInterfaceSpec", "All", new Object[]{value, requireContext(), this.A0k, A1X()}));
    }

    private final void A0A() {
        if (this.A0B == null) {
            throw AnonymousClass001.A0O();
        }
        boolean z = false;
        if (A1X() != EnumC34711eb.A03 && (A1X() != EnumC34711eb.A0D ? this.A00 != this.A01 || this.A0h.A00.Ahe() == null : !A0K(this))) {
            z = true;
        }
        A1e(z);
    }

    private final void A0B(int i, Bundle bundle) {
        int i2;
        C02M.A05("M4TabNavigationFragment.showTab", -798825738);
        try {
            if (this.A00 == i && bundle == null && !A0K(this)) {
                i2 = -1171393549;
            } else {
                A02(A1X());
                this.A0I = this.A00;
                this.A00 = i;
                A0C(bundle, this);
                EnumC34711eb enumC34711ebA1X = A1X();
                C34551e9 c34551e9A06 = this.A0A;
                if (c34551e9A06 == null) {
                    c34551e9A06 = A06(this);
                }
                C34541e8 c34541e8 = c34551e9A06.A00.A00;
                AtomicInteger atomicInteger = C1Y5.A04;
                atomicInteger.getAndIncrement();
                C1YE c1ye = c34541e8.A0O;
                c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "visibleTabChanged");
                try {
                    try {
                        if (C34541e8.A02(c34541e8)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.aibot.aistudiotab.tab.tabcontent.AiStudioTabContentImplementation", "visibleTabChanged");
                            try {
                                AiStudioTabContentImplementation aiStudioTabContentImplementation = c34541e8.A01;
                                C24750yX.A0G(enumC34711ebA1X, 0);
                                if (enumC34711ebA1X != EnumC34711eb.A03) {
                                    C0M4 c0m4 = aiStudioTabContentImplementation.A06.A00;
                                    ((C81093pf) c0m4.get()).A0C("user_left_surface");
                                    ((C81093pf) c0m4.get()).A09(C0RG.A0C);
                                }
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        if (C34541e8.A06(c34541e8)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.inbox.jewel.jeweltab.core.tabcontent.JewelTabContentImplementation", "visibleTabChanged");
                            JewelTabContentImplementation jewelTabContentImplementation = c34541e8.A05;
                            C24750yX.A0G(enumC34711ebA1X, 0);
                            EnumC34711eb enumC34711eb = EnumC34711eb.A0B;
                            JewelDataProvider jewelDataProvider = (JewelDataProvider) jewelTabContentImplementation.A02.A00.get();
                            if (enumC34711ebA1X == enumC34711eb) {
                                jewelDataProvider.A02 = true;
                                jewelDataProvider.A0J.clear();
                                jewelDataProvider.A00 = 0;
                                JewelDataProvider.A06(jewelDataProvider);
                            } else {
                                jewelDataProvider.A02 = false;
                                if (jewelDataProvider.A03) {
                                    jewelDataProvider.A03 = false;
                                    jewelDataProvider.A08();
                                }
                            }
                            long j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        if (C34541e8.A0B(c34541e8)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.peopletab.tab.tabcontent.PeopleTabContentImplementation", "visibleTabChanged");
                            long j3 = c1ye.A00;
                            if (Systrace.A0F(j3)) {
                                C0CT.A00(j3, 820237276);
                            }
                        }
                        c1ye.A00();
                        A09();
                        C34761eg c34761eg = this.A09;
                        if (c34761eg != null) {
                            c34761eg.A00();
                        }
                        A05();
                        C25U c25u = (C25U) this.A0X.A00.get();
                        FbUserSession fbUserSession = (FbUserSession) this.A0i.getValue();
                        String strA0Z = AbstractC10760Rg.A0Z("tab_", enumC34711ebA1X.name());
                        c25u.A01(fbUserSession, strA0Z);
                        c25u.A02 = strA0Z;
                        i2 = 1478390625;
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } catch (Throwable th2) {
                    c1ye.A00();
                    throw th2;
                }
            }
            C02M.A00(i2);
        } catch (Throwable th3) {
            C02M.A00(-1915862457);
            throw th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x00ef A[Catch: all -> 0x0190, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0190, blocks: (B:84:0x0008, B:86:0x000c, B:88:0x0033, B:90:0x0056, B:91:0x005c, B:93:0x0062, B:95:0x006e, B:138:0x015f, B:140:0x0175, B:146:0x0185, B:147:0x0188, B:117:0x00ef), top: B:154:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00fb A[Catch: all -> 0x0181, TryCatch #1 {all -> 0x0181, blocks: (B:118:0x00f7, B:120:0x00fb, B:122:0x00ff, B:143:0x0180, B:123:0x0105, B:125:0x010c, B:126:0x010e, B:128:0x0115, B:131:0x0125, B:133:0x0148, B:134:0x014b, B:136:0x0159, B:129:0x011b, B:142:0x017c), top: B:155:0x00f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0175 A[Catch: all -> 0x0190, TryCatch #0 {all -> 0x0190, blocks: (B:84:0x0008, B:86:0x000c, B:88:0x0033, B:90:0x0056, B:91:0x005c, B:93:0x0062, B:95:0x006e, B:138:0x015f, B:140:0x0175, B:146:0x0185, B:147:0x0188, B:117:0x00ef), top: B:154:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x017c A[Catch: all -> 0x0181, TRY_ENTER, TryCatch #1 {all -> 0x0181, blocks: (B:118:0x00f7, B:120:0x00fb, B:122:0x00ff, B:143:0x0180, B:123:0x0105, B:125:0x010c, B:126:0x010e, B:128:0x0115, B:131:0x0125, B:133:0x0148, B:134:0x014b, B:136:0x0159, B:129:0x011b, B:142:0x017c), top: B:155:0x00f7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0C(Bundle bundle, C33891cx c33891cx) {
        int i;
        int i2;
        int i3;
        C4C0 c4c0A02;
        C02M.A05("M4TabNavigationFragment.updateTabContent", -1443202452);
        try {
            if (c33891cx.A0B != null) {
                A0E(c33891cx);
                C0M4 c0m4 = c33891cx.A0e.A00;
                c0m4.get();
                C0K4 c0k4 = c33891cx.A0i;
                C24750yX.A0G((FbUserSession) c0k4.getValue(), 0);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340344619930379L)) {
                    C42351tY c42351tY = (C42351tY) c0m4.get();
                    FbUserSession fbUserSession = (FbUserSession) c0k4.getValue();
                    EnumC34711eb enumC34711ebA1X = c33891cx.A1X();
                    C24750yX.A0G(fbUserSession, 0);
                    C24750yX.A0G(enumC34711ebA1X, 1);
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340344619930379L)) {
                        Iterator it = c42351tY.A00.iterator();
                        try {
                            while (it.hasNext()) {
                                if (((C1tZ) it.next()).A00(enumC34711ebA1X)) {
                                    C02M.A05("M4TabNavigationFragment.updateTabGatingFragment", -459316640);
                                    try {
                                        if (c33891cx.A0B == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        if (c33891cx.A06 == null) {
                                            C24750yX.A0O("fragmentPresenter");
                                        } else {
                                            c0k4.getValue();
                                            C0X0 childFragmentManager = c33891cx.getChildFragmentManager();
                                            C24750yX.A0C(childFragmentManager);
                                            C34851ep c34851ep = c33891cx.A07;
                                            if (c34851ep == null) {
                                                C24750yX.A0O("tabConfiguration");
                                            } else {
                                                int i4 = c33891cx.A00;
                                                A04(c33891cx);
                                                EnumC34711eb enumC34711eb = (EnumC34711eb) c34851ep.A00.get(i4);
                                                C0A7 c0a7 = new C0A7(childFragmentManager);
                                                C34701ea.A01(c0a7, childFragmentManager, c34851ep, enumC34711eb);
                                                String strName = enumC34711eb.name();
                                                Fragment fragmentA0a = childFragmentManager.A0a(strName);
                                                if (fragmentA0a == null) {
                                                    C45411z9 c45411z9 = new C45411z9();
                                                    Bundle bundleA0G = C18N.A0G();
                                                    bundleA0G.putString("arg_tab_type", strName);
                                                    c45411z9.setArguments(bundleA0G);
                                                    c0a7.A0S(c45411z9, strName, R.id._name_removed__res_0x7f0b09ee);
                                                } else {
                                                    if (fragmentA0a.isHidden()) {
                                                        c0a7.A0N(fragmentA0a);
                                                    }
                                                    i3 = -459777829;
                                                    C02M.A00(i3);
                                                    A0G(c33891cx);
                                                    c33891cx.A1Z();
                                                    A0F(c33891cx);
                                                    c4c0A02 = c33891cx.A02(c33891cx.A1X());
                                                    if (c4c0A02 != null) {
                                                        c4c0A02.A02();
                                                    }
                                                    i = 1569870293;
                                                }
                                                c0a7.A06();
                                                i3 = -459777829;
                                                C02M.A00(i3);
                                                A0G(c33891cx);
                                                c33891cx.A1Z();
                                                A0F(c33891cx);
                                                c4c0A02 = c33891cx.A02(c33891cx.A1X());
                                                if (c4c0A02 != null) {
                                                }
                                                i = 1569870293;
                                            }
                                        }
                                        throw C0RU.createAndThrow();
                                    } catch (Throwable th) {
                                        th = th;
                                        i2 = -608139675;
                                        C02M.A00(i2);
                                        throw th;
                                    }
                                }
                            }
                            if (c33891cx.A0B != null) {
                                throw AnonymousClass001.A0O();
                            }
                            C34701ea c34701ea = c33891cx.A06;
                            if (c34701ea == null) {
                                C24750yX.A0O("fragmentPresenter");
                            } else {
                                c0k4.getValue();
                                C0X0 childFragmentManager2 = c33891cx.mHost != null ? c33891cx.mChildFragmentManager : c33891cx.getChildFragmentManager();
                                C24750yX.A0C(childFragmentManager2);
                                C34851ep c34851ep2 = c33891cx.A07;
                                if (c34851ep2 == null) {
                                    C24750yX.A0O("tabConfiguration");
                                } else {
                                    int i5 = c33891cx.A00;
                                    InterfaceC76553fX interfaceC76553fXA04 = A04(c33891cx);
                                    EnumC34711eb enumC34711eb2 = (EnumC34711eb) c34851ep2.A00.get(i5);
                                    C0A7 c0a72 = new C0A7(childFragmentManager2);
                                    C34701ea.A01(c0a72, childFragmentManager2, c34851ep2, enumC34711eb2);
                                    C34701ea.A00(bundle, c0a72, childFragmentManager2, c34701ea, interfaceC76553fXA04, enumC34711eb2);
                                    c0a72.A06();
                                    if (!C0A8.A00(childFragmentManager2)) {
                                        childFragmentManager2.A0s();
                                    }
                                    C24750yX.A0G(enumC34711eb2, 1);
                                    Fragment fragmentA0a2 = childFragmentManager2.A0a(enumC34711eb2.name());
                                    if (fragmentA0a2 != null) {
                                        fragmentA0a2.setUserVisibleHint(true);
                                    }
                                    i3 = -241489107;
                                    C02M.A00(i3);
                                    A0G(c33891cx);
                                    c33891cx.A1Z();
                                    A0F(c33891cx);
                                    c4c0A02 = c33891cx.A02(c33891cx.A1X());
                                    if (c4c0A02 != null) {
                                    }
                                    i = 1569870293;
                                }
                            }
                            throw C0RU.createAndThrow();
                        } catch (Throwable th2) {
                            th = th2;
                            i2 = 2057214211;
                            C02M.A00(i2);
                            throw th;
                        }
                        C02M.A05("M4TabNavigationFragment.updateTabFragment", -24407243);
                    } else {
                        C02M.A05("M4TabNavigationFragment.updateTabFragment", -24407243);
                        if (c33891cx.A0B != null) {
                        }
                    }
                }
            } else {
                i = 332471331;
            }
            C02M.A00(i);
        } catch (Throwable th3) {
            C02M.A00(333491628);
            throw th3;
        }
    }

    public static final void A0D(C33891cx c33891cx) throws Throwable {
        Object objA08 = AbstractC272018e.A08(c33891cx.requireContext(), null, 66203);
        Context contextRequireContext = c33891cx.requireContext();
        C33931d2 c33931d2 = c33891cx.A0m;
        C4Hf c4Hf = c33891cx.A0h;
        C33941d3 c33941d3 = c33891cx.A0n;
        C0K4 c0k4 = c33891cx.A0i;
        Object value = c0k4.getValue();
        MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig = c33891cx.A0C;
        C34551e9 c34551e9 = new C34551e9((C34531e7) C1Y5.A00("com_facebook_messaging_navigation_home_tabs_plugins_interfaces_tabcontent_TabContentInterfaceSpec", "Messenger", new Object[]{contextRequireContext, c33931d2, c4Hf, objA08, c33941d3, value, Boolean.valueOf(multiSelectBroadcastReceiver$BulkActionsConfig.A06), Integer.valueOf(multiSelectBroadcastReceiver$BulkActionsConfig.A00)}));
        c33891cx.A0A = c34551e9;
        c33891cx.A0M = AbstractC061004r.A0D(c34551e9.A02());
        c33891cx.A0d.A00.get();
        FbUserSession fbUserSession = (FbUserSession) c0k4.getValue();
        C34551e9 c34551e92 = c33891cx.A0A;
        if (c34551e92 == null) {
            C24750yX.A0O("tabContentInterface");
            throw C0RU.createAndThrow();
        }
        c33891cx.A06 = new C34701ea(fbUserSession, c34551e92);
    }

    public static final void A0E(C33891cx c33891cx) {
        C42251tM c42251tM = c33891cx.A0B;
        if (c42251tM == null) {
            throw AnonymousClass001.A0O();
        }
        c42251tM.A00.setBackground(new ColorDrawable(((MigColorScheme) AbstractC272018e.A08(c33891cx.requireContext(), null, 66203)).BHB()));
    }

    /* JADX WARN: Removed duplicated region for block: B:351:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0693 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0F(C33891cx c33891cx) {
        int i;
        LithoView lithoView;
        C460720p c460720p;
        C34551e9 c34551e9;
        C460620o c460620o;
        Context context;
        int i2;
        long j;
        String string;
        String str;
        String string2;
        String str2;
        Context context2;
        C02M.A05("M4TabNavigationFragment.updateTabBar", 1540573102);
        try {
            C42251tM c42251tM = c33891cx.A0B;
            if (c42251tM != null && (lithoView = c42251tM.A01) != null) {
                boolean zA0L = A0L(c33891cx);
                c33891cx.A0G = zA0L;
                MigColorScheme migColorSchemeA07 = c33891cx.A07(false);
                C460320l c460320l = (C460320l) c33891cx.A0a.A00.get();
                C4Hf c4Hf = c33891cx.A0h;
                C34851ep c34851ep = c33891cx.A07;
                if (c34851ep == null) {
                    C24750yX.A0O("tabConfiguration");
                } else {
                    int i3 = c33891cx.A00;
                    C34551e9 c34551e92 = c33891cx.A0A;
                    if (c34551e92 == null) {
                        C24750yX.A0O("tabContentInterface");
                    } else if (!zA0L) {
                        boolean z = c33891cx.A0J() ? false : true;
                        Drawable gradientDrawable = c33891cx.A0J() ? new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, 0}) : null;
                        C24750yX.A0G(lithoView, 0);
                        C24750yX.A0G(c4Hf, 1);
                        C24750yX.A0G(migColorSchemeA07, 4);
                        c460320l.A00 = c34551e92;
                        c460320l.A01 = AbstractC061004r.A0D(c34551e92.A02());
                        C41681s6 c41681s6 = lithoView.A0A;
                        Context context3 = c41681s6.A0C;
                        C24750yX.A0C(context3);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context3, null, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        C460520n c460520n = new C460520n(c41681s6, new C460420m());
                        C460420m c460420m = c460520n.A01;
                        c460420m.A01 = fbUserSessionA06;
                        BitSet bitSet = c460520n.A02;
                        bitSet.set(4);
                        c460520n.A29("tab_bar");
                        c460520n.A2A("tab_bar");
                        ImmutableList immutableListA00 = AbstractC07670Bu.A00(c34851ep.A00);
                        C02M.A05("TabBarPresenter.createRenderInfo", 1246408313);
                        try {
                            ImmutableList.Builder builder = ImmutableList.builder();
                            Iterator<E> it = immutableListA00.iterator();
                            while (it.hasNext()) {
                                EnumC34711eb enumC34711eb = (EnumC34711eb) it.next();
                                C24750yX.A0F(enumC34711eb);
                                List list = c460320l.A01;
                                if (list == null || !list.contains(enumC34711eb.tabFinderKey) || (c34551e9 = c460320l.A00) == null) {
                                    if (i3 >= 0 && i3 < immutableListA00.size()) {
                                        immutableListA00.get(i3);
                                    }
                                    C40151p8 c40151p8 = c460320l.A02;
                                    C45901zy c45901zyBHc = c40151p8.A00(enumC34711eb).BHc(context3);
                                    String strBK0 = !c460320l.A03 ? c40151p8.A00(enumC34711eb).BK0(context3) : null;
                                    String strBHd = c40151p8.A00(enumC34711eb).BHd(context3);
                                    c40151p8.A00(enumC34711eb);
                                    C4C0 c4c0 = AnonymousClass200.A00;
                                    C24750yX.A0D(c4c0);
                                    c460720p = new C460720p(c45901zyBHc, c4c0.A00, enumC34711eb, strBK0, strBHd, false);
                                } else {
                                    String str3 = enumC34711eb.tabFinderKey;
                                    if (i3 >= 0 && i3 < immutableListA00.size()) {
                                        immutableListA00.get(i3);
                                    }
                                    C34541e8 c34541e8 = c34551e9.A00.A00;
                                    AtomicInteger atomicInteger = C1Y5.A04;
                                    atomicInteger.getAndIncrement();
                                    C1YE c1ye = c34541e8.A0O;
                                    c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "getTabIconModel");
                                    try {
                                        if (str3.equals("inbox") && C34541e8.A07(c34541e8)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.inbox.tab.core.tabcontent.InboxTabContentImplementation", "getTabIconModel");
                                            try {
                                                try {
                                                    InboxTabContentImplementation inboxTabContentImplementation = c34541e8.A06;
                                                    Context context4 = inboxTabContentImplementation.A01;
                                                    string = context4.getString(2132023822);
                                                    str = "tabIconContentDescription";
                                                    if (string == null) {
                                                        C2N6.A07(string, str);
                                                        throw C0RU.createAndThrow();
                                                    }
                                                    string2 = context4.getString(2132023824);
                                                    str2 = "title";
                                                    if (string2 == null) {
                                                        C2N6.A07(string2, str2);
                                                        throw C0RU.createAndThrow();
                                                    }
                                                    Drawable drawable = context4.getDrawable(((C45761zk) inboxTabContentImplementation.A08.A00.get()).A06(EnumC34131dQ.A50, EnumC45771zl.SIZE_32));
                                                    if (drawable == null) {
                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                    }
                                                    c460620o = new C460620o(AbstractC45891zx.A00(drawable, 20, -1, Integer.MIN_VALUE, Integer.MIN_VALUE), string, string2, false);
                                                    j = c1ye.A00;
                                                    if (Systrace.A0F(j)) {
                                                        C0CT.A00(j, 820237276);
                                                    }
                                                    c1ye.A00();
                                                    C4C0 c4c0A00 = c34551e9.A00(enumC34711eb.tabFinderKey);
                                                    if (c460620o == null) {
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                C18P.A18(c1ye);
                                                throw th;
                                            }
                                        } else if (str3.equals("montage") && C34541e8.A04(c34541e8)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.contactstab.tab.tabcontent.MontageTabContentImplementation", "getTabIconModel");
                                            MontageTabContentImplementation montageTabContentImplementation = c34541e8.A03;
                                            C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A01(), C1OD.A02, "msgr_stories_tab_appear");
                                            if (c62112rgA00.isSampled()) {
                                                c62112rgA00.A7f(AbstractC93724aA.A00(1403), (String) montageTabContentImplementation.A05.getValue());
                                                c62112rgA00.Beo();
                                            }
                                            Context context5 = montageTabContentImplementation.A00;
                                            string = context5.getString(2132027008);
                                            str = "tabIconContentDescription";
                                            if (string == null) {
                                                C2N6.A07(string, str);
                                                throw C0RU.createAndThrow();
                                            }
                                            string2 = context5.getString(2132027010);
                                            str2 = "title";
                                            if (string2 == null) {
                                                C2N6.A07(string2, str2);
                                                throw C0RU.createAndThrow();
                                            }
                                            Drawable drawable2 = context5.getDrawable(((C45761zk) montageTabContentImplementation.A02.A00.get()).A06(EnumC34131dQ.A7H, EnumC45771zl.SIZE_32));
                                            if (drawable2 == null) {
                                                throw new IllegalStateException("Required value was null.");
                                            }
                                            c460620o = new C460620o(AbstractC45891zx.A00(drawable2, 22, -1, 28, -1), string, string2, false);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                            c1ye.A00();
                                            C4C0 c4c0A002 = c34551e9.A00(enumC34711eb.tabFinderKey);
                                            if (c460620o == null) {
                                            }
                                        } else if (str3.equals("business_tools") && C34541e8.A0A(c34541e8)) {
                                            C18O.A16(c1ye, "getTabIconModel", atomicInteger);
                                            BusinessToolsTabContentImplementation businessToolsTabContentImplementation = c34541e8.A09;
                                            Context context6 = businessToolsTabContentImplementation.A00;
                                            string = context6.getString(2132019589);
                                            str = "tabIconContentDescription";
                                            if (string == null) {
                                                C2N6.A07(string, str);
                                                throw C0RU.createAndThrow();
                                            }
                                            string2 = context6.getString(2132019591);
                                            str2 = "title";
                                            if (string2 == null) {
                                                C2N6.A07(string2, str2);
                                                throw C0RU.createAndThrow();
                                            }
                                            Drawable drawable3 = context6.getDrawable(((C45761zk) C273418w.A0D(businessToolsTabContentImplementation.A02)).A06(EnumC34131dQ.A1I, EnumC45771zl.SIZE_32));
                                            if (drawable3 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            c460620o = new C460620o(AbstractC45891zx.A00(drawable3, 20, -1, Integer.MIN_VALUE, Integer.MIN_VALUE), string, string2, false);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                            c1ye.A00();
                                            C4C0 c4c0A0022 = c34551e9.A00(enumC34711eb.tabFinderKey);
                                            if (c460620o == null) {
                                            }
                                        } else if (str3.equals("private_replies") && C34541e8.A09(c34541e8)) {
                                            C18O.A17(c1ye, "getTabIconModel", atomicInteger);
                                            PrivateReplyTabContentImplementation privateReplyTabContentImplementation = c34541e8.A08;
                                            if (!privateReplyTabContentImplementation.A04) {
                                                AbstractC272018e.A05(83003);
                                                FbUserSession fbUserSession2 = privateReplyTabContentImplementation.A01;
                                                C24750yX.A0G(fbUserSession2, 0);
                                                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "biim_private_reply_comment_tab_impression");
                                                if (c62112rgA0A.isSampled()) {
                                                    c62112rgA0A.A6X("page_id", AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession2).A00));
                                                    c62112rgA0A.Beo();
                                                }
                                                privateReplyTabContentImplementation.A04 = true;
                                            }
                                            Context context7 = privateReplyTabContentImplementation.A00;
                                            string = context7.getString(2132031003);
                                            str = "tabIconContentDescription";
                                            if (string == null) {
                                                C2N6.A07(string, str);
                                                throw C0RU.createAndThrow();
                                            }
                                            string2 = context7.getString(2132031003);
                                            str2 = "title";
                                            if (string2 == null) {
                                                C2N6.A07(string2, str2);
                                                throw C0RU.createAndThrow();
                                            }
                                            Drawable drawable4 = context7.getDrawable(((C45761zk) C273418w.A0D(privateReplyTabContentImplementation.A02)).A04(EnumC34131dQ.A27));
                                            if (drawable4 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            c460620o = new C460620o(AbstractC45891zx.A00(drawable4, 20, -1, Integer.MIN_VALUE, Integer.MIN_VALUE), string, string2, false);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                            c1ye.A00();
                                            C4C0 c4c0A00222 = c34551e9.A00(enumC34711eb.tabFinderKey);
                                            if (c460620o == null) {
                                            }
                                        } else if (str3.equals("ai") && C34541e8.A03(c34541e8)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.aibot.aitab.tabcontent.AiTabContentImplementation", "getTabIconModel");
                                            AiTabContentImplementation aiTabContentImplementation = c34541e8.A02;
                                            aiTabContentImplementation.A04.A00.get();
                                            boolean zA00 = C34831en.A00();
                                            Context context8 = aiTabContentImplementation.A00;
                                            string = context8.getString(2132021576);
                                            str = "tabIconContentDescription";
                                            if (string == null) {
                                                C2N6.A07(string, str);
                                                throw C0RU.createAndThrow();
                                            }
                                            string2 = context8.getString(2132034603);
                                            str2 = "title";
                                            if (string2 == null) {
                                                C2N6.A07(string2, str2);
                                                throw C0RU.createAndThrow();
                                            }
                                            Drawable drawable5 = context8.getDrawable(((C45761zk) aiTabContentImplementation.A03.A00.get()).A05(zA00 ? EnumC34131dQ.A41 : EnumC34131dQ.A5x, EnumC45771zl.SIZE_32));
                                            if (drawable5 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            c460620o = new C460620o(AbstractC45891zx.A00(drawable5, Integer.MIN_VALUE, Integer.MIN_VALUE, 28, -1), string, string2, !zA00);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                            c1ye.A00();
                                            C4C0 c4c0A002222 = c34551e9.A00(enumC34711eb.tabFinderKey);
                                            if (c460620o == null) {
                                            }
                                        } else if (str3.equals("more") && C34541e8.A08(c34541e8)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.moretab.core.tabcontent.MoreTabContentImplementation", "getTabIconModel");
                                            MoreTabContentImplementation moreTabContentImplementation = c34541e8.A07;
                                            Context context9 = moreTabContentImplementation.A00;
                                            string = context9.getString(2132025688);
                                            str = "tabIconContentDescription";
                                            if (string == null) {
                                                C2N6.A07(string, str);
                                                throw C0RU.createAndThrow();
                                            }
                                            string2 = context9.getString(2132025689);
                                            str2 = "title";
                                            if (string2 == null) {
                                                C2N6.A07(string2, str2);
                                                throw C0RU.createAndThrow();
                                            }
                                            Drawable drawable6 = context9.getDrawable(((C45761zk) moreTabContentImplementation.A02.A00.get()).A05(EnumC34131dQ.A5D, EnumC45771zl.SIZE_32));
                                            if (drawable6 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            c460620o = new C460620o(AbstractC45891zx.A00(drawable6, 22, -1, 28, -1), string, string2, false);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                            c1ye.A00();
                                            C4C0 c4c0A0022222 = c34551e9.A00(enumC34711eb.tabFinderKey);
                                            if (c460620o == null) {
                                            }
                                        } else if (str3.equals("fb") && C34541e8.A05(c34541e8)) {
                                            C18O.A1A(c1ye, "getTabIconModel", atomicInteger);
                                            FbTabContentImplementation fbTabContentImplementation = c34541e8.A04;
                                            Context context10 = fbTabContentImplementation.A00;
                                            string = context10.getString(2132022594);
                                            str = "tabIconContentDescription";
                                            if (string == null) {
                                                C2N6.A07(string, str);
                                                throw C0RU.createAndThrow();
                                            }
                                            string2 = context10.getString(2132022595);
                                            str2 = "title";
                                            if (string2 == null) {
                                                C2N6.A07(string2, str2);
                                                throw C0RU.createAndThrow();
                                            }
                                            Drawable drawable7 = context10.getDrawable(((C45761zk) C273418w.A0D(fbTabContentImplementation.A04)).A04(EnumC34131dQ.A0J));
                                            if (drawable7 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            c460620o = new C460620o(AbstractC45891zx.A00(drawable7, 20, -1, Integer.MIN_VALUE, Integer.MIN_VALUE), string, string2, false);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                            c1ye.A00();
                                            C4C0 c4c0A00222222 = c34551e9.A00(enumC34711eb.tabFinderKey);
                                            if (c460620o == null) {
                                            }
                                        } else if (str3.equals("ai_studio") && C34541e8.A02(c34541e8)) {
                                            C18O.A14(c1ye, "getTabIconModel", atomicInteger);
                                            AiStudioTabContentImplementation aiStudioTabContentImplementation = c34541e8.A01;
                                            String strBGH = C18P.A0W().BGH(C3F5.A00);
                                            if (strBGH == null) {
                                                strBGH = "not_selected";
                                            }
                                            if (strBGH.equals("not_selected")) {
                                                context2 = aiStudioTabContentImplementation.A01;
                                                string = context2.getString(2132034602);
                                                C24750yX.A0F(string);
                                            } else {
                                                context2 = aiStudioTabContentImplementation.A01;
                                                string = AbstractC10760Rg.A0Z(context2.getString(2132034602), " (Override)");
                                            }
                                            string2 = context2.getString(2132021575);
                                            str2 = "tabIconContentDescription";
                                            if (string2 == null) {
                                                C2N6.A07(string2, str2);
                                                throw C0RU.createAndThrow();
                                            }
                                            str = "title";
                                            if (string == null) {
                                                C2N6.A07(string, str);
                                                throw C0RU.createAndThrow();
                                            }
                                            Drawable drawable8 = context2.getDrawable(((C45761zk) C273418w.A0D(aiStudioTabContentImplementation.A05)).A04(EnumC34131dQ.A2D));
                                            if (drawable8 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            c460620o = new C460620o(AbstractC45891zx.A00(drawable8, 22, -1, 28, -1), string2, string, false);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                            c1ye.A00();
                                            C4C0 c4c0A002222222 = c34551e9.A00(enumC34711eb.tabFinderKey);
                                            if (c460620o == null) {
                                            }
                                        } else if (str3.equals("jewel") && C34541e8.A06(c34541e8)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.inbox.jewel.jeweltab.core.tabcontent.JewelTabContentImplementation", "getTabIconModel");
                                            JewelTabContentImplementation jewelTabContentImplementation = c34541e8.A05;
                                            Context context11 = jewelTabContentImplementation.A00;
                                            string = context11.getString(2132024517);
                                            str = "tabIconContentDescription";
                                            if (string == null) {
                                                C2N6.A07(string, str);
                                                throw C0RU.createAndThrow();
                                            }
                                            string2 = context11.getString(2132024518);
                                            str2 = "title";
                                            if (string2 == null) {
                                                C2N6.A07(string2, str2);
                                                throw C0RU.createAndThrow();
                                            }
                                            Drawable drawable9 = context11.getDrawable(((C45761zk) jewelTabContentImplementation.A03.A00.get()).A05(EnumC34131dQ.A14, EnumC45771zl.SIZE_32));
                                            if (drawable9 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            c460620o = new C460620o(AbstractC45891zx.A00(drawable9, 22, -1, 28, -1), string, string2, false);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                            c1ye.A00();
                                            C4C0 c4c0A0022222222 = c34551e9.A00(enumC34711eb.tabFinderKey);
                                            if (c460620o == null) {
                                            }
                                        } else if (str3.equals("people") && C34541e8.A0B(c34541e8)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.peopletab.tab.tabcontent.PeopleTabContentImplementation", "getTabIconModel");
                                            PeopleTabContentImplementation peopleTabContentImplementation = c34541e8.A0A;
                                            C0M4 c0m4 = peopleTabContentImplementation.A03.A00;
                                            c0m4.get();
                                            int iAxI = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342595184436138L) ? (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624070159894067L) : 2;
                                            c0m4.get();
                                            int iAxI2 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342595184436138L) ? (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624070160090678L) : 0;
                                            if (iAxI != 1) {
                                                context = peopleTabContentImplementation.A00;
                                                i2 = 2132030334;
                                                if (iAxI != 2) {
                                                    i2 = 2132030335;
                                                }
                                            } else {
                                                context = peopleTabContentImplementation.A00;
                                                i2 = 2132030336;
                                            }
                                            String string3 = context.getString(i2);
                                            C24750yX.A0C(string3);
                                            EnumC34131dQ enumC34131dQ = iAxI2 == 1 ? EnumC34131dQ.A05 : EnumC34131dQ.A3d;
                                            String string4 = context.getString(2132030328);
                                            if (string4 == null) {
                                                C2N6.A07(string4, "tabIconContentDescription");
                                                throw C0RU.createAndThrow();
                                            }
                                            Drawable drawable10 = context.getDrawable(((C45761zk) peopleTabContentImplementation.A02.A00.get()).A05(enumC34131dQ, EnumC45771zl.SIZE_32));
                                            if (drawable10 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            c460620o = new C460620o(AbstractC45891zx.A00(drawable10, 22, -1, 28, -1), string4, string3, false);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                            c1ye.A00();
                                            C4C0 c4c0A00222222222 = c34551e9.A00(enumC34711eb.tabFinderKey);
                                            if (c460620o == null) {
                                            }
                                        } else {
                                            c1ye.A00();
                                            c460620o = null;
                                            C4C0 c4c0A002222222222 = c34551e9.A00(enumC34711eb.tabFinderKey);
                                            if (c460620o == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            if (c4c0A002222222222 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            C42271tO c42271tO = c4c0A002222222222.A00;
                                            C45901zy c45901zy = c460620o.A00;
                                            String str4 = c460620o.A02;
                                            String str5 = c460620o.A01;
                                            C24750yX.A0C(str5);
                                            c460720p = new C460720p(c45901zy, c42271tO, enumC34711eb, str4, str5, c460620o.A03);
                                        }
                                    } catch (Throwable th2) {
                                        c1ye.A00();
                                        throw th2;
                                    }
                                }
                                builder.add((Object) c460720p);
                            }
                            ImmutableList immutableListBuild = builder.build();
                            C24750yX.A0C(immutableListBuild);
                            C02M.A00(-1511855944);
                            c460420m.A05 = immutableListBuild;
                            bitSet.set(6);
                            c460420m.A00 = i3;
                            bitSet.set(2);
                            c460420m.A04 = migColorSchemeA07;
                            bitSet.set(1);
                            c460420m.A02 = c4Hf;
                            bitSet.set(3);
                            c460420m.A03 = c460320l.A00;
                            bitSet.set(5);
                            c460420m.A06 = z;
                            bitSet.set(0);
                            AbstractC88894Cm.A05(bitSet, c460520n.A03, 7);
                            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                c460520n.A0D();
                            }
                            lithoView.A11(c460420m);
                            if (gradientDrawable == null) {
                                gradientDrawable = new ColorDrawable(migColorSchemeA07.BHB());
                            }
                            lithoView.setBackground(gradientDrawable);
                            A0I(c33891cx, false);
                            i = 704846709;
                        } catch (Throwable th3) {
                            C02M.A00(810372710);
                            throw th3;
                        }
                    }
                }
                throw C0RU.createAndThrow();
            }
            i = 1703203843;
            C02M.A00(i);
        } catch (Throwable th4) {
            C02M.A00(-173663352);
            throw th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:467:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x02c4 A[Catch: all -> 0x06cb, TryCatch #5 {all -> 0x06cb, blocks: (B:327:0x0008, B:330:0x0010, B:332:0x0043, B:334:0x004a, B:336:0x004e, B:633:0x06ca, B:337:0x0055, B:339:0x006f, B:341:0x0088, B:342:0x0091, B:347:0x00c4, B:348:0x00ca, B:350:0x00db, B:352:0x00df, B:446:0x0240, B:463:0x028d, B:465:0x02b8, B:469:0x02c7, B:470:0x02c9, B:474:0x02d0, B:475:0x02d4, B:477:0x02dc, B:479:0x02f1, B:481:0x02f7, B:483:0x031d, B:484:0x0324, B:482:0x02ff, B:487:0x032c, B:490:0x0332, B:492:0x0341, B:605:0x0664, B:606:0x066b, B:608:0x066f, B:611:0x0675, B:615:0x067c, B:617:0x0680, B:619:0x0684, B:621:0x06a4, B:624:0x06aa, B:603:0x065f, B:632:0x06c7, B:468:0x02c4, B:452:0x025b, B:454:0x0264, B:455:0x0269, B:464:0x0298, B:462:0x027b, B:627:0x06b4, B:629:0x06bc, B:630:0x06c1, B:353:0x00f9, B:355:0x0101, B:357:0x0107, B:443:0x0232, B:445:0x023a, B:450:0x0257, B:451:0x025a, B:359:0x0113, B:361:0x011b, B:363:0x0121, B:365:0x012b, B:368:0x0135, B:370:0x013d, B:372:0x0143, B:374:0x0148, B:377:0x0152, B:379:0x015a, B:381:0x0160, B:383:0x0165, B:386:0x016f, B:388:0x0177, B:390:0x017d, B:392:0x0182, B:395:0x018c, B:397:0x0194, B:399:0x019a, B:404:0x01b9, B:407:0x01c2, B:409:0x01ca, B:411:0x01d0, B:413:0x01d5, B:416:0x01de, B:418:0x01e6, B:420:0x01ec, B:422:0x01f1, B:425:0x01fa, B:427:0x0202, B:429:0x0208, B:431:0x020d, B:434:0x0216, B:436:0x021e, B:438:0x0224, B:440:0x0229, B:448:0x0255, B:400:0x01a2, B:493:0x0355, B:495:0x035d, B:497:0x0363, B:505:0x03bb, B:597:0x0651, B:601:0x065b, B:602:0x065e, B:508:0x03c5, B:510:0x03cd, B:512:0x03d3, B:595:0x0649, B:514:0x0412, B:516:0x041a, B:518:0x0420, B:520:0x0448, B:523:0x0452, B:525:0x045a, B:527:0x0460, B:529:0x0488, B:532:0x0492, B:534:0x049a, B:536:0x04a0, B:538:0x04c8, B:541:0x04d2, B:543:0x04da, B:545:0x04e0, B:547:0x0510, B:550:0x051a, B:552:0x0522, B:554:0x0528, B:556:0x0550, B:559:0x055a, B:561:0x0562, B:563:0x0568, B:565:0x0590, B:568:0x059a, B:570:0x05a2, B:572:0x05a8, B:574:0x05d0, B:577:0x05d9, B:579:0x05e1, B:581:0x05e7, B:592:0x0640, B:498:0x036b, B:500:0x037f, B:502:0x0383, B:503:0x0394, B:504:0x03b1, B:599:0x0659, B:513:0x03db, B:519:0x0423, B:528:0x0463, B:537:0x04a3, B:546:0x04e8, B:555:0x052b, B:564:0x056b, B:573:0x05ab, B:582:0x05ea, B:584:0x0602, B:586:0x0611, B:587:0x0616, B:589:0x0634), top: B:641:0x0008, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:472:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x02dc A[Catch: all -> 0x06cb, TryCatch #5 {all -> 0x06cb, blocks: (B:327:0x0008, B:330:0x0010, B:332:0x0043, B:334:0x004a, B:336:0x004e, B:633:0x06ca, B:337:0x0055, B:339:0x006f, B:341:0x0088, B:342:0x0091, B:347:0x00c4, B:348:0x00ca, B:350:0x00db, B:352:0x00df, B:446:0x0240, B:463:0x028d, B:465:0x02b8, B:469:0x02c7, B:470:0x02c9, B:474:0x02d0, B:475:0x02d4, B:477:0x02dc, B:479:0x02f1, B:481:0x02f7, B:483:0x031d, B:484:0x0324, B:482:0x02ff, B:487:0x032c, B:490:0x0332, B:492:0x0341, B:605:0x0664, B:606:0x066b, B:608:0x066f, B:611:0x0675, B:615:0x067c, B:617:0x0680, B:619:0x0684, B:621:0x06a4, B:624:0x06aa, B:603:0x065f, B:632:0x06c7, B:468:0x02c4, B:452:0x025b, B:454:0x0264, B:455:0x0269, B:464:0x0298, B:462:0x027b, B:627:0x06b4, B:629:0x06bc, B:630:0x06c1, B:353:0x00f9, B:355:0x0101, B:357:0x0107, B:443:0x0232, B:445:0x023a, B:450:0x0257, B:451:0x025a, B:359:0x0113, B:361:0x011b, B:363:0x0121, B:365:0x012b, B:368:0x0135, B:370:0x013d, B:372:0x0143, B:374:0x0148, B:377:0x0152, B:379:0x015a, B:381:0x0160, B:383:0x0165, B:386:0x016f, B:388:0x0177, B:390:0x017d, B:392:0x0182, B:395:0x018c, B:397:0x0194, B:399:0x019a, B:404:0x01b9, B:407:0x01c2, B:409:0x01ca, B:411:0x01d0, B:413:0x01d5, B:416:0x01de, B:418:0x01e6, B:420:0x01ec, B:422:0x01f1, B:425:0x01fa, B:427:0x0202, B:429:0x0208, B:431:0x020d, B:434:0x0216, B:436:0x021e, B:438:0x0224, B:440:0x0229, B:448:0x0255, B:400:0x01a2, B:493:0x0355, B:495:0x035d, B:497:0x0363, B:505:0x03bb, B:597:0x0651, B:601:0x065b, B:602:0x065e, B:508:0x03c5, B:510:0x03cd, B:512:0x03d3, B:595:0x0649, B:514:0x0412, B:516:0x041a, B:518:0x0420, B:520:0x0448, B:523:0x0452, B:525:0x045a, B:527:0x0460, B:529:0x0488, B:532:0x0492, B:534:0x049a, B:536:0x04a0, B:538:0x04c8, B:541:0x04d2, B:543:0x04da, B:545:0x04e0, B:547:0x0510, B:550:0x051a, B:552:0x0522, B:554:0x0528, B:556:0x0550, B:559:0x055a, B:561:0x0562, B:563:0x0568, B:565:0x0590, B:568:0x059a, B:570:0x05a2, B:572:0x05a8, B:574:0x05d0, B:577:0x05d9, B:579:0x05e1, B:581:0x05e7, B:592:0x0640, B:498:0x036b, B:500:0x037f, B:502:0x0383, B:503:0x0394, B:504:0x03b1, B:599:0x0659, B:513:0x03db, B:519:0x0423, B:528:0x0463, B:537:0x04a3, B:546:0x04e8, B:555:0x052b, B:564:0x056b, B:573:0x05ab, B:582:0x05ea, B:584:0x0602, B:586:0x0611, B:587:0x0616, B:589:0x0634), top: B:641:0x0008, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:487:0x032c A[Catch: all -> 0x06cb, TryCatch #5 {all -> 0x06cb, blocks: (B:327:0x0008, B:330:0x0010, B:332:0x0043, B:334:0x004a, B:336:0x004e, B:633:0x06ca, B:337:0x0055, B:339:0x006f, B:341:0x0088, B:342:0x0091, B:347:0x00c4, B:348:0x00ca, B:350:0x00db, B:352:0x00df, B:446:0x0240, B:463:0x028d, B:465:0x02b8, B:469:0x02c7, B:470:0x02c9, B:474:0x02d0, B:475:0x02d4, B:477:0x02dc, B:479:0x02f1, B:481:0x02f7, B:483:0x031d, B:484:0x0324, B:482:0x02ff, B:487:0x032c, B:490:0x0332, B:492:0x0341, B:605:0x0664, B:606:0x066b, B:608:0x066f, B:611:0x0675, B:615:0x067c, B:617:0x0680, B:619:0x0684, B:621:0x06a4, B:624:0x06aa, B:603:0x065f, B:632:0x06c7, B:468:0x02c4, B:452:0x025b, B:454:0x0264, B:455:0x0269, B:464:0x0298, B:462:0x027b, B:627:0x06b4, B:629:0x06bc, B:630:0x06c1, B:353:0x00f9, B:355:0x0101, B:357:0x0107, B:443:0x0232, B:445:0x023a, B:450:0x0257, B:451:0x025a, B:359:0x0113, B:361:0x011b, B:363:0x0121, B:365:0x012b, B:368:0x0135, B:370:0x013d, B:372:0x0143, B:374:0x0148, B:377:0x0152, B:379:0x015a, B:381:0x0160, B:383:0x0165, B:386:0x016f, B:388:0x0177, B:390:0x017d, B:392:0x0182, B:395:0x018c, B:397:0x0194, B:399:0x019a, B:404:0x01b9, B:407:0x01c2, B:409:0x01ca, B:411:0x01d0, B:413:0x01d5, B:416:0x01de, B:418:0x01e6, B:420:0x01ec, B:422:0x01f1, B:425:0x01fa, B:427:0x0202, B:429:0x0208, B:431:0x020d, B:434:0x0216, B:436:0x021e, B:438:0x0224, B:440:0x0229, B:448:0x0255, B:400:0x01a2, B:493:0x0355, B:495:0x035d, B:497:0x0363, B:505:0x03bb, B:597:0x0651, B:601:0x065b, B:602:0x065e, B:508:0x03c5, B:510:0x03cd, B:512:0x03d3, B:595:0x0649, B:514:0x0412, B:516:0x041a, B:518:0x0420, B:520:0x0448, B:523:0x0452, B:525:0x045a, B:527:0x0460, B:529:0x0488, B:532:0x0492, B:534:0x049a, B:536:0x04a0, B:538:0x04c8, B:541:0x04d2, B:543:0x04da, B:545:0x04e0, B:547:0x0510, B:550:0x051a, B:552:0x0522, B:554:0x0528, B:556:0x0550, B:559:0x055a, B:561:0x0562, B:563:0x0568, B:565:0x0590, B:568:0x059a, B:570:0x05a2, B:572:0x05a8, B:574:0x05d0, B:577:0x05d9, B:579:0x05e1, B:581:0x05e7, B:592:0x0640, B:498:0x036b, B:500:0x037f, B:502:0x0383, B:503:0x0394, B:504:0x03b1, B:599:0x0659, B:513:0x03db, B:519:0x0423, B:528:0x0463, B:537:0x04a3, B:546:0x04e8, B:555:0x052b, B:564:0x056b, B:573:0x05ab, B:582:0x05ea, B:584:0x0602, B:586:0x0611, B:587:0x0616, B:589:0x0634), top: B:641:0x0008, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0341 A[Catch: all -> 0x06cb, TRY_LEAVE, TryCatch #5 {all -> 0x06cb, blocks: (B:327:0x0008, B:330:0x0010, B:332:0x0043, B:334:0x004a, B:336:0x004e, B:633:0x06ca, B:337:0x0055, B:339:0x006f, B:341:0x0088, B:342:0x0091, B:347:0x00c4, B:348:0x00ca, B:350:0x00db, B:352:0x00df, B:446:0x0240, B:463:0x028d, B:465:0x02b8, B:469:0x02c7, B:470:0x02c9, B:474:0x02d0, B:475:0x02d4, B:477:0x02dc, B:479:0x02f1, B:481:0x02f7, B:483:0x031d, B:484:0x0324, B:482:0x02ff, B:487:0x032c, B:490:0x0332, B:492:0x0341, B:605:0x0664, B:606:0x066b, B:608:0x066f, B:611:0x0675, B:615:0x067c, B:617:0x0680, B:619:0x0684, B:621:0x06a4, B:624:0x06aa, B:603:0x065f, B:632:0x06c7, B:468:0x02c4, B:452:0x025b, B:454:0x0264, B:455:0x0269, B:464:0x0298, B:462:0x027b, B:627:0x06b4, B:629:0x06bc, B:630:0x06c1, B:353:0x00f9, B:355:0x0101, B:357:0x0107, B:443:0x0232, B:445:0x023a, B:450:0x0257, B:451:0x025a, B:359:0x0113, B:361:0x011b, B:363:0x0121, B:365:0x012b, B:368:0x0135, B:370:0x013d, B:372:0x0143, B:374:0x0148, B:377:0x0152, B:379:0x015a, B:381:0x0160, B:383:0x0165, B:386:0x016f, B:388:0x0177, B:390:0x017d, B:392:0x0182, B:395:0x018c, B:397:0x0194, B:399:0x019a, B:404:0x01b9, B:407:0x01c2, B:409:0x01ca, B:411:0x01d0, B:413:0x01d5, B:416:0x01de, B:418:0x01e6, B:420:0x01ec, B:422:0x01f1, B:425:0x01fa, B:427:0x0202, B:429:0x0208, B:431:0x020d, B:434:0x0216, B:436:0x021e, B:438:0x0224, B:440:0x0229, B:448:0x0255, B:400:0x01a2, B:493:0x0355, B:495:0x035d, B:497:0x0363, B:505:0x03bb, B:597:0x0651, B:601:0x065b, B:602:0x065e, B:508:0x03c5, B:510:0x03cd, B:512:0x03d3, B:595:0x0649, B:514:0x0412, B:516:0x041a, B:518:0x0420, B:520:0x0448, B:523:0x0452, B:525:0x045a, B:527:0x0460, B:529:0x0488, B:532:0x0492, B:534:0x049a, B:536:0x04a0, B:538:0x04c8, B:541:0x04d2, B:543:0x04da, B:545:0x04e0, B:547:0x0510, B:550:0x051a, B:552:0x0522, B:554:0x0528, B:556:0x0550, B:559:0x055a, B:561:0x0562, B:563:0x0568, B:565:0x0590, B:568:0x059a, B:570:0x05a2, B:572:0x05a8, B:574:0x05d0, B:577:0x05d9, B:579:0x05e1, B:581:0x05e7, B:592:0x0640, B:498:0x036b, B:500:0x037f, B:502:0x0383, B:503:0x0394, B:504:0x03b1, B:599:0x0659, B:513:0x03db, B:519:0x0423, B:528:0x0463, B:537:0x04a3, B:546:0x04e8, B:555:0x052b, B:564:0x056b, B:573:0x05ab, B:582:0x05ea, B:584:0x0602, B:586:0x0611, B:587:0x0616, B:589:0x0634), top: B:641:0x0008, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:604:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x066f A[Catch: all -> 0x06cb, TryCatch #5 {all -> 0x06cb, blocks: (B:327:0x0008, B:330:0x0010, B:332:0x0043, B:334:0x004a, B:336:0x004e, B:633:0x06ca, B:337:0x0055, B:339:0x006f, B:341:0x0088, B:342:0x0091, B:347:0x00c4, B:348:0x00ca, B:350:0x00db, B:352:0x00df, B:446:0x0240, B:463:0x028d, B:465:0x02b8, B:469:0x02c7, B:470:0x02c9, B:474:0x02d0, B:475:0x02d4, B:477:0x02dc, B:479:0x02f1, B:481:0x02f7, B:483:0x031d, B:484:0x0324, B:482:0x02ff, B:487:0x032c, B:490:0x0332, B:492:0x0341, B:605:0x0664, B:606:0x066b, B:608:0x066f, B:611:0x0675, B:615:0x067c, B:617:0x0680, B:619:0x0684, B:621:0x06a4, B:624:0x06aa, B:603:0x065f, B:632:0x06c7, B:468:0x02c4, B:452:0x025b, B:454:0x0264, B:455:0x0269, B:464:0x0298, B:462:0x027b, B:627:0x06b4, B:629:0x06bc, B:630:0x06c1, B:353:0x00f9, B:355:0x0101, B:357:0x0107, B:443:0x0232, B:445:0x023a, B:450:0x0257, B:451:0x025a, B:359:0x0113, B:361:0x011b, B:363:0x0121, B:365:0x012b, B:368:0x0135, B:370:0x013d, B:372:0x0143, B:374:0x0148, B:377:0x0152, B:379:0x015a, B:381:0x0160, B:383:0x0165, B:386:0x016f, B:388:0x0177, B:390:0x017d, B:392:0x0182, B:395:0x018c, B:397:0x0194, B:399:0x019a, B:404:0x01b9, B:407:0x01c2, B:409:0x01ca, B:411:0x01d0, B:413:0x01d5, B:416:0x01de, B:418:0x01e6, B:420:0x01ec, B:422:0x01f1, B:425:0x01fa, B:427:0x0202, B:429:0x0208, B:431:0x020d, B:434:0x0216, B:436:0x021e, B:438:0x0224, B:440:0x0229, B:448:0x0255, B:400:0x01a2, B:493:0x0355, B:495:0x035d, B:497:0x0363, B:505:0x03bb, B:597:0x0651, B:601:0x065b, B:602:0x065e, B:508:0x03c5, B:510:0x03cd, B:512:0x03d3, B:595:0x0649, B:514:0x0412, B:516:0x041a, B:518:0x0420, B:520:0x0448, B:523:0x0452, B:525:0x045a, B:527:0x0460, B:529:0x0488, B:532:0x0492, B:534:0x049a, B:536:0x04a0, B:538:0x04c8, B:541:0x04d2, B:543:0x04da, B:545:0x04e0, B:547:0x0510, B:550:0x051a, B:552:0x0522, B:554:0x0528, B:556:0x0550, B:559:0x055a, B:561:0x0562, B:563:0x0568, B:565:0x0590, B:568:0x059a, B:570:0x05a2, B:572:0x05a8, B:574:0x05d0, B:577:0x05d9, B:579:0x05e1, B:581:0x05e7, B:592:0x0640, B:498:0x036b, B:500:0x037f, B:502:0x0383, B:503:0x0394, B:504:0x03b1, B:599:0x0659, B:513:0x03db, B:519:0x0423, B:528:0x0463, B:537:0x04a3, B:546:0x04e8, B:555:0x052b, B:564:0x056b, B:573:0x05ab, B:582:0x05ea, B:584:0x0602, B:586:0x0611, B:587:0x0616, B:589:0x0634), top: B:641:0x0008, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:610:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x06a4 A[Catch: all -> 0x06cb, TryCatch #5 {all -> 0x06cb, blocks: (B:327:0x0008, B:330:0x0010, B:332:0x0043, B:334:0x004a, B:336:0x004e, B:633:0x06ca, B:337:0x0055, B:339:0x006f, B:341:0x0088, B:342:0x0091, B:347:0x00c4, B:348:0x00ca, B:350:0x00db, B:352:0x00df, B:446:0x0240, B:463:0x028d, B:465:0x02b8, B:469:0x02c7, B:470:0x02c9, B:474:0x02d0, B:475:0x02d4, B:477:0x02dc, B:479:0x02f1, B:481:0x02f7, B:483:0x031d, B:484:0x0324, B:482:0x02ff, B:487:0x032c, B:490:0x0332, B:492:0x0341, B:605:0x0664, B:606:0x066b, B:608:0x066f, B:611:0x0675, B:615:0x067c, B:617:0x0680, B:619:0x0684, B:621:0x06a4, B:624:0x06aa, B:603:0x065f, B:632:0x06c7, B:468:0x02c4, B:452:0x025b, B:454:0x0264, B:455:0x0269, B:464:0x0298, B:462:0x027b, B:627:0x06b4, B:629:0x06bc, B:630:0x06c1, B:353:0x00f9, B:355:0x0101, B:357:0x0107, B:443:0x0232, B:445:0x023a, B:450:0x0257, B:451:0x025a, B:359:0x0113, B:361:0x011b, B:363:0x0121, B:365:0x012b, B:368:0x0135, B:370:0x013d, B:372:0x0143, B:374:0x0148, B:377:0x0152, B:379:0x015a, B:381:0x0160, B:383:0x0165, B:386:0x016f, B:388:0x0177, B:390:0x017d, B:392:0x0182, B:395:0x018c, B:397:0x0194, B:399:0x019a, B:404:0x01b9, B:407:0x01c2, B:409:0x01ca, B:411:0x01d0, B:413:0x01d5, B:416:0x01de, B:418:0x01e6, B:420:0x01ec, B:422:0x01f1, B:425:0x01fa, B:427:0x0202, B:429:0x0208, B:431:0x020d, B:434:0x0216, B:436:0x021e, B:438:0x0224, B:440:0x0229, B:448:0x0255, B:400:0x01a2, B:493:0x0355, B:495:0x035d, B:497:0x0363, B:505:0x03bb, B:597:0x0651, B:601:0x065b, B:602:0x065e, B:508:0x03c5, B:510:0x03cd, B:512:0x03d3, B:595:0x0649, B:514:0x0412, B:516:0x041a, B:518:0x0420, B:520:0x0448, B:523:0x0452, B:525:0x045a, B:527:0x0460, B:529:0x0488, B:532:0x0492, B:534:0x049a, B:536:0x04a0, B:538:0x04c8, B:541:0x04d2, B:543:0x04da, B:545:0x04e0, B:547:0x0510, B:550:0x051a, B:552:0x0522, B:554:0x0528, B:556:0x0550, B:559:0x055a, B:561:0x0562, B:563:0x0568, B:565:0x0590, B:568:0x059a, B:570:0x05a2, B:572:0x05a8, B:574:0x05d0, B:577:0x05d9, B:579:0x05e1, B:581:0x05e7, B:592:0x0640, B:498:0x036b, B:500:0x037f, B:502:0x0383, B:503:0x0394, B:504:0x03b1, B:599:0x0659, B:513:0x03db, B:519:0x0423, B:528:0x0463, B:537:0x04a3, B:546:0x04e8, B:555:0x052b, B:564:0x056b, B:573:0x05ab, B:582:0x05ea, B:584:0x0602, B:586:0x0611, B:587:0x0616, B:589:0x0634), top: B:641:0x0008, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0G(C33891cx c33891cx) {
        String str;
        C45531zL c45531zLA00;
        ImmutableList immutableListCopyOf;
        boolean z;
        C1GB c1gbMakeShallowCopy;
        boolean z2;
        View view;
        C1YE c1ye;
        int iA08;
        Context context;
        int i;
        AnonymousClass206 anonymousClass206A2N;
        long j;
        int i2;
        String str2;
        long j2;
        C02M.A05("M4TabNavigationFragment.updateToolbar", 629889044);
        try {
            C42251tM c42251tM = c33891cx.A0B;
            if (c42251tM == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            boolean zA0M = A0M(c33891cx);
            c33891cx.A0H = zA0M;
            C51332Ox c51332OxA0N = null;
            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A08(c33891cx.requireContext(), null, 66203);
            EnumC34711eb enumC34711ebA1X = c33891cx.A1X();
            c33891cx.A0f.A00.get();
            LithoView lithoView = c42251tM.A02;
            C4Hf c4Hf = c33891cx.A0h;
            InterfaceC76553fX interfaceC76553fXA04 = A04(c33891cx);
            C0X0 c0x0 = c33891cx.mFragmentManager;
            if (c0x0 == null) {
                throw AnonymousClass001.A0L("Required value was null.");
            }
            C34551e9 c34551e9 = null;
            if (A0O(c33891cx, enumC34711ebA1X) && (c34551e9 = c33891cx.A0A) == null) {
                C24750yX.A0O("tabContentInterface");
            } else {
                ImmutableSet immutableSetA08 = ImmutableSet.A08(c33891cx.A0q);
                FbUserSession fbUserSession = (FbUserSession) c33891cx.A0i.getValue();
                String str3 = c33891cx.A0F;
                MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig = c33891cx.A0C;
                C33901cz c33901cz = c33891cx.A0D;
                if (migColorScheme != null) {
                    C41681s6 c41681s6 = lithoView.A0A;
                    C41121qz c41121qz = (C41121qz) C272118f.A01(83029);
                    C4C0 c4c0 = !c41121qz.A00() ? (C4C0) C272118f.A01(67444) : null;
                    C45421zA c45421zA = (C45421zA) C272118f.A01(82676);
                    Context context2 = c41681s6.A0C;
                    C42261tN c42261tNA00 = c45421zA.A00(context2);
                    C45491zH c45491zH = new C45491zH(c41681s6, new C45431zB());
                    C45431zB c45431zB = c45491zH.A01;
                    c45431zB.A01 = fbUserSession;
                    BitSet bitSet = c45491zH.A02;
                    bitSet.set(3);
                    c45431zB.A0A = interfaceC76553fXA04 != null ? interfaceC76553fXA04.BK0(context2) : null;
                    C45501zI c45501zI = (C45501zI) AbstractC272018e.A05(65908);
                    if (c34551e9 != null && enumC34711ebA1X.tabFinderKey != null) {
                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(lithoView);
                        String str4 = enumC34711ebA1X.tabFinderKey;
                        C34541e8 c34541e8 = c34551e9.A00.A00;
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        c1ye = c34541e8.A0O;
                        c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "getTabToolbarButtonRegistry");
                        try {
                            try {
                                if (str4.equals("inbox") && C34541e8.A07(c34541e8)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.inbox.tab.core.tabcontent.InboxTabContentImplementation", "getTabToolbarButtonRegistry");
                                    str2 = "InboxToolbarButtons";
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                    c1ye.A00();
                                    c45531zLA00 = C45531zL.A00(context2, c0x0, fbUserSession, interfaceC875145mA00, c4Hf, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz, str2);
                                } else if (str4.equals("montage") && C34541e8.A04(c34541e8)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.contactstab.tab.tabcontent.MontageTabContentImplementation", "getTabToolbarButtonRegistry");
                                    str2 = "MontageToolbarButtons";
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                    c1ye.A00();
                                    c45531zLA00 = C45531zL.A00(context2, c0x0, fbUserSession, interfaceC875145mA00, c4Hf, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz, str2);
                                } else if (str4.equals("business_tools") && C34541e8.A0A(c34541e8)) {
                                    C18O.A16(c1ye, "getTabToolbarButtonRegistry", atomicInteger);
                                    str2 = "BusinessToolsToolbarButtons";
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                    c1ye.A00();
                                    c45531zLA00 = C45531zL.A00(context2, c0x0, fbUserSession, interfaceC875145mA00, c4Hf, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz, str2);
                                } else if (str4.equals("private_replies") && C34541e8.A09(c34541e8)) {
                                    C18O.A17(c1ye, "getTabToolbarButtonRegistry", atomicInteger);
                                    str2 = "PrivateReplyTabToolbarButtons";
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                    c1ye.A00();
                                    c45531zLA00 = C45531zL.A00(context2, c0x0, fbUserSession, interfaceC875145mA00, c4Hf, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz, str2);
                                } else if (str4.equals("ai") && C34541e8.A03(c34541e8)) {
                                    C18N.A1H(c1ye, "getTabToolbarButtonRegistry", atomicInteger);
                                    str2 = "CommunitiesToolbarButtons";
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                    c1ye.A00();
                                    c45531zLA00 = C45531zL.A00(context2, c0x0, fbUserSession, interfaceC875145mA00, c4Hf, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz, str2);
                                } else if (str4.equals("more") && C34541e8.A08(c34541e8)) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.moretab.core.tabcontent.MoreTabContentImplementation", "getTabToolbarButtonRegistry");
                                    try {
                                        MoreTabContentImplementation moreTabContentImplementation = c34541e8.A07;
                                        C272118f.A01(99777);
                                        str2 = C124205t1.A01(moreTabContentImplementation.A01) ? "MoreToolbarButtonsRedesign" : "MoreToolbarButtons";
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                        c1ye.A00();
                                        c45531zLA00 = C45531zL.A00(context2, c0x0, fbUserSession, interfaceC875145mA00, c4Hf, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz, str2);
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } else if (str4.equals("fb") && C34541e8.A05(c34541e8)) {
                                    C18O.A1A(c1ye, "getTabToolbarButtonRegistry", atomicInteger);
                                    str2 = "FbToolbarButtons";
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                    c1ye.A00();
                                    c45531zLA00 = C45531zL.A00(context2, c0x0, fbUserSession, interfaceC875145mA00, c4Hf, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz, str2);
                                } else if (str4.equals("ai_studio") && C34541e8.A02(c34541e8)) {
                                    C18O.A14(c1ye, "getTabToolbarButtonRegistry", atomicInteger);
                                    str2 = "CommunitiesToolbarButtons";
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                    c1ye.A00();
                                    c45531zLA00 = C45531zL.A00(context2, c0x0, fbUserSession, interfaceC875145mA00, c4Hf, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz, str2);
                                } else if (str4.equals("jewel") && C34541e8.A06(c34541e8)) {
                                    C18O.A19(c1ye, "getTabToolbarButtonRegistry", atomicInteger);
                                    str2 = "JewelToolbarButtons";
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                    c1ye.A00();
                                    c45531zLA00 = C45531zL.A00(context2, c0x0, fbUserSession, interfaceC875145mA00, c4Hf, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz, str2);
                                } else if (str4.equals("people") && C34541e8.A0B(c34541e8)) {
                                    C18O.A1B(c1ye, "getTabToolbarButtonRegistry", atomicInteger);
                                    str2 = "PeopleToolbarButtons";
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                    c1ye.A00();
                                    c45531zLA00 = C45531zL.A00(context2, c0x0, fbUserSession, interfaceC875145mA00, c4Hf, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz, str2);
                                } else {
                                    c1ye.A00();
                                    Preconditions.checkNotNull(null);
                                }
                                c45431zB.A09 = immutableListCopyOf;
                                bitSet.set(0);
                                c45431zB.A05 = enumC34711ebA1X;
                                c45431zB.A04 = c4c0 != null ? c4c0.A00 : C42271tO.A02;
                                c45431zB.A03 = c42261tNA00 != null ? ((C4C0) c42261tNA00).A00 : null;
                                if (!c41121qz.A00()) {
                                }
                                c45431zB.A08 = c51332OxA0N;
                                c45431zB.A06 = new C4C3() { // from class: X.204
                                    public final /* synthetic */ FbUserSession A00;
                                    public final /* synthetic */ InterfaceC883249o A01;

                                    public AnonymousClass204(FbUserSession fbUserSession2, InterfaceC883249o c4Hf2) {
                                        interfaceC883249o = c4Hf2;
                                        fbUserSession = fbUserSession2;
                                    }

                                    @Override // p000X.C4C3
                                    public void CFt() {
                                        interfaceC883249o.CfX(C0RG.A00);
                                    }

                                    @Override // p000X.C4C3
                                    public boolean CFw(Context context3, C0X0 c0x02) {
                                        return C3E1.A00(context3, c0x02, fbUserSession);
                                    }

                                    @Override // p000X.C4C3
                                    public void CMm(Context context3) {
                                        interfaceC883249o.Cg2(context3);
                                    }

                                    @Override // p000X.C4C3
                                    public boolean CMn(Context context3, C0X0 c0x02) {
                                        return ((C84043vO) C1Y5.A00("com_facebook_messaging_navigation_home_tabs_plugins_interfaces_profileshortcut_ProfileShortcutHandlerInterfaceSpec", "ProfileShortcut", new Object[]{context3, fbUserSession, c0x02})).A00.BQh();
                                    }
                                };
                                bitSet.set(1);
                                c45431zB.A07 = migColorScheme;
                                bitSet.set(2);
                                c45431zB.A00 = c0x0;
                                bitSet.set(4);
                                if (!zA0M) {
                                }
                                c45431zB.A0C = z;
                                bitSet.set(5);
                                c45491zH.A2A("tab_toolbar");
                                c45431zB.A05 = enumC34711ebA1X;
                                if (c34551e9 != null) {
                                }
                                c45431zB.A02 = c1gbMakeShallowCopy;
                                if (multiSelectBroadcastReceiver$BulkActionsConfig != null) {
                                }
                                c45431zB.A0D = z2;
                                c45431zB.A0B = multiSelectBroadcastReceiver$BulkActionsConfig != null && multiSelectBroadcastReceiver$BulkActionsConfig.A06 && multiSelectBroadcastReceiver$BulkActionsConfig.A00 == 0;
                                lithoView.A11(c45491zH.A2N());
                                lithoView.setBackground(new ColorDrawable(migColorScheme.BHB()));
                                c33891cx.A0A();
                                view = c33891cx.A02;
                                if (view != null) {
                                }
                                C02M.A00(1059598273);
                                return;
                            } finally {
                            }
                        } catch (Throwable th) {
                            c1ye.A00();
                            throw th;
                        }
                    }
                    C3E3 c3e3 = C3E3.$redex_init_class;
                    int iOrdinal = enumC34711ebA1X.ordinal();
                    if (iOrdinal == 5) {
                        str = "InboxToolbarButtons";
                    } else {
                        if (iOrdinal != 4) {
                            Preconditions.checkNotNull(interfaceC76553fXA04);
                            immutableListCopyOf = ImmutableList.copyOf(AbstractC53412Zr.A01(new H7E(context2, c0x0, fbUserSession2, lithoView, c4Hf2, c45501zI), interfaceC76553fXA04.BKF()));
                            c45431zB.A09 = immutableListCopyOf;
                            bitSet.set(0);
                            c45431zB.A05 = enumC34711ebA1X;
                            c45431zB.A04 = c4c0 != null ? c4c0.A00 : C42271tO.A02;
                            c45431zB.A03 = c42261tNA00 != null ? ((C4C0) c42261tNA00).A00 : null;
                            if (!c41121qz.A00()) {
                                C36571hz c36571hz = (C36571hz) C1C7.A04(fbUserSession2, 16670);
                                User user = (User) AbstractC272018e.A05(66265);
                                EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
                                c51332OxA0N = user != null ? user.A04() != null ? c36571hz.A0N(user.A04(), enumC51172Oe) : c36571hz.A0L(user.A0n, enumC51172Oe) : c36571hz.A0D();
                            }
                            c45431zB.A08 = c51332OxA0N;
                            c45431zB.A06 = new C4C3() { // from class: X.204
                                public final /* synthetic */ FbUserSession A00;
                                public final /* synthetic */ InterfaceC883249o A01;

                                public AnonymousClass204(FbUserSession fbUserSession2, InterfaceC883249o c4Hf2) {
                                    interfaceC883249o = c4Hf2;
                                    fbUserSession = fbUserSession2;
                                }

                                @Override // p000X.C4C3
                                public void CFt() {
                                    interfaceC883249o.CfX(C0RG.A00);
                                }

                                @Override // p000X.C4C3
                                public boolean CFw(Context context3, C0X0 c0x02) {
                                    return C3E1.A00(context3, c0x02, fbUserSession);
                                }

                                @Override // p000X.C4C3
                                public void CMm(Context context3) {
                                    interfaceC883249o.Cg2(context3);
                                }

                                @Override // p000X.C4C3
                                public boolean CMn(Context context3, C0X0 c0x02) {
                                    return ((C84043vO) C1Y5.A00("com_facebook_messaging_navigation_home_tabs_plugins_interfaces_profileshortcut_ProfileShortcutHandlerInterfaceSpec", "ProfileShortcut", new Object[]{context3, fbUserSession, c0x02})).A00.BQh();
                                }
                            };
                            bitSet.set(1);
                            c45431zB.A07 = migColorScheme;
                            bitSet.set(2);
                            c45431zB.A00 = c0x0;
                            bitSet.set(4);
                            if (!zA0M) {
                                z = enumC34711ebA1X != EnumC34711eb.A08;
                            }
                            c45431zB.A0C = z;
                            bitSet.set(5);
                            c45491zH.A2A("tab_toolbar");
                            c45431zB.A05 = enumC34711ebA1X;
                            if (c34551e9 != null) {
                                String str5 = enumC34711ebA1X.tabFinderKey;
                                C34541e8 c34541e82 = c34551e9.A00.A00;
                                AtomicInteger atomicInteger2 = C1Y5.A04;
                                atomicInteger2.getAndIncrement();
                                c1ye = c34541e82.A0O;
                                c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "getTitleComponent");
                                try {
                                    try {
                                        try {
                                            if (str5.equals("inbox") && C34541e8.A07(c34541e82)) {
                                                atomicInteger2.getAndIncrement();
                                                c1ye.A04("messaging.inbox.tab.core.tabcontent.InboxTabContentImplementation", "getTitleComponent");
                                                InboxTabContentImplementation inboxTabContentImplementation = c34541e82.A06;
                                                AnonymousClass207 anonymousClass207A05 = AnonymousClass206.A05(c41681s6);
                                                FbUserSession fbUserSession2 = inboxTabContentImplementation.A02;
                                                anonymousClass207A05.A2P(fbUserSession2);
                                                anonymousClass207A05.A2R(inboxTabContentImplementation.A0A);
                                                boolean z3 = inboxTabContentImplementation.A0B;
                                                String string = (!z3 || (i2 = inboxTabContentImplementation.A00) <= 0) ? inboxTabContentImplementation.A01.getString(2132023823) : inboxTabContentImplementation.A01.getString(2132029386, Integer.valueOf(i2));
                                                C24750yX.A0C(string);
                                                anonymousClass207A05.A2S(string);
                                                EnumC34711eb enumC34711eb = EnumC34711eb.A0A;
                                                AnonymousClass206 anonymousClass206 = anonymousClass207A05.A01;
                                                anonymousClass206.A01 = enumC34711eb;
                                                anonymousClass207A05.A2Q(new C63552uG(fbUserSession2, 0));
                                                anonymousClass206.A05 = z3;
                                                anonymousClass206A2N = anonymousClass207A05.A2N();
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                c1ye.A00();
                                                c1gbMakeShallowCopy = anonymousClass206A2N.makeShallowCopy();
                                            } else if (str5.equals("montage") && C34541e8.A04(c34541e82)) {
                                                atomicInteger2.getAndIncrement();
                                                c1ye.A04("messaging.contactstab.tab.tabcontent.MontageTabContentImplementation", "getTitleComponent");
                                                MontageTabContentImplementation montageTabContentImplementation = c34541e82.A03;
                                                AnonymousClass207 anonymousClass207A052 = AnonymousClass206.A05(c41681s6);
                                                anonymousClass207A052.A2P(montageTabContentImplementation.A01);
                                                anonymousClass207A052.A2R(montageTabContentImplementation.A03);
                                                Context context3 = montageTabContentImplementation.A00;
                                                anonymousClass207A052.A2S(context3.getString(2132027010));
                                                anonymousClass207A052.A2L(context3.getString(2132027008));
                                                anonymousClass207A052.A2Q((C4D7) montageTabContentImplementation.A04.getValue());
                                                anonymousClass206A2N = anonymousClass207A052.A2N();
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                c1ye.A00();
                                                c1gbMakeShallowCopy = anonymousClass206A2N.makeShallowCopy();
                                            } else if (str5.equals("business_tools") && C34541e8.A0A(c34541e82)) {
                                                C18O.A16(c1ye, "getTitleComponent", atomicInteger2);
                                                BusinessToolsTabContentImplementation businessToolsTabContentImplementation = c34541e82.A09;
                                                AnonymousClass207 anonymousClass207A053 = AnonymousClass206.A05(c41681s6);
                                                anonymousClass207A053.A2P(businessToolsTabContentImplementation.A01);
                                                anonymousClass207A053.A2R(businessToolsTabContentImplementation.A05);
                                                anonymousClass207A053.A2S(businessToolsTabContentImplementation.A00.getString(2132019591));
                                                anonymousClass207A053.A2Q(new C4D7() { // from class: X.3S1
                                                    @Override // p000X.C4D7
                                                    public final void CDM(Context context4) {
                                                    }
                                                });
                                                anonymousClass206A2N = anonymousClass207A053.A2N();
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                c1ye.A00();
                                                c1gbMakeShallowCopy = anonymousClass206A2N.makeShallowCopy();
                                            } else if (str5.equals("private_replies") && C34541e8.A09(c34541e82)) {
                                                C18O.A17(c1ye, "getTitleComponent", atomicInteger2);
                                                PrivateReplyTabContentImplementation privateReplyTabContentImplementation = c34541e82.A08;
                                                AnonymousClass207 anonymousClass207A054 = AnonymousClass206.A05(c41681s6);
                                                anonymousClass207A054.A2P(privateReplyTabContentImplementation.A01);
                                                anonymousClass207A054.A2R(privateReplyTabContentImplementation.A03);
                                                anonymousClass207A054.A2S(privateReplyTabContentImplementation.A00.getString(2132031003));
                                                anonymousClass207A054.A2Q(new C4D7() { // from class: X.3S0
                                                    @Override // p000X.C4D7
                                                    public final void CDM(Context context4) {
                                                    }
                                                });
                                                anonymousClass206A2N = anonymousClass207A054.A2N();
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                c1ye.A00();
                                                c1gbMakeShallowCopy = anonymousClass206A2N.makeShallowCopy();
                                            } else if (str5.equals("ai") && C34541e8.A03(c34541e82)) {
                                                C18N.A1H(c1ye, "getTitleComponent", atomicInteger2);
                                                AiTabContentImplementation aiTabContentImplementation = c34541e82.A02;
                                                AnonymousClass207 anonymousClass207A055 = AnonymousClass206.A05(c41681s6);
                                                anonymousClass207A055.A2P(aiTabContentImplementation.A01);
                                                anonymousClass207A055.A2R(aiTabContentImplementation.A05);
                                                anonymousClass207A055.A2S(aiTabContentImplementation.A00.getString(2132034603));
                                                anonymousClass207A055.A2Q(new C4D7() { // from class: X.3Rx
                                                    @Override // p000X.C4D7
                                                    public final void CDM(Context context4) {
                                                    }
                                                });
                                                anonymousClass206A2N = anonymousClass207A055.A2N();
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                c1ye.A00();
                                                c1gbMakeShallowCopy = anonymousClass206A2N.makeShallowCopy();
                                            } else if (str5.equals("more") && C34541e8.A08(c34541e82)) {
                                                atomicInteger2.getAndIncrement();
                                                c1ye.A04("messaging.moretab.core.tabcontent.MoreTabContentImplementation", "getTitleComponent");
                                                MoreTabContentImplementation moreTabContentImplementation2 = c34541e82.A07;
                                                AnonymousClass207 anonymousClass207A056 = AnonymousClass206.A05(c41681s6);
                                                anonymousClass207A056.A2P(moreTabContentImplementation2.A01);
                                                anonymousClass207A056.A2R(moreTabContentImplementation2.A05);
                                                anonymousClass207A056.A2S(moreTabContentImplementation2.A00.getString(2132025689));
                                                anonymousClass207A056.A2Q(new C63552uG(moreTabContentImplementation2, 1));
                                                anonymousClass206A2N = anonymousClass207A056.A2N();
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                c1ye.A00();
                                                c1gbMakeShallowCopy = anonymousClass206A2N.makeShallowCopy();
                                            } else if (str5.equals("fb") && C34541e8.A05(c34541e82)) {
                                                C18O.A1A(c1ye, "getTitleComponent", atomicInteger2);
                                                FbTabContentImplementation fbTabContentImplementation = c34541e82.A04;
                                                AnonymousClass207 anonymousClass207A057 = AnonymousClass206.A05(c41681s6);
                                                anonymousClass207A057.A2P(fbTabContentImplementation.A01);
                                                anonymousClass207A057.A2R(fbTabContentImplementation.A05);
                                                anonymousClass207A057.A2S(fbTabContentImplementation.A00.getString(2132022595));
                                                anonymousClass207A057.A2Q(new C4D7() { // from class: X.3Ry
                                                    @Override // p000X.C4D7
                                                    public final void CDM(Context context4) {
                                                    }
                                                });
                                                anonymousClass206A2N = anonymousClass207A057.A2N();
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                c1ye.A00();
                                                c1gbMakeShallowCopy = anonymousClass206A2N.makeShallowCopy();
                                            } else if (str5.equals("ai_studio") && C34541e8.A02(c34541e82)) {
                                                C18O.A14(c1ye, "getTitleComponent", atomicInteger2);
                                                AiStudioTabContentImplementation aiStudioTabContentImplementation = c34541e82.A01;
                                                AnonymousClass207 anonymousClass207A058 = AnonymousClass206.A05(c41681s6);
                                                anonymousClass207A058.A2P(aiStudioTabContentImplementation.A02);
                                                anonymousClass207A058.A2R(aiStudioTabContentImplementation.A08);
                                                anonymousClass207A058.A2S(aiStudioTabContentImplementation.A01.getString(2132034602));
                                                anonymousClass207A058.A2Q(new C4D7() { // from class: X.3Rw
                                                    @Override // p000X.C4D7
                                                    public final void CDM(Context context4) {
                                                    }
                                                });
                                                anonymousClass206A2N = anonymousClass207A058.A2N();
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                c1ye.A00();
                                                c1gbMakeShallowCopy = anonymousClass206A2N.makeShallowCopy();
                                            } else if (str5.equals("jewel") && C34541e8.A06(c34541e82)) {
                                                C18O.A19(c1ye, "getTitleComponent", atomicInteger2);
                                                JewelTabContentImplementation jewelTabContentImplementation = c34541e82.A05;
                                                AnonymousClass207 anonymousClass207A059 = AnonymousClass206.A05(c41681s6);
                                                anonymousClass207A059.A2P(jewelTabContentImplementation.A01);
                                                anonymousClass207A059.A2R(jewelTabContentImplementation.A05);
                                                anonymousClass207A059.A2S(jewelTabContentImplementation.A00.getString(2132024518));
                                                anonymousClass207A059.A2Q(new C4D7() { // from class: X.3Rz
                                                    @Override // p000X.C4D7
                                                    public final void CDM(Context context4) {
                                                    }
                                                });
                                                anonymousClass206A2N = anonymousClass207A059.A2N();
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                c1ye.A00();
                                                c1gbMakeShallowCopy = anonymousClass206A2N.makeShallowCopy();
                                            } else if (str5.equals("people") && C34541e8.A0B(c34541e82)) {
                                                C18O.A1B(c1ye, "getTitleComponent", atomicInteger2);
                                                PeopleTabContentImplementation peopleTabContentImplementation = c34541e82.A0A;
                                                C273418w.A0G(peopleTabContentImplementation.A03);
                                                FbUserSession fbUserSession3 = peopleTabContentImplementation.A01;
                                                if (C18N.A1X(C1CO.A03(), 72342595184436138L)) {
                                                    iA08 = C18N.A08(C1CO.A03(), 72624070159894067L);
                                                    if (iA08 == 1) {
                                                        context = peopleTabContentImplementation.A00;
                                                        i = 2132030336;
                                                    }
                                                    String strA0t = C18N.A0t(context, i);
                                                    AnonymousClass207 anonymousClass207A0510 = AnonymousClass206.A05(c41681s6);
                                                    anonymousClass207A0510.A2P(fbUserSession3);
                                                    anonymousClass207A0510.A2R(peopleTabContentImplementation.A04);
                                                    anonymousClass207A0510.A2S(strA0t);
                                                    anonymousClass207A0510.A2Q(new C4D7() { // from class: X.3S2
                                                        @Override // p000X.C4D7
                                                        public final void CDM(Context context4) {
                                                        }
                                                    });
                                                    anonymousClass206A2N = anonymousClass207A0510.A2N();
                                                    j = c1ye.A00;
                                                    if (Systrace.A0F(j)) {
                                                        C0CT.A00(j, 820237276);
                                                    }
                                                    c1ye.A00();
                                                    c1gbMakeShallowCopy = anonymousClass206A2N.makeShallowCopy();
                                                } else {
                                                    iA08 = 2;
                                                }
                                                context = peopleTabContentImplementation.A00;
                                                i = 2132030334;
                                                if (iA08 != 2) {
                                                    i = 2132030335;
                                                }
                                                String strA0t2 = C18N.A0t(context, i);
                                                AnonymousClass207 anonymousClass207A05102 = AnonymousClass206.A05(c41681s6);
                                                anonymousClass207A05102.A2P(fbUserSession3);
                                                anonymousClass207A05102.A2R(peopleTabContentImplementation.A04);
                                                anonymousClass207A05102.A2S(strA0t2);
                                                anonymousClass207A05102.A2Q(new C4D7() { // from class: X.3S2
                                                    @Override // p000X.C4D7
                                                    public final void CDM(Context context4) {
                                                    }
                                                });
                                                anonymousClass206A2N = anonymousClass207A05102.A2N();
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                }
                                                c1ye.A00();
                                                c1gbMakeShallowCopy = anonymousClass206A2N.makeShallowCopy();
                                            } else {
                                                c1ye.A00();
                                                c1gbMakeShallowCopy = null;
                                            }
                                        } catch (Exception e2) {
                                            throw e2;
                                        }
                                    } finally {
                                    }
                                } catch (Throwable th2) {
                                    c1ye.A00();
                                    throw th2;
                                }
                            } else {
                                c1gbMakeShallowCopy = null;
                            }
                            c45431zB.A02 = c1gbMakeShallowCopy;
                            if (multiSelectBroadcastReceiver$BulkActionsConfig != null) {
                                z2 = multiSelectBroadcastReceiver$BulkActionsConfig.A06;
                            }
                            c45431zB.A0D = z2;
                            c45431zB.A0B = multiSelectBroadcastReceiver$BulkActionsConfig != null && multiSelectBroadcastReceiver$BulkActionsConfig.A06 && multiSelectBroadcastReceiver$BulkActionsConfig.A00 == 0;
                            lithoView.A11(c45491zH.A2N());
                            lithoView.setBackground(new ColorDrawable(migColorScheme.BHB()));
                            c33891cx.A0A();
                            view = c33891cx.A02;
                            if (view != null) {
                                AbstractC57732iG.A00(view, c33891cx.A0H ? 0 : 2);
                            }
                            C02M.A00(1059598273);
                            return;
                        }
                        str = "FriendsToolbarButtons";
                    }
                    c45531zLA00 = C45531zL.A00(context2, c0x0, fbUserSession2, null, c4Hf2, multiSelectBroadcastReceiver$BulkActionsConfig, migColorScheme, c33901cz, str);
                    immutableListCopyOf = c45501zI.A00(c45531zLA00, immutableSetA08, str3);
                    c45431zB.A09 = immutableListCopyOf;
                    bitSet.set(0);
                    c45431zB.A05 = enumC34711ebA1X;
                    c45431zB.A04 = c4c0 != null ? c4c0.A00 : C42271tO.A02;
                    c45431zB.A03 = c42261tNA00 != null ? ((C4C0) c42261tNA00).A00 : null;
                    if (!c41121qz.A00()) {
                    }
                    c45431zB.A08 = c51332OxA0N;
                    c45431zB.A06 = new C4C3() { // from class: X.204
                        public final /* synthetic */ FbUserSession A00;
                        public final /* synthetic */ InterfaceC883249o A01;

                        public AnonymousClass204(FbUserSession fbUserSession22, InterfaceC883249o c4Hf2) {
                            interfaceC883249o = c4Hf2;
                            fbUserSession = fbUserSession22;
                        }

                        @Override // p000X.C4C3
                        public void CFt() {
                            interfaceC883249o.CfX(C0RG.A00);
                        }

                        @Override // p000X.C4C3
                        public boolean CFw(Context context32, C0X0 c0x02) {
                            return C3E1.A00(context32, c0x02, fbUserSession);
                        }

                        @Override // p000X.C4C3
                        public void CMm(Context context32) {
                            interfaceC883249o.Cg2(context32);
                        }

                        @Override // p000X.C4C3
                        public boolean CMn(Context context32, C0X0 c0x02) {
                            return ((C84043vO) C1Y5.A00("com_facebook_messaging_navigation_home_tabs_plugins_interfaces_profileshortcut_ProfileShortcutHandlerInterfaceSpec", "ProfileShortcut", new Object[]{context32, fbUserSession, c0x02})).A00.BQh();
                        }
                    };
                    bitSet.set(1);
                    c45431zB.A07 = migColorScheme;
                    bitSet.set(2);
                    c45431zB.A00 = c0x0;
                    bitSet.set(4);
                    if (!zA0M) {
                    }
                    c45431zB.A0C = z;
                    bitSet.set(5);
                    c45491zH.A2A("tab_toolbar");
                    c45431zB.A05 = enumC34711ebA1X;
                    if (c34551e9 != null) {
                    }
                    c45431zB.A02 = c1gbMakeShallowCopy;
                    if (multiSelectBroadcastReceiver$BulkActionsConfig != null) {
                    }
                    c45431zB.A0D = z2;
                    c45431zB.A0B = multiSelectBroadcastReceiver$BulkActionsConfig != null && multiSelectBroadcastReceiver$BulkActionsConfig.A06 && multiSelectBroadcastReceiver$BulkActionsConfig.A00 == 0;
                    lithoView.A11(c45491zH.A2N());
                    lithoView.setBackground(new ColorDrawable(migColorScheme.BHB()));
                    c33891cx.A0A();
                    view = c33891cx.A02;
                    if (view != null) {
                    }
                    C02M.A00(1059598273);
                    return;
                }
                Preconditions.checkNotNull(migColorScheme);
            }
        } catch (Throwable th3) {
            C02M.A00(-887623206);
            throw th3;
        }
    }

    public static final void A0H(C33891cx c33891cx, int i) {
        ArrayList arrayList;
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) c33891cx.A0i.getValue();
        C24750yX.A0G(anonymousClass473, 1);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(anonymousClass473, 68112);
        Integer numValueOf = Integer.valueOf(i);
        if (!numValueOf.equals(0)) {
            if (numValueOf.equals(1)) {
                C45351z0 c45351z0 = (C45351z0) c29931Lm.get();
                EnumC34711eb enumC34711ebA05 = c33891cx.A05();
                int i2 = c33891cx.A00;
                EnumC34711eb enumC34711ebA1X = c33891cx.A1X();
                C1z1 c1z1A01 = c33891cx.A01();
                C24750yX.A0G(enumC34711ebA05, 0);
                C24750yX.A0G(enumC34711ebA1X, 2);
                C45351z0.A01(C45351z0.A00(enumC34711ebA1X), C45351z0.A00(enumC34711ebA05), c1z1A01, c45351z0, Long.valueOf(i2), null, 1);
                return;
            }
            return;
        }
        C45351z0 c45351z02 = (C45351z0) c29931Lm.get();
        int i3 = c33891cx.A00;
        EnumC34711eb enumC34711ebA1X2 = c33891cx.A1X();
        C1z1 c1z1A012 = c33891cx.A01();
        C34851ep c34851ep = c33891cx.A07;
        if (c34851ep == null) {
            C24750yX.A0O("tabConfiguration");
            throw C0RU.createAndThrow();
        }
        ImmutableList immutableListA00 = AbstractC07670Bu.A00(c34851ep.A00);
        C24750yX.A0G(enumC34711ebA1X2, 1);
        if (c45351z02.A01 == null) {
            c45351z02.A01 = AbstractC066106z.A00().toString();
            c45351z02.A00 = 0;
        }
        EnumC45391z7 enumC45391z7A00 = C45351z0.A00(enumC34711ebA1X2);
        Long lValueOf = Long.valueOf(i3);
        if (immutableListA00.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            C4GG it = immutableListA00.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                EnumC34711eb enumC34711eb = (EnumC34711eb) it.next();
                C24750yX.A0F(enumC34711eb);
                arrayList.add(C45351z0.A00(enumC34711eb));
            }
        }
        C45351z0.A01(enumC45391z7A00, null, c1z1A012, c45351z02, lValueOf, arrayList, 0);
    }

    public static final void A0I(C33891cx c33891cx, boolean z) {
        int iBHB;
        MigColorScheme migColorSchemeA07 = c33891cx.A07(z);
        if (((C43021uj) AbstractC29061Hl.A06((AnonymousClass473) c33891cx.A0i.getValue(), 66035)).A09()) {
            MigColorScheme migColorSchemeA0T = C18P.A0T(c33891cx.requireContext());
            iBHB = migColorSchemeA0T instanceof DarkColorScheme ? migColorSchemeA0T.CsG(EnumC41021qm.A06) : migColorSchemeA0T.Abf();
        } else {
            iBHB = migColorSchemeA07.BHB();
        }
        c33891cx.A0h.DJQ(iBHB, migColorSchemeA07.BHB());
    }

    private final boolean A0J() {
        if (A1X() != EnumC34711eb.A03) {
            return false;
        }
        C0M4 c0m4 = this.A0N.A00;
        C34781ei c34781ei = (C34781ei) c0m4.get();
        C0K4 c0k4 = this.A0i;
        if (!c34781ei.A1G((FbUserSession) c0k4.getValue()) || ((C34801ek) C273418w.A0D(this.A0P)).A02((AnonymousClass473) c0k4.getValue())) {
            return false;
        }
        c0m4.get();
        return !C34781ei.A0Y((FbUserSession) c0k4.getValue());
    }

    @NeverInline
    public static final boolean A0K(C33891cx c33891cx) {
        if (c33891cx.A1X() == EnumC34711eb.A0D) {
            return (c33891cx.mHost != null ? c33891cx.mChildFragmentManager : c33891cx.getChildFragmentManager()).A0a("show_folder_in_menu_tab") != null;
        }
        return false;
    }

    public static final boolean A0L(C33891cx c33891cx) {
        boolean z;
        long j;
        B4V b4v;
        if (c33891cx.getHost() == null) {
            return false;
        }
        C34701ea c34701ea = c33891cx.A06;
        if (c34701ea == null) {
            C24750yX.A0O("fragmentPresenter");
            throw C0RU.createAndThrow();
        }
        EnumC34711eb enumC34711ebA1X = c33891cx.A1X();
        InterfaceC76553fX interfaceC76553fXA04 = A04(c33891cx);
        C0X0 childFragmentManager = c33891cx.mHost != null ? c33891cx.mChildFragmentManager : c33891cx.getChildFragmentManager();
        C24750yX.A0C(childFragmentManager);
        C24750yX.A0G(enumC34711ebA1X, 0);
        Fragment fragmentA0a = childFragmentManager.A0a(enumC34711ebA1X.name());
        if (fragmentA0a == null || (fragmentA0a instanceof C45411z9)) {
            return false;
        }
        if (!c34701ea.A01.contains(enumC34711ebA1X.tabFinderKey)) {
            if (interfaceC76553fXA04 != null) {
                return interfaceC76553fXA04.Bay(fragmentA0a);
            }
            return false;
        }
        C34551e9 c34551e9 = c34701ea.A00;
        String str = enumC34711ebA1X.tabFinderKey;
        C34541e8 c34541e8 = c34551e9.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c34541e8.A0O;
        c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "isScrolledToBottom");
        try {
            try {
                try {
                    if (str.equals("inbox") && C34541e8.A07(c34541e8)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.inbox.tab.core.tabcontent.InboxTabContentImplementation", "isScrolledToBottom");
                        BetterRecyclerView betterRecyclerView = ((C34871er) fragmentA0a).A0a;
                        z = true;
                        if (betterRecyclerView != null && betterRecyclerView.canScrollVertically(1)) {
                            z = false;
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("montage") && C34541e8.A04(c34541e8)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.contactstab.tab.tabcontent.MontageTabContentImplementation", "isScrolledToBottom");
                        FriendsTabFragment friendsTabFragment = fragmentA0a instanceof FriendsTabFragment ? (FriendsTabFragment) fragmentA0a : null;
                        z = false;
                        if (friendsTabFragment != null && friendsTabFragment.A1Z()) {
                            z = true;
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("ai") && C34541e8.A03(c34541e8)) {
                        C18N.A1H(c1ye, "isScrolledToBottom", atomicInteger);
                        z = true;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("more") && C34541e8.A08(c34541e8)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.moretab.core.tabcontent.MoreTabContentImplementation", "isScrolledToBottom");
                        C22560Anf c22560Anf = fragmentA0a instanceof C22560Anf ? (C22560Anf) fragmentA0a : null;
                        z = false;
                        if (c22560Anf != null && c22560Anf.A04) {
                            z = true;
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("fb") && C34541e8.A05(c34541e8)) {
                        C18O.A1A(c1ye, "isScrolledToBottom", atomicInteger);
                        z = true;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("ai_studio") && C34541e8.A02(c34541e8)) {
                        C18O.A14(c1ye, "isScrolledToBottom", atomicInteger);
                        z = false;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("jewel") && C34541e8.A06(c34541e8)) {
                        C18O.A19(c1ye, "isScrolledToBottom", atomicInteger);
                        C23378B5z c23378B5z = fragmentA0a instanceof C23378B5z ? (C23378B5z) fragmentA0a : null;
                        z = false;
                        if (c23378B5z != null) {
                            Fragment fragmentA0X = c23378B5z.getChildFragmentManager().A0X(R.id._name_removed__res_0x7f0b0c12);
                            if ((fragmentA0X instanceof B4V) && (b4v = (B4V) fragmentA0X) != null) {
                                C120855mo c120855mo = b4v.A02;
                                if (c120855mo == null) {
                                    C24750yX.A0O("jewelListController");
                                    throw C0RU.createAndThrow();
                                }
                                RecyclerView recyclerViewA00 = c120855mo.A00();
                                if (recyclerViewA00 != null && !recyclerViewA00.canScrollVertically(1)) {
                                    z = true;
                                }
                            }
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("people") || !C34541e8.A0B(c34541e8)) {
                            return false;
                        }
                        C18O.A1B(c1ye, "isScrolledToBottom", atomicInteger);
                        z = false;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return z;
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

    public static final boolean A0M(C33891cx c33891cx) {
        if (c33891cx.getHost() == null) {
            return true;
        }
        C34701ea c34701ea = c33891cx.A06;
        if (c34701ea == null) {
            C24750yX.A0O("fragmentPresenter");
            throw C0RU.createAndThrow();
        }
        EnumC34711eb enumC34711ebA1X = c33891cx.A1X();
        InterfaceC76553fX interfaceC76553fXA04 = A04(c33891cx);
        C0X0 childFragmentManager = c33891cx.mHost != null ? c33891cx.mChildFragmentManager : c33891cx.getChildFragmentManager();
        C24750yX.A0C(childFragmentManager);
        return c34701ea.A02(childFragmentManager, interfaceC76553fXA04, enumC34711ebA1X);
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0N(C33891cx c33891cx, EnumC34711eb enumC34711eb) {
        boolean z;
        long j;
        String str;
        C22367AkT c22367AkTA0G;
        if (!A0O(c33891cx, enumC34711eb)) {
            ((C40151p8) C273418w.A0D(c33891cx.A0b)).A00(enumC34711eb);
            c33891cx.requireContext();
            c33891cx.getChildFragmentManager();
            return false;
        }
        C34551e9 c34551e9 = c33891cx.A0A;
        if (c34551e9 == null) {
            str = "tabContentInterface";
        } else {
            String str2 = enumC34711eb.tabFinderKey;
            C0X0 childFragmentManager = c33891cx.mHost != null ? c33891cx.mChildFragmentManager : c33891cx.getChildFragmentManager();
            C34541e8 c34541e8 = c34551e9.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34541e8.A0O;
            c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "maybeInterceptTabNavigation");
            try {
                try {
                    try {
                        if (str2.equals("ai") && C34541e8.A03(c34541e8)) {
                            C18N.A1H(c1ye, "maybeInterceptTabNavigation", atomicInteger);
                            AiTabContentImplementation aiTabContentImplementation = c34541e8.A02;
                            C24750yX.A0G(childFragmentManager, 0);
                            if (!aiTabContentImplementation.A02.A00() && (c22367AkTA0G = C18O.A0G()) != null) {
                                c22367AkTA0G.A0F(aiTabContentImplementation.A00, childFragmentManager, EnumC28021Bz.A1b.toString());
                            }
                            z = true;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            if (!z) {
                            }
                        } else if (str2.equals("fb") && C34541e8.A05(c34541e8)) {
                            C18O.A1A(c1ye, "maybeInterceptTabNavigation", atomicInteger);
                            FbTabContentImplementation fbTabContentImplementation = c34541e8.A04;
                            if (!fbTabContentImplementation.A02.A00()) {
                                FbUserSession fbUserSession = fbTabContentImplementation.A01;
                                C45611zV c45611zV = (C45611zV) C273418w.A0D(fbTabContentImplementation.A03);
                                Integer num = C0RG.A0Y;
                                Context context = fbTabContentImplementation.A00;
                                Uri uriA04 = C0C4.A04(C33651cP.A0F);
                                C24750yX.A0C(uriA04);
                                c45611zV.A0C(context, uriA04, C0C4.A04("https://m.facebook.com/"), fbUserSession, num);
                            }
                            z = true;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            if (!z) {
                            }
                        } else if (str2.equals("ai_studio") && C34541e8.A02(c34541e8)) {
                            C18O.A14(c1ye, "maybeInterceptTabNavigation", atomicInteger);
                            AiStudioTabContentImplementation aiStudioTabContentImplementation = c34541e8.A01;
                            C24750yX.A0G(childFragmentManager, 0);
                            FbUserSession fbUserSession2 = aiStudioTabContentImplementation.A02;
                            Context context2 = aiStudioTabContentImplementation.A01;
                            C22424AlO c22424AlO = new C22424AlO(aiStudioTabContentImplementation, 11);
                            if (!((C34781ei) C272118f.A01(67762)).A1G(fbUserSession2)) {
                                C27641CzB c27641CzB = (C27641CzB) AbstractC272018e.A05(82525);
                                String strA00 = AbstractC22351AkC.A00(34);
                                if (!c27641CzB.A02(context2, strA00)) {
                                    C27641CzB c27641CzB2 = (C27641CzB) AbstractC272018e.A05(82525);
                                    AbstractC26273Cai.A00(childFragmentManager, C2ON.A0B, null, new AiBotNuxBottomsheetFragment(), CKV.A04, null, c27641CzB2.A00(fbUserSession2), strA00, new C22424AlO(context2, 10), c22424AlO, false, c27641CzB2.A03(fbUserSession2), true);
                                }
                            }
                            z = false;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            if (!z) {
                            }
                        } else if (str2.equals("jewel") && C34541e8.A06(c34541e8)) {
                            C18O.A19(c1ye, "maybeInterceptTabNavigation", atomicInteger);
                            z = false;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            if (!z) {
                            }
                        } else {
                            if (!str2.equals("people") || !C34541e8.A0B(c34541e8)) {
                                return false;
                            }
                            C18O.A1B(c1ye, "maybeInterceptTabNavigation", atomicInteger);
                            z = false;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            if (!z) {
                                return false;
                            }
                            C45351z0 c45351z0 = (C45351z0) AbstractC29061Hl.A06((AnonymousClass473) c33891cx.A0i.getValue(), 68112);
                            EnumC34711eb enumC34711ebA05 = c33891cx.A05();
                            C34851ep c34851ep = c33891cx.A07;
                            if (c34851ep != null) {
                                int iIndexOf = c34851ep.A00.indexOf(enumC34711eb);
                                C1z1 c1z1A01 = c33891cx.A01();
                                C24750yX.A0G(enumC34711ebA05, 0);
                                C45351z0.A01(C45351z0.A00(enumC34711eb), C45351z0.A00(enumC34711ebA05), c1z1A01, c45351z0, C18N.A0l(iIndexOf), null, 1);
                                return true;
                            }
                            str = "tabConfiguration";
                        }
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
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final boolean A0O(C33891cx c33891cx, EnumC34711eb enumC34711eb) {
        List list = c33891cx.A0M;
        if (list != null) {
            return list.contains(enumC34711eb.tabFinderKey);
        }
        C24750yX.A0O("finderKeys");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1M(Bundle bundle) throws Throwable {
        super.A1M(bundle);
        A0D(this);
        A09();
        this.A07 = ((C34771eh) this.A0c.A00.get()).A05(requireContext());
        if (bundle != null) {
            int i = bundle.getInt("current_tab_index");
            this.A00 = i;
            C34851ep c34851ep = this.A07;
            if (c34851ep == null) {
                C24750yX.A0O("tabConfiguration");
                throw C0RU.createAndThrow();
            }
            if (i >= c34851ep.A00.size()) {
                this.A00 = this.A01;
            }
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        C02M.A05("M4TabNavigationFragment.onFragmentCreate", -721516251);
        try {
            if (this.A07 == null) {
                A08();
            }
            C34851ep c34851ep = this.A07;
            if (c34851ep == null) {
                C24750yX.A0O("tabConfiguration");
            } else {
                C40151p8 c40151p8 = (C40151p8) this.A0b.A00.get();
                C40161p9 c40161p9 = new C40161p9(this);
                C34551e9 c34551e9 = this.A0A;
                if (c34551e9 != null) {
                    this.A05 = new C40171pA(requireContext(), (FbUserSession) this.A0i.getValue(), c40161p9, c40151p8, c34851ep, c34551e9);
                    C40191pC c40191pC = (C40191pC) this.A0Q.A00.get();
                    c40191pC.A08.add(new InterfaceC89984Hr() { // from class: X.1pe
                        public C40441pe() {
                        }

                        @Override // p000X.InterfaceC89984Hr
                        public void BrA() {
                            this.A00.A02 = null;
                        }

                        @Override // p000X.InterfaceC89984Hr
                        public void BrB(View view, Class cls) {
                            C24750yX.A0G(view, 0);
                            C33891cx c33891cx = this.A00;
                            c33891cx.A02 = view;
                            AbstractC57732iG.A00(view, c33891cx.A0H ? 0 : 2);
                        }
                    });
                    AbstractC35081fI.A00(this, new C62902sy(this, 1));
                    ((C40461pg) C272118f.A01(65982)).A01(this, new C4GZ() { // from class: X.1ph
                        public C40471ph() {
                        }

                        @Override // p000X.C4GZ
                        public final void Cpo() throws Throwable {
                            C33891cx c33891cx = this.A00;
                            C33891cx.A0D(c33891cx);
                            C33891cx.A0E(c33891cx);
                            if (c33891cx.A0B != null) {
                                C33891cx.A0G(c33891cx);
                                C33891cx.A0F(c33891cx);
                            }
                            C33891cx.A0I(c33891cx, false);
                            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A08(c33891cx.requireContext(), null, 66203);
                            AnonymousClass482 anonymousClass482A02 = ((C40191pC) c33891cx.A0Q.A00.get()).A02();
                            if (anonymousClass482A02 != null) {
                                anonymousClass482A02.BwE(migColorScheme);
                            }
                        }
                    });
                    C02M.A00(423671807);
                    return;
                }
                C24750yX.A0O("tabContentInterface");
            }
            throw C0RU.createAndThrow();
        } catch (Throwable th) {
            C02M.A00(-105939250);
            throw th;
        }
    }

    public final EnumC34711eb A1X() {
        C34851ep c34851ep = this.A07;
        if (c34851ep != null) {
            return (EnumC34711eb) c34851ep.A00.get(this.A00);
        }
        ((C0NH) this.A0T.A00.get()).DBI(__redex_internal_original_name, "Tab configuration hasn't been initialized yet");
        return EnumC34711eb.A0H;
    }

    public final void A1Y() {
        if (this.A06 == null) {
            C24750yX.A0O("fragmentPresenter");
            throw C0RU.createAndThrow();
        }
        C0X0 childFragmentManager = getChildFragmentManager();
        C24750yX.A0C(childFragmentManager);
        EnumC34711eb enumC34711ebA1X = A1X();
        C24750yX.A0G(enumC34711ebA1X, 1);
        if (childFragmentManager.A0a(enumC34711ebA1X.name()) == null) {
            throw AnonymousClass001.A0O();
        }
    }

    public final void A1Z() {
        C40191pC c40191pC;
        boolean z;
        long j;
        EnumC34711eb enumC34711ebA1X = A1X();
        if (A0O(this, enumC34711ebA1X)) {
            c40191pC = (C40191pC) this.A0Q.A00.get();
            C34551e9 c34551e9A06 = A06(this);
            String str = enumC34711ebA1X.tabFinderKey;
            C34541e8 c34541e8 = c34551e9A06.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34541e8.A0O;
            c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "shouldShowNotificationBanner");
            try {
                if (str.equals("inbox") && C34541e8.A07(c34541e8)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.inbox.tab.core.tabcontent.InboxTabContentImplementation", "shouldShowNotificationBanner");
                    try {
                        try {
                            z = c34541e8.A06.A09.Ahe() == null;
                            j = c1ye.A00;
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
                } else if (str.equals("montage") && C34541e8.A04(c34541e8)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.contactstab.tab.tabcontent.MontageTabContentImplementation", "shouldShowNotificationBanner");
                    z = true;
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (str.equals("business_tools") && C34541e8.A0A(c34541e8)) {
                    C18O.A16(c1ye, "shouldShowNotificationBanner", atomicInteger);
                    z = true;
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (str.equals("private_replies") && C34541e8.A09(c34541e8)) {
                    C18O.A17(c1ye, "shouldShowNotificationBanner", atomicInteger);
                    z = true;
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (str.equals("ai") && C34541e8.A03(c34541e8)) {
                    C18N.A1H(c1ye, "shouldShowNotificationBanner", atomicInteger);
                    z = true;
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (str.equals("more") && C34541e8.A08(c34541e8)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.moretab.core.tabcontent.MoreTabContentImplementation", "shouldShowNotificationBanner");
                    z = false;
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (str.equals("fb") && C34541e8.A05(c34541e8)) {
                    C18O.A1A(c1ye, "shouldShowNotificationBanner", atomicInteger);
                    z = true;
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (str.equals("ai_studio") && C34541e8.A02(c34541e8)) {
                    C18O.A14(c1ye, "shouldShowNotificationBanner", atomicInteger);
                    z = false;
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (str.equals("jewel") && C34541e8.A06(c34541e8)) {
                    C18O.A19(c1ye, "shouldShowNotificationBanner", atomicInteger);
                    z = false;
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (str.equals("people") && C34541e8.A0B(c34541e8)) {
                    C18O.A1B(c1ye, "shouldShowNotificationBanner", atomicInteger);
                    z = false;
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else {
                    c1ye.A00();
                    z = false;
                }
            } finally {
                c1ye.A00();
            }
        } else {
            C24750yX.A0C(((C40151p8) C273418w.A0D(this.A0b)).A00(enumC34711ebA1X));
            c40191pC = (C40191pC) C273418w.A0D(this.A0Q);
            z = true;
        }
        c40191pC.A07(z);
    }

    public final void A1a(int i) {
        LithoView lithoView;
        C42251tM c42251tM = this.A0B;
        if (c42251tM == null || (lithoView = c42251tM.A01) == null) {
            return;
        }
        C273418w.A0G(this.A0a);
        int i2 = 0;
        if (i != 0) {
            i2 = 4;
            if (i != 4) {
                i2 = 8;
                if (i != 8) {
                    return;
                }
            }
        }
        lithoView.setVisibility(i2);
    }

    public final void A1b(Bundle bundle, EnumC34711eb enumC34711eb) {
        int i;
        Integer numValueOf;
        GRh gRh;
        FbUserSession fbUserSession;
        Integer numA00;
        C02M.A05("M4TabNavigationFragment.showTab", 402853385);
        try {
            if (C0A8.A01(this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager())) {
                C34851ep c34851ep = this.A07;
                if (c34851ep != null) {
                    if (c34851ep.A00.contains(enumC34711eb)) {
                        C42351tY c42351tY = (C42351tY) this.A0e.A00.get();
                        C0K4 c0k4 = this.A0i;
                        C24750yX.A0G((FbUserSession) c0k4.getValue(), 0);
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340344619930379L)) {
                            List list = c42351tY.A00;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    if (((C1tZ) it.next()).A00(enumC34711eb)) {
                                        break;
                                    }
                                }
                            }
                        }
                        if (A0N(this, enumC34711eb)) {
                            i = 1451868380;
                        } else {
                            C34851ep c34851ep2 = this.A07;
                            if (c34851ep2 != null) {
                                EnumC34711eb enumC34711eb2 = (EnumC34711eb) c34851ep2.A00.get(this.A00);
                                EnumEntries enumEntries = EnumC34711eb.A00;
                                C24750yX.A0G(enumC34711eb2, 0);
                                AbstractC81043pZ abstractC81043pZ = AbstractC81043pZ.$redex_init_class;
                                int iOrdinal = enumC34711eb2.ordinal();
                                String str = (iOrdinal == 1 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 2) ? "contacts" : null;
                                int iOrdinal2 = enumC34711eb.ordinal();
                                String str2 = (iOrdinal2 == 1 || iOrdinal2 == 3 || iOrdinal2 == 4 || iOrdinal2 == 2) ? "contacts" : null;
                                C271818c c271818c = new C271818c(98589);
                                if (str != null) {
                                    ((C34216GCy) c271818c.get()).A01(str);
                                }
                                if (str2 != null) {
                                    ((C34216GCy) c271818c.get()).A00(str2);
                                }
                                C4C0 c4c0A02 = A02(enumC34711eb);
                                if (c4c0A02 != null) {
                                    ((C25U) this.A0X.A00.get()).A01 = Integer.valueOf(c4c0A02.A00.A00);
                                }
                                EnumC34711eb enumC34711ebA1X = A1X();
                                boolean zA0K = A0K(this);
                                DrawerFolderKey drawerFolderKeyA03 = A03(this);
                                C34851ep c34851ep3 = this.A07;
                                if (c34851ep3 != null) {
                                    A0B(c34851ep3.A00.indexOf(enumC34711eb), bundle);
                                    EnumC34711eb enumC34711eb3 = EnumC34711eb.A0D;
                                    if (enumC34711eb == enumC34711eb3) {
                                        if (zA0K) {
                                            gRh = (GRh) C273418w.A0D(this.A0W);
                                            fbUserSession = (FbUserSession) c0k4.getValue();
                                            C24750yX.A0G(fbUserSession, 0);
                                            numA00 = drawerFolderKeyA03 != null ? C34346GJd.A00.A00(drawerFolderKeyA03) : C0RG.A03;
                                        } else {
                                            gRh = (GRh) C273418w.A0D(this.A0W);
                                            fbUserSession = (FbUserSession) c0k4.getValue();
                                            C18O.A1K(fbUserSession, 0, enumC34711ebA1X);
                                            numA00 = AbstractC69013Dz.A00(enumC34711ebA1X);
                                        }
                                        gRh.A03(fbUserSession, numA00);
                                    } else if (enumC34711ebA1X == enumC34711eb3) {
                                        if (zA0K) {
                                            GRh gRh2 = (GRh) C273418w.A0D(this.A0W);
                                            FbUserSession fbUserSession2 = (FbUserSession) c0k4.getValue();
                                            numValueOf = c4c0A02 != null ? Integer.valueOf(c4c0A02.A00.A00) : null;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            GRh.A01(gRh2, drawerFolderKeyA03 != null ? C34346GJd.A00.A00(drawerFolderKeyA03) : C0RG.A03, AbstractC69013Dz.A00(enumC34711eb), numValueOf);
                                        } else {
                                            GRh gRh3 = (GRh) C273418w.A0D(this.A0W);
                                            FbUserSession fbUserSession3 = (FbUserSession) c0k4.getValue();
                                            numValueOf = c4c0A02 != null ? Integer.valueOf(c4c0A02.A00.A00) : null;
                                            C24750yX.A0G(fbUserSession3, 0);
                                            GRh.A01(gRh3, C0RG.A0H, AbstractC69013Dz.A00(enumC34711eb), numValueOf);
                                        }
                                    }
                                    i = -2080814246;
                                }
                            }
                        }
                    } else {
                        i = 1388939911;
                    }
                }
                C24750yX.A0O("tabConfiguration");
                throw C0RU.createAndThrow();
            }
            i = -2034567944;
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(1161943426);
            throw th;
        }
    }

    public final void A1c(Fragment fragment) {
        C0A7 c0a7 = new C0A7(getChildFragmentManager());
        if (this.A0B == null) {
            throw AnonymousClass001.A0O();
        }
        c0a7.A0S(fragment, "show_folder_in_menu_tab", R.id._name_removed__res_0x7f0b09ee);
        c0a7.A08();
        A0A();
    }

    public final void A1d(EnumC34711eb enumC34711eb) {
        A1b(null, enumC34711eb);
    }

    public final void A1e(boolean z) {
        C42251tM c42251tM = this.A0B;
        if (c42251tM == null) {
            throw AnonymousClass001.A0O();
        }
        c42251tM.A02.A16(z);
        this.A0f.A00.get();
        c42251tM.A02.setVisibility(z ? 0 : 8);
    }

    public final void A1f(boolean z) {
        LithoView lithoView;
        C42251tM c42251tM = this.A0B;
        if (c42251tM == null || (lithoView = c42251tM.A01) == null) {
            return;
        }
        this.A0a.A00.get();
        lithoView.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A1g() {
        if (!isStateSaved()) {
            C0K4 c0k4 = this.A0i;
            c0k4.getValue();
            C0X0 childFragmentManager = getChildFragmentManager();
            C24750yX.A0C(childFragmentManager);
            EnumC34711eb enumC34711ebA1X = A1X();
            C24750yX.A0G(enumC34711ebA1X, 2);
            LifecycleOwner lifecycleOwnerA0a = childFragmentManager.A0a(enumC34711ebA1X.name());
            if (lifecycleOwnerA0a instanceof InterfaceC876245z) {
                boolean z = ((InterfaceC876245z) lifecycleOwnerA0a).Bqr();
                if (z) {
                    A0G(this);
                    return true;
                }
                if (A0K(this)) {
                    DrawerFolderKey drawerFolderKeyA03 = A03(this);
                    ((GRh) C273418w.A0D(this.A0W)).A02((FbUserSession) c0k4.getValue(), drawerFolderKeyA03, true);
                    A1b(null, EnumC34711eb.A0D);
                    C0X0 c0x0 = this.mFragmentManager;
                    C24750yX.A0C(c0x0);
                    GQ2.A00(c0x0, (FbUserSession) c0k4.getValue(), drawerFolderKeyA03);
                    return true;
                }
                if (this.A00 != this.A01) {
                    if (A1X() == EnumC34711eb.A0D) {
                        GRh gRh = (GRh) C273418w.A0D(this.A0W);
                        C24750yX.A0G(c0k4.getValue(), 0);
                        GRh.A00(FOU.A04, CNR.SINGLE_CLICK, FOJ.MENU_MAIN_PAGE, null, null, FNY.A01, null, null, null, (String) gRh.A00.get(), C34831en.A00() ? "menu_tab" : "left_nav");
                    }
                    A0B(this.A01, null);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:319:0x01a7, code lost:
    
        r0 = A06(r12);
        r5 = r3.tabFinderKey;
        r2 = r0.A00.A00;
        r4.getAndIncrement();
        r3 = r2.A0O;
        r3.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "attachFragment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x01fa, code lost:
    
        if (r5.equals("inbox") == false) goto L338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x0200, code lost:
    
        if (p000X.C34541e8.A07(r2) == false) goto L338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x0202, code lost:
    
        r4.getAndIncrement();
        r3.A04("messaging.inbox.tab.core.tabcontent.InboxTabContentImplementation", "attachFragment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x020a, code lost:
    
        r7 = r2.A06;
        r6 = r2.A0M;
        r8 = r2.A0N;
        p000X.C24750yX.A0G(r6, 1);
        p000X.C24750yX.A0G(r8, 2);
        r13 = (p000X.C34871er) r13;
        r5 = r13.mFragmentManager;
        p000X.C24750yX.A0C(r5);
        r7.A07.A00.get();
        r13.A0M = new p000X.C35471g1(r7.A01, r5, r7.A02, r7.A09);
        r13.A0S = new p000X.C35481g2();
        r13.A0P = r6;
        r13.A0Q = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0240, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x0241, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0242, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x024a, code lost:
    
        if (r5.equals("more") == false) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0250, code lost:
    
        if (p000X.C34541e8.A08(r2) == false) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0252, code lost:
    
        r4.getAndIncrement();
        r3.A04("messaging.moretab.core.tabcontent.MoreTabContentImplementation", "attachFragment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x025a, code lost:
    
        r2 = r2.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x025c, code lost:
    
        if (r6 == false) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x025e, code lost:
    
        r1 = (p000X.C4EI) r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0261, code lost:
    
        if (r1 == null) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0263, code lost:
    
        r1.Czm(r2.A04);
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x026a, code lost:
    
        if ((r13 instanceof p000X.C22560Anf) == false) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x026c, code lost:
    
        r13 = (p000X.C22560Anf) r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x026e, code lost:
    
        if (r13 == null) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0270, code lost:
    
        r13.A01 = r2.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x027b, code lost:
    
        if (r5.equals("ai_studio") == false) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x0281, code lost:
    
        if (p000X.C34541e8.A02(r2) == false) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x0283, code lost:
    
        p000X.C18O.A14(r3, "attachFragment", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x0286, code lost:
    
        r0 = r2.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x0288, code lost:
    
        if (r6 == false) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x028a, code lost:
    
        r13 = (p000X.C4EI) r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x028c, code lost:
    
        if (r13 == null) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x028e, code lost:
    
        r13.Czm(r0.A07);
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x029a, code lost:
    
        if (r5.equals("jewel") == false) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x02a0, code lost:
    
        if (p000X.C34541e8.A06(r2) == false) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x02a2, code lost:
    
        p000X.C18O.A19(r3, "attachFragment", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x02a5, code lost:
    
        r1 = r2.A05;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x02a9, code lost:
    
        if ((r13 instanceof p000X.C23378B5z) == false) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x02ab, code lost:
    
        ((p000X.C23378B5z) r13).A03 = r1.A04;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x02b2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x02b3, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x02b4, code lost:
    
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x02b5, code lost:
    
        r1 = r3.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x02bb, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r1) != false) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x02be, code lost:
    
        r1 = r3.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x02c4, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r1) == false) goto L419;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x02c6, code lost:
    
        p000X.C0CT.A00(r1, 820237276);
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x02cc, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x02d3, code lost:
    
        if (r5.equals("people") == false) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x02d9, code lost:
    
        if (p000X.C34541e8.A0B(r2) == false) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x02db, code lost:
    
        p000X.C18O.A1B(r3, "attachFragment", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x02de, code lost:
    
        r1 = r3.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x02e4, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r1) == false) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x02e6, code lost:
    
        p000X.C0CT.A00(r1, 820237276);
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x02ec, code lost:
    
        r3.A00();
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x02f0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x02f1, code lost:
    
        r3.A00();
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:?, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:?, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:410:0x01a7 A[EDGE_INSN: B:410:0x01a7->B:319:0x01a7 BREAK  A[LOOP:0: B:222:0x0033->B:415:0x0033], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 5, instructions: 5 */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAttachFragment(Fragment fragment) {
        long j;
        boolean zA0F;
        C24750yX.A0G(fragment, 0);
        C02M.A05("M4TabNavigationFragment.onAttachFragment", -2079895179);
        try {
            super.onAttachFragment(fragment);
            A08();
            boolean z = fragment instanceof C4EI;
            if (z) {
                ((C4EI) fragment).Czm(this.A0h);
            }
            C34851ep c34851ep = this.A07;
            if (c34851ep == null) {
                C24750yX.A0O("tabConfiguration");
                throw C0RU.createAndThrow();
            }
            Iterator it = c34851ep.A00.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                EnumC34711eb enumC34711eb = (EnumC34711eb) it.next();
                if (A0O(this, enumC34711eb)) {
                    C34551e9 c34551e9A06 = A06(this);
                    String str = enumC34711eb.tabFinderKey;
                    C34541e8 c34541e8 = c34551e9A06.A00.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = c34541e8.A0O;
                    c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "getContentType");
                    Object obj = null;
                    try {
                        if (str.equals("inbox") && C34541e8.A07(c34541e8)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.inbox.tab.core.tabcontent.InboxTabContentImplementation", "getContentType");
                            obj = C34871er.class;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (!C24750yX.areEqual(obj, fragment.getClass())) {
                            }
                        } else if (str.equals("montage") && C34541e8.A04(c34541e8)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.contactstab.tab.tabcontent.MontageTabContentImplementation", "getContentType");
                            obj = FriendsTabFragment.class;
                            if (zA0F) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (!C24750yX.areEqual(obj, fragment.getClass())) {
                            }
                        } else if (str.equals("business_tools") && C34541e8.A0A(c34541e8)) {
                            C18O.A16(c1ye, "getContentType", atomicInteger);
                            obj = EVX.class;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (!C24750yX.areEqual(obj, fragment.getClass())) {
                            }
                        } else if (str.equals("private_replies") && C34541e8.A09(c34541e8)) {
                            C18O.A17(c1ye, "getContentType", atomicInteger);
                            obj = EW5.class;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (!C24750yX.areEqual(obj, fragment.getClass())) {
                            }
                        } else if (str.equals("ai") && C34541e8.A03(c34541e8)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.aibot.aitab.tabcontent.AiTabContentImplementation", "getContentType");
                            obj = C62082rd.class;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (!C24750yX.areEqual(obj, fragment.getClass())) {
                            }
                        } else if (str.equals("more") && C34541e8.A08(c34541e8)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.moretab.core.tabcontent.MoreTabContentImplementation", "getContentType");
                            obj = C22560Anf.class;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (!C24750yX.areEqual(obj, fragment.getClass())) {
                            }
                        } else if (str.equals("fb") && C34541e8.A05(c34541e8)) {
                            C18O.A1A(c1ye, "getContentType", atomicInteger);
                            obj = C62082rd.class;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (!C24750yX.areEqual(obj, fragment.getClass())) {
                            }
                        } else if (str.equals("ai_studio") && C34541e8.A02(c34541e8)) {
                            C18O.A14(c1ye, "getContentType", atomicInteger);
                            obj = C62082rd.class;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (!C24750yX.areEqual(obj, fragment.getClass())) {
                            }
                        } else if (str.equals("jewel") && C34541e8.A06(c34541e8)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.inbox.jewel.jeweltab.core.tabcontent.JewelTabContentImplementation", "getContentType");
                            obj = C23378B5z.class;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            if (!C24750yX.areEqual(obj, fragment.getClass())) {
                            }
                        } else {
                            if (str.equals("people") && C34541e8.A0B(c34541e8)) {
                                C18O.A1B(c1ye, "getContentType", atomicInteger);
                                obj = C23368B5o.class;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            }
                            c1ye.A00();
                            if (!C24750yX.areEqual(obj, fragment.getClass())) {
                                break;
                            }
                        }
                    } catch (Throwable th) {
                        c1ye.A00();
                        throw th;
                    }
                } else {
                    InterfaceC76553fX interfaceC76553fXA00 = ((C40151p8) C273418w.A0D(this.A0b)).A00(enumC34711eb);
                    C24750yX.A0K(interfaceC76553fXA00, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.tabs.interfaces.TabContentBinder<androidx.fragment.app.Fragment>");
                    if (C24750yX.areEqual(interfaceC76553fXA00.AgO(), fragment.getClass())) {
                        interfaceC76553fXA00.AAV(requireContext(), fragment, C18O.A0B(this), this.A0h);
                        interfaceC76553fXA00.D59(fragment, this.A0m);
                        break;
                    }
                }
            }
            C02M.A00(-922218714);
        } catch (Throwable th2) {
            C02M.A00(2121880837);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014b A[Catch: all -> 0x0174, TryCatch #0 {all -> 0x0174, blocks: (B:49:0x000f, B:51:0x0013, B:52:0x0016, B:54:0x0026, B:55:0x002f, B:56:0x0030, B:59:0x003b, B:63:0x0050, B:64:0x005b, B:66:0x0095, B:67:0x0098, B:69:0x00cc, B:70:0x00db, B:72:0x00f1, B:73:0x00fc, B:75:0x0124, B:79:0x0139, B:81:0x0142, B:85:0x015e, B:83:0x014b), top: B:91:0x000f }] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LithoView lithoView;
        boolean z;
        int iA02 = C0DX.A02(1122890306);
        C02M.A05("M4TabNavigationFragment.onCreateView", 882586888);
        try {
            if (this.A07 == null) {
                A08();
            }
            C0K4 c0k4 = this.A0i;
            FbUserSession fbUserSession = (FbUserSession) c0k4.getValue();
            Context contextRequireContext = requireContext();
            C34851ep c34851ep = this.A07;
            if (c34851ep == null) {
                C24750yX.A0O("tabConfiguration");
                throw C0RU.createAndThrow();
            }
            boolean z2 = c34851ep.A00.size() > 1;
            C24750yX.A0G(fbUserSession, 0);
            LithoView lithoView2 = new LithoView(contextRequireContext, (AttributeSet) null);
            lithoView2.setId(R.id._name_removed__res_0x7f0b09f0);
            if (z2) {
                lithoView = new LithoView(contextRequireContext, (AttributeSet) null);
                lithoView.setId(R.id._name_removed__res_0x7f0b09ef);
            } else {
                lithoView = null;
            }
            ViewStub viewStub = new ViewStub(contextRequireContext, (AttributeSet) null);
            viewStub.setId(R.id._name_removed__res_0x7f0b0203);
            CustomLinearLayout customLinearLayout = new CustomLinearLayout(contextRequireContext);
            customLinearLayout.setBackgroundResource(C01872._name_removed__res_0x7f180003);
            customLinearLayout.setOrientation(1);
            customLinearLayout.addView(lithoView2);
            customLinearLayout.addView(viewStub);
            CustomFrameLayout customFrameLayout = new CustomFrameLayout(contextRequireContext);
            customFrameLayout.setId(R.id._name_removed__res_0x7f0b09ee);
            customFrameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
            customLinearLayout.addView(customFrameLayout);
            if (lithoView != null) {
                customLinearLayout.addView(lithoView);
            }
            C42251tM c42251tM = new C42251tM(customLinearLayout, lithoView2, lithoView);
            this.A0B = c42251tM;
            C40191pC c40191pC = (C40191pC) this.A0Q.A00.get();
            ViewGroup viewGroup2 = c42251tM.A00;
            c40191pC.A01 = viewGroup2;
            ((C31951Xi) this.A0Y.A00.get()).A04(this.A0o);
            if (((C41121qz) this.A0U.A00.get()).A00()) {
                this.A04 = (C42261tN) C28231Dh.A01(requireContext(), 82675);
            }
            if (((C1tP) this.A0R.A00.get()).A01((FbUserSession) c0k4.getValue())) {
                this.A03 = (C46221Lu6) C272118f.A01(131458);
            }
            C271918d c271918d = new C271918d(67717);
            C272118f.A01(67417);
            C24750yX.A0G((FbUserSession) c0k4.getValue(), 0);
            if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341229383522970L)) {
                z = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341229384112799L);
            }
            if (!z) {
                c271918d.get();
                if (!C57602i2.A00()) {
                    c271918d.get();
                    if (C57602i2.A02()) {
                        this.A08 = (C42301tT) AbstractC29061Hl.A06((FbUserSession) c0k4.getValue(), 68111);
                    }
                }
            }
            if (bundle != null) {
                A1e(bundle.getBoolean("is_toolbar_visible", true));
            }
            C02M.A00(1108250760);
            C0DX.A08(-1143976029, iA02);
            return viewGroup2;
        } catch (Throwable th) {
            C02M.A00(88917311);
            C0DX.A08(-511556489, iA02);
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1141114892);
        super.onDestroyView();
        ((C31951Xi) C273418w.A0D(this.A0Y)).A05(this.A0o);
        ((C42351tY) C273418w.A0D(this.A0e)).A00(C18O.A0B(this), null);
        this.A0B = null;
        C0DX.A08(1828619612, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        C42251tM c42251tM = this.A0B;
        if (c42251tM == null) {
            throw AnonymousClass001.A0O();
        }
        boolean z2 = !z;
        c42251tM.A02.A16(z2);
        if (this.A06 == null) {
            C24750yX.A0O("fragmentPresenter");
            throw C0RU.createAndThrow();
        }
        C0X0 childFragmentManager = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
        C24750yX.A0C(childFragmentManager);
        EnumC34711eb enumC34711ebA1X = A1X();
        C24750yX.A0G(enumC34711ebA1X, 1);
        Fragment fragmentA0a = childFragmentManager.A0a(enumC34711ebA1X.name());
        if (fragmentA0a != null) {
            fragmentA0a.setUserVisibleHint(z2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        String str;
        int iA02 = C0DX.A02(873799893);
        super.onPause();
        if (this.A06 == null) {
            str = "fragmentPresenter";
        } else {
            C0X0 childFragmentManager = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
            C24750yX.A0C(childFragmentManager);
            C34851ep c34851ep = this.A07;
            if (c34851ep != null) {
                int i = this.A00;
                if (C0A8.A01(childFragmentManager)) {
                    Object obj = c34851ep.A00.get(i);
                    C0A7 c0a7 = new C0A7(childFragmentManager);
                    for (EnumC34711eb enumC34711eb : EnumC34711eb.values()) {
                        if (enumC34711eb != obj) {
                            C24750yX.A0G(enumC34711eb, 1);
                            Fragment fragmentA0a = childFragmentManager.A0a(enumC34711eb.name());
                            if (fragmentA0a != null) {
                                c0a7.A0L(fragmentA0a);
                            }
                        }
                    }
                    c0a7.A06();
                    childFragmentManager.A0s();
                }
                C40191pC c40191pC = (C40191pC) this.A0Q.A00.get();
                C0K4 c0k4 = this.A0i;
                c0k4.getValue();
                c40191pC.A03();
                C4EB c4eb = this.A0L;
                if (c4eb != null) {
                    c4eb.DGl();
                }
                this.A0L = null;
                C4EB c4eb2 = this.A0K;
                if (c4eb2 != null) {
                    c4eb2.DGl();
                }
                this.A0K = null;
                c0k4.getValue();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323887043793747L)) {
                    C4EB c4eb3 = this.A0J;
                    if (c4eb3 != null) {
                        c4eb3.DGl();
                    }
                    this.A0J = null;
                }
                C0DX.A08(457759231, iA02);
                return;
            }
            str = "tabConfiguration";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        C40281pO c40281pO;
        int iA02 = C0DX.A02(428849534);
        super.onResume();
        if (this.A06 == null) {
            C24750yX.A0O("fragmentPresenter");
            throw C0RU.createAndThrow();
        }
        C0X0 childFragmentManager = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
        C24750yX.A0C(childFragmentManager);
        EnumC34711eb enumC34711ebA1X = A1X();
        C24750yX.A0G(enumC34711ebA1X, 1);
        Fragment fragmentA0a = childFragmentManager.A0a(enumC34711ebA1X.name());
        if (fragmentA0a != null) {
            fragmentA0a.setUserVisibleHint(true);
        }
        C42351tY c42351tY = (C42351tY) this.A0e.A00.get();
        C0K4 c0k4 = this.A0i;
        c42351tY.A00((FbUserSession) c0k4.getValue(), this.A0l);
        ((C40191pC) this.A0Q.A00.get()).A04();
        C40391pZ c40391pZ = (C40391pZ) C272118f.A01(66962);
        if (c40391pZ.A01 && (c40281pO = c40391pZ.A00) != null) {
            c40391pZ.A01 = false;
            View view = c40281pO.A00;
            if (view != null) {
                view.setVisibility(0);
            }
        }
        C28301Dr c28301DrA00 = AbstractC35411fv.A00(requireContext(), new C61792r9(this, 29));
        this.A0L = c28301DrA00;
        c28301DrA00.Cm1();
        c0k4.getValue();
        Context contextRequireContext = requireContext();
        C61792r9 c61792r9 = new C61792r9(this, 30);
        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) C28231Dh.A01(contextRequireContext, 65619)));
        c1Dq.A05(new C62222rs(c61792r9, 11), "INBOX_MULTI_SELECT_THREAD_SELECTED");
        C28301Dr c28301DrA02 = c1Dq.A02();
        this.A0K = c28301DrA02;
        c28301DrA02.Cm1();
        Object value = c0k4.getValue();
        Context contextRequireContext2 = requireContext();
        C61792r9 c61792r92 = new C61792r9(this, 31);
        C24750yX.A0G(value, 0);
        C1Dq c1Dq2 = new C1Dq((C4DX) ((C49Y) C28231Dh.A01(contextRequireContext2, 65619)));
        c1Dq2.A05(new C63632uO(c61792r92, 4), "FOLDER_MULTI_SELECT_MODE_TOGGLED");
        C28301Dr c28301DrA022 = c1Dq2.A02();
        this.A0J = c28301DrA022;
        c28301DrA022.Cm1();
        C0DX.A08(689010188, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        C42251tM c42251tM = this.A0B;
        if (c42251tM == null) {
            throw AnonymousClass001.A0O();
        }
        bundle.putInt("current_tab_index", this.A00);
        this.A0f.A00.get();
        bundle.putBoolean("is_toolbar_visible", c42251tM.A02.getVisibility() == 0);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        C02M.A05("M4TabNavigationFragment.onViewCreated", -827045742);
        try {
            super.onViewCreated(view, bundle);
            Bundle bundle2 = this.mArguments;
            if (bundle2 != null && !bundle2.getBoolean("defer_init")) {
                A0C(null, this);
            }
            C42351tY c42351tY = (C42351tY) this.A0e.A00.get();
            C0K4 c0k4 = this.A0i;
            c42351tY.A00((FbUserSession) c0k4.getValue(), this.A0l);
            C273418w c273418wA02 = AbstractC29061Hl.A02((FbUserSession) c0k4.getValue(), 66035);
            AbstractC42681u7.A02(null, null, new C61722r1(c273418wA02, this, null, 2), LifecycleOwnerKt.getLifecycleScope(this), 3);
            C02M.A00(849009814);
        } catch (Throwable th) {
            C02M.A00(465711487);
            throw th;
        }
    }
}
