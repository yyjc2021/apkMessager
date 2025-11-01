package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.aistudiotab.plugins.tab.tabcontent.AiStudioTabContentImplementation;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.orca.R;
import com.facebook.systrace.Systrace;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1ea */
/* loaded from: classes2.dex */
public final class C34701ea {
    public final C34551e9 A00;
    public final List A01;
    public final FbUserSession A02;

    public C34701ea(FbUserSession fbUserSession, C34551e9 c34551e9) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A00 = c34551e9;
        this.A01 = AbstractC061004r.A0D(c34551e9.A02());
    }

    /* JADX WARN: Code restructure failed: missing block: B:296:0x026c, code lost:
    
        if (r9 == null) goto L317;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Bundle bundle, C0A7 c0a7, C0X0 c0x0, C34701ea c34701ea, InterfaceC76553fX interfaceC76553fX, EnumC34711eb enumC34711eb) {
        Fragment fragmentAJo;
        long j;
        Fragment fragmentA00;
        C24750yX.A0G(enumC34711eb, 1);
        String strName = enumC34711eb.name();
        Fragment fragmentA0a = c0x0.A0a(strName);
        if (fragmentA0a != null && !(fragmentA0a instanceof C45411z9)) {
            if (bundle != null) {
                Bundle bundle2 = fragmentA0a.mArguments;
                if (bundle2 != null) {
                    bundle2.putAll(bundle);
                } else {
                    fragmentA0a.setArguments(bundle);
                }
            }
            if (fragmentA0a.isHidden()) {
                c0a7.A0N(fragmentA0a);
                return;
            }
            return;
        }
        if (c34701ea.A01.contains(enumC34711eb.tabFinderKey)) {
            C34551e9 c34551e9 = c34701ea.A00;
            String str = enumC34711eb.tabFinderKey;
            C34541e8 c34541e8 = c34551e9.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34541e8.A0O;
            c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "createContent");
            try {
                try {
                    try {
                        if (str.equals("inbox") && C34541e8.A07(c34541e8)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.inbox.tab.core.tabcontent.InboxTabContentImplementation", "createContent");
                            fragmentAJo = new C34871er();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("montage") && C34541e8.A04(c34541e8)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.contactstab.tab.tabcontent.MontageTabContentImplementation", "createContent");
                            fragmentAJo = (FriendsTabFragment) C273318u.A05(c34541e8.A03.A00, 49318);
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putString(AbstractC93724aA.A00(208), EDT.A00(C0RG.A01));
                            fragmentAJo.setArguments(bundleA0G);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("business_tools") && C34541e8.A0A(c34541e8)) {
                            C18O.A16(c1ye, "createContent", atomicInteger);
                            fragmentAJo = new EVX();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("private_replies") && C34541e8.A09(c34541e8)) {
                            C18O.A17(c1ye, "createContent", atomicInteger);
                            fragmentAJo = new EW5();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("ai") && C34541e8.A03(c34541e8)) {
                            C18N.A1H(c1ye, "createContent", atomicInteger);
                            fragmentAJo = new C62082rd();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("more") && C34541e8.A08(c34541e8)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.moretab.core.tabcontent.MoreTabContentImplementation", "createContent");
                            FolderNameDrawerFolderKey folderNameDrawerFolderKey = AbstractC140106h3.A0U;
                            fragmentAJo = C3E0.A00();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("fb") && C34541e8.A05(c34541e8)) {
                            C18O.A1A(c1ye, "createContent", atomicInteger);
                            fragmentAJo = new C62082rd();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("ai_studio") && C34541e8.A02(c34541e8)) {
                            C18O.A14(c1ye, "createContent", atomicInteger);
                            AiStudioTabContentImplementation aiStudioTabContentImplementation = c34541e8.A01;
                            C34801ek c34801ek = (C34801ek) C273418w.A0D(aiStudioTabContentImplementation.A04);
                            FbUserSession fbUserSession = aiStudioTabContentImplementation.A02;
                            if (c34801ek.A02(fbUserSession)) {
                                if (((C34801ek) C272118f.A01(66034)).A01(fbUserSession) || C18O.A0l(C1CO.A03(), "", 72903161435193569L).equals("bloks") || C18O.A0l(C1CO.A03(), "", 72903161435193569L).equals("list_bloks")) {
                                    fragmentA00 = AbstractC26248CaJ.A00(C2ON.A0B, false, ((C34781ei) C272118f.A01(67762)).A1G(fbUserSession), true, false);
                                } else {
                                    fragmentA00 = C27774D3k.A00(C2ON.A0B, null, false);
                                }
                                fragmentAJo = fragmentA00;
                            } else {
                                C273418w.A0G(aiStudioTabContentImplementation.A03);
                                if (C34781ei.A0Y(fbUserSession)) {
                                    fragmentAJo = new B4l();
                                    fragmentAJo.setArguments(AbstractC071909t.A00(C18N.A17(AbstractC93724aA.A00(965), "AI_STUDIO_TAB")));
                                } else {
                                    fragmentAJo = null;
                                }
                                aiStudioTabContentImplementation.A00 = fragmentAJo;
                                if (fragmentAJo == null) {
                                    fragmentAJo = new Fragment();
                                }
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else if (str.equals("jewel") && C34541e8.A06(c34541e8)) {
                            C18O.A19(c1ye, "createContent", atomicInteger);
                            fragmentAJo = new C23378B5z();
                            Bundle bundleA0G2 = C18N.A0G();
                            bundleA0G2.putBoolean("show_title_bar", false);
                            fragmentAJo.setArguments(bundleA0G2);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } else {
                            if (!str.equals("people") || !C34541e8.A0B(c34541e8)) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C18O.A1B(c1ye, "createContent", atomicInteger);
                            fragmentAJo = new C23368B5o();
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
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
        } else {
            if (interfaceC76553fX == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            fragmentAJo = interfaceC76553fX.AJo();
            C24750yX.A0F(fragmentAJo);
        }
        if (bundle != null) {
            Bundle bundle3 = fragmentAJo.mArguments;
            if (bundle3 != null) {
                bundle3.putAll(bundle);
            } else {
                fragmentAJo.setArguments(bundle);
            }
        }
        c0a7.A0S(fragmentAJo, strName, R.id._name_removed__res_0x7f0b09ee);
        if (fragmentA0a instanceof C45411z9) {
            c0a7.A0L(fragmentA0a);
        }
    }

    public static final void A01(C0A7 c0a7, C0X0 c0x0, C34851ep c34851ep, EnumC34711eb enumC34711eb) {
        Fragment fragmentA0a;
        C272118f.A01(68049);
        if (C34831en.A00() && (fragmentA0a = c0x0.A0a("show_folder_in_menu_tab")) != null) {
            c0a7.A0L(fragmentA0a);
        }
        for (EnumC34711eb enumC34711eb2 : EnumC34711eb.values()) {
            if (enumC34711eb2 != enumC34711eb) {
                C24750yX.A0G(enumC34711eb2, 1);
                Fragment fragmentA0a2 = c0x0.A0a(enumC34711eb2.name());
                if (fragmentA0a2 != null) {
                    if (!c34851ep.A00.contains(enumC34711eb2)) {
                        c0a7.A0L(fragmentA0a2);
                    } else if (!fragmentA0a2.isHidden()) {
                        c0a7.A0K(fragmentA0a2);
                        fragmentA0a2.setUserVisibleHint(false);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A02(C0X0 c0x0, InterfaceC76553fX interfaceC76553fX, EnumC34711eb enumC34711eb) {
        boolean zBaz;
        long j;
        B4V b4v;
        C24750yX.A0G(enumC34711eb, 0);
        Fragment fragmentA0a = c0x0.A0a(enumC34711eb.name());
        if (fragmentA0a == 0 || (fragmentA0a instanceof C45411z9)) {
            return false;
        }
        if (!this.A01.contains(enumC34711eb.tabFinderKey)) {
            if (interfaceC76553fX != null) {
                return interfaceC76553fX.Bb0(fragmentA0a);
            }
            throw AnonymousClass001.A0O();
        }
        C34551e9 c34551e9 = this.A00;
        String str = enumC34711eb.tabFinderKey;
        C34541e8 c34541e8 = c34551e9.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c34541e8.A0O;
        c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "isScrolledToTop");
        try {
            try {
                try {
                    if (str.equals("inbox") && C34541e8.A07(c34541e8)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.inbox.tab.core.tabcontent.InboxTabContentImplementation", "isScrolledToTop");
                        zBaz = ((C34871er) fragmentA0a).Baz();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("montage") && C34541e8.A04(c34541e8)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.contactstab.tab.tabcontent.MontageTabContentImplementation", "isScrolledToTop");
                        zBaz = ((InterfaceC89534Fq) fragmentA0a).Baz();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("ai") && C34541e8.A03(c34541e8)) {
                        C18N.A1H(c1ye, "isScrolledToTop", atomicInteger);
                        zBaz = true;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("more") && C34541e8.A08(c34541e8)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.moretab.core.tabcontent.MoreTabContentImplementation", "isScrolledToTop");
                        C22560Anf c22560Anf = fragmentA0a instanceof C22560Anf ? (C22560Anf) fragmentA0a : null;
                        zBaz = false;
                        if (c22560Anf != null && c22560Anf.A05) {
                            zBaz = true;
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("fb") && C34541e8.A05(c34541e8)) {
                        C18O.A1A(c1ye, "isScrolledToTop", atomicInteger);
                        zBaz = true;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("ai_studio") && C34541e8.A02(c34541e8)) {
                        C18O.A14(c1ye, "isScrolledToTop", atomicInteger);
                        zBaz = true;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("jewel") && C34541e8.A06(c34541e8)) {
                        C18O.A19(c1ye, "isScrolledToTop", atomicInteger);
                        C23378B5z c23378B5z = fragmentA0a instanceof C23378B5z ? (C23378B5z) fragmentA0a : null;
                        zBaz = false;
                        if (c23378B5z != null) {
                            Fragment fragmentA0X = c23378B5z.getChildFragmentManager().A0X(R.id._name_removed__res_0x7f0b0c12);
                            if ((fragmentA0X instanceof B4V) && (b4v = (B4V) fragmentA0X) != null) {
                                C120855mo c120855mo = b4v.A02;
                                if (c120855mo == null) {
                                    C24750yX.A0O("jewelListController");
                                    throw C0RU.createAndThrow();
                                }
                                if (c120855mo.A00() == null || (!r1.canScrollVertically(-1))) {
                                    zBaz = true;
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
                        C18O.A1B(c1ye, "isScrolledToTop", atomicInteger);
                        zBaz = true;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return zBaz;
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
}
