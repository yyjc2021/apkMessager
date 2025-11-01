package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.payments.auth.pin.model.FbpayPin;
import com.facebook.payments.auth.pin.model.PaymentPin;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;

/* renamed from: X.Mvu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48205Mvu {
    public Intent A01;
    public Bundle A02;
    public Bundle A03;
    public FbpayPin A04;
    public PaymentPin A05;
    public EnumC46577MGe A06;
    public EnumC46577MGe A07;
    public PaymentsLoggingSessionData A09;
    public PaymentItemType A0A;
    public String A0B;
    public String A0D;
    public String A0E;
    public PaymentsDecoratorParams A08 = new PaymentsDecoratorParams(PaymentsDecoratorAnimation.A01, null, null, null, null, null, false);
    public boolean A0G = true;
    public boolean A0F = false;
    public float A00 = -1.0f;
    public String A0C = "PIN";

    public C48205Mvu(EnumC46577MGe enumC46577MGe) {
        this.A06 = enumC46577MGe;
    }
}
