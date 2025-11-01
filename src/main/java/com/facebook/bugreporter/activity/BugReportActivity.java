package com.facebook.bugreporter.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.base.fragment.NavigableFragment;
import com.facebook.bugreporter.ConstBugReporterConfig;
import com.facebook.bugreporter.activity.bugreport.BugReportFragment;
import com.facebook.bugreporter.activity.categorylist.CategoryInfo;
import com.facebook.bugreporter.activity.categorylist.CategoryListFragment;
import com.facebook.bugreporter.core.model.BugReport;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import p000X.AbstractC08260Ek;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC76803hP;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C02P;
import p000X.C0A7;
import p000X.C0A8;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C28291Dn;
import p000X.C30602EVr;
import p000X.C47672MmI;
import p000X.C47904MqE;
import p000X.C48409N3p;
import p000X.C48677NGu;
import p000X.C49026NfG;
import p000X.C49152Nhc;
import p000X.ECF;
import p000X.FN1;
import p000X.InterfaceC33671cR;
import p000X.InterfaceC36266HLs;
import p000X.InterfaceC50504OVv;
import p000X.InterfaceC50562OYs;
import p000X.InterfaceC83863v3;
import p000X.NMI;
import p000X.NNX;
import p000X.OTM;
import p000X.RunnableC50051OAp;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class BugReportActivity extends FbFragmentActivity implements InterfaceC83863v3, InterfaceC36266HLs, InterfaceC33671cR {
    public int A00;
    public FbUserSession A01;
    public BugReportAttachment A04;
    public InterfaceC50504OVv A07;
    public ConstBugReporterConfig A02 = null;
    public final C0M4 A09 = C271818c.A00(131200);
    public final C0M4 A0C = C271818c.A00(132447);
    public final C0M4 A0D = C271818c.A00(132418);
    public final C0M4 A0B = C271818c.A00(132461);
    public C48677NGu A03 = new C48677NGu();
    public final C0M4 A0F = C271918d.A00(132437);
    public final C0M4 A0E = ECF.A0U(this, 132436);
    public final C0M4 A0G = C271818c.A00(131141);
    public C30602EVr A08 = null;
    public String A05 = null;
    public String A06 = null;
    public final OTM A0A = new C49152Nhc(this);

    public static Intent A1A(Context context, InterfaceC50562OYs interfaceC50562OYs, BugReport bugReport) {
        ConstBugReporterConfig constBugReporterConfig;
        Intent intentA0E = C18N.A0E(context, BugReportActivity.class);
        intentA0E.putExtra("anrreport", bugReport);
        intentA0E.putExtra("local_bug_report_id", bugReport.A06);
        intentA0E.putExtra("client_server_join_key", bugReport.A0Y);
        if (interfaceC50562OYs instanceof ConstBugReporterConfig) {
            constBugReporterConfig = (ConstBugReporterConfig) interfaceC50562OYs;
        } else {
            constBugReporterConfig = new ConstBugReporterConfig();
            constBugReporterConfig.A00 = interfaceC50562OYs.AYa();
            constBugReporterConfig.A01 = interfaceC50562OYs.Aec(null);
            constBugReporterConfig.A04 = interfaceC50562OYs.Afl();
            constBugReporterConfig.A05 = interfaceC50562OYs.Aig();
            constBugReporterConfig.A02 = interfaceC50562OYs.BWO();
            constBugReporterConfig.A06 = interfaceC50562OYs.BAF();
            constBugReporterConfig.A03 = interfaceC50562OYs.BYz();
            constBugReporterConfig.A08 = interfaceC50562OYs.BE5();
            constBugReporterConfig.A07 = interfaceC50562OYs.BAV();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        intentA0E.putExtra("reporter_config", constBugReporterConfig);
        FN1 fn1 = bugReport.A0B;
        if (fn1 == null) {
            fn1 = FN1.A08;
        }
        if (fn1 == FN1.A0M) {
            intentA0E.addFlags(268435456);
        }
        return intentA0E;
    }

    public static void A1B(BugReportActivity bugReportActivity, boolean z) {
        C47904MqE c47904MqE = (C47904MqE) bugReportActivity.A0E.get();
        c47904MqE.A01.remove(bugReportActivity.A0A);
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("from_bug_report_activity", true);
        intentA03.putExtra("isSendClickedFlag", z);
        bugReportActivity.setResult(-1, intentA03);
        bugReportActivity.finish();
    }

    public static boolean A1C(BugReportActivity bugReportActivity, FN1 fn1) {
        if (C02P.A0X.equals(bugReportActivity.A0G.get()) || fn1 != FN1.A0b) {
            return false;
        }
        AnonymousClass066.A00(bugReportActivity.A01);
        return C18N.A1X(C1CO.A08(), 2342157030716743708L);
    }

    public static boolean A1D(BugReportActivity bugReportActivity, Integer num, boolean z, boolean z2, boolean z3) {
        String str;
        Fragment bugReportFragment;
        String str2;
        String str3;
        C47672MmI c47672MmI = (C47672MmI) bugReportActivity.A0F.get();
        AnonymousClass066.A00(bugReportActivity.A01);
        long j = bugReportActivity.A03.A06;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("reporter_config", bugReportActivity.A02);
        bundleA0G.putBoolean("retry", z);
        ConstBugReporterConfig constBugReporterConfig = bugReportActivity.A02;
        bundleA0G.putString("data_use_policy_url", constBugReporterConfig != null ? constBugReporterConfig.A05 : "");
        ConstBugReporterConfig constBugReporterConfig2 = bugReportActivity.A02;
        bundleA0G.putBoolean("is_data_use_policy_url_internal", constBugReporterConfig2 != null ? constBugReporterConfig2.A02.booleanValue() : false);
        bundleA0G.putLong("local_bug_report_id", bugReportActivity.A03.A06);
        bundleA0G.putString("client_server_join_key", bugReportActivity.A03.A0T);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 4) {
                String str4 = bugReportActivity.A05;
                if (str4 != null) {
                    bundleA0G.putString("open_sub_category", str4);
                    bundleA0G.putString("sub_category_title", bugReportActivity.A06);
                    bugReportActivity.A05 = null;
                    bugReportActivity.A06 = null;
                }
                str2 = new BugReport(bugReportActivity.A03).A0e;
                if (str2 == null) {
                    str2 = "";
                }
                str3 = "endpoint";
            } else if (iIntValue == 5) {
                str2 = bugReportActivity.A03.A0R;
                str3 = "category_id";
            }
            bundleA0G.putString(str3, str2);
        } else {
            int i = bugReportActivity.A00;
            if (i != -1) {
                bundleA0G.putInt("current_scroll_image_id", i);
            }
            bundleA0G.putParcelable("anrreport", new BugReport(bugReportActivity.A03));
        }
        InterfaceC50504OVv interfaceC50504OVv = bugReportActivity.A07;
        C0X0 c0x0BH4 = bugReportActivity.BH4();
        Boolean boolValueOf = Boolean.valueOf(z2);
        Boolean boolValueOf2 = Boolean.valueOf(z3);
        switch (iIntValue) {
            case 0:
                str = "bug_report_form";
                break;
            case 1:
                str = "DEPRECATED_fb4a_bug_report_doodleimage";
                break;
            case 2:
                str = "privacy_consent";
                break;
            case 3:
                str = "DEPRECATED_issue_category";
                break;
            case 4:
                str = "choose_feature";
                break;
            default:
                str = "related_tasks";
                break;
        }
        C48409N3p c48409N3pA0B = AbstractC44810L6p.A0B(c47672MmI.A00);
        c48409N3pA0B.A01(j, str);
        if (iIntValue != 0) {
            if (iIntValue == 2) {
                AbstractC272018e.A05(132426);
            } else if (iIntValue == 4) {
                AbstractC272018e.A05(132428);
                bugReportFragment = new CategoryListFragment();
            } else if (iIntValue == 5) {
                AbstractC272018e.A05(132429);
                throw AnonymousClass001.A0q("Not implemented");
            }
            return false;
        }
        AbstractC272018e.A05(132427);
        c48409N3pA0B.A03(j, "form_version", AbstractC93724aA.A00(312));
        bugReportFragment = new BugReportFragment();
        boolean zBooleanValue = boolValueOf.booleanValue();
        boolean zBooleanValue2 = boolValueOf2.booleanValue();
        if (bugReportFragment.isAdded() || bugReportFragment.isStateSaved()) {
            return true;
        }
        bugReportFragment.setArguments(bundleA0G);
        ((NavigableFragment) bugReportFragment).D1j(interfaceC50504OVv);
        if (!C0A8.A01(c0x0BH4)) {
            return true;
        }
        C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
        c0a7A0F.A0T(bugReportFragment, str, R.id._name_removed__res_0x7f0b0581);
        if (zBooleanValue2) {
            c0x0BH4.A1O(str, 1);
        }
        if (zBooleanValue) {
            c0a7A0F.A0X(str);
        }
        c0a7A0F.A06();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x006a, code lost:
    
        if (r2 == null) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        int size;
        boolean z;
        Class<BugReportActivity> cls;
        super.A31(bundle);
        this.A01 = AbstractC36438HSt.A0Z(this);
        setContentView(C01932._name_removed__res_0x7f1e00df);
        this.A07 = new C49026NfG(this);
        this.A00 = -1;
        C0X0 c0x0BH4 = BH4();
        C30602EVr c30602EVr = (C30602EVr) c0x0BH4.A0a("persistent_fragment");
        this.A08 = c30602EVr;
        if (c30602EVr == null) {
            this.A08 = new C30602EVr();
            C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
            c0a7A0F.A0R(this.A08, "persistent_fragment");
            c0a7A0F.A06();
        }
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("anrreport");
            Parcelable.Creator creator = BugReport.CREATOR;
            AbstractC08260Ek.A01(creator, parcelable, BugReport.class);
            BugReport bugReport = (BugReport) AbstractC08260Ek.A01(creator, bundle.getParcelable("anrreport"), BugReport.class);
            if (bugReport == null) {
                cls = BugReportActivity.class;
                C18960nH.A03(cls, "Missing bug report in savedInstanceState, fallback to intent");
                bugReport = (BugReport) getIntent().getParcelableExtra("anrreport");
            }
            C48677NGu c48677NGu = new C48677NGu();
            c48677NGu.A03(bugReport);
            this.A03 = c48677NGu;
            this.A02 = (ConstBugReporterConfig) AbstractC08260Ek.A01(ConstBugReporterConfig.CREATOR, bundle.getParcelable("reporter_config"), ConstBugReporterConfig.class);
            for (LifecycleOwner lifecycleOwner : AbstractC22353AkE.A11(c0x0BH4)) {
                if (lifecycleOwner instanceof NavigableFragment) {
                    ((NavigableFragment) lifecycleOwner).D1j(this.A07);
                }
            }
            C47904MqE c47904MqE = (C47904MqE) this.A0E.get();
            OTM otm = this.A0A;
            c47904MqE.A01.add(otm);
            otm.DHt(c47904MqE.A00);
        }
        Intent intent = getIntent();
        boolean booleanExtra = intent.getBooleanExtra("retry", false);
        BugReport bugReport2 = (BugReport) getIntent().getParcelableExtra("anrreport");
        if (bugReport2 == null) {
            cls = BugReportActivity.class;
            C18960nH.A03(cls, "Missing bug report in intent");
            finish();
            return;
        }
        C48677NGu c48677NGu2 = new C48677NGu();
        c48677NGu2.A03(bugReport2);
        this.A03 = c48677NGu2;
        ConstBugReporterConfig constBugReporterConfig = (ConstBugReporterConfig) intent.getParcelableExtra("reporter_config");
        this.A02 = constBugReporterConfig;
        if (constBugReporterConfig == null || (size = constBugReporterConfig.A00.size()) <= 0) {
            finish();
        } else {
            AnonymousClass066.A00(this.A01);
            if (C18N.A1X(C1CO.A08(), 2342157030717136928L)) {
                if (A1D(this, C0RG.A0C, booleanExtra, false, false)) {
                    Intent intentA03 = AbstractC76803hP.A03();
                    intentA03.setAction("ENTER_BUG_REPORT");
                    C28291Dn.A00(this).A02(intentA03);
                }
                z = this.A03.A0K == null;
            }
            if (size > 1) {
                FN1 fn1 = this.A03.A0B;
                if (fn1 == null) {
                    fn1 = FN1.A08;
                }
                if (!A1C(this, fn1)) {
                    A1D(this, C0RG.A0Y, booleanExtra, !z, false);
                    if (this.A03.A0R != null) {
                        z = false;
                    }
                    Intent intentA032 = AbstractC76803hP.A03();
                    intentA032.setAction("ENTER_BUG_REPORT");
                    C28291Dn.A00(this).A02(intentA032);
                }
            } else {
                ConstBugReporterConfig constBugReporterConfig2 = this.A02;
                if (constBugReporterConfig2 != null) {
                    String strValueOf = String.valueOf(((CategoryInfo) constBugReporterConfig2.A00.get(0)).A00);
                    C48677NGu c48677NGu3 = this.A03;
                    c48677NGu3.A0R = strValueOf;
                    c48677NGu3.A0U = this.A02.A04;
                }
            }
            A1D(this, C0RG.A00, booleanExtra, !z, false);
            Intent intentA0322 = AbstractC76803hP.A03();
            intentA0322.setAction("ENTER_BUG_REPORT");
            C28291Dn.A00(this).A02(intentA0322);
        }
        C47904MqE c47904MqE2 = (C47904MqE) this.A0E.get();
        OTM otm2 = this.A0A;
        c47904MqE2.A01.add(otm2);
        otm2.DHt(c47904MqE2.A00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return AnonymousClass000.A00(211);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        long j = this.A03.A06;
        try {
            C0X0 c0x0BH4 = BH4();
            if (C0A8.A01(c0x0BH4)) {
                if (c0x0BH4.A1T()) {
                    for (Fragment fragment : AbstractC22353AkE.A11(c0x0BH4)) {
                        if (fragment.isVisible() && fragment.mTag != null) {
                            if (fragment instanceof NavigableFragment) {
                                ((NavigableFragment) fragment).D1j(this.A07);
                            }
                            AbstractC44810L6p.A0B(this.A0D).A01(j, fragment.mTag);
                            return;
                        }
                    }
                    return;
                }
                NNX nnx = (NNX) this.A0C.get();
                AnonymousClass066.A00(this.A01);
                Uri uri = this.A03.A09;
                C24750yX.A0G(uri, 1);
                C273418w.A0E(nnx.A05).execute(new RunnableC50051OAp(uri, nnx));
                AbstractC44810L6p.A0B(this.A0D).A02(j, "back_pressed");
                NMI nmi = (NMI) this.A0B.get();
                String strValueOf = String.valueOf(j);
                FN1 fn1 = this.A03.A0B;
                if (fn1 == null) {
                    fn1 = FN1.A08;
                }
                AbstractC44814L6t.A1I(C273418w.A0C(nmi.A00).markEventBuilder(30539800, "back_button_exit").annotate("bug_report_id", strValueOf), Property.SYMBOL_Z_ORDER_SOURCE, fn1.description);
            }
            finish();
        } catch (IllegalStateException unused) {
            AbstractC44810L6p.A0B(this.A0D).A02(j, "back_pressed");
            super.onBackPressed();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("reporter_config", AbstractC08260Ek.A00(this.A02));
        bundle.putParcelable("anrreport", new OpaqueParcelable(new BugReport(this.A03)));
    }
}
