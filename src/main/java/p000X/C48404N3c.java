package p000X;

import com.facebook.payments.checkout.errors.model.CallToAction;
import com.facebook.payments.model.PaymentItemType;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.N3c */
/* loaded from: classes9.dex */
public final class C48404N3c {
    public int A00;
    public CallToAction A01;
    public CallToAction A02;
    public EnumC46669MKv A03;
    public PaymentItemType A04;
    public String A07;
    public Set A09 = AnonymousClass001.A0x();
    public String A05 = "";
    public String A06 = "";
    public String A08 = "";

    public void A00(CallToAction callToAction) {
        this.A01 = callToAction;
        C2N6.A07(callToAction, "primaryCta");
        if (this.A09.contains("primaryCta")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A09);
        this.A09 = hashSetA0y;
        hashSetA0y.add("primaryCta");
    }

    public void A01(PaymentItemType paymentItemType) {
        this.A04 = paymentItemType;
        C2N6.A07(paymentItemType, "paymentItemType");
        if (this.A09.contains("paymentItemType")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A09);
        this.A09 = hashSetA0y;
        hashSetA0y.add("paymentItemType");
    }

    public void A02(String str) {
        this.A05 = str;
        C2N6.A07(str, "errorDescription");
    }

    public void A03(String str) {
        this.A06 = str;
        C2N6.A07(str, "errorTitle");
    }
}
