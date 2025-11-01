package com.facebook.bugreporter.activity.bugreport;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.fragment.NavigableFragment;
import com.facebook.bugreporter.core.model.BugReport;
import com.facebook.bugreporter.core.model.BugReportExtraData;
import com.facebook.bugreporter.core.model.BugReportExtraDataInternal;
import com.facebook.common.util.TriState;
import com.facebook.fbui.widget.contentview.CheckedContentView;
import com.facebook.fbui.widget.contentview.ContentView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import p000X.A8B;
import p000X.AbstractC1072652a;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC29301Ir;
import p000X.AbstractC35491g3;
import p000X.AbstractC36439HSu;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC47095McD;
import p000X.AbstractC76803hP;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0A7;
import p000X.C0DK;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1CO;
import p000X.C21L;
import p000X.C22G;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27801Bb;
import p000X.C28291Dn;
import p000X.C32650FTk;
import p000X.C37748Hwo;
import p000X.C37752Hws;
import p000X.C37755Hwv;
import p000X.C41923Jro;
import p000X.C42664KGi;
import p000X.C44998LIt;
import p000X.C45042LLk;
import p000X.C47904MqE;
import p000X.C48677NGu;
import p000X.C48703NLp;
import p000X.C48778Naq;
import p000X.C48898Ncu;
import p000X.C49153Nhd;
import p000X.C62082rd;
import p000X.C63012tB;
import p000X.ECF;
import p000X.EnumC41571rt;
import p000X.FN1;
import p000X.InterfaceC50504OVv;
import p000X.InterfaceC90234Iy;
import p000X.LBf;
import p000X.M2n;
import p000X.MenuItemOnMenuItemClickListenerC48787Nb0;
import p000X.N19;
import p000X.NMI;
import p000X.O7Z;
import p000X.OTM;
import p000X.ViewOnClickListenerC48818NbV;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class BugReportFragment extends C62082rd implements NavigableFragment {
    public FbUserSession A01;
    public C45042LLk A04;
    public C28291Dn A05;
    public CheckedContentView A07;
    public Boolean A08;
    public String A09;
    public boolean A0A;
    public EditText A0C;
    public boolean A0D;
    public boolean A0E;
    public final C0M4 A0Q = AbstractC36439HSu.A0Q();
    public final C0M4 A0P = C271818c.A00(132440);
    public final C0M4 A0F = C271918d.A00(132439);
    public final C0M4 A0I = ECF.A0V(this, 132438);
    public final C0M4 A0M = new C27801Bb(this, 132436);
    public final C0M4 A0J = C271818c.A00(132418);
    public final C0M4 A0H = C271818c.A00(132461);
    public final C0M4 A0L = C271818c.A00(132456);
    public final C0M4 A0R = new C27801Bb(this, 49494);
    public final C0M4 A0K = C271918d.A00(82021);
    public final C0M4 A0N = C271818c.A00(101175);
    public final C0M4 A0O = C271818c.A00(65995);
    public C48677NGu A03 = new C48677NGu();
    public InterfaceC50504OVv A02 = null;
    public C63012tB A06 = null;
    public ViewStub A00 = null;
    public boolean A0B = false;
    public final C0M4 A0G = C271818c.A00(16424);
    public final OTM A0S = new C49153Nhd(this);

    private String A01() {
        if (!A07(this, "report_description_fragment")) {
            return AbstractC22356AkH.A0p(this.A0C);
        }
        String str = (String) this.A04.A00.getValue();
        return str == null ? "" : str;
    }

    public static void A02(Intent intent, BugReportFragment bugReportFragment) {
        if (intent == null) {
            intent = AbstractC76803hP.A03();
            intent.putExtra("isSendClickedFlag", true);
        }
        Context context = bugReportFragment.getContext();
        if (context != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            FN1 fn1 = bugReportFragment.A03.A0B;
            if (fn1 == null) {
                fn1 = FN1.A08;
            }
            mapA0w.put(Property.SYMBOL_Z_ORDER_SOURCE, fn1.description);
            C32650FTk c32650FTk = new C32650FTk();
            c32650FTk.A00 = mapA0w;
            C21L c21l = (C21L) bugReportFragment.A0O.get();
            AnonymousClass066.A00(bugReportFragment.A01);
            c21l.A02(context, c32650FTk, "2130103523956620");
        }
        InterfaceC50504OVv interfaceC50504OVv = bugReportFragment.A02;
        if (interfaceC50504OVv != null && !bugReportFragment.A0B) {
            interfaceC50504OVv.C5p(intent, bugReportFragment);
        }
        bugReportFragment.A0E = true;
    }

    public static void A03(Intent intent, BugReportFragment bugReportFragment) {
        FN1 fn1 = bugReportFragment.A03.A0B;
        if (fn1 == null) {
            fn1 = FN1.A08;
        }
        if (fn1 != FN1.A0M || intent == null) {
            A02(intent, bugReportFragment);
            return;
        }
        bugReportFragment.A06 = new C63012tB(new C42664KGi(intent, bugReportFragment, 0), "com.facebook.bugreporter.BUG_REPORT_UPLOAD_FINISHED_ACTION");
        IntentFilter intentFilter = new IntentFilter("com.facebook.bugreporter.BUG_REPORT_UPLOAD_FINISHED_ACTION");
        C28291Dn c28291Dn = bugReportFragment.A05;
        if (c28291Dn != null) {
            c28291Dn.A01.A01(bugReportFragment.A06, intentFilter);
        }
    }

    public static void A04(BugReportFragment bugReportFragment) {
        if (C18N.A1X(AbstractC44814L6t.A0Q(bugReportFragment), 36314021503967267L)) {
            ECF.A0M(bugReportFragment.A0G).A06(new O7Z(bugReportFragment));
        }
    }

    public static void A05(BugReportFragment bugReportFragment) {
        if (bugReportFragment.A0D || TextUtils.isEmpty(bugReportFragment.A01())) {
            return;
        }
        AbstractC44810L6p.A0B(bugReportFragment.A0J).A00(bugReportFragment.A03.A06, "bug_report_entered_description");
        bugReportFragment.A0D = true;
    }

    public static void A06(BugReportFragment bugReportFragment, String str) {
        ViewStub viewStub;
        int i;
        C48677NGu c48677NGu = bugReportFragment.A03;
        if (c48677NGu != null) {
            String str2 = c48677NGu.A0R;
            if (bugReportFragment.A0A && str2 != null && str2.equals("113186105514995") && str.toLowerCase(Locale.ENGLISH).contains("battery")) {
                viewStub = bugReportFragment.A00;
                if (viewStub == null) {
                    ViewStub viewStub2 = (ViewStub) AbstractC22352AkD.A07(bugReportFragment, R.id._name_removed__res_0x7f0b0215);
                    bugReportFragment.A00 = viewStub2;
                    A8B.A01(viewStub2.inflate().requireViewById(R.id._name_removed__res_0x7f0b0334), bugReportFragment, 0);
                    return;
                }
                i = 0;
            } else {
                viewStub = bugReportFragment.A00;
                if (viewStub == null) {
                    return;
                } else {
                    i = 8;
                }
            }
            viewStub.setVisibility(i);
        }
    }

    public static boolean A07(BugReportFragment bugReportFragment, String str) {
        return bugReportFragment.getChildFragmentManager().A0a(str) != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
    
        if (r2 == null) goto L26;
     */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        BugReport bugReport;
        this.A01 = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC272018e.A07(requireContext(), 65552));
        this.A0A = ((TriState) AbstractC272018e.A05(66263)).asBoolean(false);
        this.A05 = (C28291Dn) C272118f.A01(131200);
        if (bundle == null) {
            bugReport = (BugReport) requireArguments().getParcelable("anrreport");
            this.A09 = requireArguments().getString("data_use_policy_url");
            this.A08 = AbstractC22355AkG.A0m(requireArguments(), "is_data_use_policy_url_internal");
            if (bugReport != null) {
                if (bugReport.A0D != null && AbstractC47095McD.A00().A0F.size() != bugReport.A0D.size()) {
                    C18960nH.A02(BugReportFragment.class, "bitmap list and screenshot list differ in size, clearing bitmaps to prevent accidental screenshot uploads");
                    AbstractC47095McD.A00().A0F = AnonymousClass001.A0t();
                }
                C48677NGu c48677NGu = new C48677NGu();
                c48677NGu.A03(bugReport);
                this.A03 = c48677NGu;
                return;
            }
            C18960nH.A03(BugReportFragment.class, "Missing bug report in intent");
            this.A0B = false;
            InterfaceC50504OVv interfaceC50504OVv = this.A02;
            if (interfaceC50504OVv != null) {
                interfaceC50504OVv.C5p(null, this);
            }
            this.A0E = true;
            return;
        }
        bugReport = (BugReport) bundle.getParcelable("anrreport");
        this.A09 = bundle.getString("data_use_policy_url");
        this.A08 = AbstractC22355AkG.A0m(bundle, "is_data_use_policy_url_internal");
    }

    @Override // com.facebook.base.fragment.NavigableFragment
    public void D1j(InterfaceC50504OVv interfaceC50504OVv) {
        this.A02 = interfaceC50504OVv;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x005f  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityCreated(Bundle bundle) {
        boolean z;
        int iA02 = C0DX.A02(446651617);
        super.onActivityCreated(bundle);
        Toolbar toolbar = (Toolbar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0333);
        FN1 fn1 = this.A03.A0B;
        if (fn1 == null) {
            fn1 = FN1.A08;
        }
        toolbar.A0L(fn1 == FN1.A0M ? 2132019457 : 2132019467);
        toolbar.A0K(2132019437);
        ViewOnClickListenerC48818NbV.A02(toolbar, this, 40);
        MenuItem menuItemAdd = toolbar.A0F().add(2132019474);
        menuItemAdd.setShowAsAction(2);
        menuItemAdd.setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC48787Nb0(this, AbstractC44814L6t.A0Q(this)));
        String str = this.A03.A0R;
        if (str != null) {
            z = str.equals("1635942160029053");
        }
        if (!A07(this, "report_description_fragment")) {
            if (this.A0A) {
                this.A0C.setHint(2132019452);
            }
            this.A0C.setHintTextColor(AbstractC22353AkE.A03(requireContext(), EnumC41571rt.A1D));
            C48778Naq.A00(this.A0C, this, 0);
            String str2 = this.A03.A0X;
            if (str2 != null) {
                this.A0C.setText(str2);
            }
        }
        if (!this.A0A && str != null && str.equals("246145105908594")) {
            AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0a2d).setVisibility(8);
        }
        if (z) {
            ViewStub viewStub = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0215);
            this.A00 = viewStub;
            A8B.A01(viewStub.inflate().requireViewById(R.id._name_removed__res_0x7f0b0334), this, 0);
        }
        if (str != null && str.equals("1858085917752599") && this.A0A) {
            AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b131c).setVisibility(0);
        }
        if (this.A03.A0X != null) {
            this.A0D = true;
        }
        this.A07 = (CheckedContentView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0cf2);
        C47904MqE c47904MqE = (C47904MqE) this.A0M.get();
        boolean zIsChecked = this.A07.isChecked();
        BugReportExtraDataInternal bugReportExtraDataInternal = c47904MqE.A00.A00;
        BugReportExtraData bugReportExtraData = new BugReportExtraData(Boolean.valueOf(zIsChecked), bugReportExtraDataInternal != null ? bugReportExtraDataInternal.A01 : null, bugReportExtraDataInternal != null ? bugReportExtraDataInternal.A00 : null, bugReportExtraDataInternal != null ? bugReportExtraDataInternal.A03 : null);
        Iterator it = c47904MqE.A01.iterator();
        while (it.hasNext()) {
            ((OTM) it.next()).DHt(bugReportExtraData);
        }
        c47904MqE.A00 = bugReportExtraData;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) AbstractC44814L6t.A0Q(this);
        boolean z2 = true;
        if (!mobileConfigUnsafeContext.Ac4(36314021504098341L) && (!this.A0A || !mobileConfigUnsafeContext.Ac4(36314021502394392L))) {
            z2 = false;
        }
        CheckedContentView checkedContentView = this.A07;
        if (z2) {
            C41923Jro c41923Jro = ((ContentView) checkedContentView).A05;
            int iIntValue = C41923Jro.A01(c41923Jro).intValue();
            if (iIntValue == 0) {
                View view = c41923Jro.A04;
                if (view instanceof TextView) {
                    ((TextView) view).setTextSize(0, c41923Jro.A06.getResources().getDimension(C01882._name_removed__res_0x7f190017));
                }
            } else if (iIntValue == 1) {
                c41923Jro.A05.A0A(c41923Jro.A06.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190017));
            }
            ViewOnClickListenerC48818NbV.A01(this.A07, this, 39);
        } else {
            checkedContentView.setVisibility(8);
        }
        C0DX.A08(41436403, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1478706704);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e00e0);
        C0DX.A08(-587981450, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        C28291Dn c28291Dn;
        int iA02 = C0DX.A02(99730041);
        ((N19) this.A0I.get()).A00(requireContext());
        super.onDetach();
        if (!this.A0E) {
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.putExtra("bug_desc", A01());
            intentA03.putParcelableArrayListExtra("bug_shots", AbstractC29301Ir.A02(this.A03.A01()));
            intentA03.putExtra("bug_screenshots_added_counter", this.A03.A0F);
            intentA03.putExtra("bug_screenshots_removed_counter", this.A03.A0G);
            this.A0B = false;
            InterfaceC50504OVv interfaceC50504OVv = this.A02;
            if (interfaceC50504OVv != null) {
                interfaceC50504OVv.C5p(intentA03, this);
            }
        }
        C63012tB c63012tB = this.A06;
        if (c63012tB != null && (c28291Dn = this.A05) != null) {
            c28291Dn.A01(c63012tB);
        }
        C0DX.A08(776549843, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-203392790);
        super.onPause();
        AbstractC1072652a.A00(getActivity());
        AbstractC44810L6p.A0L(this.A0L).A02();
        C0DX.A08(1851675211, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1691536597);
        super.onResume();
        this.A0B = false;
        C48703NLp c48703NLpA0L = AbstractC44810L6p.A0L(this.A0L);
        FN1 fn1 = this.A03.A0B;
        if (fn1 == null) {
            fn1 = FN1.A08;
        }
        c48703NLpA0L.A03(fn1);
        NMI nmi = (NMI) this.A0H.get();
        C48677NGu c48677NGu = this.A03;
        String strValueOf = String.valueOf(c48677NGu.A06);
        FN1 fn12 = c48677NGu.A0B;
        if (fn12 == null) {
            fn12 = FN1.A08;
        }
        AbstractC44814L6t.A1I(C273418w.A0C(nmi.A00).markEventBuilder(30539800, "bugreport_load").annotate("bug_report_id", strValueOf), Property.SYMBOL_Z_ORDER_SOURCE, fn12.description);
        if (!A07(this, "report_description_fragment")) {
            this.A0C.requestFocus();
            AbstractC1072652a.A02(this.A0C);
        }
        C0DX.A08(-186201882, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.A03.A0X = A01();
        bundle.putParcelable("anrreport", new BugReport(this.A03));
        bundle.putString("data_use_policy_url", this.A09);
        bundle.putBoolean("is_data_use_policy_url_internal", this.A08.booleanValue());
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(2070761655);
        super.onStart();
        C47904MqE c47904MqE = (C47904MqE) this.A0M.get();
        OTM otm = this.A0S;
        c47904MqE.A01.add(otm);
        otm.DHt(c47904MqE.A00);
        C0DX.A08(275789694, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(1313790785);
        super.onStop();
        C47904MqE c47904MqE = (C47904MqE) this.A0M.get();
        c47904MqE.A01.remove(this.A0S);
        C0DX.A08(1734853853, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0065  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        boolean z;
        super.onViewCreated(view, bundle);
        this.A0C = (EditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1681);
        if (this.A0A) {
            AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0331).setVisibility(8);
        }
        C22G c22g = (C22G) C272118f.A01(67682);
        C24750yX.A0G(c22g, 1);
        C48898Ncu c48898Ncu = new C48898Ncu();
        c48898Ncu.A00 = c22g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = (C45042LLk) new ViewModelProvider(this, c48898Ncu).get(C45042LLk.class);
        AnonymousClass066.A00(this.A01);
        if (this.A0A && C18N.A1X(C1CO.A08(), 36319553420082567L)) {
            z = true;
            if (A07(this, "report_description_fragment")) {
            }
        } else {
            z = false;
        }
        if (z) {
            C37755Hwv c37755Hwv = new C37755Hwv();
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            c0a7A0L.A0T(c37755Hwv, "report_description_fragment", R.id._name_removed__res_0x7f0b12f0);
            c0a7A0L.A08();
        }
        if (A07(this, "report_description_fragment")) {
            this.A0C.setVisibility(8);
            LBf.A03(getViewLifecycleOwner(), this.A04.A00, this, 4);
        }
        if (C18N.A1X(AbstractC44814L6t.A0Q(this), 36318217685186146L) && !A07(this, "problem_tags_fragment")) {
            boolean zA1X = C18N.A1X(AbstractC44814L6t.A0Q(this), 36319553420213641L);
            int i = R.id._name_removed__res_0x7f0b1211;
            if (zA1X) {
                i = R.id._name_removed__res_0x7f0b1212;
            }
            C37752Hws c37752Hws = new C37752Hws();
            C0A7 c0a7A0L2 = AbstractC22358AkJ.A0L(this);
            c0a7A0L2.A0T(c37752Hws, "problem_tags_fragment", i);
            c0a7A0L2.A08();
        }
        if (C18N.A1X(AbstractC44814L6t.A0Q(this), 36319553420475787L)) {
            C37748Hwo c37748Hwo = new C37748Hwo();
            C0A7 c0a7A0L3 = AbstractC22358AkJ.A0L(this);
            c0a7A0L3.A0T(c37748Hwo, "assign_to_me_fragment", R.id._name_removed__res_0x7f0b015b);
            c0a7A0L3.A08();
        }
        C44998LIt c44998LIt = new C44998LIt();
        c44998LIt.A00 = new M2n(view, this);
        Resources resourcesA05 = AbstractC93744aC.A05(this);
        C0DK c0dk = new C0DK(AbstractC93744aC.A05(this));
        c0dk.A03(resourcesA05.getString(2132019449));
        c0dk.A06(c44998LIt, AbstractC22351AkC.A00(46), resourcesA05.getString(2132019450), 33);
        TextView textViewA0G = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b0330);
        AbstractC44813L6s.A0t(textViewA0G, c0dk);
        AbstractC36439HSu.A1E(textViewA0G);
    }
}
