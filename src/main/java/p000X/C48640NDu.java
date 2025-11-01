package p000X;

import com.facebook.nativetemplates.p080fb.action.zeroopenzeroratedcheckoutv2.OpenZeroRatedCheckoutActivity;
import java.util.concurrent.TimeUnit;

/* renamed from: X.NDu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48640NDu {
    public long A00;
    public long A01;
    public long A02;
    public C273418w A03;
    public C273418w A04;
    public C47785MoD A05;
    public Integer A06;
    public boolean A07;

    public static final void A00(C48640NDu c48640NDu) {
        if (c48640NDu.A07) {
            return;
        }
        if (c48640NDu.A00 > System.currentTimeMillis()) {
            AbstractC93754aD.A0z(c48640NDu.A03).schedule(new O9F(c48640NDu), c48640NDu.A01, TimeUnit.SECONDS);
        } else {
            A01(c48640NDu, c48640NDu.A06 == C0RG.A01 ? C0RG.A0N : C0RG.A0Y);
        }
    }

    public static final void A01(C48640NDu c48640NDu, Integer num) {
        C47785MoD c47785MoD;
        String str;
        Integer num2 = c48640NDu.A06;
        c48640NDu.A06 = num;
        if (num2 == num || (c47785MoD = c48640NDu.A05) == null) {
            return;
        }
        C24750yX.A0G(num, 0);
        OpenZeroRatedCheckoutActivity openZeroRatedCheckoutActivity = c47785MoD.A00;
        switch (num.intValue()) {
            case 1:
                str = "SUCCESS";
                break;
            case 2:
                str = "FAILURE";
                break;
            case 3:
                str = "DISABLED_LAST_SUCCESS";
                break;
            default:
                str = "DISABLED_LAST_FAILURE";
                break;
        }
        OpenZeroRatedCheckoutActivity.A1B(openZeroRatedCheckoutActivity, AbstractC10760Rg.A0Z("on_paid_ping_result_changed_", str), null);
    }
}
