package com.facebook.payments.p2m.intents;

import p000X.AbstractC18500mL;
import p000X.C14000cq;
import p000X.ECK;
import p000X.ECL;

/* loaded from: classes7.dex */
public final class P2mIntentHandler {
    public final AbstractC18500mL A00;
    public final AbstractC18500mL A01;
    public final AbstractC18500mL A02;
    public final AbstractC18500mL A03;
    public final AbstractC18500mL A04;
    public final AbstractC18500mL A05;
    public final AbstractC18500mL A06;
    public final AbstractC18500mL A07;

    public P2mIntentHandler() {
        C14000cq c14000cq = new C14000cq();
        c14000cq.A05("fb-messenger");
        c14000cq.A03("messaging_commerce");
        this.A07 = ECK.A0g(c14000cq, "/offsite_bank_transfer/");
        this.A06 = ECK.A0g(ECL.A08("fb-messenger", "messaging_commerce"), "/attach_receipt/");
        this.A05 = ECK.A0g(ECL.A08("fb-messenger", "messaging_commerce"), "/informational_message_bottom_sheet/");
        this.A01 = ECK.A0g(ECL.A08("fb-messenger", "messaging_commerce"), "/async_controller/");
        this.A02 = ECK.A0g(ECL.A08("fb-messenger", "messaging_commerce"), "/checkout/");
        this.A03 = ECK.A0g(ECL.A08("fb-messenger", "messaging_commerce"), "/order_details/");
        this.A00 = ECK.A0g(ECL.A08("fb-messenger", "messaging_commerce"), "/app_switch/");
        this.A04 = ECK.A0g(ECL.A08("fb-messenger", "messaging_commerce"), "/donation/");
    }
}
