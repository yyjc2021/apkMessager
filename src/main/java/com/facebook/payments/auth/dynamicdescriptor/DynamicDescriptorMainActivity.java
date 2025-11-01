package com.facebook.payments.auth.dynamicdescriptor;

import android.os.Bundle;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.dextricks.Constants;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.dynamicdescriptor.components.StepProgressIndicator;
import com.facebook.payments.auth.dynamicdescriptor.params.DynamicDescriptorParams;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.text.BetterTextView;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC47007Maa;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C25335Bux;
import p000X.C25336Buy;
import p000X.C271918d;
import p000X.C273318u;
import p000X.C41681s6;
import p000X.C46125Lrf;
import p000X.C46126Lrg;
import p000X.C46311LwX;
import p000X.C46312LwY;
import p000X.C46313LwZ;
import p000X.C46314Lwa;
import p000X.C46315Lwb;
import p000X.C46316Lwc;
import p000X.C46317Lwd;
import p000X.C46318Lwe;
import p000X.C47789MoI;
import p000X.C48145Mue;
import p000X.C48658NEx;
import p000X.C48778Naq;
import p000X.C4MP;
import p000X.ECF;
import p000X.ECG;
import p000X.HU6;
import p000X.IPI;
import p000X.InterfaceC44536KyI;
import p000X.InterfaceC84623wX;
import p000X.LSh;
import p000X.MG2;
import p000X.NFz;
import p000X.NOr;
import p000X.ViewOnClickListenerC48815NbS;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class DynamicDescriptorMainActivity extends FbFragmentActivity implements InterfaceC44536KyI, CallerContextable {
    public static final CallerContext A0N = CallerContext.A06(DynamicDescriptorMainActivity.class);
    public FbDraweeView A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public LithoView A08;
    public LithoView A09;
    public StepProgressIndicator A0A;
    public DynamicDescriptorParams A0B;
    public FbTextView A0D;
    public FbTextView A0E;
    public HU6 A0F;
    public BetterTextView A0G;
    public LithoView A0J;
    public final C0M4 A0L = AbstractC93744aC.A0G();
    public boolean A0I = false;
    public String A0H = XplatRemoteAsset.UNKNOWN;
    public MG2 A0C = MG2.FLOW_START_STEP;
    public final Map A0M = AnonymousClass001.A0w();
    public final TextWatcher A0K = new C48778Naq(this, 18);

    public static void A1A(DynamicDescriptorMainActivity dynamicDescriptorMainActivity) {
        LSh c46312LwY;
        Map map = dynamicDescriptorMainActivity.A0M;
        if (map.containsKey(dynamicDescriptorMainActivity.A0C)) {
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(dynamicDescriptorMainActivity);
            NFz nFz = (NFz) map.get(dynamicDescriptorMainActivity.A0C);
            if (nFz instanceof C46317Lwd) {
                C46317Lwd c46317Lwd = (C46317Lwd) nFz;
                c46312LwY = ((NFz) c46317Lwd).A01;
                if (c46312LwY == null) {
                    DynamicDescriptorParams dynamicDescriptorParams = ((NFz) c46317Lwd).A00;
                    c46312LwY = new C46314Lwa();
                    NFz.A02(dynamicDescriptorParams, c46312LwY);
                    ((NFz) c46317Lwd).A01 = c46312LwY;
                }
                ((C46314Lwa) c46312LwY).A00 = c46317Lwd.A00;
            } else if (nFz instanceof C46315Lwb) {
                c46312LwY = nFz.A01;
                if (c46312LwY == null) {
                    DynamicDescriptorParams dynamicDescriptorParams2 = nFz.A00;
                    c46312LwY = new C46311LwX();
                    NFz.A02(dynamicDescriptorParams2, c46312LwY);
                    nFz.A01 = c46312LwY;
                }
            } else if (nFz instanceof C46316Lwc) {
                C46316Lwc c46316Lwc = (C46316Lwc) nFz;
                c46312LwY = ((NFz) c46316Lwc).A01;
                if (c46312LwY == null) {
                    C48145Mue c48145Mue = (C48145Mue) AbstractC165627oS.A12(c46316Lwc.A00, 132305);
                    DynamicDescriptorParams dynamicDescriptorParams3 = ((NFz) c46316Lwc).A00;
                    boolean z = c48145Mue.A03;
                    c46312LwY = new C46313LwZ();
                    NFz.A02(dynamicDescriptorParams3, c46312LwY);
                    Bundle bundleA0G = c46312LwY.mArguments;
                    if (bundleA0G == null) {
                        bundleA0G = C18N.A0G();
                        c46312LwY.setArguments(bundleA0G);
                    }
                    bundleA0G.putBoolean("attempts_exhausted", z);
                    ((NFz) c46316Lwc).A01 = c46312LwY;
                }
            } else {
                c46312LwY = nFz.A01;
                if (c46312LwY == null) {
                    DynamicDescriptorParams dynamicDescriptorParams4 = nFz.A00;
                    c46312LwY = new C46312LwY();
                    NFz.A02(dynamicDescriptorParams4, c46312LwY);
                    nFz.A01 = c46312LwY;
                }
            }
            c0a7A0F.A0P(c46312LwY, R.id._name_removed__res_0x7f0b0659);
            c0a7A0F.A06 = 4097;
            c0a7A0F.A07();
        }
    }

    public static void A1B(DynamicDescriptorMainActivity dynamicDescriptorMainActivity) {
        Map map = dynamicDescriptorMainActivity.A0M;
        int i = 8;
        if (map.containsKey(dynamicDescriptorMainActivity.A0C) && !dynamicDescriptorMainActivity.A0I) {
            NFz nFz = (NFz) map.get(dynamicDescriptorMainActivity.A0C);
            i = ((nFz instanceof C46317Lwd) || !((nFz instanceof C46315Lwb) || (nFz instanceof C46316Lwc))) ? 0 : 8;
        }
        dynamicDescriptorMainActivity.A00.setVisibility(i);
        dynamicDescriptorMainActivity.A0D.setVisibility(i);
        dynamicDescriptorMainActivity.A0E.setVisibility(i);
    }

    public static void A1C(DynamicDescriptorMainActivity dynamicDescriptorMainActivity) {
        int i;
        Map map = dynamicDescriptorMainActivity.A0M;
        if (map.containsKey(dynamicDescriptorMainActivity.A0C)) {
            NFz nFz = (NFz) map.get(dynamicDescriptorMainActivity.A0C);
            i = ((nFz instanceof C46317Lwd) || (nFz instanceof C46315Lwb) || !(nFz instanceof C46316Lwc)) ? 0 : 4;
        } else {
            i = 8;
        }
        dynamicDescriptorMainActivity.A09.setVisibility(i);
    }

    public static void A1D(DynamicDescriptorMainActivity dynamicDescriptorMainActivity) {
        StepProgressIndicator stepProgressIndicator = dynamicDescriptorMainActivity.A0A;
        int length = MG2.values().length;
        if (length > 0) {
            stepProgressIndicator.A01 = length;
        }
        StepProgressIndicator stepProgressIndicator2 = dynamicDescriptorMainActivity.A0A;
        int iOrdinal = dynamicDescriptorMainActivity.A0C.ordinal() + 1;
        if (stepProgressIndicator2.A01 > 0) {
            stepProgressIndicator2.A00 = iOrdinal;
            stepProgressIndicator2.invalidate();
        }
    }

    public static void A1E(DynamicDescriptorMainActivity dynamicDescriptorMainActivity, boolean z) {
        LithoView lithoView = dynamicDescriptorMainActivity.A0J;
        FbUserSession fbUserSessionA2g = dynamicDescriptorMainActivity.A2g();
        Map map = dynamicDescriptorMainActivity.A0M;
        MG2 mg2 = dynamicDescriptorMainActivity.A0C;
        C18P.A1I(fbUserSessionA2g, map);
        IPI ipi = new IPI();
        ipi.A00 = fbUserSessionA2g;
        ipi.A02 = map;
        ipi.A01 = mg2;
        ipi.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(ipi);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        setResult(((C48145Mue) ECG.A0t(this.A07)).A04 ? -1 : 0);
        HU6 hu6 = this.A0F;
        if (hu6 != null) {
            hu6.A05(this);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Finally extract failed */
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String[] strArrSplit;
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e017f);
        Window window = getWindow();
        View decorView = window.getDecorView();
        window.setStatusBarColor(getColor(C01872._name_removed__res_0x7f1800e9));
        decorView.setSystemUiVisibility(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        DynamicDescriptorParams dynamicDescriptorParams = (DynamicDescriptorParams) getIntent().getParcelableExtra("dynamic_descriptor_params");
        this.A0B = dynamicDescriptorParams;
        if (dynamicDescriptorParams == null) {
            finish();
            return;
        }
        String stringExtra = getIntent().getStringExtra("dynamic_descriptor_entry_point");
        if (!TextUtils.isEmpty(stringExtra)) {
            this.A0H = stringExtra;
        }
        String str = (String) getIntent().getSerializableExtra("dynamic_descriptor_step");
        MG2 mg2 = MG2.FLOW_START_STEP;
        if (str != null) {
            switch (str.hashCode()) {
                case -604548089:
                    if (str.equals("IN_PROGRESS")) {
                        mg2 = MG2.INPUT_CODE_STEP;
                        break;
                    }
                    break;
                case 758319692:
                    if (str.equals("RETRIES_EXCEEDED")) {
                        mg2 = MG2.FINAL_NOTICE_STEP;
                        ((C48145Mue) ECG.A0t(this.A07)).A03 = true;
                        ((C48145Mue) this.A07.get()).A04 = false;
                        break;
                    }
                    break;
            }
            DynamicDescriptorParams dynamicDescriptorParams2 = this.A0B;
            if (dynamicDescriptorParams2 != null && (strArrSplit = dynamicDescriptorParams2.A05.split("/")) != null && strArrSplit.length == 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1])) {
                try {
                    int iA01 = AbstractC93734aB.A01(0, strArrSplit);
                    int iA012 = AbstractC93734aB.A01(1, strArrSplit);
                    int i = Calendar.getInstance().get(1);
                    int i2 = Calendar.getInstance().get(2);
                    if (iA012 < i || (iA012 == i && iA01 < i2)) {
                        mg2 = MG2.FINAL_NOTICE_STEP;
                        ((C48145Mue) ECG.A0t(this.A07)).A03 = true;
                        ((C48145Mue) this.A07.get()).A04 = false;
                    }
                } catch (NumberFormatException e) {
                    C18960nH.A0H("DynamicDescriptorMainActivity", "Could not parse date: ", e);
                }
            }
        }
        this.A0C = mg2;
        if (this.A0B != null) {
            Map map = this.A0M;
            C4MP c4mp = (C4MP) ECG.A0t(this.A03);
            DynamicDescriptorParams dynamicDescriptorParams3 = this.A0B;
            String str2 = this.A0H;
            AbstractC272018e.A0F(c4mp);
            try {
                C18P.A1I(dynamicDescriptorParams3, str2);
                C46315Lwb c46315Lwb = new C46315Lwb();
                c46315Lwb.A00 = dynamicDescriptorParams3;
                c46315Lwb.A02 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                map.put(mg2, c46315Lwb);
                MG2 mg22 = MG2.AUTH_CONFIRM_STEP;
                C4MP c4mp2 = (C4MP) ECG.A0t(this.A01);
                FbUserSession fbUserSessionA2g = A2g();
                DynamicDescriptorParams dynamicDescriptorParams4 = this.A0B;
                String str3 = this.A0H;
                AbstractC272018e.A0F(c4mp2);
                C18Q.A0W(fbUserSessionA2g, dynamicDescriptorParams4, str3);
                C46318Lwe c46318Lwe = new C46318Lwe();
                ((NFz) c46318Lwe).A00 = dynamicDescriptorParams4;
                c46318Lwe.A02 = str3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c46318Lwe.A00 = fbUserSessionA2g;
                c46318Lwe.A01 = C273318u.A00(131874);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                map.put(mg22, c46318Lwe);
                MG2 mg23 = MG2.INPUT_CODE_STEP;
                C4MP c4mp3 = (C4MP) ECG.A0t(this.A04);
                FbUserSession fbUserSessionA2g2 = A2g();
                DynamicDescriptorParams dynamicDescriptorParams5 = this.A0B;
                String str4 = this.A0H;
                AbstractC272018e.A0F(c4mp3);
                C18Q.A0W(fbUserSessionA2g2, dynamicDescriptorParams5, str4);
                C46317Lwd c46317Lwd = new C46317Lwd();
                ((NFz) c46317Lwd).A00 = dynamicDescriptorParams5;
                ((NFz) c46317Lwd).A02 = str4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c46317Lwd.A01 = fbUserSessionA2g2;
                c46317Lwd.A02 = C273318u.A00(417);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                map.put(mg23, c46317Lwd);
                MG2 mg24 = MG2.FINAL_NOTICE_STEP;
                C4MP c4mp4 = (C4MP) ECG.A0t(this.A02);
                FbUserSession fbUserSessionA2g3 = A2g();
                DynamicDescriptorParams dynamicDescriptorParams6 = this.A0B;
                String str5 = this.A0H;
                AbstractC272018e.A0F(c4mp4);
                AbstractC93764aE.A0k(1, fbUserSessionA2g3, dynamicDescriptorParams6, str5);
                C46316Lwc c46316Lwc = new C46316Lwc();
                ((NFz) c46316Lwc).A00 = dynamicDescriptorParams6;
                ((NFz) c46316Lwc).A02 = str5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c46316Lwc.A01 = fbUserSessionA2g3;
                c46316Lwc.A00 = this;
                c46316Lwc.A02 = C273318u.A00(131874);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                map.put(mg24, c46316Lwc);
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        this.A0J = (LithoView) findViewById(R.id._name_removed__res_0x7f0b0657);
        this.A08 = (LithoView) findViewById(R.id._name_removed__res_0x7f0b0654);
        this.A0A = (StepProgressIndicator) findViewById(R.id._name_removed__res_0x7f0b065e);
        this.A0D = (FbTextView) findViewById(R.id._name_removed__res_0x7f0b0651);
        this.A0E = (FbTextView) findViewById(R.id._name_removed__res_0x7f0b0652);
        this.A00 = (FbDraweeView) findViewById(R.id._name_removed__res_0x7f0b0653);
        this.A0G = (BetterTextView) findViewById(R.id._name_removed__res_0x7f0b0658);
        this.A09 = (LithoView) findViewById(R.id._name_removed__res_0x7f0b065a);
        C48658NEx c48658NExA00 = C48658NEx.A00();
        c48658NExA00.A01(this.A0C);
        c48658NExA00.A01.add(new C47789MoI(this));
        View viewA00 = AbstractC47007Maa.A00(this);
        if (viewA00 != null) {
            HU6 hu6 = new HU6(viewA00, false);
            this.A0F = hu6;
            hu6.A04(this);
        }
        MG2 mg25 = this.A0C;
        MG2 mg26 = MG2.INPUT_CODE_STEP;
        A1E(this, AbstractC93744aC.A1X(mg25, mg26));
        LithoView lithoView = this.A08;
        C41681s6 c41681s6 = lithoView.A0A;
        C25335Bux c25335Bux = new C25335Bux();
        C46125Lrf c46125Lrf = new C46125Lrf(c25335Bux, c41681s6, 0, 0);
        c46125Lrf.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c46125Lrf.A02 = bitSetA1D;
        c46125Lrf.A01 = c25335Bux;
        c46125Lrf.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSessionA2g4 = A2g();
        C25335Bux c25335Bux2 = c46125Lrf.A01;
        c25335Bux2.A01 = fbUserSessionA2g4;
        BitSet bitSet = c46125Lrf.A02;
        bitSet.set(0);
        c25335Bux2.A00 = ViewOnClickListenerC48815NbS.A00(this, 6);
        AbstractC88894Cm.A05(bitSet, c46125Lrf.A03, 1);
        c46125Lrf.A0D();
        lithoView.A11(c46125Lrf.A01);
        LithoView lithoView2 = this.A09;
        C41681s6 c41681s62 = lithoView2.A0A;
        C25336Buy c25336Buy = new C25336Buy();
        C46126Lrg c46126Lrg = new C46126Lrg(c25336Buy, c41681s62, 0, 0);
        c46126Lrg.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D2 = AbstractC93734aB.A1D(1);
        c46126Lrg.A02 = bitSetA1D2;
        c46126Lrg.A01 = c25336Buy;
        c46126Lrg.A00 = c41681s62;
        bitSetA1D2.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSessionA2g5 = A2g();
        C25336Buy c25336Buy2 = c46126Lrg.A01;
        c25336Buy2.A01 = fbUserSessionA2g5;
        BitSet bitSet2 = c46126Lrg.A02;
        bitSet2.set(0);
        c25336Buy2.A00 = ViewOnClickListenerC48815NbS.A00(this, 5);
        AbstractC88894Cm.A05(bitSet2, c46126Lrg.A03, 1);
        c46126Lrg.A0D();
        lithoView2.A11(c46126Lrg.A01);
        A1C(this);
        StepProgressIndicator stepProgressIndicator = this.A0A;
        int length = MG2.values().length;
        if (length > 0) {
            stepProgressIndicator.A01 = length;
        }
        A1D(this);
        DynamicDescriptorParams dynamicDescriptorParams7 = this.A0B;
        if (dynamicDescriptorParams7 != null) {
            this.A0E.setText(AbstractC10760Rg.A0k(dynamicDescriptorParams7.A04, " ", dynamicDescriptorParams7.A0B.equalsIgnoreCase("p2p_send") ? "" : dynamicDescriptorParams7.A0C));
            AbstractC36438HSt.A13(this, this.A0D, this.A0B.A05, 2132019796);
            if (!TextUtils.isEmpty(this.A0B.A06)) {
                this.A00.A08(AbstractC44815L6u.A08(this.A0L, this.A0B.A06), A0N);
                this.A00.A0B(InterfaceC84623wX.A05);
            }
            A1B(this);
        }
        this.A0G.setVisibility(AbstractC165627oS.A01(NOr.A04(this.A06) ? 1 : 0));
        Map map2 = this.A0M;
        if (map2.get(mg26) != null) {
            C46317Lwd c46317Lwd2 = (C46317Lwd) map2.get(mg26);
            TextWatcher textWatcher = this.A0K;
            C24750yX.A0G(textWatcher, 0);
            c46317Lwd2.A00 = textWatcher;
        }
        A1A(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        this.A03 = C271918d.A00(651);
        this.A01 = C271918d.A00(649);
        this.A04 = C271918d.A00(652);
        this.A05 = C271918d.A00(131874);
        this.A06 = AbstractC44814L6t.A0I();
        this.A02 = C271918d.A00(650);
        this.A07 = ECF.A0U(this, 132305);
    }

    @Override // p000X.InterfaceC44536KyI
    public void CV8() {
        this.A0I = false;
        A1B(this);
    }

    @Override // p000X.InterfaceC44536KyI
    public void CV9(int i) {
    }

    @Override // p000X.InterfaceC44536KyI
    public void CVA(int i) {
        this.A0I = true;
        A1B(this);
    }
}
