package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.1di, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C34291di extends C62082rd {
    public static final String __redex_internal_original_name = "SearchInAllContactsFragment";
    public int A00;
    public GestureDetector A01;
    public FbUserSession A02;
    public LithoView A03;
    public LithoView A04;
    public LithoView A05;
    public Fh4 A06;
    public C3GS A07;
    public String A09;
    public Context A0A;
    public View A0B;
    public final AbstractC89334Eq A0C;
    public final C35383Gr4 A0I;
    public final InterfaceC75733dX A0L;
    public String A08 = "";
    public final C273418w A0D = C273318u.A02(this, 66203);
    public final C273418w A0H = C273518x.A00(16710);
    public final C273418w A0F = C273318u.A00(148207);
    public final C273418w A0E = C273318u.A00(148206);
    public final C273418w A0G = C273518x.A00(66918);
    public final C3GU A0J = new C3GU(this);
    public final InterfaceC30140EAa A0K = new InterfaceC30140EAa() { // from class: X.3S9
        @Override // p000X.InterfaceC30140EAa
        public void C6T(View view, boolean z) {
            if (z) {
                AbstractC1072652a.A02(view);
            } else {
                AbstractC1072652a.A01(view);
            }
        }

        @Override // p000X.InterfaceC30140EAa
        public void CNb(CharSequence charSequence) {
        }

        @Override // p000X.InterfaceC30140EAa
        public void CSP(CharSequence charSequence) {
            String str;
            C24750yX.A0G(charSequence, 0);
            String string = charSequence.toString();
            int length = string.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                int i2 = length;
                if (!z) {
                    i2 = i;
                }
                boolean z2 = C24750yX.A00(string.charAt(i2), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            String string2 = string.subSequence(i, length + 1).toString();
            C34291di c34291di = this.A00;
            if (C24750yX.areEqual(string2, c34291di.A08)) {
                return;
            }
            c34291di.A08 = string2;
            C3GS c3gs = c34291di.A07;
            if (c3gs == null) {
                str = "listCreator";
            } else {
                c3gs.A00.A0E(string2);
                if (c34291di.getContext() == null) {
                    return;
                }
                FbUserSession fbUserSession = c34291di.A02;
                if (fbUserSession != null) {
                    C8X8 c8x8 = (C8X8) C1C7.A05(fbUserSession, 83057);
                    String str2 = c34291di.A08;
                    C24750yX.A0G(str2, 0);
                    c8x8.A01 = str2;
                    return;
                }
                str = "fbUserSession";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }

        @Override // p000X.InterfaceC30140EAa
        public void onBackPressed() {
            this.A00.A1X();
        }
    };

    public C34291di() {
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C3GT c3gt = new C3GT(this);
        C35383Gr4 c35383Gr4 = new C35383Gr4();
        c35383Gr4.A00 = fbUserSession;
        c35383Gr4.A01 = c3gt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0I = c35383Gr4;
        this.A0C = new AbstractC89334Eq() { // from class: X.2yq
            @Override // p000X.AbstractC89334Eq
            public void A06(RecyclerView recyclerView, int i) {
                C24750yX.A0G(recyclerView, 0);
                if (i != 0) {
                    AbstractC1072652a.A01(recyclerView);
                }
            }
        };
        this.A0L = new InterfaceC75733dX() { // from class: X.3R8
            @Override // p000X.InterfaceC75733dX
            public void CLO() {
                String str;
                C34291di c34291di = this.A00;
                EnumC40731qI enumC40731qIA00 = AbstractC40711qG.A00(c34291di.getContext());
                MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C273418w.A0D(c34291di.A0G);
                FbUserSession fbUserSession2 = c34291di.A02;
                if (fbUserSession2 == null) {
                    str = "fbUserSession";
                } else {
                    messagingPerformanceLogger.A0W(fbUserSession2, enumC40731qIA00);
                    LithoView lithoView = c34291di.A03;
                    if (lithoView != null) {
                        lithoView.A03 = null;
                        return;
                    }
                    str = "contactsListView";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        };
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = C18P.A0L(this);
        this.A0A = new ContextThemeWrapper(getContext(), C01942._name_removed__res_0x7f1f035a);
        this.A01 = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.2yg
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                this.A00.A1X();
                return true;
            }
        });
        this.A09 = requireArguments().getString(ECE.A00(714), null);
    }

    public final void A1X() {
        Fh4 fh4 = this.A06;
        if (fh4 != null) {
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            fh4.A01(fbUserSession);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0100  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1487762953);
        C24750yX.A0G(layoutInflater, 0);
        this.A0B = layoutInflater.cloneInContext(this.A0A).inflate(C01932._name_removed__res_0x7f1e06f7, viewGroup, false);
        this.A00 = requireArguments().getInt("hint_text_res", 2132032672);
        View view = this.A0B;
        if (view != null) {
            this.A05 = (LithoView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b13cf);
            View view2 = this.A0B;
            if (view2 != null) {
                this.A04 = (LithoView) AbstractC07540Bh.A02(view2, R.id._name_removed__res_0x7f0b104c);
                View view3 = this.A0B;
                if (view3 != null) {
                    this.A03 = (LithoView) AbstractC07540Bh.A02(view3, R.id._name_removed__res_0x7f0b0580);
                    C273418w.A0G(this.A0E);
                    Context contextRequireContext = requireContext();
                    FN5 fn5 = FN5.A09;
                    C35383Gr4 c35383Gr4 = this.A0I;
                    FbUserSession fbUserSession = this.A02;
                    if (fbUserSession != null) {
                        C24750yX.A0G(c35383Gr4, 3);
                        C35341GqN c35341GqN = new C35341GqN();
                        c35341GqN.A00 = fbUserSession;
                        C273318u.A05(contextRequireContext, 164116);
                        c35341GqN.A01 = fn5;
                        c35341GqN.A02 = c35383Gr4;
                        c35341GqN.A03 = new C30417EMf(fbUserSession, contextRequireContext);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        Gr9 gr9 = new Gr9(this);
                        FbUserSession fbUserSession2 = this.A02;
                        if (fbUserSession2 != null) {
                            C35352GqZ c35352GqZ = new C35352GqZ(fbUserSession2, c35341GqN, gr9);
                            FbUserSession fbUserSessionA0L = C18P.A0L(this);
                            QEp qEp = (QEp) C273418w.A0D(this.A0F);
                            Context contextRequireContext2 = requireContext();
                            ImmutableList immutableListM411of = ImmutableList.m411of((Object) c35352GqZ);
                            C24750yX.A0C(immutableListM411of);
                            C24750yX.A0G(fbUserSessionA0L, 0);
                            GCG gcg = (GCG) C18N.A0n(contextRequireContext2, 99171);
                            C2B8 c2b8 = C2B8.A08;
                            ImmutableMap immutableMapA00 = ((C34147G9h) C272118f.A01(99200)).A00(fbUserSessionA0L, c2b8, gcg.A01(fbUserSessionA0L, c2b8));
                            GLC glc = new GLC(new C30413EMb(), "contact_management");
                            glc.A0A.addAll(immutableListM411of);
                            glc.A02(immutableMapA00.keySet());
                            C273418w.A0G(qEp.A00);
                            this.A07 = new C3GS(C34259GFd.A00(contextRequireContext2, fbUserSessionA0L, glc));
                            View view4 = this.A0B;
                            if (view4 != null) {
                                C0DX.A08(1551680686, iA02);
                                return view4;
                            }
                            C24750yX.A0O("rootView");
                        }
                    }
                    C24750yX.A0O("fbUserSession");
                } else {
                    C24750yX.A0O("rootView");
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(896254104);
        super.onDestroy();
        C0DX.A08(-738383413, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            return;
        }
        LithoView lithoView = this.A03;
        if (lithoView == null) {
            C24750yX.A0O("contactsListView");
            throw C0RU.createAndThrow();
        }
        lithoView.A03 = this.A0L;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        C34662GdG c34662GdG;
        int iA02 = C0DX.A02(593656375);
        super.onPause();
        LithoView lithoView = this.A05;
        if (lithoView == null) {
            C24750yX.A0O("searchBarView");
            throw C0RU.createAndThrow();
        }
        lithoView.A13(null);
        Fh4 fh4 = this.A06;
        if (fh4 != null && (c34662GdG = fh4.A03.A02) != null) {
            c34662GdG.A01();
        }
        C0DX.A08(544032415, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00bf  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResume() {
        LithoView lithoView;
        String str;
        int iA02 = C0DX.A02(-1605930875);
        super.onResume();
        LithoView lithoView2 = this.A05;
        if (lithoView2 != null) {
            str = "searchBarView";
            C41681s6 c41681s6 = lithoView2.A0A;
            BZZ bzzA05 = C25480BxI.A05(c41681s6);
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                bzzA05.A2Q(fbUserSession);
                bzzA05.A2R(C29T.A0C);
                bzzA05.A01.A05 = this.A0J;
                bzzA05.A2S(this.A0K);
                C0M4 c0m4 = this.A0D.A00;
                bzzA05.A01.A00 = ((MigColorScheme) c0m4.get()).B5o();
                bzzA05.A2T(c41681s6.A0C.getResources().getString(this.A00));
                Integer numValueOf = Integer.valueOf(((MigColorScheme) c0m4.get()).B7P());
                C25480BxI c25480BxI = bzzA05.A01;
                c25480BxI.A0B = numValueOf;
                c25480BxI.A0E = true;
                c25480BxI.A0D = true;
                bzzA05.A0l(0.0f);
                MigColorScheme migColorScheme = (MigColorScheme) c0m4.get();
                C25480BxI c25480BxI2 = bzzA05.A01;
                c25480BxI2.A07 = migColorScheme;
                c25480BxI2.A01 = 33554432;
                bzzA05.A2P(((C45761zk) C273418w.A0D(this.A0H)).A00());
                bzzA05.A01.A0A = this.A08;
                C25480BxI c25480BxIA2N = bzzA05.A2N();
                C24750yX.A0C(c25480BxIA2N);
                LithoView lithoView3 = this.A05;
                if (lithoView3 != null) {
                    ComponentTree componentTree = lithoView3.A00;
                    if (componentTree == null) {
                        AnonymousClass209 anonymousClass209 = new AnonymousClass209(c41681s6);
                        anonymousClass209.A03 = c25480BxIA2N;
                        lithoView3.A13(anonymousClass209.A00());
                    } else {
                        componentTree.A0L(c25480BxIA2N);
                    }
                    lithoView = this.A03;
                    if (lithoView == null) {
                        lithoView.A03 = this.A0L;
                        C0DX.A08(-360496567, iA02);
                        return;
                    }
                    str = "contactsListView";
                }
            }
        } else {
            lithoView = this.A03;
            if (lithoView == null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        Fh4 fh4 = this.A06;
        if (fh4 != null) {
            bundle.putSerializable("search_state_key", fh4.A04.A02);
            bundle.putString("search_query_key", this.A08);
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A04;
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            C51762Ra c51762RaA05 = C2RZ.A05(c41681s6);
            c51762RaA05.A2P(((MigColorScheme) C273418w.A0D(this.A0D)).Ak8());
            c51762RaA05.A0R();
            c51762RaA05.A0Q();
            c51762RaA05.A2E(true);
            C2RZ c2rzA2N = c51762RaA05.A2N();
            LithoView lithoView2 = this.A04;
            if (lithoView2 != null) {
                ComponentTree componentTree = lithoView2.A00;
                if (componentTree == null) {
                    lithoView2.A13(ComponentTree.A01(c2rzA2N, c41681s6).A00());
                } else {
                    componentTree.A0L(c2rzA2N);
                }
                LithoView lithoView3 = this.A04;
                if (lithoView3 != null) {
                    lithoView3.setOnTouchListener(new View.OnTouchListener() { // from class: X.3ND
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view2, MotionEvent motionEvent) {
                            C24750yX.A0G(motionEvent, 1);
                            GestureDetector gestureDetector = this.A00.A01;
                            if (gestureDetector == null) {
                                C24750yX.A0O("gestureDetector");
                                throw C0RU.createAndThrow();
                            }
                            gestureDetector.onTouchEvent(motionEvent);
                            return true;
                        }
                    });
                    return;
                }
            }
            C24750yX.A0O("overlayView");
            throw C0RU.createAndThrow();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        String string;
        int iA02 = C0DX.A02(1073476230);
        super.onViewStateRestored(bundle);
        if (bundle != null && this.A06 != null) {
            if (bundle.containsKey("search_state_key")) {
                Serializable serializable = bundle.getSerializable("search_state_key");
                C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.graph.contactmanagement.environment.common.SearchState");
                FKL fkl = (FKL) serializable;
                Fh4 fh4 = this.A06;
                if (fh4 != null) {
                    C24750yX.A0G(fkl, 0);
                    fh4.A04.A02 = fkl;
                }
            }
            if (bundle.containsKey("search_query_key") && (string = bundle.getString("search_query_key")) != null && !AbstractC18130li.A0Q(string)) {
                this.A08 = string;
                C3GS c3gs = this.A07;
                if (c3gs == null) {
                    C24750yX.A0O("listCreator");
                    throw C0RU.createAndThrow();
                }
                c3gs.A00.A0E(string);
            }
        }
        C0DX.A08(-1913230439, iA02);
    }
}
