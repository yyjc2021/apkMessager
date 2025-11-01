package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4S extends C62082rd {
    public static boolean A0C = false;
    public static final String __redex_internal_original_name = "MemoryViewerTemplatesViewPagerFragment";
    public ViewPager A00;
    public FbUserSession A01;
    public LithoView A02;
    public LithoView A03;
    public MemoryViewModel A04;
    public C26153CUi A05;
    public InterfaceC875145m A06;
    public CG6 A07;
    public final C0K4 A0B;
    public final C27142CpZ A0A = (C27142CpZ) AbstractC272018e.A05(82882);
    public final C273418w A09 = C273318u.A00(69108);
    public final C273418w A08 = AbstractC22354AkF.A0V(this);

    public B4S() {
        C08O c08oA1G = AbstractC93734aB.A1G(C23144Axv.class);
        this.A0B = AbstractC22352AkD.A0C(new C29680DwZ(this, 35), new C29680DwZ(this, 36), C29691Dwk.A01(this, null, 23), c08oA1G);
    }

    public static final void A01(Context context, EnumC198219Yb enumC198219Yb, B4S b4s, List list) {
        MemoryViewModel memoryViewModel = b4s.A04;
        if (memoryViewModel != null) {
            C0X0 c0x0A0C = AbstractC22355AkG.A0C(b4s);
            C24750yX.A0G(list, 2);
            CG6 cg6 = new CG6(c0x0A0C);
            cg6.A00 = memoryViewModel;
            cg6.A01 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            b4s.A07 = cg6;
            ViewPager viewPager = b4s.A00;
            if (viewPager != null) {
                viewPager.A0T(cg6);
            }
            ViewPager viewPager2 = b4s.A00;
            if (viewPager2 != null) {
                viewPager2.A0N(list.size());
            }
            ViewPager viewPager3 = b4s.A00;
            if (viewPager3 != null) {
                viewPager3.A0M(list.indexOf(enumC198219Yb));
            }
            ViewPager viewPager4 = b4s.A00;
            if (viewPager4 != null) {
                viewPager4.A0U(new DH2(context, b4s, list));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(Context context, EnumC198219Yb enumC198219Yb, B4S b4s, List list) {
        boolean z;
        long j;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29965E3g.A00(b4s, 6));
        MemoryViewModel memoryViewModel = b4s.A04;
        if (memoryViewModel != null) {
            LithoView lithoView = b4s.A02;
            FbUserSession fbUserSession = b4s.A01;
            if (fbUserSession != null) {
                C23144Axv c23144AxvA0d = AbstractC22353AkE.A0d(b4s.A0B);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b4s.A08);
                FbUserSession fbUserSession2 = b4s.A01;
                if (fbUserSession2 != null) {
                    C9OM c9om = new C9OM(fbUserSession, c49332FjA0b, memoryViewModel, enumC198219Yb, c23144AxvA0d, migColorSchemeA0o, 0.0f, 0.0f, AbstractC22355AkG.A06(fbUserSession2));
                    if (lithoView != null) {
                        AbstractC22364AkP.A11(ComponentTree.A01(c9om, AbstractC22352AkD.A0L(context)), lithoView, AnonymousClass051.A00(AnonymousClass050.defaultInstance));
                        lithoView.A11(c9om);
                    }
                    String str = "fbUserSession";
                    if (A0C) {
                        C27142CpZ c27142CpZ = b4s.A0A;
                        FbUserSession fbUserSession3 = b4s.A01;
                        if (fbUserSession3 != null) {
                            C0M4 c0m4 = c27142CpZ.A00.A00;
                            D8K d8k = (D8K) c0m4.get();
                            String str2 = ((FbUserSessionImpl) fbUserSession3).A00;
                            C28061Ce c28061Ce = D8K.A06;
                            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(d8k.A00);
                            C28081Cg c28081Cg = C28061Ce.A01;
                            C28061Ce c28061Ce2 = D8K.A06;
                            if (fbSharedPreferencesA0B.Atr(c28081Cg.A03(c28061Ce2, str2), 0) < C18N.A08(C1CO.A08(), 36604000517561378L)) {
                                z = true;
                                FbUserSession fbUserSession4 = b4s.A01;
                                if (fbUserSession4 != null) {
                                    D8K d8k2 = (D8K) c0m4.get();
                                    String str3 = ((FbUserSessionImpl) fbUserSession4).A00;
                                    C18O.A1H(C273418w.A0B(d8k2.A00).edit(), c28081Cg.A03(c28061Ce2, str3), C273418w.A0B(d8k2.A00).Atr(c28081Cg.A03(c28061Ce2, str3), 0));
                                    A0C = true;
                                }
                            } else {
                                z = false;
                            }
                            LithoView lithoView2 = b4s.A03;
                            Context contextRequireContext = b4s.requireContext();
                            FbUserSession fbUserSession5 = b4s.A01;
                            if (fbUserSession5 != null) {
                                int size = list.size();
                                int iIndexOf = list.indexOf(enumC198219Yb);
                                C26153CUi c26153CUi = b4s.A05;
                                if (c26153CUi != null) {
                                    MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(b4s.A08);
                                    C24750yX.A0G(enumC198219Yb, 4);
                                    C24750yX.A0G(migColorSchemeA0o2, 6);
                                    C24682Bjj c24682Bjj = new C24682Bjj();
                                    c24682Bjj.A02 = fbUserSession5;
                                    c24682Bjj.A01 = size;
                                    c24682Bjj.A00 = iIndexOf;
                                    c24682Bjj.A03 = enumC198219Yb;
                                    c24682Bjj.A04 = c26153CUi;
                                    c24682Bjj.A05 = migColorSchemeA0o2;
                                    c24682Bjj.A06 = z;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    if (lithoView2 != null) {
                                        AbstractC22364AkP.A11(ComponentTree.A01(c24682Bjj, AbstractC22352AkD.A0L(contextRequireContext)), lithoView2, AnonymousClass051.A00(AnonymousClass050.defaultInstance));
                                        lithoView2.A11(c24682Bjj);
                                    }
                                    MemoryViewModel memoryViewModel2 = b4s.A04;
                                    if (memoryViewModel2 != null) {
                                        C120065lK c120065lKA0i = AbstractC22358AkJ.A0i(b4s.A09);
                                        int iOrdinal = enumC198219Yb.ordinal();
                                        if (iOrdinal == 0) {
                                            j = 15;
                                        } else if (iOrdinal == 2) {
                                            j = 16;
                                        } else {
                                            if (iOrdinal != 1) {
                                                throw C18N.A16();
                                            }
                                            j = 14;
                                        }
                                        C120065lK.A02(c120065lKA0i, memoryViewModel2, Long.valueOf(j), 95L, false);
                                        return;
                                    }
                                    return;
                                }
                                str = "listener";
                            }
                        }
                        C24750yX.A0O(str);
                    }
                }
            }
            C24750yX.A0O("fbUserSession");
        } else {
            String str4 = "fbUserSession";
            if (A0C) {
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-626958415);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0401, viewGroup, false);
        this.A00 = (ViewPager) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0dc9);
        this.A02 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b0dc8);
        this.A03 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b0dca);
        C0DX.A08(-644656632, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-709586629);
        super.onDestroyView();
        this.A00 = null;
        this.A02 = null;
        this.A03 = null;
        C0DX.A08(-1600804332, iA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws NumberFormatException {
        Parcelable.Creator creator;
        EnumC198219Yb enumC198219Yb;
        String str;
        List list;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A06 = AbstractC44921yC.A00(view);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            Object objA0r = AbstractC22355AkG.A0r(MemoryViewModel.class);
            if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                throw AbstractC22361AkM.A0i(MemoryViewModel.class);
            }
            MemoryViewModel memoryViewModel = (MemoryViewModel) AbstractC22358AkJ.A0I(bundle2, creator, MemoryViewModel.class, "arg_memory_view_model");
            if (memoryViewModel != null) {
                this.A04 = memoryViewModel;
                InterfaceC875145m interfaceC875145m = this.A06;
                if (interfaceC875145m != null) {
                    C0K4 c0k4 = this.A0B;
                    C23144Axv c23144AxvA0d = AbstractC22353AkE.A0d(c0k4);
                    C24750yX.A0G(c23144AxvA0d, 2);
                    C26153CUi c26153CUi = new C26153CUi();
                    c26153CUi.A00 = interfaceC875145m;
                    c26153CUi.A04 = c23144AxvA0d;
                    c26153CUi.A03 = memoryViewModel;
                    c26153CUi.A01 = C273318u.A00(69108);
                    c26153CUi.A02 = C273318u.A00(82883);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A05 = c26153CUi;
                    BTS bts = (BTS) AbstractC22353AkE.A0d(c0k4).A02.getValue();
                    if (bts == null || (enumC198219Yb = (EnumC198219Yb) bts.A01) == null) {
                        enumC198219Yb = EnumC198219Yb.A04;
                    }
                    EnumC198219Yb enumC198219Yb2 = EnumC198219Yb.A04;
                    EnumC198219Yb enumC198219Yb3 = EnumC198219Yb.A02;
                    ImmutableList immutableListM413of = ImmutableList.m413of((Object) enumC198219Yb2, (Object) enumC198219Yb3, (Object) EnumC198219Yb.A03);
                    C24750yX.A0C(immutableListM413of);
                    Object value = AbstractC22353AkE.A0d(c0k4).A01.getValue();
                    Boolean boolA0K = AnonymousClass001.A0K();
                    if (C24750yX.areEqual(value, boolA0K)) {
                        BTS bts2 = (BTS) AbstractC22353AkE.A0d(c0k4).A02.getValue();
                        if (bts2 == null || (list = (List) bts2.A00) == null || list.isEmpty()) {
                            ?? A0t = AnonymousClass001.A0t();
                            Iterator it = immutableListM413of.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                if (next != enumC198219Yb3) {
                                    A0t.add(next);
                                }
                            }
                            immutableListM413of = A0t;
                        }
                        A01(AbstractC93734aB.A0B(view), enumC198219Yb, this, immutableListM413of);
                        A02(requireContext(), enumC198219Yb, this, immutableListM413of);
                        return;
                    }
                    C29979E3u c29979E3uA00 = C29979E3u.A00(immutableListM413of, enumC198219Yb, this, view, 37);
                    MemoryViewModel memoryViewModel2 = this.A04;
                    if (memoryViewModel2 != null) {
                        Long lValueOf = Long.valueOf(memoryViewModel2.A05);
                        String str2 = memoryViewModel2.A0E;
                        if (lValueOf != null && str2 != null) {
                            DGL.A00(this, ((C27363CtS) AbstractC272018e.A05(82671)).A02, C22383Akj.A0B(c29979E3uA00, this, 46), 88);
                            if (this.A01 != null) {
                                Long.parseLong(str2);
                                return;
                            }
                            str = "fbUserSession";
                        }
                    }
                    c29979E3uA00.invoke(boolA0K);
                    return;
                }
                str = "contentViewManager";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        }
        throw AnonymousClass001.A0O();
    }
}
