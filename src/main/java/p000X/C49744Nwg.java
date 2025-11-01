package p000X;

import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.picker.model.CoreClientData;
import com.facebook.payments.picker.model.PickerRunTimeData;
import com.facebook.payments.picker.model.PickerScreenAnalyticsParams;
import com.facebook.payments.picker.model.SimplePickerRunTimeData;

/* renamed from: X.Nwg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49744Nwg implements OUQ {
    public final /* synthetic */ C45149LTd A00;

    public C49744Nwg(C45149LTd c45149LTd) {
        this.A00 = c45149LTd;
    }

    @Override // p000X.OUQ
    public void BzN(CoreClientData coreClientData) {
        String str;
        C45149LTd c45149LTd = this.A00;
        AbstractC46957MYb abstractC46957MYb = c45149LTd.A08;
        SimplePickerRunTimeData simplePickerRunTimeData = (SimplePickerRunTimeData) c45149LTd.A0A;
        C47818Mol c47818Mol = abstractC46957MYb.A00;
        PickerRunTimeData pickerRunTimeDataA00 = abstractC46957MYb.A00(coreClientData, simplePickerRunTimeData.A01, simplePickerRunTimeData.A02, simplePickerRunTimeData.A03);
        C45149LTd c45149LTd2 = c47818Mol.A00;
        c45149LTd2.A0A = pickerRunTimeDataA00;
        C45149LTd.A03(c45149LTd2);
        AnonymousClass066.A00(c45149LTd.A0B.B5Y().analyticsParams);
        PickerScreenAnalyticsParams pickerScreenAnalyticsParams = c45149LTd.A0B.B5Y().analyticsParams;
        PaymentsFlowStep paymentsFlowStep = pickerScreenAnalyticsParams.paymentsFlowStep;
        if (paymentsFlowStep != PaymentsFlowStep.A2B) {
            str = paymentsFlowStep == PaymentsFlowStep.A2A ? "client_load_stars_success" : "client_load_recurringpayments_success";
            c45149LTd.A0C = false;
        }
        if (c45149LTd.A0C) {
            C95914eP.A07().A00().Beu(str, AbstractC104534v3.A04(AbstractC47315Mg3.A00(pickerScreenAnalyticsParams.paymentsLoggingSessionData)));
        }
        c45149LTd.A0C = false;
    }
}
