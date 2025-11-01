package com.facebook.messaging.blocking.p028ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AutoMeasureLinearLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import com.facebook.widget.recyclerview.ContentWrappingLinearLayoutManager;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165617oR;
import p000X.AbstractC272018e;
import p000X.AbstractC33418FpJ;
import p000X.AbstractC36435HSq;
import p000X.C0DX;
import p000X.C0X0;
import p000X.C18M;
import p000X.C18O;
import p000X.C1Dq;
import p000X.C1E6;
import p000X.C23193Ayl;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C28221DQt;
import p000X.C28231Dh;
import p000X.C30299EHe;
import p000X.C34356GJr;
import p000X.C34447GSv;
import p000X.C49Y;
import p000X.C4DX;
import p000X.C4EB;
import p000X.C56453S8d;
import p000X.C57185SiF;
import p000X.C57211Sit;
import p000X.C59164TjS;
import p000X.EnumC32502FMu;
import p000X.EnumC32520FNw;
import p000X.FNA;
import p000X.GBl;
import p000X.GR6;
import p000X.HTL;
import p000X.InterfaceC30151EAl;
import p000X.InterfaceC36323HNy;
import p000X.InterfaceC50463OTx;
import p000X.S1W;
import p000X.Se4;
import p000X.TAS;
import p000X.TAT;
import p000X.TAU;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class ManageMessagesFragment extends SlidingSheetDialogFragment implements InterfaceC36323HNy {
    public C4EB A00;
    public C49Y A01;
    public C57185SiF A02;
    public ThreadSummary A03;
    public InterfaceC50463OTx A04;
    public FNA A05;
    public FbUserSession A06;
    public HTL A07;
    public InterfaceC30151EAl A08;
    public MigColorScheme A09;
    public User A0A;
    public ScheduledExecutorService A0B;
    public boolean A0C;

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A08 = interfaceC30151EAl;
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        int iA02 = C0DX.A02(-1065323701);
        super.onCreate(bundle);
        this.A0B = (ScheduledExecutorService) C272118f.A01(16426);
        this.A07 = AbstractC36435HSq.A0s(455);
        this.A01 = (C49Y) C28231Dh.A01(requireContext(), 65619);
        this.A09 = (MigColorScheme) AbstractC272018e.A07(requireContext(), 66203);
        setHasOptionsMenu(true);
        Bundle bundle2 = this.mArguments;
        if (bundle == null) {
            if (bundle2 != null) {
                this.A0A = (User) bundle2.getParcelable("arg_blockee");
                this.A03 = (ThreadSummary) bundle2.getParcelable("arg_thread_summary");
                this.A05 = AbstractC33418FpJ.A00(bundle2.getInt("arg_entry_point"));
                z = bundle2.getBoolean("arg_is_first_load");
            }
            C0DX.A08(-1022650961, iA02);
        }
        this.A0A = (User) bundle.get("arg_blockee");
        this.A03 = (ThreadSummary) bundle.getParcelable("arg_thread_summary");
        this.A05 = AbstractC33418FpJ.A00(bundle.getInt("arg_entry_point"));
        z = bundle.getBoolean("arg_is_first_load");
        this.A0C = z;
        C0DX.A08(-1022650961, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(48303700);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e03bd, viewGroup, false);
        C0DX.A08(799190034, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(208604764);
        super.onDestroyView();
        C4EB c4eb = this.A00;
        if (c4eb != null) {
            c4eb.DGl();
            this.A00 = null;
        }
        C0DX.A08(-1861009802, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(410581084);
        super.onResume();
        C57185SiF c57185SiF = this.A02;
        C1E6.A0E(new S1W(c57185SiF, 1), c57185SiF.A04.A01(c57185SiF.A05.A0n), c57185SiF.A06);
        C0DX.A08(-1813253961, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("arg_blockee", this.A0A);
        bundle.putParcelable("arg_thread_summary", this.A03);
        FNA fna = this.A05;
        if (fna != null) {
            bundle.putInt("arg_entry_point", fna.ordinal());
        }
        bundle.putBoolean("arg_is_first_load", this.A0C);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        InterfaceC30151EAl interfaceC30151EAl;
        int iA02 = C0DX.A02(1260309176);
        super.onStart();
        if (!this.mShowsDialog && (interfaceC30151EAl = this.A08) != null) {
            interfaceC30151EAl.Cr9(this.A0A.A0D() ? 2132025085 : 2132025081);
            InterfaceC30151EAl interfaceC30151EAl2 = this.A08;
            FbUserSession fbUserSession = this.A06;
            C34356GJr c34356GJr = (C34356GJr) AbstractC272018e.A05(100598);
            InterfaceC50463OTx c28221DQt = this.A04;
            if (c28221DQt == null) {
                c28221DQt = new C28221DQt(fbUserSession, this, c34356GJr);
                this.A04 = c28221DQt;
            }
            interfaceC30151EAl2.CrP(c28221DQt);
        }
        AbstractC272018e.A05(100607);
        C34447GSv c34447GSv = new C34447GSv(this.A06, getContext());
        if (this.A0C) {
            AbstractC272018e.A05(100608);
            GBl gBl = (GBl) AbstractC272018e.A05(100604);
            ThreadSummary threadSummary = this.A03;
            ThreadKey threadKey = threadSummary == null ? null : threadSummary.A0i;
            String str = this.A0A.A17;
            FNA fna = this.A05;
            if (fna == null) {
                fna = FNA.A0h;
            }
            EnumC32520FNw enumC32520FNwA01 = GR6.A01(threadSummary);
            ThreadSummary threadSummary2 = this.A03;
            EnumC32502FMu enumC32502FMuA01 = gBl.A01(this.A06, threadSummary2 == null ? null : threadSummary2.A0i);
            ThreadSummary threadSummary3 = this.A03;
            c34447GSv.A0C(enumC32520FNwA01, threadKey, fna, enumC32502FMuA01, threadSummary3 != null ? threadSummary3.A1Y : null, str);
            this.A0C = false;
        }
        C0DX.A08(-893828195, iA02);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        LinearLayoutManager linearLayoutManager;
        super.onViewCreated(view, bundle);
        this.A06 = C18O.A0C().A05(this);
        RecyclerView recyclerView = (RecyclerView) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b0d34);
        HTL htl = this.A07;
        Context context = getContext();
        User user = this.A0A;
        ThreadSummary threadSummary = this.A03;
        ThreadKey threadKey = threadSummary == null ? null : threadSummary.A0i;
        C0X0 c0x0 = this.mFragmentManager;
        FNA fna = this.A05;
        if (fna == null) {
            fna = FNA.A0h;
        }
        boolean z = this.mShowsDialog;
        TAT tat = new TAT(this);
        MigColorScheme migColorScheme = this.A09;
        ScheduledExecutorService scheduledExecutorService = this.A0B;
        FbUserSession fbUserSession = this.A06;
        AbstractC272018e.A0F(htl);
        try {
            C57185SiF c57185SiF = new C57185SiF();
            c57185SiF.A00 = context;
            HTL htlA0s = AbstractC36435HSq.A0s(456);
            c57185SiF.A04 = (C30299EHe) AbstractC272018e.A07(context, 66697);
            c57185SiF.A06 = scheduledExecutorService;
            c57185SiF.A03 = tat;
            TAU tau = new TAU(c57185SiF);
            AbstractC272018e.A0F(htlA0s);
            try {
                C56453S8d c56453S8d = new C56453S8d();
                c56453S8d.A0A = ImmutableList.m410of();
                TAS tas = new TAS(c56453S8d);
                c56453S8d.A03 = tas;
                c56453S8d.A00 = context;
                c56453S8d.A04 = (Se4) AbstractC272018e.A07(context, 163888);
                HTL htlA0s2 = AbstractC36435HSq.A0s(454);
                c56453S8d.A06 = tau;
                c56453S8d.A07 = threadKey;
                c56453S8d.A08 = threadSummary;
                c56453S8d.A01 = c0x0;
                c56453S8d.A09 = fna;
                c56453S8d.A02 = fbUserSession;
                AbstractC272018e.A0F(htlA0s2);
                C57211Sit c57211Sit = new C57211Sit();
                c57211Sit.A01 = fbUserSession;
                c57211Sit.A00 = context;
                c57211Sit.A06 = C271918d.A00(100607);
                c57211Sit.A03 = new C271918d(context, 99573);
                c57211Sit.A02 = new C271918d(context, 66203);
                c57211Sit.A05 = new C271918d(context, 16689);
                c57211Sit.A04 = new C271918d(context, 66318);
                c57211Sit.A07 = tas;
                c57211Sit.A08 = threadKey;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c56453S8d.A05 = c57211Sit;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c57185SiF.A02 = c56453S8d;
                c57185SiF.A01 = recyclerView;
                c57185SiF.A05 = user;
                if (z) {
                    C24750yX.A0G(context, 1);
                    ContentWrappingLinearLayoutManager contentWrappingLinearLayoutManager = new ContentWrappingLinearLayoutManager(context);
                    ((AutoMeasureLinearLayoutManager) contentWrappingLinearLayoutManager).A00 = true;
                    linearLayoutManager = contentWrappingLinearLayoutManager;
                } else {
                    linearLayoutManager = new LinearLayoutManager(context);
                }
                recyclerView.A1G(linearLayoutManager);
                c56453S8d.A0J(c57185SiF.A05);
                recyclerView.A19(c56453S8d);
                AbstractC165617oR.A11(recyclerView, migColorScheme.AlR());
                c57185SiF.A01.A1E(new C23193Ayl(c57185SiF, 0));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                this.A02 = c57185SiF;
                C4EB c4ebA02 = this.A00;
                if (c4ebA02 == null) {
                    C1Dq c1Dq = new C1Dq((C4DX) this.A01);
                    c1Dq.A05(new C59164TjS(this, 1), C18M.A00(10));
                    c4ebA02 = c1Dq.A02();
                    this.A00 = c4ebA02;
                }
                if (c4ebA02 != null) {
                    c4ebA02.Cm1();
                }
            } catch (Throwable th) {
                throw th;
            } finally {
                AbstractC272018e.A0D();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
