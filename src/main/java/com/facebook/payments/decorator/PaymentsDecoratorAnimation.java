package com.facebook.payments.decorator;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import p000X.AbstractC44814L6t;
import p000X.MG6;

@AutoGenJsonDeserializer
@JsonDeserialize(using = PaymentsDecoratorAnimationDeserializer.class)
/* loaded from: classes9.dex */
public final class PaymentsDecoratorAnimation extends Enum {
    public static final /* synthetic */ PaymentsDecoratorAnimation[] A00;
    public static final PaymentsDecoratorAnimation A01;
    public static final PaymentsDecoratorAnimation A02;
    public static final PaymentsDecoratorAnimation A03;
    public static final PaymentsDecoratorAnimation A04;
    public final MG6 mTitleBarNavIconStyle;

    static {
        PaymentsDecoratorAnimation paymentsDecoratorAnimation = new PaymentsDecoratorAnimation(MG6.A03, "MODAL_BOTTOM", 0);
        A01 = paymentsDecoratorAnimation;
        MG6 mg6 = MG6.A02;
        PaymentsDecoratorAnimation paymentsDecoratorAnimation2 = new PaymentsDecoratorAnimation(mg6, "SLIDE_BOTTOM", 1);
        A02 = paymentsDecoratorAnimation2;
        PaymentsDecoratorAnimation paymentsDecoratorAnimation3 = new PaymentsDecoratorAnimation(mg6, "SLIDE_RIGHT", 2);
        A03 = paymentsDecoratorAnimation3;
        PaymentsDecoratorAnimation paymentsDecoratorAnimation4 = new PaymentsDecoratorAnimation(MG6.A04, "SLIDE_RIGHT_FOR_NO_NAV_ICON", 3);
        A04 = paymentsDecoratorAnimation4;
        A00 = new PaymentsDecoratorAnimation[]{paymentsDecoratorAnimation, paymentsDecoratorAnimation2, paymentsDecoratorAnimation3, paymentsDecoratorAnimation4, new PaymentsDecoratorAnimation(mg6, "NO_ANIMATION", 4)};
    }

    public PaymentsDecoratorAnimation(MG6 mg6, String str, int i) {
        super(str, i);
        this.mTitleBarNavIconStyle = mg6;
    }

    @JsonCreator
    public static PaymentsDecoratorAnimation forValue(String str) {
        return (PaymentsDecoratorAnimation) AbstractC44814L6t.A0h(PaymentsDecoratorAnimation.class, A01, str);
    }

    public static PaymentsDecoratorAnimation valueOf(String str) {
        return (PaymentsDecoratorAnimation) Enum.valueOf(PaymentsDecoratorAnimation.class, str);
    }

    public static PaymentsDecoratorAnimation[] values() {
        return (PaymentsDecoratorAnimation[]) A00.clone();
    }
}
