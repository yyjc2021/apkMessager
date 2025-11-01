package p000X;

import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.3Pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC71343Pu implements C4LR {
    public String A00;

    public OperationResult A00(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A01(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A02(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A03(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A04(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A05(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A06(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A07(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A08(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A09(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A0A(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A0B(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A0C(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A0D(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A0E(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A0F(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A0G(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A0H(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A0I(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A0J(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A0K(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public OperationResult A0L(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    public abstract OperationResult A0M(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0N(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0O(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0P(C4G0 c4g0, C1NL c1nl);

    @Override // p000X.C4LR
    public OperationResult BQg(C4G0 c4g0, C1NL c1nl) {
        OperationResult operationResultBQf;
        int i;
        C02M.A05(this.A00, 1931125274);
        try {
            String str = c1nl.A06;
            if ("fetch_payment_cards".equals(str)) {
                operationResultBQf = A0B(c4g0, c1nl);
                i = 1379064113;
            } else if ("fetch_transaction_payment_card".equals(str)) {
                operationResultBQf = A0F(c4g0, c1nl);
                i = -575477586;
            } else if ("fetch_payment_transaction".equals(str)) {
                operationResultBQf = A0O(c4g0, c1nl);
                i = 832386986;
            } else if ("fetch_transaction_list".equals(str)) {
                operationResultBQf = A0E(c4g0, c1nl);
                i = 1828712993;
            } else if ("fetch_more_transactions".equals(str)) {
                operationResultBQf = A09(c4g0, c1nl);
                i = 1858931417;
            } else if ("decline_payment".equals(str)) {
                operationResultBQf = A05(c4g0, c1nl);
                i = 1464708296;
            } else if ("add_payment_card".equals(str)) {
                operationResultBQf = A00(c4g0, c1nl);
                i = -212488004;
            } else if ("edit_payment_card".equals(str)) {
                operationResultBQf = A08(c4g0, c1nl);
                i = 514556269;
            } else if ("delete_payment_card".equals(str)) {
                operationResultBQf = A07(c4g0, c1nl);
                i = -1541055294;
            } else if ("set_primary_payment_card".equals(str)) {
                operationResultBQf = A0K(c4g0, c1nl);
                i = 487669773;
            } else if ("fetch_p2p_send_eligibility".equals(str)) {
                operationResultBQf = A0P(c4g0, c1nl);
                i = 970682289;
            } else if ("fetch_primary_email_address".equals(str)) {
                operationResultBQf = A0C(c4g0, c1nl);
                i = -2086190613;
            } else if ("send_campaign_payment_message".equals(str)) {
                operationResultBQf = A0J(c4g0, c1nl);
                i = 952569454;
            } else if ("money_penny_place_order".equals(str)) {
                operationResultBQf = A0H(c4g0, c1nl);
                i = 614013350;
            } else if ("mc_place_order".equals(str)) {
                operationResultBQf = A0G(c4g0, c1nl);
                i = -1888748839;
            } else if ("verify_payment".equals(str)) {
                operationResultBQf = A0L(c4g0, c1nl);
                i = 2125102863;
            } else if ("create_payment_request".equals(str)) {
                operationResultBQf = A04(c4g0, c1nl);
                i = -200274374;
            } else if ("create_group_request".equals(str)) {
                operationResultBQf = A03(c4g0, c1nl);
                i = -401015871;
            } else if ("fetch_payment_request".equals(str)) {
                operationResultBQf = A0M(c4g0, c1nl);
                i = -662721480;
            } else if ("fetch_payment_requests".equals(str)) {
                operationResultBQf = A0N(c4g0, c1nl);
                i = -997859977;
            } else if ("decline_payment_request".equals(str)) {
                operationResultBQf = A06(c4g0, c1nl);
                i = -1838356957;
            } else if ("cancel_payment_request".equals(str)) {
                operationResultBQf = A01(c4g0, c1nl);
                i = -1934073805;
            } else if ("cancel_payment_transaction".equals(str)) {
                operationResultBQf = A02(c4g0, c1nl);
                i = 957897764;
            } else if ("mutate_payment_platform_context".equals(str)) {
                operationResultBQf = A0I(c4g0, c1nl);
                i = -709783256;
            } else if ("fetch_themes_and_gift_wraps".equals(str)) {
                operationResultBQf = A0D(c4g0, c1nl);
                i = 241176367;
            } else if ("fetch_payment_account_enabled_status".equals(str)) {
                operationResultBQf = A0A(c4g0, c1nl);
                i = -1533996783;
            } else {
                operationResultBQf = c4g0.BQf(c1nl);
                i = 321104325;
            }
            C02M.A00(i);
            return operationResultBQf;
        } catch (Throwable th) {
            C02M.A00(1231072768);
            throw th;
        }
    }
}
