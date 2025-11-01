package com.facebook.messaging.professionalservices.booking.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.fragmentfactory.DefaultFragmentFactory;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.professionalservices.booking.protocol.AppointmentQueryConfig$QueryScenario;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22356AkH;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C02P;
import p000X.C0A7;
import p000X.C0X0;
import p000X.C18N;
import p000X.C272118f;
import p000X.C33651cP;
import p000X.C37770HxA;
import p000X.C40258J6v;
import p000X.C40670JNm;
import p000X.C41567Jjj;
import p000X.C42691KHj;
import p000X.GSD;
import p000X.HQV;
import p000X.InterfaceC44217Ksz;
import p000X.InterfaceC45301ys;
import p000X.InterfaceC876245z;
import p000X.OV0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class AppointmentActivity extends FbFragmentActivity implements OV0, InterfaceC45301ys {
    public C41567Jjj A00;
    public HQV A01;
    public C02P A02;
    public C40258J6v A03;
    public C42691KHj A04;
    public GSD A05;

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof C37770HxA) {
            ((C37770HxA) fragment).A04 = new C40670JNm(this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws ClassNotFoundException {
        Bundle bundleA0G;
        Fragment c37770HxA;
        InterfaceC44217Ksz interfaceC44217Ksz;
        InterfaceC44217Ksz interfaceC44217Ksz2;
        Class<?> cls;
        DefaultFragmentFactory defaultFragmentFactory;
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e006b);
        C42691KHj c42691KHj = new C42691KHj((Toolbar) A2e(R.id._name_removed__res_0x7f0b1731));
        this.A04 = c42691KHj;
        c42691KHj.A00 = this;
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        String string = bundleA0B.getString("arg_appointment_id");
        if (bundleA0B.get("extra_appointment_query_config") != null) {
            bundleA0G = (Bundle) bundleA0B.get("extra_appointment_query_config");
        } else if (this.A02 == C02P.A0X) {
            this.A05.A05(this, StringFormatUtil.formatStrLocaleSafe(C33651cP.A0q, string, "BUBBLE", C18N.A0g()));
            finish();
            return;
        } else {
            Preconditions.checkArgument(!AbstractC29281Ij.A0A(string));
            bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("arg_appointments_query_scenario", AppointmentQueryConfig$QueryScenario.QUERY_AN_APPOINTMENT_DETAILS);
            bundleA0G.putString("arg_an_appointment_details_query_param_appointment_id", string);
        }
        C40258J6v c40258J6v = new C40258J6v();
        c40258J6v.A00 = bundleA0G;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c40258J6v;
        C0X0 c0x0BH4 = BH4();
        if (c0x0BH4.A0X(R.id._name_removed__res_0x7f0b1219) == null) {
            C0A7 c0a7 = new C0A7(c0x0BH4);
            Parcelable parcelable = this.A03.A00.getParcelable("arg_appointments_query_scenario");
            if (!AppointmentQueryConfig$QueryScenario.QUERY_AN_APPOINTMENT_DETAILS.equals(parcelable)) {
                throw AnonymousClass002.A05(parcelable, "Invalid query scenario ", AnonymousClass001.A0k());
            }
            if (this.A02 == C02P.A0X) {
                Intent intentAu8 = this.A01.Au8(this, StringFormatUtil.formatStrLocaleSafe(C33651cP.A0q, this.A03.A00(), getIntent().getStringExtra("referrer"), C18N.A0g()));
                C41567Jjj c41567Jjj = this.A00;
                int intExtra = intentAu8.getIntExtra("target_fragment", -1);
                C41567Jjj.A00(c41567Jjj, intExtra);
                try {
                    C41567Jjj.A00(c41567Jjj, intExtra);
                    try {
                        if (intExtra != 71) {
                            if (intExtra == 133) {
                                cls = Class.forName("com.facebook.maps.GenericMapsFragment");
                                defaultFragmentFactory = new DefaultFragmentFactory();
                            } else if (intExtra == 406) {
                                cls = Class.forName("com.facebook.inspiration.settings.InspirationSettingsFragment");
                                defaultFragmentFactory = new DefaultFragmentFactory();
                            } else if (intExtra != 1101) {
                                if (intExtra == 1200) {
                                    cls = Class.forName("com.facebook.messaging.aibot.memu.fragment.MemuSettingFragment");
                                    defaultFragmentFactory = new DefaultFragmentFactory();
                                }
                                interfaceC44217Ksz = null;
                            } else {
                                cls = Class.forName("com.facebook.pages.app.clicktomessengerads.reportedoutcomes.permissions.ui.fragments.ReportedOutcomesPermissionsFragment");
                                defaultFragmentFactory = new DefaultFragmentFactory();
                            }
                            defaultFragmentFactory.A00 = cls;
                            interfaceC44217Ksz2 = defaultFragmentFactory;
                            FbInjector.A00();
                            interfaceC44217Ksz = interfaceC44217Ksz2;
                        } else {
                            InterfaceC44217Ksz interfaceC44217Ksz3 = (InterfaceC44217Ksz) Class.forName("com.facebook.quickpromotion.ui.QuickPromotionTabFragmentFactory").newInstance();
                            interfaceC44217Ksz2 = interfaceC44217Ksz3;
                            if (interfaceC44217Ksz3 == null) {
                                interfaceC44217Ksz = null;
                            }
                            FbInjector.A00();
                            interfaceC44217Ksz = interfaceC44217Ksz2;
                        }
                        c37770HxA = interfaceC44217Ksz.AKN(intentAu8);
                    } catch (ClassNotFoundException e) {
                        throw C18N.A0r("Failure to Fragment Factory: ", e);
                    }
                } catch (IllegalAccessException e2) {
                    throw C18N.A0r("Default construction has access exception: ", e2);
                } catch (InstantiationException e3) {
                    throw C18N.A0r("Missing Default construction for Fragment Factory: ", e3);
                }
            } else {
                String strA00 = this.A03.A00();
                String stringExtra = getIntent().getStringExtra("referrer");
                c37770HxA = new C37770HxA();
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putString("arg_appointment_id", strA00);
                bundleA0G2.putString("referrer", stringExtra);
                c37770HxA.setArguments(bundleA0G2);
            }
            c0a7.A0O(c37770HxA, R.id._name_removed__res_0x7f0b1219);
            c0a7.A06();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        this.A02 = (C02P) AbstractC93734aB.A11();
        this.A05 = (GSD) C272118f.A01(101175);
        this.A01 = AbstractC36440HSv.A0K();
        this.A00 = (C41567Jjj) C272118f.A01(114729);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        LifecycleOwner lifecycleOwnerA0X = BH4().A0X(R.id._name_removed__res_0x7f0b1219);
        if ((lifecycleOwnerA0X instanceof InterfaceC876245z) && ((InterfaceC876245z) lifecycleOwnerA0X).Bqr()) {
            return;
        }
        super.onBackPressed();
    }
}
