package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.viewstate.ViewState;
import com.facebook.quicklog.reliability.UserFlowLogger;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.DAm */
/* loaded from: classes6.dex */
public final class C27856DAm {
    public Context A00;
    public CL3 A01;
    public FbUserSession A02;
    public C23J A03;
    public C23J A04;
    public C23J A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C27535Cwr A0C;
    public C27130CpM A0D;
    public DMR A0E;
    public EnumC25999CMt A0F;
    public String A0G;
    public String A0H;
    public InterfaceC17500kW A0I;
    public C0WC A0J;
    public C0WC A0K;

    private final void A00() {
        A03(false);
        C22G c22gA0G = AbstractC22357AkI.A0G(this.A09);
        C23J c23j = this.A03;
        c22gA0G.A01(c23j, AbstractC22360AkL.A0m(c23j.getValue()));
        this.A0G = "";
        this.A0H = "";
        A02(this, C18N.A0t(this.A00, 2132023600));
        this.A0C.A00("PIN_CODE_DOESNT_MATCH");
    }

    public static final void A01(C27856DAm c27856DAm) {
        c27856DAm.A0H = "";
        AbstractC22357AkI.A0G(c27856DAm.A09).A01(c27856DAm.A04, ViewState.NoError.A00);
        AbstractC22353AkE.A1C(AbstractC22357AkI.A0G(c27856DAm.A09), c27856DAm.A05, false);
        AbstractC22357AkI.A0G(c27856DAm.A09).A01(c27856DAm.A03, 0);
        AbstractC22356AkH.A1U(c27856DAm.A0K, 0);
        c27856DAm.A0G = "";
    }

    public static final void A02(C27856DAm c27856DAm, String str) {
        C22G c22gA0G = AbstractC22357AkI.A0G(c27856DAm.A09);
        C23J c23j = c27856DAm.A04;
        C24750yX.A0G(str, 1);
        ViewState.SomeError someError = new ViewState.SomeError();
        someError.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c22gA0G.A01(c23j, someError);
    }

    private final void A03(boolean z) {
        AbstractC22353AkE.A1C(AbstractC22357AkI.A0G(this.A09), this.A05, z);
        if (z) {
            this.A0C.A00("PIN_CODE_SETUP_CONFIRM_SCREEN");
        }
        this.A0G = "";
    }

    public static boolean A04(HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment) {
        return ((Boolean) hsmPinCodeSetupBaseFragment.A1p().A05.getValue()).booleanValue();
    }

    public static boolean A05(HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment) {
        return C24750yX.areEqual(hsmPinCodeSetupBaseFragment.A1p().A04.getValue(), ViewState.Loading.A00);
    }

    public final String A06() {
        ViewState viewState = (ViewState) this.A04.getValue();
        if (viewState instanceof ViewState.SomeError) {
            return ((ViewState.SomeError) viewState).A00;
        }
        if (viewState instanceof ViewState.LockedOutError) {
            return ((ViewState.LockedOutError) viewState).A00;
        }
        if (viewState instanceof ViewState.RequestLimitError) {
            return ((ViewState.RequestLimitError) viewState).A02;
        }
        return null;
    }

    public final void A07(String str) {
        this.A0C.A00("PIN_CODE_REGISTER_API_START");
        C27991DHn.A00(TUy.A04((TUy) C273418w.A0D(this.A0B), this.A01, str, AbstractC22361AkM.A0s(this.A0A)), this, 6);
    }

    public final void A08(String str, Function0 function0) {
        this.A0C.A00(!AbstractC22359AkK.A1U(this.A05) ? "PIN_CODE_SETUP_SUBMIT" : "PIN_CODE_SETUP_CONFIRM_CLICK");
        function0.invoke();
        if (!AbstractC22359AkK.A1U(this.A05)) {
            this.A0H = str;
            A03(true);
            AbstractC22357AkI.A0G(this.A09).A01(this.A04, ViewState.NoError.A00);
            return;
        }
        if (!C24750yX.areEqual(this.A0H, str)) {
            A00();
            return;
        }
        Object value = this.A04.getValue();
        ViewState.Loading loading = ViewState.Loading.A00;
        if (C24750yX.areEqual(value, loading)) {
            return;
        }
        EnumC25999CMt enumC25999CMt = this.A0F;
        if (enumC25999CMt == null) {
            C24750yX.A0O("entryPoint");
            throw C0RU.createAndThrow();
        }
        if (enumC25999CMt != EnumC25999CMt.A0g) {
            DMR dmr = this.A0E;
            FbUserSession fbUserSession = this.A02;
            dmr.A03(fbUserSession, "FAILURE_REASON", "RESET_BACKUP");
            dmr.A02(fbUserSession, "RESET_BACKUP");
        }
        C27130CpM c27130CpM = this.A0D;
        FbUserSession fbUserSession2 = this.A02;
        EnumC25999CMt enumC25999CMt2 = EnumC25999CMt.A0L;
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c27130CpM.A01);
        long j = c27130CpM.A00;
        String string = enumC25999CMt2.toString();
        AbstractC22355AkG.A1T(userFlowLoggerA0O, string, j, false);
        AbstractC93744aC.A0O(c27130CpM.A01).flowAnnotateWithCrucialData(j, "ENTRY_POINT", string);
        AbstractC22357AkI.A0G(this.A09).A01(this.A04, loading);
        C27535Cwr c27535Cwr = this.A0C;
        CLG clg = CLG.A05;
        C24750yX.A0G(fbUserSession2, 0);
        if (!c27535Cwr.A00) {
            c27535Cwr.A02.A06(clg);
        }
        C22A.A00(AbstractC22358AkJ.A0M(this.A08)).A04(new C27982DHe(str, this, 0));
    }

    public final void A09(String str, Function0 function0) {
        this.A0C.A00(!AbstractC22359AkK.A1U(this.A05) ? "PIN_CODE_SETUP_SUBMIT" : "PIN_CODE_SETUP_CONFIRM_CLICK");
        if (function0 != null) {
            function0.invoke();
        }
        if (!AbstractC22359AkK.A1U(this.A05)) {
            this.A0H = str;
            A03(true);
            AbstractC22357AkI.A0G(this.A09).A01(this.A04, ViewState.NoError.A00);
            return;
        }
        if (!C24750yX.areEqual(this.A0H, str)) {
            A00();
            return;
        }
        Object value = this.A04.getValue();
        ViewState.Loading loading = ViewState.Loading.A00;
        if (C24750yX.areEqual(value, loading)) {
            return;
        }
        AbstractC22357AkI.A0G(this.A09).A01(this.A04, loading);
        C27535Cwr c27535Cwr = this.A0C;
        FbUserSession fbUserSession = this.A02;
        CLG clg = CLG.A05;
        C24750yX.A0G(fbUserSession, 0);
        if (!c27535Cwr.A00) {
            c27535Cwr.A02.A06(clg);
        }
        A07(str);
    }
}
