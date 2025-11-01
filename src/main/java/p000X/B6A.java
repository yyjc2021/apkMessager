package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.TriState;
import com.facebook.litho.LithoView;
import com.facebook.messaging.data.viewdata.threadsettings.groupmembers.model.GroupMembersThreadSummary;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B6A extends C62082rd implements InterfaceC36323HNy, CallerContextable {
    public static final ImmutableList A0Z;
    public static final String __redex_internal_original_name = "ThreadSettingsGroupMembersFragment";
    public int A00;
    public AbstractC10740Re A01;
    public FbUserSession A02;
    public C4EB A03;
    public LithoView A04;
    public C30460EOi A05;
    public CZR A06;
    public C27231Cr4 A07;
    public ThreadSummary A08;
    public C2BO A09;
    public InterfaceC30151EAl A0A;
    public InterfaceC50463OTx A0B;
    public C34224GDh A0C;
    public Capabilities A0D;
    public List A0E;
    public boolean A0F;
    public boolean A0G;
    public C0M4 A0I;
    public C26417Cd8 A0J;
    public final C4GZ A0Y = new DSS(this, 3);
    public final InterfaceC162637j3 A0W = new GvD(this, 1);
    public final C273418w A0L = C27791Ba.A01(this, 49309);
    public final C273418w A0Q = C273318u.A00(99868);
    public final C273418w A0R = C273318u.A02(this, 65790);
    public final C273418w A0S = C273318u.A02(this, 67068);
    public final C273418w A0V = C273318u.A00(68278);
    public final C273418w A0K = C273318u.A00(147474);
    public final C273418w A0U = C273318u.A00(99849);
    public final C273418w A0T = C273318u.A00(99186);
    public final C273418w A0P = C273318u.A00(83091);
    public final C273418w A0M = AbstractC22354AkF.A0C();
    public final C273418w A0O = C273518x.A00(99863);
    public final AbstractC89334Eq A0X = new C22862Asu(this, 5);
    public final C273418w A0N = C273318u.A00(99864);
    public TriState A0H = TriState.UNSET;

    static {
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) CLX.A03, (Object) CLX.A02);
        C24750yX.A0C(immutableListM412of);
        A0Z = immutableListM412of;
    }

    public static final ArrayList A01(B6A b6a, ArrayList arrayList) {
        if (b6a.A00 == 0) {
            return arrayList;
        }
        CZR czr = b6a.A06;
        if (czr == null) {
            C24750yX.A0O("groupMembersViewData");
            throw C0RU.createAndThrow();
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA0z = C18N.A0z(arrayList);
        while (itA0z.hasNext()) {
            C28565Dct c28565Dct = (C28565Dct) C18N.A0o(itA0z);
            C273418w.A0G(czr.A08);
            if (c28565Dct.A02 != C2MG.A04) {
                arrayListA0t.add(c28565Dct);
            }
        }
        return arrayListA0t;
    }

    public static final void A02(B6A b6a) {
        String str;
        if (b6a.A0J == null) {
            C273418w.A0G(b6a.A0P);
            if (b6a.A02 == null) {
                str = "fbUserSession";
            } else {
                C26417Cd8 c26417Cd8 = (C26417Cd8) AbstractC272018e.A05(83092);
                b6a.A0J = c26417Cd8;
                if (c26417Cd8 != null) {
                    return;
                } else {
                    str = "_searchMembersManager";
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public static final void A03(B6A b6a) {
        InterfaceC30151EAl interfaceC30151EAl;
        Context context = b6a.getContext();
        if (context == null || (interfaceC30151EAl = b6a.A0A) == null) {
            return;
        }
        interfaceC30151EAl.CrA(context.getResources().getString(2132023370));
        InterfaceC50463OTx c28220DQs = b6a.A0B;
        if (c28220DQs == null) {
            c28220DQs = new C28220DQs(b6a, 0);
            b6a.A0B = c28220DQs;
        }
        interfaceC30151EAl.CrP(c28220DQs);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(B6A b6a) {
        boolean z;
        CZR czr;
        C1GB c24981BoY;
        ImmutableMap immutableMap;
        LithoView lithoView = b6a.A04;
        if (lithoView != null) {
            boolean zA1N = AnonymousClass001.A1N(b6a.A00);
            MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(b6a);
            CZR czr2 = b6a.A06;
            if (czr2 != null) {
                GroupMembersThreadSummary groupMembersThreadSummaryA00 = czr2.A00();
                CZR czr3 = b6a.A06;
                if (czr3 != null) {
                    CSR csr = (CSR) czr3.A01.getValue();
                    Map mapA0w = (csr == null || (immutableMap = csr.A01) == null) ? AnonymousClass001.A0w() : C05A.A0A(immutableMap);
                    if (groupMembersThreadSummaryA00 == null) {
                        EnumC45781zm enumC45781zm = EnumC45781zm.A0J;
                        C29Y c29y = C29X.A02;
                        c24981BoY = new C24981BoY(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(migColorSchemeA0V)), enumC45781zm, migColorSchemeA0V, EnumC49622Gn.CENTER, null);
                    } else {
                        CZR czr4 = b6a.A06;
                        if (czr4 != null) {
                            FbUserSession fbUserSession = b6a.A02;
                            String str = "fbUserSession";
                            if (fbUserSession != null) {
                                ArrayList arrayListA01 = A01(b6a, czr4.A03(fbUserSession, groupMembersThreadSummaryA00, mapA0w));
                                AbstractC165607oQ.A0I(b6a.A0P).get();
                                FbUserSession fbUserSession2 = b6a.A02;
                                if (fbUserSession2 != null) {
                                    C134936Up c134936Up = ((C134896Ul) C273418w.A0D(b6a.A0S)).A0L;
                                    CZR czr5 = b6a.A06;
                                    if (czr5 == null) {
                                        str = "groupMembersViewData";
                                    } else {
                                        FbUserSession fbUserSession3 = b6a.A02;
                                        if (fbUserSession3 != null) {
                                            Map map = mapA0w;
                                            ArrayList arrayListA04 = czr5.A04(fbUserSession3, groupMembersThreadSummaryA00, map, true, zA1N);
                                            CZR czr6 = b6a.A06;
                                            if (czr6 != null) {
                                                FbUserSession fbUserSession4 = b6a.A02;
                                                if (fbUserSession4 != null) {
                                                    ArrayList arrayListA042 = czr6.A04(fbUserSession4, groupMembersThreadSummaryA00, map, false, zA1N);
                                                    CZR czr7 = b6a.A06;
                                                    if (czr7 != null) {
                                                        FbUserSession fbUserSession5 = b6a.A02;
                                                        if (fbUserSession5 != null) {
                                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                            C4GG c4ggA0e = C18N.A0e(groupMembersThreadSummaryA00.A00.A1B);
                                                            while (c4ggA0e.hasNext()) {
                                                                ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(c4ggA0e);
                                                                C24750yX.A0F(threadParticipantA0j);
                                                                UserKey userKeyA00 = C2NN.A00(threadParticipantA0j);
                                                                C113355Tl c113355Tl = (C113355Tl) C273418w.A0D(czr7.A08);
                                                                ThreadSummary threadSummary = groupMembersThreadSummaryA00.A00;
                                                                C2MG c2mgA02 = c113355Tl.A02(threadSummary, userKeyA00);
                                                                C28565Dct c28565DctA01 = ((C3LJ) C273418w.A0D(czr7.A07)).A01(fbUserSession5, c2mgA02, threadParticipantA0j, threadSummary, mapA0w);
                                                                if (zA1N) {
                                                                    C273418w.A0G(czr7.A08);
                                                                    if (c2mgA02 == C2MG.A04) {
                                                                    }
                                                                }
                                                                if (c28565DctA01 != null) {
                                                                    C24750yX.A0G(threadParticipantA0j, 0);
                                                                    if (threadParticipantA0j.A03() == C0RG.A0C) {
                                                                        arrayListA0t.add(c28565DctA01);
                                                                    }
                                                                }
                                                            }
                                                            int i = b6a.A00;
                                                            C0X0 parentFragmentManager = b6a.getParentFragmentManager();
                                                            ThreadSummary threadSummary2 = b6a.A08;
                                                            EnumC28011By enumC28011By = groupMembersThreadSummaryA00.A00.A0c;
                                                            if (b6a.A0F) {
                                                                z = false;
                                                                DQ2 dq2 = new DQ2(b6a, 1);
                                                                C28132DNh c28132DNh = new C28132DNh(b6a, 0);
                                                                C28128DNd c28128DNd = new C28128DNd(b6a);
                                                                AbstractC89334Eq abstractC89334Eq = b6a.A0X;
                                                                List list = zA1N ? b6a.A0E : null;
                                                                czr = b6a.A06;
                                                                if (czr != null) {
                                                                    boolean zA1N2 = czr.A01().A1N();
                                                                    List listA1H = AbstractC16250gj.A1H(2132023273, 2132023378);
                                                                    AbstractC93764aE.A0k(2, c28132DNh, migColorSchemeA0V, c28128DNd);
                                                                    C24750yX.A0G(arrayListA01, 6);
                                                                    C24860Bmb c24860Bmb = new C24860Bmb();
                                                                    c24860Bmb.A03 = fbUserSession2;
                                                                    c24860Bmb.A06 = c28132DNh;
                                                                    c24860Bmb.A0D = migColorSchemeA0V;
                                                                    c24860Bmb.A05 = c28128DNd;
                                                                    c24860Bmb.A0C = c134936Up;
                                                                    c24860Bmb.A0K = arrayListA01;
                                                                    c24860Bmb.A0L = arrayListA04;
                                                                    c24860Bmb.A0J = arrayListA042;
                                                                    c24860Bmb.A0I = arrayListA0t;
                                                                    c24860Bmb.A00 = i;
                                                                    c24860Bmb.A0B = dq2;
                                                                    c24860Bmb.A01 = parentFragmentManager;
                                                                    c24860Bmb.A0A = threadSummary2;
                                                                    c24860Bmb.A0Q = false;
                                                                    c24860Bmb.A02 = abstractC89334Eq;
                                                                    c24860Bmb.A09 = enumC28011By;
                                                                    c24860Bmb.A04 = null;
                                                                    c24860Bmb.A0G = null;
                                                                    c24860Bmb.A0P = false;
                                                                    c24860Bmb.A0S = false;
                                                                    c24860Bmb.A0O = z;
                                                                    c24860Bmb.A0F = null;
                                                                    c24860Bmb.A0E = null;
                                                                    c24860Bmb.A08 = null;
                                                                    c24860Bmb.A07 = null;
                                                                    c24860Bmb.A0N = null;
                                                                    c24860Bmb.A0H = list;
                                                                    c24860Bmb.A0R = zA1N2;
                                                                    c24860Bmb.A0M = listA1H;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    c24981BoY = c24860Bmb;
                                                                }
                                                                C24750yX.A0O("groupMembersViewData");
                                                            } else {
                                                                CZR czr8 = b6a.A06;
                                                                if (czr8 != null) {
                                                                    czr8.A02();
                                                                    if (!AbstractC93744aC.A1S(b6a)) {
                                                                        A02(b6a);
                                                                        if (b6a.A02 != null) {
                                                                            CZR czr9 = b6a.A06;
                                                                            if (czr9 != null) {
                                                                                z = true;
                                                                                if (!ThreadKey.A0a(czr9.A02().A0i)) {
                                                                                }
                                                                                DQ2 dq22 = new DQ2(b6a, 1);
                                                                                C28132DNh c28132DNh2 = new C28132DNh(b6a, 0);
                                                                                C28128DNd c28128DNd2 = new C28128DNd(b6a);
                                                                                AbstractC89334Eq abstractC89334Eq2 = b6a.A0X;
                                                                                if (zA1N) {
                                                                                }
                                                                                czr = b6a.A06;
                                                                                if (czr != null) {
                                                                                }
                                                                            }
                                                                            str = "groupMembersViewData";
                                                                        }
                                                                    }
                                                                }
                                                                C24750yX.A0O("groupMembersViewData");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            C24750yX.A0O(str);
                        }
                    }
                    lithoView.A11(c24981BoY);
                    return;
                }
                C24750yX.A0O("groupMembersViewData");
            }
            throw C0RU.createAndThrow();
        }
    }

    public static final void A05(B6A b6a, User user) {
        ThreadSummary threadSummary = b6a.A08;
        View view = b6a.mView;
        if (view == null || threadSummary == null) {
            return;
        }
        b6a.getParentFragmentManager();
        C27795D4p c27795D4p = C27795D4p.A00;
        Context contextRequireContext = b6a.requireContext();
        FbUserSession fbUserSession = b6a.A02;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c27795D4p.A01(contextRequireContext, view, b6a.getParentFragmentManager(), fbUserSession, threadSummary, user);
    }

    public static final void A06(B6A b6a, String str) {
        String str2;
        FbUserSession fbUserSession = b6a.A02;
        if (fbUserSession == null) {
            str2 = "fbUserSession";
        } else {
            GA5 ga5 = (GA5) C1C7.A05(fbUserSession, 99860);
            CZR czr = b6a.A06;
            if (czr != null) {
                ga5.A01(FO4.MEMBER_LIST, czr.A01(), str);
                return;
            }
            str2 = "groupMembersViewData";
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    public static final boolean A07(B6A b6a) {
        TriState triStateValueOf = b6a.A0H;
        if (!triStateValueOf.isSet()) {
            C272118f.A01(66953);
            if (b6a.A02 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            triStateValueOf = TriState.valueOf(C18N.A1V(C1DO.A0A, C1CO.A08(), 36315262748599911L));
            b6a.A0H = triStateValueOf;
        }
        return triStateValueOf.asBoolean();
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1K(Bundle bundle) {
        C30460EOi c30460EOi;
        super.A1K(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0X0 c0x0BH4 = activity.BH4();
            if (c0x0BH4 != null) {
                A02(this);
                String strA00 = ECE.A00(200);
                c0x0BH4.A1M(new DG6(this, 10), getViewLifecycleOwner(), strA00);
            }
            synchronized (this) {
                c30460EOi = this.A05;
                if (c30460EOi == null) {
                    Context contextRequireContext = requireContext();
                    DGO dgo = new DGO();
                    dgo.A00 = contextRequireContext;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c30460EOi = (C30460EOi) new ViewModelProvider(activity, dgo).get(C30460EOi.class);
                    this.A05 = c30460EOi;
                }
                if (c30460EOi == null) {
                    C24750yX.A0O("_realtimeMemberSearchViewModel");
                    throw C0RU.createAndThrow();
                }
            }
            DGJ.A01(getViewLifecycleOwner(), c30460EOi.A02, this, 19);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0110  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        ThreadKey threadKey;
        ((C40461pg) C272118f.A01(65982)).A01(this, this.A0Y);
        this.A02 = AbstractC22361AkM.A0C(this, this.A0M);
        Context contextA02 = AbstractC22354AkF.A02(this, 99977);
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession != null) {
            this.A0C = new C34224GDh(fbUserSession, contextA02);
            if (bundle != null) {
                this.A00 = bundle.getInt("selected_tab_index_arg");
                Parcelable.Creator creator = ThreadKey.CREATOR;
                C24750yX.A0D(creator);
                Parcelable parcelable = (Parcelable) AbstractC08260Ek.A01(creator, bundle.getParcelable("thread_key"), ThreadKey.class);
                if (parcelable == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                threadKey = (ThreadKey) parcelable;
                this.A0F = bundle.getBoolean("is_search_in_progress");
            } else {
                this.A00 = 0;
                Bundle bundleRequireArguments = requireArguments();
                Parcelable.Creator creator2 = ThreadKey.CREATOR;
                C24750yX.A0D(creator2);
                Parcelable parcelable2 = (Parcelable) AbstractC08260Ek.A01(creator2, bundleRequireArguments.getParcelable("thread_key"), ThreadKey.class);
                if (parcelable2 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                threadKey = (ThreadKey) parcelable2;
            }
            Context contextA022 = AbstractC22354AkF.A02(this, 83008);
            FbUserSession fbUserSession2 = this.A02;
            if (fbUserSession2 != null) {
                CZR czrA00 = D0M.A00(contextA022, fbUserSession2, threadKey);
                this.A06 = czrA00;
                DGL.A00(this, czrA00.A01, new C22370AkW(this, 10), 84);
                CZR czr = this.A06;
                if (czr != null) {
                    czr.A02.observe(this, new DGJ(this, 20));
                    CZR czr2 = this.A06;
                    if (czr2 != null) {
                        FbUserSession fbUserSession3 = this.A02;
                        if (fbUserSession3 != null) {
                            AbstractC272018e.A05(67379);
                            Context context = czr2.A00;
                            new C37741k8(fbUserSession3, context).A00(this);
                            new C37741k8(fbUserSession3, context).A01(this, czr2.A01());
                            this.A0I = C273518x.A00(67834);
                            AbstractC272018e.A05(99848);
                            FbUserSession fbUserSession4 = this.A02;
                            if (fbUserSession4 != null) {
                                this.A09 = new C2BO(fbUserSession4, AbstractC93734aB.A1C(requireContext()));
                                if (A1W()) {
                                    this.A01 = C18O.A0M().A08(new C27937DFk(this, 2), this, new C069708t());
                                    return;
                                }
                                return;
                            }
                        }
                        C24750yX.A0O("fbUserSession");
                    }
                }
                C24750yX.A0O("groupMembersViewData");
            } else {
                C24750yX.A0O("fbUserSession");
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A0A = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(598686433);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A04 = lithoViewA0Q;
        lithoViewA0Q.setId(R.id._name_removed__res_0x7f0b0998);
        A04(this);
        LithoView lithoView = this.A04;
        C0DX.A08(-1051534212, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1575293931);
        CZR czr = this.A06;
        if (czr == null) {
            C24750yX.A0O("groupMembersViewData");
            throw C0RU.createAndThrow();
        }
        ((C23K) AbstractC29061Hl.A04(czr.A00, czr.A06, 66145)).A01(czr.A0E);
        super.onDestroy();
        C0DX.A08(-655197402, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        String str;
        int iA02 = C0DX.A02(552185018);
        this.A04 = null;
        C4EB c4eb = this.A03;
        if (c4eb != null) {
            c4eb.DGl();
            if (A07(this)) {
                C34224GDh c34224GDh = this.A0C;
                if (c34224GDh == null) {
                    str = "groupThreadPresenceSnippetHandler";
                } else {
                    c34224GDh.A00(null);
                }
            }
            super.onDestroyView();
            C0DX.A08(1645046078, iA02);
            return;
        }
        str = "selfRegistrableReceiver";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x002d  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPause() {
        C0M4 c0m4;
        String str;
        int iA02 = C0DX.A02(1152279404);
        if (A07(this)) {
            C34224GDh c34224GDh = this.A0C;
            if (c34224GDh != null) {
                c34224GDh.A01(null);
                C34224GDh c34224GDh2 = this.A0C;
                if (c34224GDh2 != null) {
                    c34224GDh2.A02(false);
                    c0m4 = this.A0I;
                    if (c0m4 != null) {
                    }
                    C24750yX.A0O(str);
                }
            }
            C24750yX.A0O("groupThreadPresenceSnippetHandler");
        } else {
            c0m4 = this.A0I;
            if (c0m4 != null) {
                str = "communityUserFlowLogger";
            } else {
                C1289365o c1289365o = (C1289365o) c0m4.get();
                if (this.A02 != null) {
                    c1289365o.A00();
                    super.onPause();
                    C0DX.A08(1756006609, iA02);
                    return;
                }
                str = "fbUserSession";
            }
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0031  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResume() {
        C0M4 c0m4;
        String str;
        int iA02 = C0DX.A02(1035163172);
        super.onResume();
        if (A07(this)) {
            C34224GDh c34224GDh = this.A0C;
            if (c34224GDh != null) {
                c34224GDh.A01(this.A0W);
                C34224GDh c34224GDh2 = this.A0C;
                if (c34224GDh2 != null) {
                    c34224GDh2.A02(true);
                    c0m4 = this.A0I;
                    if (c0m4 != null) {
                    }
                    C24750yX.A0O(str);
                }
            }
            C24750yX.A0O("groupThreadPresenceSnippetHandler");
        } else {
            c0m4 = this.A0I;
            if (c0m4 != null) {
                str = "communityUserFlowLogger";
            } else {
                C1289365o c1289365o = (C1289365o) c0m4.get();
                if (this.A02 != null) {
                    c1289365o.A01("M4GroupMembersFragment");
                    C0DX.A08(-469842136, iA02);
                    return;
                }
                str = "fbUserSession";
            }
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        CZR czr = this.A06;
        if (czr == null) {
            C24750yX.A0O("groupMembersViewData");
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("thread_key", AbstractC08260Ek.A00(czr.A01()));
        bundle.putInt("selected_tab_index_arg", this.A00);
        bundle.putBoolean("is_search_in_progress", this.A0F);
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1418371841);
        super.onStart();
        A03(this);
        C0DX.A08(782720816, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C4EB c4ebA02 = this.A03;
        if (c4ebA02 == null) {
            C1Dq c1DqA00 = C1Dq.A00(AbstractC22356AkH.A0l(this, 65619));
            c1DqA00.A05(new C28352DVv(this, 2), C18M.A00(9));
            c4ebA02 = c1DqA00.A02();
            this.A03 = c4ebA02;
        }
        c4ebA02.Cm1();
    }
}
