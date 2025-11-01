package p000X;

import android.os.SystemClock;

/* renamed from: X.4ki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C99434ki {
    public final InterfaceC12540aG A00;

    public C99434ki(InterfaceC12540aG interfaceC12540aG) {
        C24750yX.A0G(interfaceC12540aG, 1);
        this.A00 = interfaceC12540aG;
    }

    public final void A00(C99554ku c99554ku) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) this.A00, C1OD.A02, "iab_autofill_interaction");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("action", c99554ku.A00);
            c62112rgA00.A7f("context", c99554ku.A04);
            c62112rgA00.A7f("action_initiator", c99554ku.A01);
            c62112rgA00.A7f("event_status", c99554ku.A02);
            c62112rgA00.A7f("current_url", c99554ku.A0A);
            c62112rgA00.A7u("all_fields_v2", c99554ku.A0C);
            c62112rgA00.A6Z("available_fields_v2", c99554ku.A0F);
            c62112rgA00.A7u("requested_fields_v2", c99554ku.A0E);
            c62112rgA00.A7f(AnonymousClass000.A00(131), c99554ku.A08);
            c62112rgA00.A7f(AbstractC44809L6o.A00(426), c99554ku.A06);
            c62112rgA00.A6Z(AbstractC44809L6o.A00(399), c99554ku.A0H);
            c62112rgA00.A7f(AbstractC44809L6o.A00(526), c99554ku.A0B);
            c62112rgA00.A6Z("experiments", c99554ku.A0I);
            String str = c99554ku.A03;
            c62112rgA00.A6X("ad_id", str != null ? AbstractC18180ln.A0g(str) : null);
            c62112rgA00.A7f("form_type", c99554ku.A07);
            c62112rgA00.A7f("family_device_id", c99554ku.A05);
            c62112rgA00.A6Z("credential_status", c99554ku.A0G);
            c62112rgA00.A7f("origin_host", c99554ku.A09);
            c62112rgA00.A6X(ECE.A00(140), Long.valueOf(SystemClock.elapsedRealtime()));
            c62112rgA00.A7u("form_type_v2", c99554ku.A0D);
            c62112rgA00.A7f("checkout_id", null);
            c62112rgA00.A7f("navigation_id", null);
            c62112rgA00.Beo();
        }
    }
}
