package p000X;

import android.content.Context;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceGroup;
import android.text.Html;
import android.text.SpannableString;
import android.widget.EditText;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.viewstate.ViewState;
import com.facebook.messaging.encryptedbackups.nux.viewdata.NuxLoadingViewData;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.ViewState;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.friending.story.MontagePYMKSeeMoreBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3l */
/* loaded from: classes6.dex */
public final class C29970E3l extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1562$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29970E3l(int i, Object obj, Object obj2) {
        super(1);
        this.f1562$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static C27382Cty A00(Preference preference, CharSequence charSequence, C29970E3l c29970E3l) {
        preference.setSummary(charSequence);
        return (C27382Cty) c29970E3l.A01;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:267:0x04d1. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x05af  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Preference preferenceA0A;
        Preference.OnPreferenceClickListener dem;
        C27382Cty c27382CtyA00;
        Context context;
        int i;
        String str;
        C26835CkK c26835CkK;
        C27856DAm c27856DAmA1p;
        boolean zA1W;
        Function0 function0A00;
        C0WC c0wc;
        Object value;
        C27856DAm c27856DAmA1p2;
        boolean zA1W2;
        Function0 function0A01;
        C0WC c0wc2;
        Object value2;
        String str2;
        String strName;
        Function1 function1;
        Object obj2;
        LifecycleOwner lifecycleOwner;
        long jA07;
        C22833AsR c22833AsRA0R;
        C2KL c2kl;
        C2KN c2kn;
        EnumC131656Hr enumC131656Hr;
        C2KS c2ks;
        String strA0s;
        C2KO c2ko;
        Long lValueOf;
        Function2 function2;
        C65012wz c65012wz;
        C22614AoY c22614AoY;
        switch (this.f1562$t) {
            case 0:
                preferenceA0A = (Preference) obj;
                C24750yX.A0G(preferenceA0A, 0);
                preferenceA0A.setTitle("Fetch backup status");
                dem = new DEM((Context) this.A00, A00(preferenceA0A, "This will fetch the status of the backup", this), 0);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 1:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Update Base Timestamp for TTL with Block Store key");
                c27382CtyA00 = A00(preferenceA0A, "Fetch the code from Block Store, and try updating base timestamp for TTL", this);
                context = (Context) this.A00;
                i = 9;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 2:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Show block store recovery key");
                c27382CtyA00 = A00(preferenceA0A, "Show recovery key saved in block store with associated tpid", this);
                context = (Context) this.A00;
                i = 10;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 3:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Move back blockstore creation time");
                c27382CtyA00 = A00(preferenceA0A, "Move back blockstore creation time by 1 week. And reset the last log time So that we can test validation startup job", this);
                context = (Context) this.A00;
                i = 11;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 4:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Override Touch Point");
                c27382CtyA00 = A00(preferenceA0A, "Creates an in-memory override. Don't use for bug bash.", this);
                context = (Context) this.A00;
                i = 12;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 5:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Mark user completed NUX flow");
                c27382CtyA00 = A00(preferenceA0A, "sets hasUserCompletedNuxFlow to TRUE", this);
                context = (Context) this.A00;
                i = 13;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 6:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Trigger remote backup deletion");
                c27382CtyA00 = A00(preferenceA0A, "This will send a task to LS server to delete an existing backup", this);
                context = (Context) this.A00;
                i = 8;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 7:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Trigger remote backup creation");
                c27382CtyA00 = A00(preferenceA0A, "This will send a task to LS server to initialize a backup", this);
                context = (Context) this.A00;
                i = 14;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 8:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Trigger remote restore");
                c27382CtyA00 = A00(preferenceA0A, "This will send a task to LS server to initialize a restore", this);
                context = (Context) this.A00;
                i = 15;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 9:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Trigger remote opt out");
                c27382CtyA00 = A00(preferenceA0A, "This will opt out all devices from the existing backup", this);
                context = (Context) this.A00;
                i = 16;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 10:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Remove device");
                c27382CtyA00 = A00(preferenceA0A, "Remove current device, if onboarded, from the backup", this);
                context = (Context) this.A00;
                i = 17;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 11:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Trigger opted out check");
                c27382CtyA00 = A00(preferenceA0A, "This will check the opted out state", this);
                context = (Context) this.A00;
                i = 18;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 12:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Validate PIN");
                c27382CtyA00 = A00(preferenceA0A, "validate pin with api without creating new device", this);
                context = (Context) this.A00;
                i = 19;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 13:
                Function1 function12 = (Function1) obj;
                C24750yX.A0G(function12, 0);
                Preference preference = new Preference((Context) this.A00);
                function12.invoke(preference);
                ((PreferenceGroup) this.A01).addPreference(preference);
                return C0Es.A00;
            case 14:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Send Restore Notification to Trusted Friend");
                dem = new DEM((Context) this.A00, (C27382Cty) this.A01, 20);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 15:
                EnumC118325hV enumC118325hV = (EnumC118325hV) obj;
                C24750yX.A0G(enumC118325hV, 0);
                C27382Cty c27382Cty = (C27382Cty) this.A01;
                ((C5LH) C273418w.A0D(c27382Cty.A0D)).A02(enumC118325hV, AbstractC22361AkM.A0s(c27382Cty.A0I), null).A04(new C27984DHg(3, enumC118325hV, this.A00, c27382Cty));
                return C0Es.A00;
            case 16:
                C24750yX.A0G(obj, 0);
                C27382Cty c27382Cty2 = (C27382Cty) this.A01;
                C93784aG c93784aG = (C93784aG) C273418w.A0D(c27382Cty2.A0A);
                Context context2 = (Context) this.A00;
                C23061AwO c23061AwOA04 = c93784aG.A04(context2);
                c23061AwOA04.A0P("Enter one-time code");
                EditText editText = new EditText(context2);
                editText.setInputType(1);
                editText.setHint("e.g. 123456");
                c23061AwOA04.A0I(editText);
                c23061AwOA04.A0G(new NQi(3, context2, c27382Cty2, obj, editText), "OK");
                c23061AwOA04.A0E(DialogInterfaceOnClickListenerC27900DCo.A00, "Cancel");
                c23061AwOA04.A03();
                return C0Es.A00;
            case 17:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Fetch Trusted Contact Ids");
                c27382CtyA00 = A00(preferenceA0A, "Fetch trusted contact ids from server", this);
                context = (Context) this.A00;
                i = 21;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 18:
                C24750yX.A0G(obj, 0);
                String[] strArrA1b = C18N.A1b(AbstractC165617oR.A0y("PAKE_TEST", "ENCRYPTED_BACKUPS"), 0);
                EnumC118325hV[] enumC118325hVArr = {EnumC118325hV.A04, EnumC118325hV.A03};
                AtomicInteger atomicInteger = new AtomicInteger(0);
                C23061AwO c23061AwOA042 = ((C93784aG) C273418w.A0D(((C27382Cty) this.A01).A0A)).A04((Context) this.A00);
                c23061AwOA042.A0P("Choose OTC client type");
                c23061AwOA042.A0O(new DDF(atomicInteger, 61), strArrA1b, atomicInteger.get());
                c23061AwOA042.A0G(new DBX(3, atomicInteger, enumC118325hVArr, obj), "Continue");
                c23061AwOA042.A0E(DialogInterfaceOnClickListenerC27901DCp.A00, "Cancel");
                return c23061AwOA042.A03();
            case 19:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Open Network Verification QR Code Scanner");
                c27382CtyA00 = A00(preferenceA0A, "Open Camera for scanning Network Verification QR Code", this);
                context = (Context) this.A00;
                i = 22;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 20:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Set PIN reminders flags - banner");
                c27382CtyA00 = A00(preferenceA0A, "Sets pin reminder flags to show inbox banner", this);
                context = (Context) this.A00;
                i = 23;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 21:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Set PIN reminders flags - bottomsheet");
                c27382CtyA00 = A00(preferenceA0A, "Sets pin reminder flags to show bottomsheet in inbox", this);
                context = (Context) this.A00;
                i = 24;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 22:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Set PIN reminders flags - fullscreen");
                c27382CtyA00 = A00(preferenceA0A, "Sets pin reminder flags to show fullscreen", this);
                context = (Context) this.A00;
                i = 25;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 23:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                C27131CpN c27131CpN = (C27131CpN) AbstractC272018e.A05(82270);
                Context context3 = (Context) this.A00;
                List listA0m = AbstractC12100Xa.A0m(c27131CpN.A00.getAll().keySet());
                C24750yX.A0G(context3, 1);
                C23050Aw5 c23050Aw5 = new C23050Aw5(context3, C01932._name_removed__res_0x7f1e019f, listA0m);
                preferenceA0A.setTitle("Show Network Verification Senders");
                dem = new DEO(6, context3, c23050Aw5, this.A01);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 24:
                preferenceA0A = AbstractC22355AkG.A0A(obj);
                preferenceA0A.setTitle("Reset PIN reminders flags");
                c27382CtyA00 = A00(preferenceA0A, "Nulls out all pin reminder flags", this);
                context = (Context) this.A00;
                i = 26;
                dem = new DEM(context, c27382CtyA00, i);
                preferenceA0A.setOnPreferenceClickListener(dem);
                return C0Es.A00;
            case 25:
            case 28:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            default:
                C52052Sj eventTrigger = C1GB.getEventTrigger(AbstractC22353AkE.A0R(this.A01), -1401700402, (C57162hE) this.A00);
                if (eventTrigger != null) {
                    AbstractC165617oR.A1N(eventTrigger, new Ca5());
                }
                return C0Es.A00;
            case 26:
                C27033Cnj c27033Cnj = (C27033Cnj) obj;
                C24750yX.A0G(c27033Cnj, 0);
                C24728BkT c24728BkT = (C24728BkT) this.A01;
                str = c27033Cnj.A00;
                C2JG c2jg = (C2JG) this.A00;
                if (str == null) {
                    str = "";
                }
                c2jg.A03(str);
                c26835CkK = c24728BkT.A03;
                C27562Cxb c27562CxbA1o = c26835CkK.A00.A1o();
                c27562CxbA1o.A0I = str;
                if (str.length() == 6) {
                    Object value3 = c27562CxbA1o.A05.getValue();
                    ViewState.Loading loading = ViewState.Loading.A00;
                    if (!C24750yX.areEqual(value3, loading)) {
                        AbstractC22357AkI.A0G(c27562CxbA1o.A0A).A01(c27562CxbA1o.A05, loading);
                        C22550AnU.A0D(c27562CxbA1o, str, AbstractC93754aD.A10(), 28);
                    }
                }
                return C0Es.A00;
            case 27:
                C27033Cnj c27033Cnj2 = (C27033Cnj) obj;
                C24750yX.A0G(c27033Cnj2, 0);
                C24810Bln c24810Bln = (C24810Bln) this.A01;
                str = c27033Cnj2.A00;
                C2JG c2jg2 = (C2JG) this.A00;
                if (str == null) {
                    str = "";
                }
                c2jg2.A03(str);
                c26835CkK = c24810Bln.A04;
                C27562Cxb c27562CxbA1o2 = c26835CkK.A00.A1o();
                c27562CxbA1o2.A0I = str;
                if (str.length() == 6) {
                }
                return C0Es.A00;
            case 29:
                C27033Cnj c27033Cnj3 = (C27033Cnj) obj;
                C24750yX.A0G(c27033Cnj3, 0);
                C25204BsG c25204BsG = (C25204BsG) this.A01;
                String str3 = c27033Cnj3.A00;
                C2JG c2jg3 = (C2JG) this.A00;
                if (str3 == null) {
                    str3 = "";
                }
                c2jg3.A03(str3);
                E6X e6x = c25204BsG.A04;
                Integer num = c25204BsG.A07;
                DMO dmo = (DMO) e6x;
                int i2 = dmo.f1250$t;
                C18O.A1K(num, 0, str3);
                Object obj3 = dmo.A00;
                switch (i2) {
                    case 0:
                        HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment = (HsmPinCodeSetupBaseFragment) obj3;
                        c27856DAmA1p = hsmPinCodeSetupBaseFragment.A1p();
                        zA1W = C18O.A1W(num, C0RG.A01);
                        function0A00 = C29688Dwh.A01(hsmPinCodeSetupBaseFragment, 9);
                        c0wc = c27856DAmA1p.A0K;
                        do {
                            value = c0wc.getValue();
                        } while (!c0wc.AH4(value, AbstractC22360AkL.A0m(value)));
                        if (zA1W == AbstractC22359AkK.A1U(c27856DAmA1p.A05)) {
                            c27856DAmA1p.A0G = str3;
                            if (str3.length() == 6) {
                                c27856DAmA1p.A08(str3, function0A00);
                                break;
                            }
                        }
                        break;
                    case 1:
                        HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment2 = (HsmPinCodeSetupBaseFragment) obj3;
                        c27856DAmA1p2 = hsmPinCodeSetupBaseFragment2.A1p();
                        zA1W2 = C18O.A1W(num, C0RG.A01);
                        hsmPinCodeSetupBaseFragment2.A1q();
                        function0A01 = C29688Dwh.A01(hsmPinCodeSetupBaseFragment2, 14);
                        c0wc2 = c27856DAmA1p2.A0K;
                        do {
                            value2 = c0wc2.getValue();
                        } while (!c0wc2.AH4(value2, AbstractC22360AkL.A0m(value2)));
                        if (zA1W2 == AbstractC22359AkK.A1U(c27856DAmA1p2.A05)) {
                            c27856DAmA1p2.A0G = str3;
                            if (str3.length() == 6) {
                                c27856DAmA1p2.A09(str3, function0A01);
                                break;
                            }
                        }
                        break;
                    case 2:
                        HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment3 = (HsmPinCodeSetupBaseFragment) obj3;
                        c27856DAmA1p = hsmPinCodeSetupBaseFragment3.A1p();
                        zA1W = C18O.A1W(num, C0RG.A01);
                        function0A00 = C29671DwQ.A00(hsmPinCodeSetupBaseFragment3, 22);
                        c0wc = c27856DAmA1p.A0K;
                        do {
                            value = c0wc.getValue();
                        } while (!c0wc.AH4(value, AbstractC22360AkL.A0m(value)));
                        if (zA1W == AbstractC22359AkK.A1U(c27856DAmA1p.A05)) {
                        }
                        break;
                    default:
                        HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment4 = (HsmPinCodeSetupBaseFragment) obj3;
                        c27856DAmA1p2 = hsmPinCodeSetupBaseFragment4.A1p();
                        zA1W2 = C18O.A1W(num, C0RG.A01);
                        function0A01 = C29671DwQ.A00(hsmPinCodeSetupBaseFragment4, 25);
                        c0wc2 = c27856DAmA1p2.A0K;
                        do {
                            value2 = c0wc2.getValue();
                        } while (!c0wc2.AH4(value2, AbstractC22360AkL.A0m(value2)));
                        if (zA1W2 == AbstractC22359AkK.A1U(c27856DAmA1p2.A05)) {
                        }
                        break;
                }
                return C0Es.A00;
            case 30:
                if (AbstractC22359AkK.A1Y(((TFr) obj).A01)) {
                    HsmPinCodeRestoreFragment hsmPinCodeRestoreFragment = (HsmPinCodeRestoreFragment) this.A01;
                    hsmPinCodeRestoreFragment.A1p();
                    Cw6 cw6 = hsmPinCodeRestoreFragment.A05;
                    if (cw6 == null) {
                        str2 = "secureAuthListener";
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    C24750yX.A0G(this.A00, 0);
                    AbstractC22356AkH.A0T(cw6.A01).A06(C0RG.A0N);
                }
                return C0Es.A00;
            case 31:
                C25 c25 = (C25) obj;
                C24750yX.A0G(c25, 0);
                if (c25.A01) {
                    AbstractC93744aC.A0O(((D92) this.A01).A01).flowAnnotateWithCrucialData(c25.A00, "SETUP_TYPE", ((CLG) this.A00).type);
                }
                D92 d92 = (D92) this.A01;
                AbstractC93744aC.A0O(d92.A01).flowEndSuccess(c25.A00);
                C26 c26 = C26.A00;
                C24750yX.A0G(c26, 0);
                d92.A00 = c26;
                return C0Es.A00;
            case 32:
                long jA072 = AnonymousClass001.A07(obj);
                UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(((C27845D9m) this.A01).A03);
                C21n c21n = (C21n) this.A00;
                if (c21n == null || (strName = c21n.name()) == null) {
                    strName = StrictModeDI.empty;
                }
                userFlowLoggerA0O.flowAnnotate(jA072, "CACHED_BACKUP_STATE", strName);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C469124m c469124m = (C469124m) this.A01;
                C22G c22gA0G = AbstractC22357AkI.A0G(c469124m.A07);
                C23J c23j = c469124m.A04;
                HashSet hashSet = (HashSet) this.A00;
                C24750yX.A0G(hashSet, 1);
                C469324p c469324p = new C469324p();
                c469324p.A00 = hashSet;
                c469324p.A01 = zA1U;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c22gA0G.A01(c23j, c469324p);
                return C0Es.A00;
            case 34:
                CPT cpt = (CPT) obj;
                C24750yX.A0G(cpt, 0);
                if (!cpt.equals(C469224n.A00) && !cpt.equals(C2u.A00)) {
                    if (cpt instanceof C469324p) {
                        NuxLoadingViewData nuxLoadingViewData = (NuxLoadingViewData) this.A01;
                        ((D9G) C273418w.A0D(nuxLoadingViewData.A07)).A02();
                        if (nuxLoadingViewData.A0K.compareAndSet(false, true)) {
                            function1 = (Function1) this.A00;
                            obj2 = ((C469324p) cpt).A00;
                            function1.invoke(obj2);
                        }
                    } else {
                        if (!cpt.equals(C2t.A00)) {
                            throw C18N.A16();
                        }
                        NuxLoadingViewData nuxLoadingViewData2 = (NuxLoadingViewData) this.A01;
                        ((D9G) C273418w.A0D(nuxLoadingViewData2.A07)).A02();
                        NuxLoadingViewData.A08(nuxLoadingViewData2);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C27209Cqe c27209Cqe = (C27209Cqe) obj;
                C24750yX.A0G(c27209Cqe, 0);
                Object obj4 = this.A01;
                C3J c3j = C3J.A00;
                C24750yX.A0G(c3j, 0);
                c27209Cqe.A00 = c3j;
                C27833D8q.A01(c27209Cqe, C3J.class, E3Y.A00(obj4, 6));
                C27833D8q.A01(c27209Cqe, C3K.class, C29966E3h.A00(obj4, 47));
                C27833D8q.A01(c27209Cqe, C3H.class, C29966E3h.A00(obj4, 48));
                C27833D8q.A01(c27209Cqe, C3L.class, C29966E3h.A00(obj4, 49));
                C27833D8q.A01(c27209Cqe, C3D.class, C29839DzK.A00);
                C27833D8q.A01(c27209Cqe, C3G.class, E3Y.A00(obj4, 0));
                C27833D8q.A01(c27209Cqe, C3M.class, E3Y.A00(obj4, 1));
                C27833D8q.A01(c27209Cqe, C3I.class, E3Y.A00(obj4, 2));
                C27833D8q.A01(c27209Cqe, C3E.class, E3Y.A00(obj4, 3));
                C27833D8q.A01(c27209Cqe, C3C.class, E3Y.A00(obj4, 4));
                C27833D8q.A01(c27209Cqe, C3F.class, E3Y.A00(obj4, 5));
                c27209Cqe.A01.add(E3Y.A00(obj4, 7));
                Object obj5 = this.A00;
                if (obj5 != null) {
                    c27209Cqe.A01.add(obj5);
                }
                return C0Es.A00;
            case 36:
                C27033Cnj c27033Cnj4 = (C27033Cnj) obj;
                C24750yX.A0G(c27033Cnj4, 0);
                C24811Blo c24811Blo = (C24811Blo) this.A01;
                String str4 = c27033Cnj4.A00;
                C2JG c2jg4 = (C2JG) this.A00;
                if (str4 == null) {
                    str4 = "";
                }
                c2jg4.A03(str4);
                EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = c24811Blo.A03.A01;
                C0WC c0wc3 = ebOneTimeCodeRestoreViewModel.A0L;
                if (c0wc3.getValue() instanceof ViewState.Error) {
                    c0wc3.D60(ViewState.Init.A00);
                }
                ebOneTimeCodeRestoreViewModel.A0N.D60(str4);
                if (str4.length() == 6) {
                    C0WC c0wc4 = ebOneTimeCodeRestoreViewModel.A0L;
                    if (C24750yX.areEqual(c0wc4.getValue(), ViewState.Init.A00) || (c0wc4.getValue() instanceof ViewState.Error)) {
                        AbstractC22356AkH.A0T(ebOneTimeCodeRestoreViewModel.A09).A08("OTC_RESTORE_SUBMIT");
                        c0wc4.D60(ViewState.Loading.A00);
                        C22458Aly c22458Aly = new C22458Aly(ebOneTimeCodeRestoreViewModel, null, 28);
                        WeakReference weakReference = ebOneTimeCodeRestoreViewModel.A0E;
                        if (weakReference != null && (lifecycleOwner = (LifecycleOwner) weakReference.get()) != null) {
                            AbstractC42681u7.A02(null, null, new C22458Aly(null, c22458Aly), AbstractC22358AkJ.A11(lifecycleOwner), 3);
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) this.A00;
                if (!interfaceC89104Dm.BV1()) {
                    return null;
                }
                C27583Cy1 c27583Cy1 = (C27583Cy1) this.A01;
                if (c27583Cy1 != null) {
                    c27583Cy1.A00("BLOKS_CREATION_FLOW_CANCEL");
                }
                interfaceC89104Dm.resumeWith(C0AX.A00(new CP1()));
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C2H4 c2h4 = (C2H4) obj;
                C24750yX.A0G(c2h4, 0);
                C24364Beb c24364Beb = (C24364Beb) this.A01;
                D9f d9f = (D9f) AbstractC165617oR.A0o(this.A00);
                C41681s6 c41681s6 = c2h4.A00;
                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                c49312FhA05.A2R(d9f.A03(COA.A0F, c24364Beb.A03));
                c49312FhA05.A0p(245.0f);
                c49312FhA05.A0a(180.0f);
                AbstractC165607oQ.A1Q(c2h4, c49312FhA05);
                C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o.A2h(2132031765);
                c2heA0o.A2p(c24364Beb.A03);
                c2heA0o.A2a();
                c2heA0o.A2U();
                c2heA0o.A0r(AbstractC26689Chx.A01);
                c2heA0o.A0u(AbstractC26689Chx.A00);
                c2heA0o.A2Q();
                AbstractC93744aC.A1H(c2h4, c2heA0o);
                C29Y c29y = C29X.A02;
                C29X c29xA0U = AbstractC22360AkL.A0U(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, C28u.STRETCH, 1)), C0RG.A01, 1);
                EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                C29X c29xA0I = AbstractC22363AkO.A0I(c29xA0U, enumC45451zD, 0);
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                String strA08 = AbstractC480029j.A08(c2h4A0V, 2132031760);
                C41681s6 c41681s62 = c2h4A0V.A00;
                Context context4 = c41681s62.A0C;
                SpannableString spannableStringA01 = D0T.A01(C18N.A0F(context4), c24364Beb.A00, AbstractC480029j.A08(c2h4A0V, 2132031759), AbstractC480029j.A08(c2h4A0V, 2132031762), "[[learn-more-backups]]");
                long jA05 = C18O.A05(enumC45451zD);
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
                long jA052 = C18O.A05(enumC45451zD2);
                Integer num2 = C0RG.A06;
                C29X c29xA00 = C61682qx.A00(null, num2, 0, jA05);
                Integer num3 = C0RG.A07;
                C29X c29xA002 = C61682qx.A00(c29xA00, num3, 0, jA052);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                C41681s6 c41681s63 = c2h4A0V2.A00;
                C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s63, strA08, 0);
                MigColorScheme migColorScheme = c24364Beb.A03;
                AbstractC22358AkJ.A1O(migColorScheme, c2heA0f);
                EnumC45451zD enumC45451zD3 = EnumC45451zD.A07;
                AbstractC93744aC.A1E(c2heA0f, enumC45451zD3);
                C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s63, c2h4A0V2, c2heA0f, 0);
                AbstractC22360AkL.A1I(migColorScheme, c2heA0e, spannableStringA01);
                AbstractC93744aC.A1E(c2heA0e, enumC45451zD3);
                AbstractC22361AkM.A1E(c41681s62, c2h4A0V2, c2h4A0V, c29xA002, c2heA0e);
                String strA082 = AbstractC480029j.A08(c2h4A0V, 2132031761);
                String strA0Z = AbstractC10760Rg.A0Z(AbstractC22362AkN.A0x(context4, c2h4A0V, 2132031757), AbstractC480029j.A08(c2h4A0V, 2132031758));
                C24750yX.A0G(strA0Z, 0);
                SpannableString spannableString = new SpannableString(Html.fromHtml(strA0Z));
                C29X c29xA003 = C61682qx.A00(C61682qx.A00(null, num2, 0, C18O.A05(enumC45451zD)), num3, 0, C18O.A05(enumC45451zD2));
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                C41681s6 c41681s64 = c2h4A0V3.A00;
                C2HE c2heA0f2 = AbstractC22353AkE.A0f(c41681s64, strA082, 0);
                MigColorScheme migColorScheme2 = c24364Beb.A03;
                AbstractC22358AkJ.A1O(migColorScheme2, c2heA0f2);
                AbstractC93744aC.A1E(c2heA0f2, enumC45451zD3);
                C2HE c2heA0e2 = AbstractC22360AkL.A0e(c41681s64, c2h4A0V3, c2heA0f2, 0);
                AbstractC22360AkL.A1I(migColorScheme2, c2heA0e2, spannableString);
                AbstractC93744aC.A1E(c2heA0e2, enumC45451zD3);
                AbstractC165617oR.A1J(c2heA0e2, enumC45451zD3, AnonymousClass277.LEFT);
                AbstractC22361AkM.A1E(c41681s62, c2h4A0V3, c2h4A0V, c29xA003, c2heA0e2);
                c2h4.A00(C2H5.A09(c41681s6, c2h4A0V, c29xA0I));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C26912Clb c26912Clb = (C26912Clb) this.A00;
                C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(((C24499Bgm) this.A01).A02), "messenger_friending_event");
                if (c62112rgA0A.isSampled()) {
                    C23280B0m c23280B0m = new C23280B0m();
                    AbstractC22352AkD.A1A(C2KS.A0F, c23280B0m);
                    c62112rgA0A.A0B();
                    C62112rg.A01(c26912Clb.A00, c23280B0m, c62112rgA0A);
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                jA07 = AnonymousClass001.A07(obj);
                MontagePYMKSeeMoreBottomSheetFragment montagePYMKSeeMoreBottomSheetFragment = (MontagePYMKSeeMoreBottomSheetFragment) this.A01;
                CHG chg = MigBottomSheetDialogFragment.A00;
                c22833AsRA0R = AbstractC22356AkH.A0R(montagePYMKSeeMoreBottomSheetFragment.A04);
                c2kl = C2KL.ONE_PX_IMPRESSION;
                c2kn = C2KN.A0V;
                enumC131656Hr = (EnumC131656Hr) this.A00;
                c2ks = C2KS.A0m;
                C21D c21d = montagePYMKSeeMoreBottomSheetFragment.A01;
                if (c21d == null) {
                    str2 = "inboxPymkRepository";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                strA0s = c21d.A02;
                c2ko = C2KO.A0y;
                Bundle bundle = montagePYMKSeeMoreBottomSheetFragment.mArguments;
                lValueOf = Long.valueOf(bundle != null ? bundle.getLong("abs_position") : 0L);
                c22833AsRA0R.A06(null, enumC131656Hr, c2kn, c2ko, c2ks, c2kl, lValueOf, Long.valueOf(jA07), null, "PYMK_MESSENGER_STORY", strA0s);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C25124Bqr c25124Bqr = (C25124Bqr) this.A01;
                function2 = c25124Bqr.A08;
                c65012wz = c25124Bqr.A02;
                c22614AoY = c25124Bqr.A03;
                function2.invoke(c65012wz, c22614AoY);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C25124Bqr c25124Bqr2 = (C25124Bqr) this.A01;
                function1 = c25124Bqr2.A07;
                obj2 = c25124Bqr2.A02;
                function1.invoke(obj2);
                return C0Es.A00;
            case 44:
                C24750yX.A0G(obj, 0);
                if (obj instanceof DNO) {
                    ((C2JG) this.A00).A05(E3Z.A00(this.A01, 17));
                }
                return C0Es.A00;
            case 45:
                AbstractC93754aD.A1A(C18P.A0P(), C18P.A0W().edit(), GI1.A0J);
                c22833AsRA0R = AbstractC22359AkK.A0V();
                c2kl = C2KL.ONE_PX_IMPRESSION;
                c2kn = C2KN.A0V;
                C25220BsX c25220BsX = (C25220BsX) this.A01;
                enumC131656Hr = c25220BsX.A02;
                c2ks = C2KS.A0l;
                strA0s = AbstractC22355AkG.A0s(c25220BsX.A04);
                c2ko = C2KO.A0x;
                lValueOf = Long.valueOf(c25220BsX.A00);
                jA07 = Math.min(AbstractC22352AkD.A02(AbstractC22352AkD.A0n(this.A00)), 4L);
                c22833AsRA0R.A06(null, enumC131656Hr, c2kn, c2ko, c2ks, c2kl, lValueOf, Long.valueOf(jA07), null, "PYMK_MESSENGER_STORY", strA0s);
                return C0Es.A00;
            case 46:
                C25117Bqk c25117Bqk = (C25117Bqk) this.A01;
                c25117Bqk.A04.C6W(c25117Bqk.A02);
                return C0Es.A00;
            case 47:
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                Bs9 bs9 = (Bs9) this.A01;
                C44791xx c44791xx = bs9.A04;
                if (c44791xx != null) {
                    c44791xx.A01((FbUserSession) this.A00, bs9.A02);
                }
                function2 = bs9.A09;
                c65012wz = bs9.A02;
                c22614AoY = bs9.A03;
                function2.invoke(c65012wz, c22614AoY);
                return C0Es.A00;
            case 49:
                Bs9 bs92 = (Bs9) this.A01;
                C44791xx c44791xx2 = bs92.A04;
                if (c44791xx2 != null) {
                    c44791xx2.A02((FbUserSession) this.A00, bs92.A02);
                }
                bs92.A07.invoke(bs92.A02);
                return C0Es.A00;
        }
    }
}
