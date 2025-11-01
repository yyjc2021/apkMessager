package p000X;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.UserKey;
import com.facebook.widget.RoundedCornersFrameLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EWJ extends C62082rd implements C4Ib {
    public static final String __redex_internal_original_name = "MontageListFragment";
    public Toolbar A00;
    public RecyclerView A01;
    public FbUserSession A02;
    public EOv A03;
    public HPC A04;
    public ImmutableList A05;
    public boolean A06;
    public ProgressBar A07;
    public RoundedCornersFrameLayout A08;
    public final C273418w A0B = C273318u.A00(100811);
    public final C273418w A0F = C273318u.A00(100785);
    public final C273418w A0C = C273318u.A00(83179);
    public final C273418w A0D = C273518x.A00(99981);
    public final C273418w A0I = C27791Ba.A01(this, 65901);
    public final C273418w A0J = C273318u.A02(this, 101106);
    public final C273418w A0G = C273318u.A02(this, 82787);
    public final C273418w A09 = AbstractC93734aB.A0W();
    public final C273418w A0A = C273318u.A00(83101);
    public final C273418w A0H = AbstractC22354AkF.A0A();
    public final EXk A0L = new EXk(this);
    public final C273418w A0E = C273318u.A02(this, 98560);
    public final C34303GHh A0K = new C34303GHh(this);
    public final C4GZ A0M = new GwR(this, 3);

    public static final void A01(EWJ ewj) {
        Toolbar toolbar = ewj.A00;
        if (toolbar != null) {
            toolbar.setElevation(AbstractC93744aC.A05(ewj).getDimensionPixelSize(2132344832));
            Toolbar toolbar2 = ewj.A00;
            if (toolbar2 != null) {
                toolbar2.A0L(2132027600);
                boolean z = ewj.A06;
                Toolbar toolbar3 = ewj.A00;
                if (z) {
                    if (toolbar3 != null) {
                        toolbar3.A0O((Drawable) C0DE.A09(ECF.A09(ewj), R.attr._name_removed__res_0x7f0407b5).orNull());
                        Toolbar toolbar4 = ewj.A00;
                        if (toolbar4 != null) {
                            toolbar4.A0K(2132029013);
                            Toolbar toolbar5 = ewj.A00;
                            if (toolbar5 != null) {
                                toolbar5.A0P(ViewOnClickListenerC34510Gai.A00(ewj, 64));
                                return;
                            }
                        }
                    }
                } else if (toolbar3 != null) {
                    toolbar3.A0O(null);
                    Toolbar toolbar6 = ewj.A00;
                    if (toolbar6 != null) {
                        toolbar6.A0P(null);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O("toolbar");
        throw C0RU.createAndThrow();
    }

    public static final void A02(EWJ ewj) {
        C0M4 c0m4 = ewj.A0E.A00;
        ((C4EX) c0m4.get()).Cwp(ewj.A0L);
        C4EX c4ex = (C4EX) c0m4.get();
        FbUserSession fbUserSession = ewj.A02;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        c4ex.DCN(new C476327u(fbUserSession, EnumC476227t.A03, false, false));
    }

    public static final void A03(EWJ ewj) {
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(ewj);
        Toolbar toolbar = ewj.A00;
        String str = "toolbar";
        if (toolbar != null) {
            ECF.A1L(toolbar, migColorSchemeA0V);
            Toolbar toolbar2 = ewj.A00;
            if (toolbar2 != null) {
                toolbar2.A0M(migColorSchemeA0V.B7S());
                EOv eOv = ewj.A03;
                C24750yX.A0F(eOv);
                eOv.A04 = migColorSchemeA0V;
                RecyclerView recyclerView = ewj.A01;
                C24750yX.A0F(recyclerView);
                recyclerView.A19(ewj.A03);
                RecyclerView recyclerView2 = ewj.A01;
                C24750yX.A0F(recyclerView2);
                ECF.A1L(recyclerView2, migColorSchemeA0V);
                RoundedCornersFrameLayout roundedCornersFrameLayout = ewj.A08;
                if (roundedCornersFrameLayout != null) {
                    ECF.A1L(roundedCornersFrameLayout, migColorSchemeA0V);
                    return;
                }
                str = "roundedCornersFrameLayout";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A04(EWJ ewj, UserKey userKey) {
        ThreadKey threadKeyA00 = C51S.A00(ECH.A0N(ewj.A0I), userKey);
        if (threadKeyA00 == null) {
            C18960nH.A0E(__redex_internal_original_name, "Other user ThreadKey is null!");
            return;
        }
        C273418w c273418wA02 = C273318u.A02(ewj, 82912);
        C2BR c2brA0L = AbstractC165617oR.A0L(C273318u.A02(ewj, 66826));
        FbUserSession fbUserSession = ewj.A02;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        c2brA0L.A00(ewj.requireContext(), fbUserSession, userKey).A01(new C21192ABw(0, c273418wA02, threadKeyA00, ewj));
    }

    public static final void A05(EWJ ewj, boolean z) {
        RecyclerView recyclerView = ewj.A01;
        C24750yX.A0F(recyclerView);
        recyclerView.setVisibility(z ? 8 : 0);
        ProgressBar progressBar = ewj.A07;
        if (progressBar == null) {
            C24750yX.A0O("loadingIndicator");
            throw C0RU.createAndThrow();
        }
        progressBar.setVisibility(z ? 0 : 8);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = C18P.A0L(this);
        ECI.A0a().A01(this, this.A0M);
    }

    @Override // p000X.C4Ib
    public boolean ADi(MotionEvent motionEvent) {
        RecyclerView recyclerView = this.A01;
        if (recyclerView != null) {
            AbstractC882949k abstractC882949k = recyclerView.A0K;
            if (abstractC882949k instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC882949k;
                C4K7 c4k7 = recyclerView.A0H;
                C24750yX.A0F(c4k7);
                int itemCount = c4k7.getItemCount() - 1;
                C24750yX.A0F(linearLayoutManager);
                if (linearLayoutManager.A1s() == itemCount) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-758067452);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e04a4, viewGroup, false);
        C0DX.A08(1282613646, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(894827841);
        super.onPause();
        ((C4EX) C273418w.A0D(this.A0E)).AEA();
        GAU gau = (GAU) C273418w.A0D(this.A0J);
        if (gau != null) {
            gau.A02.A00.clear();
            C4EB c4eb = gau.A00;
            if (c4eb != null) {
                c4eb.DGl();
                gau.A00 = null;
            }
        }
        C0DX.A08(649378851, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-893845002);
        super.onResume();
        A05(this, AnonymousClass001.A1T(this.A05));
        A02(this);
        C0M4 c0m4 = this.A0J.A00;
        GAU gau = (GAU) c0m4.get();
        EnumC28011By enumC28011By = EnumC28011By.A0Q;
        C34303GHh c34303GHh = this.A0K;
        Preconditions.checkState(GAU.A03.contains(enumC28011By), "Observing folder '%s' is not supported yet", enumC28011By);
        C34311GHp c34311GHp = gau.A02;
        Fh0 fh0 = new Fh0();
        fh0.A00 = 7;
        fh0.A01 = enumC28011By;
        fh0.A02 = c34303GHh;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C34311GHp.A00(c34311GHp, 4).add(fh0);
        C34311GHp.A00(c34311GHp, 2).add(fh0);
        C34311GHp.A00(c34311GHp, 1).add(fh0);
        GAU gau2 = (GAU) c0m4.get();
        C24750yX.A0F(gau2);
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        C4EB c4ebA0N = gau2.A00;
        if (c4ebA0N == null) {
            C1Dq c1DqA00 = C1Dq.A00(AbstractC93734aB.A12(ECF.A0A(gau2.A01)));
            c1DqA00.A05(new C32222F6b(fbUserSession, gau2, 2), C18M.A00(10));
            c1DqA00.A05(new C32222F6b(fbUserSession, gau2, 1), C18M.A00(9));
            c1DqA00.A05(new C32222F6b(fbUserSession, gau2, 0), AnonymousClass000.A00(119));
            c1DqA00.A05(new C32221F6a(gau2, 1), C18M.A00(365));
            c4ebA0N = AbstractC93734aB.A0N(c1DqA00, new C32221F6a(gau2, 0), "com.facebook.orca.ACTION_MONTAGE_THREAD_LIST_UPDATED_FOR_UI");
            gau2.A00 = c4ebA0N;
        }
        Preconditions.checkNotNull(c4ebA0N);
        c4ebA0N.Cm1();
        C0DX.A08(594747205, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = (Toolbar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1731);
        this.A01 = (RecyclerView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b12c7);
        this.A07 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0cc8);
        this.A08 = (RoundedCornersFrameLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1354);
        A01(this);
        G88 g88 = new G88(this);
        FbUserSession fbUserSession = this.A02;
        C24750yX.A0F(fbUserSession);
        C1CI c1ciA07 = C273418w.A07(this.A09);
        C24750yX.A0J(fbUserSession, c1ciA07);
        EOv eOv = new EOv();
        eOv.A0D(true);
        eOv.A02 = g88;
        eOv.A01 = c1ciA07;
        eOv.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = eOv;
        RecyclerView recyclerView = this.A01;
        C24750yX.A0F(recyclerView);
        recyclerView.A19(this.A03);
        RecyclerView recyclerView2 = this.A01;
        C24750yX.A0F(recyclerView2);
        recyclerView2.A1G(new LinearLayoutManager(getContext()));
        A03(this);
    }
}
