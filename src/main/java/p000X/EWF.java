package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.search.messages.repository.UniversalMessageSearchRepositoryImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EWF extends C62082rd implements InterfaceC36304HNf {
    public static final String __redex_internal_original_name = "MsysMessageSearchThreadListFragment";
    public C44811xz A00;
    public C41331rM A01;
    public C30231EEc A02;
    public FhD A03;
    public GE7 A04;
    public C23122AxY A05;
    public Integer A06;
    public String A08;
    public boolean A09;
    public boolean A0A;
    public LithoView A0B;
    public C30236EEi A0C;
    public C33899Fxo A0D;
    public final String A0J = "query_key";
    public final C273418w A0G = ECG.A0H();
    public Integer A07 = C0RG.A0C;
    public final FbUserSession A0E = ((C19p) ECI.A0u(66011)).A05(this);
    public final List A0I = AnonymousClass001.A0t();
    public final C1CI A0F = AbstractC165627oS.A0N();
    public final C33900Fxp A0H = new C33900Fxp(this);

    public static final void A01(EWF ewf) {
        AbstractC272018e.A05(68036);
        if (C41331rM.A0A()) {
            return;
        }
        C41331rM.A08(ewf.A0E, new GnB(ewf, 2));
    }

    public static final void A02(EWF ewf) {
        C33899Fxo c33899Fxo = ewf.A0D;
        GE7 ge7 = ewf.A04;
        if (c33899Fxo == null || ge7 == null) {
            return;
        }
        ImmutableList immutableListA0d = C18N.A0d(ewf.A0I);
        FhD fhD = ewf.A03;
        if (fhD != null) {
            ewf.A0A = fhD instanceof C32166F3e ? ((C32166F3e) fhD).A0A : ((C32165F3d) fhD).A06;
            ewf.A09 = fhD.A03();
        }
        LithoView lithoView = ewf.A0B;
        if (lithoView != null) {
            FbUserSession fbUserSession = ewf.A0E;
            String str = ewf.A08;
            MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(ewf);
            boolean z = ewf.A0A;
            boolean z2 = ewf.A09;
            Integer num = ewf.A06;
            AbstractC22360AkL.A1B(ewf.A0G, fbUserSession);
            boolean zA1X = C18N.A1X(C1CO.A03(), 72341615930645811L);
            C187098rB c187098rB = new C187098rB(ewf, 49);
            C24750yX.A0G(migColorSchemeA0V, 4);
            C24817Blu c24817Blu = new C24817Blu();
            c24817Blu.A00 = fbUserSession;
            c24817Blu.A04 = immutableListA0d;
            c24817Blu.A06 = str;
            c24817Blu.A03 = migColorSchemeA0V;
            c24817Blu.A0A = z;
            c24817Blu.A09 = z2;
            c24817Blu.A02 = c33899Fxo;
            c24817Blu.A01 = ge7;
            c24817Blu.A05 = num;
            c24817Blu.A08 = zA1X;
            c24817Blu.A07 = c187098rB;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c24817Blu);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        if (bundle != null) {
            this.A08 = bundle.getString(this.A0J);
        }
    }

    public ImmutableList A1X() {
        ImmutableList immutableListA0c;
        ImmutableList immutableListA0c2;
        ImmutableList.Builder builder;
        C30231EEc c30231EEc = this.A02;
        if (c30231EEc != null) {
            FhD fhD = this.A03;
            if (fhD == null || (builder = fhD.A02) == null || (immutableListA0c2 = builder.build()) == null) {
                immutableListA0c2 = C18N.A0c();
            }
            immutableListA0c = c30231EEc.A01(immutableListA0c2);
        } else {
            immutableListA0c = C18N.A0c();
        }
        ImmutableList.Builder builder2 = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableListA0c);
        while (c4ggA0e.hasNext()) {
            C5EG c5eg = (C5EG) c4ggA0e.next();
            Object objApply = c5eg.A01.apply(c5eg.A02);
            if (objApply != null) {
                builder2.add(objApply);
            }
        }
        return C1C4.A01(builder2);
    }

    @Override // p000X.InterfaceC36304HNf
    public void BTU(FbUserSession fbUserSession, C30236EEi c30236EEi, GLF glf, GE7 ge7, Integer num) {
        C18Q.A0W(c30236EEi, glf, num);
        this.A04 = ge7;
        ge7.A0H = this;
        this.A07 = num;
        this.A0C = c30236EEi;
        this.A0D = new C33899Fxo(glf);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1353569966);
        this.A0B = ECI.A0J(this);
        A02(this);
        LithoView lithoView = this.A0B;
        C0DX.A08(-2009078959, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(2029376718);
        super.onDestroy();
        GE7 ge7 = this.A04;
        if (ge7 != null) {
            ge7.A0H = null;
        }
        C30236EEi c30236EEi = this.A0C;
        if (c30236EEi != null) {
            c30236EEi.A01(__redex_internal_original_name, false);
        }
        C23122AxY c23122AxY = this.A05;
        if (c23122AxY != null) {
            c23122AxY.A00.A04();
        }
        this.A0D = null;
        this.A04 = null;
        this.A02 = null;
        this.A0C = null;
        C0DX.A08(1734047496, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = (C41331rM) AbstractC272018e.A05(68036);
        C30236EEi c30236EEi = this.A0C;
        this.A00 = c30236EEi != null ? C30236EEi.A00(c30236EEi, __redex_internal_original_name).A00 : null;
        C30236EEi c30236EEi2 = this.A0C;
        C30231EEc c30231EEc = c30236EEi2 != null ? C30236EEi.A00(c30236EEi2, __redex_internal_original_name).A01 : null;
        this.A02 = c30231EEc;
        if (c30231EEc != null) {
            c30231EEc.A00.A00.A08();
        }
        C30236EEi c30236EEi3 = this.A0C;
        if (c30236EEi3 != null) {
            c30236EEi3.A01(__redex_internal_original_name, true);
        }
        View view2 = this.mView;
        if (view2 != null) {
            C18P.A11(view2, AbstractC22361AkM.A0V(this));
        }
        AbstractC272018e.A05(68036);
        boolean zA0A = C41331rM.A0A();
        FbUserSession fbUserSession = this.A0E;
        if (AbstractC123785sD.A01(fbUserSession, zA0A)) {
            this.A06 = C0RG.A01;
            A02(this);
        } else {
            A01(this);
        }
        AbstractC165617oR.A19(this.A0G, fbUserSession, 0);
        if (C18N.A1X(C1CO.A03(), 72341615930383664L)) {
            C41331rM c41331rM = this.A01;
            GE7 ge7 = this.A04;
            C44811xz c44811xz = this.A00;
            String str = this.A08;
            if (ge7 != null && str != null && c44811xz != null && c41331rM != null) {
                UniversalMessageSearchRepositoryImpl universalMessageSearchRepositoryImpl = new UniversalMessageSearchRepositoryImpl();
                universalMessageSearchRepositoryImpl.A00 = fbUserSession;
                universalMessageSearchRepositoryImpl.A06 = str;
                universalMessageSearchRepositoryImpl.A02 = c41331rM;
                universalMessageSearchRepositoryImpl.A05 = ge7;
                universalMessageSearchRepositoryImpl.A01 = c44811xz;
                C273418w c273418wA0H = ECG.A0H();
                universalMessageSearchRepositoryImpl.A07 = true;
                universalMessageSearchRepositoryImpl.A08 = true;
                universalMessageSearchRepositoryImpl.A03 = new C35418Gri(fbUserSession, null, c41331rM, str, 1, C18N.A1X(C41321rL.A01(ECH.A0R(c273418wA0H)), 36320652932301439L));
                universalMessageSearchRepositoryImpl.A04 = new C35419Grj(fbUserSession, null, c41331rM, null, str, 1);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                DGU dgu = new DGU();
                dgu.A00 = universalMessageSearchRepositoryImpl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A05 = (C23122AxY) new ViewModelProvider(this, dgu).get(C23122AxY.class);
            }
        } else {
            GE7 ge72 = this.A04;
            C44811xz c44811xz2 = this.A00;
            C41331rM c41331rM2 = this.A01;
            String str2 = this.A08;
            if (ge72 != null && str2 != null && c44811xz2 != null && c41331rM2 != null) {
                C33900Fxp c33900Fxp = this.A0H;
                Integer num = this.A07;
                AbstractC22360AkL.A1P(c33900Fxp, num);
                C32166F3e c32166F3e = new C32166F3e();
                ((FhD) c32166F3e).A04 = str2;
                ((FhD) c32166F3e).A01 = ge72;
                ((FhD) c32166F3e).A00 = c44811xz2;
                ((FhD) c32166F3e).A03 = num;
                ((FhD) c32166F3e).A02 = ImmutableList.builder();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c32166F3e.A07 = str2;
                c32166F3e.A01 = c41331rM2;
                c32166F3e.A00 = fbUserSession;
                c32166F3e.A04 = c33900Fxp;
                C33896Fxl c33896Fxl = new C33896Fxl(c32166F3e);
                c32166F3e.A02 = c33896Fxl;
                C32165F3d c32165F3d = new C32165F3d();
                ((FhD) c32165F3d).A04 = str2;
                ((FhD) c32165F3d).A01 = ge72;
                ((FhD) c32165F3d).A00 = c44811xz2;
                ((FhD) c32165F3d).A03 = num;
                ((FhD) c32165F3d).A02 = ImmutableList.builder();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c32165F3d.A04 = str2;
                c32165F3d.A01 = c41331rM2;
                c32165F3d.A00 = fbUserSession;
                c32165F3d.A02 = c33896Fxl;
                c32165F3d.A05 = true;
                c32165F3d.A06 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c32166F3e.A03 = c32165F3d;
                c32166F3e.A05 = C18N.A0c();
                c32166F3e.A0A = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A03 = c32166F3e;
            }
        }
        FhD fhD = this.A03;
        if (fhD != null) {
            fhD.A01();
        }
        C23122AxY c23122AxY = this.A05;
        if (c23122AxY != null) {
            c23122AxY.A07 = true;
            AbstractC42681u7.A02(null, null, new C22411AlB(c23122AxY, null, 29), ViewModelKt.getViewModelScope(c23122AxY), 3);
        }
        GwR.A00(this, ECI.A0a(), 15);
        C21y c21y = (C21y) AbstractC29061Hl.A06(fbUserSession, 82163);
        C21y.A04(c21y);
        ECG.A1C(this, (LiveData) c21y.A0D.getValue(), new C22540AnK(this, 6), 27);
        C23122AxY c23122AxY2 = this.A05;
        if (c23122AxY2 != null) {
            AbstractC42681u7.A02(null, null, new C22556Anb(c23122AxY2, this, (InterfaceC09350Kg) null, 14), LifecycleKt.getCoroutineScope(getLifecycle()), 3);
        }
    }
}
