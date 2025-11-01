package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.dialog.PaymentsConfirmDialogFragment;
import com.facebook.payments.p2p.model.verification.ScreenData;
import com.facebook.payments.p2p.model.verification.UserInput;
import com.facebook.payments.p2p.service.model.verification.VerifyPaymentParams;
import com.facebook.payments.p2p.verification.PaymentRiskVerificationActivity;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class LT3 extends C62082rd {
    public static final String __redex_internal_original_name = "PaymentRiskVerificationControllerFragment";
    public FbUserSession A00;
    public EnumC46601MHj A01;
    public ScreenData A02;
    public MPF A03;
    public C47956Mr7 A04;
    public C37430HqV A05;
    public String A06;
    public String A07;
    public String A08;
    public ListenableFuture A09;
    public Executor A0A;
    public InterfaceC12750aj A0B;
    public final NjN A0F = AbstractC44814L6t.A0b();
    public final C0M4 A0C = AbstractC44811L6q.A0E();
    public final C6UO A0E = AbstractC36440HSv.A0Q();
    public final HQK A0D = new NvK(this, 6);

    public static void A01(Parcelable parcelable, Fragment fragment) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("screen_data", parcelable);
        fragment.setArguments(bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(EnumC46601MHj enumC46601MHj, LT3 lt3) {
        String string;
        C0A7 c0a7A0F;
        String string2;
        Fragment lSl;
        String str;
        C0X0 childFragmentManager;
        ScreenData screenData;
        switch (lt3.A01) {
            case INTRODUCTION:
                ScreenData screenData2 = lt3.A02;
                String str2 = lt3.A08;
                lSl = new LSq();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("screen_data", screenData2);
                bundleA0G.putString("transaction_id", str2);
                lSl.setArguments(bundleA0G);
                str = "risk_introduction_fragment_tag";
                childFragmentManager = lt3.getChildFragmentManager();
                if (childFragmentManager.A0a(str) != null || (screenData = lt3.A02) == null || screenData.mPreviousAttemptFailed) {
                    c0a7A0F = ECF.A0F(childFragmentManager);
                    c0a7A0F.A0T(lSl, str, R.id._name_removed__res_0x7f0b133a);
                    c0a7A0F.A06();
                    break;
                }
                break;
            case REQUEST_CC_CVV:
                ScreenData screenData3 = lt3.A02;
                lSl = new LSr();
                A01(screenData3, lSl);
                str = "risk_security_code_fragment_tag";
                childFragmentManager = lt3.getChildFragmentManager();
                if (childFragmentManager.A0a(str) != null) {
                    break;
                }
                c0a7A0F = ECF.A0F(childFragmentManager);
                c0a7A0F.A0T(lSl, str, R.id._name_removed__res_0x7f0b133a);
                c0a7A0F.A06();
                break;
            case REQUEST_CC_FIRST_SIX:
                ScreenData screenData4 = lt3.A02;
                lSl = new LSn();
                A01(screenData4, lSl);
                str = "risk_card_first_six_fragment_tag";
                childFragmentManager = lt3.getChildFragmentManager();
                if (childFragmentManager.A0a(str) != null) {
                }
                c0a7A0F = ECF.A0F(childFragmentManager);
                c0a7A0F.A0T(lSl, str, R.id._name_removed__res_0x7f0b133a);
                c0a7A0F.A06();
                break;
            case REQUEST_LEGAL_NAME:
                ScreenData screenData5 = lt3.A02;
                lSl = new LSx();
                A01(screenData5, lSl);
                str = "risk_legal_name_birthday_fragment_tag";
                childFragmentManager = lt3.getChildFragmentManager();
                if (childFragmentManager.A0a(str) != null) {
                }
                c0a7A0F = ECF.A0F(childFragmentManager);
                c0a7A0F.A0T(lSl, str, R.id._name_removed__res_0x7f0b133a);
                c0a7A0F.A06();
                break;
            case REQUEST_SSN_LAST_FOUR:
                lSl = new LSl();
                str = "risk_last_4_ssn_fragment_tag";
                childFragmentManager = lt3.getChildFragmentManager();
                if (childFragmentManager.A0a(str) != null) {
                }
                c0a7A0F = ECF.A0F(childFragmentManager);
                c0a7A0F.A0T(lSl, str, R.id._name_removed__res_0x7f0b133a);
                c0a7A0F.A06();
                break;
            case PENDING_MANUAL_REVIEW:
            default:
                A03(lt3);
                break;
            case FAILURE:
                C6UO c6uo = lt3.A0E;
                AnonymousClass066.A00(lt3.A00);
                MZp mZpA04 = C45074LNr.A04("fail");
                mZpA04.A01(MLA.A0Y);
                if (enumC46601MHj != null && (string2 = enumC46601MHj.toString()) != null) {
                    mZpA04.A00.A0E("risk_step", string2);
                }
                mZpA04.A08(lt3.A08);
                c6uo.A06(mZpA04);
                C0X0 childFragmentManager2 = lt3.getChildFragmentManager();
                if (childFragmentManager2.A0a("risk_failure_fragment_tag") == null) {
                    c0a7A0F = ECF.A0F(childFragmentManager2);
                    ScreenData screenData6 = lt3.A02;
                    LSk lSk = new LSk();
                    A01(screenData6, lSk);
                    c0a7A0F.A0R(lSk, "risk_failure_fragment_tag");
                    c0a7A0F.A06();
                    break;
                }
                break;
            case SUCCESS:
                C6UO c6uo2 = lt3.A0E;
                AnonymousClass066.A00(lt3.A00);
                MZp mZpA042 = C45074LNr.A04("success");
                mZpA042.A01(MLA.A0Y);
                mZpA042.A08(lt3.A08);
                c6uo2.A06(mZpA042);
                AnonymousClass066.A00(lt3.A02.mSenderShortName);
                AnonymousClass066.A00(lt3.A02.mCardIssuer);
                C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(AbstractC44810L6p.A04(lt3, lt3.A02.mCardLastFour));
                c37893HzjA0T.A0B(lt3.getString(2132031876));
                MPF mpf = lt3.A03;
                AnonymousClass066.A00(mpf);
                if (AbstractC44811L6q.A0k(mpf.A00).equals(lt3.A07)) {
                    ScreenData screenData7 = lt3.A02;
                    string = lt3.getString(2132031874, screenData7.mSenderShortName, screenData7.mCardIssuer, screenData7.mCardLastFour);
                } else {
                    string = lt3.getString(2132031875);
                }
                c37893HzjA0T.A0A(string);
                c37893HzjA0T.A0D(DialogInterfaceOnClickListenerC48749NQv.A01(lt3, 56), 2132021612);
                AbstractC44810L6p.A1E(c37893HzjA0T);
                break;
        }
    }

    public static void A03(LT3 lt3) {
        PaymentsConfirmDialogFragment paymentsConfirmDialogFragmentA06 = (PaymentsConfirmDialogFragment) lt3.getChildFragmentManager().A0a("msite_dialog_fragment_tag");
        if (paymentsConfirmDialogFragmentA06 == null) {
            String string = lt3.getString(2132031879);
            MPF mpf = lt3.A03;
            AnonymousClass066.A00(mpf);
            paymentsConfirmDialogFragmentA06 = PaymentsConfirmDialogFragment.A06(string, lt3.getString(AbstractC44811L6q.A0k(mpf.A00).equals(lt3.A07) ? 2132031877 : 2132031878), lt3.getString(2132021598), lt3.getString(2132021593));
            paymentsConfirmDialogFragmentA06.A0x(lt3.getChildFragmentManager(), "msite_dialog_fragment_tag");
            C45068LNl c45068LNlA00 = C45068LNl.A00(AbstractC44810L6p.A09(lt3.A0C));
            MPF mpf2 = lt3.A03;
            AnonymousClass066.A00(mpf2);
            C45075LNs.A06(c45068LNlA00, "p2p_mobile_browser_risk_confirm", AbstractC44811L6q.A0k(mpf2.A00).equals(lt3.A07) ? "p2p_receive" : "p2p_send");
        }
        paymentsConfirmDialogFragmentA06.A00 = lt3.A0D;
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = ECJ.A09(this);
    }

    public void A1X(UserInput userInput, String str) {
        if (AbstractC85763z2.A02(this.A09)) {
            return;
        }
        if (this.A06 != null) {
            A03(this);
            return;
        }
        if (this.A01 != null) {
            C6UO c6uo = this.A0E;
            AnonymousClass066.A00(this.A00);
            MZp mZpA04 = C45074LNr.A04("next_click");
            mZpA04.A01(MLA.A0Y);
            String string = this.A01.toString();
            if (string != null) {
                mZpA04.A00.A0E("risk_step", string);
            }
            mZpA04.A08(this.A08);
            c6uo.A06(mZpA04);
        }
        this.A05.A0x(getChildFragmentManager(), "show_risk_controller_fragment_tag");
        NjN njN = this.A0F;
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        String str2 = this.A08;
        EnumC46601MHj enumC46601MHj = this.A01;
        String strName = enumC46601MHj == null ? null : enumC46601MHj.name();
        InterfaceC12750aj interfaceC12750aj = this.A0B;
        AnonymousClass066.A00(interfaceC12750aj);
        String strA0k = AbstractC44811L6q.A0k(interfaceC12750aj);
        VerifyPaymentParams verifyPaymentParams = new VerifyPaymentParams();
        verifyPaymentParams.A03 = str2;
        verifyPaymentParams.A02 = strName;
        verifyPaymentParams.A00 = userInput;
        verifyPaymentParams.A01 = str;
        verifyPaymentParams.A04 = strA0k;
        Bundle bundleA07 = ECG.A07();
        bundleA07.putParcelable("verifyPaymentParams", verifyPaymentParams);
        C2AH c2ahA02 = C2AA.A02(new L7T(njN, 39), NjN.A01(bundleA07, fbUserSession, njN, C18M.A00(2221)), njN.A0E);
        this.A09 = c2ahA02;
        C1E6.A0E(new C45224La8(this, 0), c2ahA02, this.A0A);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00e9  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityCreated(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(-1977499728);
        super.onActivityCreated(bundle);
        this.A0B = new C44858L8u(getContext(), this, 10);
        this.A0A = ECH.A17();
        this.A04 = (C47956Mr7) AbstractC272018e.A05(132058);
        this.A03 = (MPF) AbstractC22356AkH.A0l(this, 132183);
        C45068LNl c45068LNlA00 = C45068LNl.A00(AbstractC44810L6p.A09(this.A0C));
        MPF mpf = this.A03;
        AnonymousClass066.A00(mpf);
        C45075LNs.A06(c45068LNlA00, "p2p_initiate_risk", AbstractC44811L6q.A0k(mpf.A00).equals(this.A07) ? "p2p_receive" : "p2p_send");
        this.A05 = C37430HqV.A05("", 2132031869, 0, false, false);
        Bundle bundle2 = this.mArguments;
        AnonymousClass066.A00(bundle2);
        this.A08 = bundle2.getString("transaction_id");
        this.A07 = this.mArguments.getString("recipient_id");
        if (bundle == null) {
            C6UO c6uo = this.A0E;
            AnonymousClass066.A00(this.A00);
            MZp mZpA04 = C45074LNr.A04("init");
            mZpA04.A01(MLA.A0Y);
            mZpA04.A08(this.A08);
            c6uo.A06(mZpA04);
        }
        AnonymousClass066.A00(this.A00);
        if ("msite".equals(C18N.A0v(C1CO.A08(), 36873462467592249L))) {
            A03(this);
            i = 992972854;
        } else if (bundle != null) {
            this.A01 = (EnumC46601MHj) bundle.getSerializable("risk_screen");
            this.A02 = (ScreenData) bundle.getParcelable("screen_data");
            this.A06 = bundle.getString("fallback_uri");
            if (this.A01 == null || this.A02 == null) {
                A1X(null, null);
                i = 371337587;
            } else {
                A02(null, this);
                i = -2083960959;
            }
        }
        C0DX.A08(i, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(665338326);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e060d);
        C0DX.A08(-1131736297, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putSerializable("risk_screen", this.A01);
        bundle.putParcelable("screen_data", this.A02);
        bundle.putString("fallback_uri", this.A06);
        super.onSaveInstanceState(bundle);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Object context = getContext();
        AnonymousClass066.A00(context);
        ((PaymentRiskVerificationActivity) ((OS0) context)).A00.A0F().clear();
    }
}
