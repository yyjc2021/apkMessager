package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.FlowLiveDataConversions;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.C6l */
/* loaded from: classes6.dex */
public final class C25714C6l extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "EncryptedBackupsSettingFragment";
    public FbUserSession A00;
    public C27643CzE A01;
    public C23080Awl A02;
    public EncryptedBackupsSettingFragmentViewData A03;
    public D9I A04;
    public C93784aG A05;
    public final C0K4 A06;
    public final C0K4 A07;

    public C25714C6l() {
        Integer num = C0RG.A0C;
        this.A07 = AnonymousClass016.A00(num, C29686Dwf.A01(this, 27));
        this.A06 = AnonymousClass016.A00(num, C29686Dwf.A01(this, 22));
    }

    public static final EnumC25999CMt A01(C25714C6l c25714C6l) {
        EnumC25999CMt enumC25999CMtA00 = AbstractC26376CcS.A00(c25714C6l.requireActivity().getIntent().getStringExtra("entry_point_key"));
        return enumC25999CMtA00 == null ? EnumC25999CMt.A0Y : enumC25999CMtA00;
    }

    public static final void A02(C25714C6l c25714C6l, Function0 function0, Function0 function02, int i, int i2, int i3, int i4) {
        if (c25714C6l.A05 == null) {
            C24750yX.A0O("migAlertDialogBuilderFactory");
            throw C0RU.createAndThrow();
        }
        C23061AwO c23061AwOA01 = C23061AwO.A01(c25714C6l);
        c23061AwOA01.A0M(i);
        c23061AwOA01.A05(i2);
        DDF.A04(c23061AwOA01, function0, 95, i3);
        DDF.A02(c23061AwOA01, function02, 96, i4);
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            str = "fbUserSession";
        } else {
            this.A03 = (EncryptedBackupsSettingFragmentViewData) C1C7.A02(null, fbUserSessionA0L, 82303);
            C29686Dwf c29686DwfA01 = C29686Dwf.A01(this, 26);
            C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C29686Dwf.A01(C29686Dwf.A01(this, 23), 24));
            this.A02 = (C23080Awl) AbstractC22358AkJ.A0w(C29686Dwf.A01(c0k4A00, 25), c29686DwfA01, C29677DwW.A00(c0k4A00, null, 47), AbstractC93734aB.A1G(C23080Awl.class));
            EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData = this.A03;
            if (encryptedBackupsSettingFragmentViewData == null) {
                str = "viewData";
            } else {
                Context contextRequireContext = requireContext();
                C23080Awl c23080Awl = this.A02;
                if (c23080Awl != null) {
                    C0WF c0wf = c23080Awl.A08;
                    C24750yX.A0G(c0wf, 2);
                    if (((C066807l) C273418w.A0D(encryptedBackupsSettingFragmentViewData.A03)).A00(contextRequireContext) && encryptedBackupsSettingFragmentViewData.A00 == null) {
                        encryptedBackupsSettingFragmentViewData.A00 = (THD) AbstractC29061Hl.A06(encryptedBackupsSettingFragmentViewData.A01, 163940);
                    }
                    Object objA0D = C273418w.A0D(encryptedBackupsSettingFragmentViewData.A04);
                    Integer num = C0RG.A00;
                    AbstractC42681u7.A02(null, null, new C29054DmG(objA0D, null, 49), AbstractC43031uk.A06(num), 3);
                    ((EbIrbBackupProgressApi) C273418w.A0D(encryptedBackupsSettingFragmentViewData.A04)).A04();
                    C0BC c0bcA01 = C29057DmO.A01(encryptedBackupsSettingFragmentViewData, AbstractC22361AkM.A0v(encryptedBackupsSettingFragmentViewData.A0G), encryptedBackupsSettingFragmentViewData.A0S, 8);
                    C43081up c43081upA00 = AbstractC43061un.A00(this, AbstractC43031uk.A02(num));
                    C0KO c0ko = C07320Ag.A00;
                    encryptedBackupsSettingFragmentViewData.A0U = AbstractC07350Aj.A02(new C194979Hm(true, false, 4), c43081upA00, c0bcA01, c0ko);
                    C22440Alf c22440AlfA00 = C22440Alf.A00(encryptedBackupsSettingFragmentViewData, new InterfaceC17500kW[]{AbstractC22361AkM.A0v(encryptedBackupsSettingFragmentViewData.A0G), encryptedBackupsSettingFragmentViewData.A0S, encryptedBackupsSettingFragmentViewData.A0Q, FlowLiveDataConversions.asFlow(AbstractC22357AkI.A0U(encryptedBackupsSettingFragmentViewData.A0J).A04), encryptedBackupsSettingFragmentViewData.A0R, c0wf}, 13);
                    C43081up c43081upA002 = AbstractC43061un.A00(this, AbstractC43031uk.A02(num));
                    C23901BQe c23901BQe = new C23901BQe();
                    c23901BQe.A02 = null;
                    c23901BQe.A01 = null;
                    c23901BQe.A04 = false;
                    c23901BQe.A07 = false;
                    c23901BQe.A0B = false;
                    c23901BQe.A0C = false;
                    c23901BQe.A0F = false;
                    c23901BQe.A0O = false;
                    c23901BQe.A0I = false;
                    c23901BQe.A0D = false;
                    c23901BQe.A05 = false;
                    c23901BQe.A03 = null;
                    c23901BQe.A06 = false;
                    c23901BQe.A0K = false;
                    c23901BQe.A0L = false;
                    c23901BQe.A0E = false;
                    c23901BQe.A0J = false;
                    c23901BQe.A0A = false;
                    c23901BQe.A08 = false;
                    c23901BQe.A0M = false;
                    c23901BQe.A0N = false;
                    c23901BQe.A0H = false;
                    c23901BQe.A0G = false;
                    c23901BQe.A00 = 0;
                    c23901BQe.A09 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    encryptedBackupsSettingFragmentViewData.A0T = AbstractC07350Aj.A02(c23901BQe, c43081upA002, c22440AlfA00, c0ko);
                    encryptedBackupsSettingFragmentViewData.A0S.D60(C44.A00);
                    encryptedBackupsSettingFragmentViewData.A0Q.D60(null);
                    AbstractC42681u7.A02(null, null, new C22494AmY(encryptedBackupsSettingFragmentViewData, null, 13), AbstractC43061un.A00(this, AbstractC43031uk.A02(num)), 3);
                    getLifecycle().addObserver(new DGC(encryptedBackupsSettingFragmentViewData));
                    this.A05 = AbstractC22358AkJ.A0l();
                    this.A01 = (C27643CzE) C272118f.A01(82209);
                    this.A04 = (D9I) C272118f.A01(83197);
                    return;
                }
                str = "minosViewModel";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A1e(C194979Hm c194979Hm, C23901BQe c23901BQe) {
        C24750yX.A0I(c194979Hm, c23901BQe);
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        if (lithoView != null) {
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C26883Cl7 c26883Cl7 = (C26883Cl7) this.A07.getValue();
            C27446CvF c27446CvF = (C27446CvF) this.A06.getValue();
            MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
            AbstractC22360AkL.A1O(c26883Cl7, c27446CvF);
            C24606BiV c24606BiV = new C24606BiV();
            c24606BiV.A00 = fbUserSession;
            c24606BiV.A01 = c194979Hm;
            c24606BiV.A04 = c26883Cl7;
            c24606BiV.A03 = c27446CvF;
            c24606BiV.A02 = c23901BQe;
            c24606BiV.A05 = migColorSchemeA0k;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c24606BiV);
        }
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 546504742);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-1814407423, iA05);
        return lithoViewA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(259263093);
        super.onResume();
        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData = this.A03;
        if (encryptedBackupsSettingFragmentViewData == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        AbstractC42681u7.A02(null, null, new C22438Alc(encryptedBackupsSettingFragmentViewData, null, 17, true), AbstractC93754aD.A10(), 3);
        C0DX.A08(1660308359, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData = this.A03;
        if (encryptedBackupsSettingFragmentViewData == null) {
            str = "viewData";
        } else {
            EnumC25999CMt enumC25999CMtA01 = A01(this);
            EnumC25999CMt enumC25999CMt = EnumC25999CMt.A0O;
            if (enumC25999CMtA01 != enumC25999CMt) {
                enumC25999CMt = EnumC25999CMt.A0Y;
            }
            encryptedBackupsSettingFragmentViewData.A0K = enumC25999CMt;
            C22458Aly.A03(view, this, AbstractC22355AkG.A0D(this), 39);
            if (bundle != null) {
                return;
            }
            C23080Awl c23080Awl = this.A02;
            if (c23080Awl != null) {
                C22448Alo.A02(c23080Awl, AbstractC22361AkM.A0w(c23080Awl), 2);
                return;
            }
            str = "minosViewModel";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
