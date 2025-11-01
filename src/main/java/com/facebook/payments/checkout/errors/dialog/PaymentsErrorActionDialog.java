package com.facebook.payments.checkout.errors.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.Button;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.payments.checkout.errors.model.CallToAction;
import com.facebook.payments.checkout.errors.model.PaymentsError;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.proxygen.TraceFieldType;
import java.util.BitSet;
import java.util.Locale;
import java.util.concurrent.Executor;
import p000X.AbstractC10760Rg;
import p000X.AbstractC119455kA;
import p000X.AbstractC165597oP;
import p000X.AbstractC165617oR;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44809L6o;
import p000X.AbstractC48312Ay;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.C06T;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C1E6;
import p000X.C1GB;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C34628Gce;
import p000X.C37893Hzj;
import p000X.C38048I5p;
import p000X.C41601rw;
import p000X.C41681s6;
import p000X.C48404N3c;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.DialogC37024HhJ;
import p000X.DialogInterfaceOnShowListenerC36994Hgi;
import p000X.ECH;
import p000X.ECJ;
import p000X.EnumC41571rt;
import p000X.EnumC46672MKy;
import p000X.GSD;
import p000X.IIH;
import p000X.III;
import p000X.ITN;
import p000X.IU0;
import p000X.JOD;
import p000X.KJX;
import p000X.NMB;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class PaymentsErrorActionDialog extends AbstractC48312Ay {
    public Context A00;
    public FbUserSession A01;
    public DialogC37024HhJ A02;
    public PaymentsError A03;
    public C34628Gce A04;
    public NMB A05;
    public PaymentsLoggingSessionData A06;
    public Integer A07;
    public String A08;
    public Executor A09;
    public GSD A0A;
    public LithoView A0B;
    public final JOD A0C = new JOD(this);

    private ITN A06(C41681s6 c41681s6, String str, boolean z, boolean z2) {
        ITN itn = new ITN();
        IIH iih = new IIH(itn, c41681s6, 0, 0);
        iih.A03 = new String[]{"fbUserSession", "maxMessageSize"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        iih.A02 = bitSetA1D;
        iih.A01 = itn;
        iih.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        ITN itn2 = iih.A01;
        itn2.A01 = fbUserSession;
        BitSet bitSet = iih.A02;
        bitSet.set(0);
        itn2.A04 = this.A08;
        itn2.A06 = z;
        itn2.A03 = str;
        itn2.A02 = this.A0C;
        itn2.A05 = z2;
        itn2.A00 = 200;
        bitSet.set(1);
        AbstractC88894Cm.A00(bitSet, iih.A03);
        iih.A0D();
        return iih.A01;
    }

    public static void A08(Button button, PaymentsErrorActionDialog paymentsErrorActionDialog, EnumC46672MKy enumC46672MKy, String str) {
        paymentsErrorActionDialog.A05.A07(paymentsErrorActionDialog.A06, paymentsErrorActionDialog.A03.A08, "error_flow_step");
        NMB nmb = paymentsErrorActionDialog.A05;
        PaymentsLoggingSessionData paymentsLoggingSessionData = paymentsErrorActionDialog.A06;
        String strA00 = AbstractC165597oP.A00(179);
        String str2 = enumC46672MKy.type;
        Locale locale = Locale.ROOT;
        nmb.A07(paymentsLoggingSessionData, AbstractC93734aB.A1B(locale, str2), strA00);
        paymentsErrorActionDialog.A05.A07(paymentsErrorActionDialog.A06, button.getText(), "cta_label");
        if (enumC46672MKy == EnumC46672MKy.A03) {
            paymentsErrorActionDialog.A05.A07(paymentsErrorActionDialog.A06, str != null ? str : "", "link");
        }
        paymentsErrorActionDialog.A05.A04(PaymentsFlowStep.A2X, paymentsErrorActionDialog.A06, AbstractC44809L6o.A00(64));
        int iOrdinal = enumC46672MKy.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw AbstractC10760Rg.A04("Unexpected paymentsErrorCallToActionType passed ", AbstractC93734aB.A1B(locale, enumC46672MKy.type));
                }
                int iIntValue = paymentsErrorActionDialog.A07.intValue();
                if (iIntValue == 0) {
                    AbstractC36436HSr.A14(paymentsErrorActionDialog.A00.getResources(), button, 2132023209);
                    Button button2 = paymentsErrorActionDialog.A02.A00.A0J;
                    button2.setEnabled(false);
                    AbstractC36436HSr.A10(paymentsErrorActionDialog.A00, button2, EnumC41571rt.A0a, C41601rw.A02);
                    A09(paymentsErrorActionDialog, C0RG.A01, null);
                    paymentsErrorActionDialog.A02.getWindow().clearFlags(131072);
                    paymentsErrorActionDialog.A02.getWindow().clearFlags(8);
                    paymentsErrorActionDialog.A02.getWindow().setSoftInputMode(4);
                    return;
                }
                if (iIntValue != 1 && iIntValue != 3) {
                    if (iIntValue == 4) {
                        A09(paymentsErrorActionDialog, C0RG.A0Y, null);
                        return;
                    }
                    return;
                }
                A09(paymentsErrorActionDialog, C0RG.A0C, null);
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, paymentsErrorActionDialog.A08, "user_note");
                PaymentsError paymentsError = paymentsErrorActionDialog.A03;
                String str3 = paymentsError.A08;
                C06T.A00(c06tA0Q, str3, "flow_step");
                C06T.A00(c06tA0Q, paymentsError.A01().mValue, AbstractC44809L6o.A00(514));
                C06T.A00(c06tA0Q, Integer.valueOf(paymentsError.A00), TraceFieldType.ErrorCode);
                PaymentsLoggingSessionData paymentsLoggingSessionData2 = paymentsErrorActionDialog.A06;
                C06T.A00(c06tA0Q, paymentsLoggingSessionData2.sessionId, "logging_id");
                paymentsErrorActionDialog.A05.A07(paymentsLoggingSessionData2, str3, "error_flow_step");
                paymentsErrorActionDialog.A05.A04(PaymentsFlowStep.A0R, paymentsErrorActionDialog.A06, "payflows_api_init");
                FbUserSession fbUserSession = paymentsErrorActionDialog.A01;
                AnonymousClass066.A00(fbUserSession);
                C24750yX.A0G(fbUserSession, 0);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C38048I5p.class, "PaymentsSrtJobMutation", null, "input", "fbandroid", 126808074, 384, 1217494446L, 1217494446L, false, true));
                C1OB c1obA02 = C1O9.A02(fbUserSession);
                AbstractC93734aB.A1N(c99824lLA02, 499241737444974L);
                C1E6.A0E(KJX.A01(paymentsErrorActionDialog, 15), AbstractC119455kA.A00(c1obA02.A04(c99824lLA02)), paymentsErrorActionDialog.A09);
                return;
            }
            AnonymousClass066.A00(str);
            paymentsErrorActionDialog.A0A.A05(paymentsErrorActionDialog.getContext(), str);
        }
        paymentsErrorActionDialog.A02.dismiss();
    }

    public static void A09(PaymentsErrorActionDialog paymentsErrorActionDialog, Integer num, String str) {
        LithoView lithoView;
        C1GB c1gbA06;
        C41681s6 c41681s6A0j = AbstractC36437HSs.A0j(paymentsErrorActionDialog);
        paymentsErrorActionDialog.A07 = num;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            lithoView = paymentsErrorActionDialog.A0B;
            III iiiA05 = IU0.A05(c41681s6A0j);
            FbUserSession fbUserSession = paymentsErrorActionDialog.A01;
            AnonymousClass066.A00(fbUserSession);
            IU0 iu0 = iiiA05.A01;
            iu0.A00 = fbUserSession;
            BitSet bitSet = iiiA05.A02;
            bitSet.set(0);
            iu0.A01 = paymentsErrorActionDialog.A03;
            bitSet.set(1);
            AbstractC88894Cm.A00(bitSet, iiiA05.A03);
            iiiA05.A0D();
            c1gbA06 = iiiA05.A01;
        } else if (iIntValue == 1) {
            lithoView = paymentsErrorActionDialog.A0B;
            c1gbA06 = paymentsErrorActionDialog.A06(c41681s6A0j, null, false, false);
        } else if (iIntValue == 2) {
            lithoView = paymentsErrorActionDialog.A0B;
            c1gbA06 = paymentsErrorActionDialog.A06(c41681s6A0j, null, false, true);
        } else {
            if (iIntValue != 3) {
                LithoView lithoView2 = paymentsErrorActionDialog.A0B;
                String string = paymentsErrorActionDialog.A00.getResources().getString(2132021268);
                if (str == null) {
                    str = paymentsErrorActionDialog.A00.getResources().getString(2132021267);
                }
                C48404N3c c48404N3c = new C48404N3c();
                c48404N3c.A03(string);
                c48404N3c.A02(str);
                PaymentsError paymentsError = new PaymentsError(c48404N3c);
                III iiiA052 = IU0.A05(c41681s6A0j);
                FbUserSession fbUserSession2 = paymentsErrorActionDialog.A01;
                AnonymousClass066.A00(fbUserSession2);
                IU0 iu02 = iiiA052.A01;
                iu02.A00 = fbUserSession2;
                BitSet bitSet2 = iiiA052.A02;
                bitSet2.set(0);
                iu02.A01 = paymentsError;
                bitSet2.set(1);
                AbstractC88894Cm.A00(bitSet2, iiiA052.A03);
                iiiA052.A0D();
                lithoView2.A10(iiiA052.A01);
                paymentsErrorActionDialog.A02.A00.A0J.setVisibility(8);
                AbstractC36436HSr.A14(paymentsErrorActionDialog.A00.getResources(), paymentsErrorActionDialog.A02.A00.A0H, 2132029486);
                paymentsErrorActionDialog.A07 = num;
            }
            String string2 = paymentsErrorActionDialog.A00.getResources().getString(2132021265);
            lithoView = paymentsErrorActionDialog.A0B;
            c1gbA06 = paymentsErrorActionDialog.A06(c41681s6A0j, string2, true, false);
        }
        lithoView.A10(c1gbA06);
        paymentsErrorActionDialog.A07 = num;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) throws Resources.NotFoundException {
        A09(this, C0RG.A00, null);
        CallToAction callToActionA00 = this.A03.A00();
        C37893Hzj c37893Hzj = new C37893Hzj(getContext());
        c37893Hzj.A09(this.A0B);
        String string = callToActionA00.A01;
        if (AbstractC29281Ij.A0A(string)) {
            string = this.A00.getResources().getString(2132021607);
        }
        c37893Hzj.A08(null, string);
        CallToAction callToAction = this.A03.A02;
        if (callToAction != null) {
            c37893Hzj.A06(null, callToAction.A01);
        }
        DialogC37024HhJ dialogC37024HhJA00 = c37893Hzj.A00();
        this.A02 = dialogC37024HhJA00;
        dialogC37024HhJA00.setOnShowListener(new DialogInterfaceOnShowListenerC36994Hgi(this, 3));
        return this.A02;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-306255471);
        super.onCreate(bundle);
        this.A01 = ECJ.A09(this);
        this.A07 = C0RG.A00;
        this.A03 = (PaymentsError) requireArguments().getParcelable(AbstractC44809L6o.A00(411));
        this.A06 = (PaymentsLoggingSessionData) requireArguments().getParcelable(AbstractC44809L6o.A00(412));
        this.A0B = ECH.A0E(this);
        this.A00 = requireContext();
        this.A0A = (GSD) C272118f.A01(101175);
        this.A05 = (NMB) C272118f.A01(132002);
        this.A04 = (C34628Gce) AbstractC165617oR.A0l(this, 98753);
        this.A09 = ECH.A17();
        C0DX.A08(-1917322144, iA02);
    }
}
