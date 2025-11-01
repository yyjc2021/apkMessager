package p000X;

import android.view.View;

/* renamed from: X.OBs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50080OBs implements Runnable {
    public static final String __redex_internal_original_name = "PaymentMethodView$3";
    public final /* synthetic */ View A00;
    public final /* synthetic */ M2C A01;

    public RunnableC50080OBs(View view, M2C m2c) {
        this.A01 = m2c;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.setTouchDelegate(AbstractC41118JcT.A00(this.A01.A04, 40));
    }
}
