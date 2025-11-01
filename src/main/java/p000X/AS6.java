package p000X;

import com.facebook.messaging.rtc.incall.impl.expression.ExpressionListControl;

/* loaded from: classes5.dex */
public final class AS6 implements Runnable {
    public static final String __redex_internal_original_name = "ExpressionListControl$render$3";
    public final /* synthetic */ int A00;
    public final /* synthetic */ ExpressionListControl A01;

    public AS6(ExpressionListControl expressionListControl, int i) {
        this.A01 = expressionListControl;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A06.setVisibility(this.A00);
    }
}
