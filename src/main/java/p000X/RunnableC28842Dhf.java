package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.Dhf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28842Dhf implements Runnable {
    public static final String __redex_internal_original_name = "VideoExpressionLoader$downloadFirstElements$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C175488Hc A01;
    public final /* synthetic */ C8I5 A02;
    public final /* synthetic */ ImmutableList A03;

    public RunnableC28842Dhf(C175488Hc c175488Hc, C8I5 c8i5, ImmutableList immutableList, int i) {
        this.A03 = immutableList;
        this.A00 = i;
        this.A01 = c175488Hc;
        this.A02 = c8i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<EffectItem> listA0p = AbstractC12100Xa.A0p(this.A03, this.A00);
        C175488Hc c175488Hc = this.A01;
        C8I5 c8i5 = this.A02;
        for (EffectItem effectItem : listA0p) {
            C24750yX.A0F(effectItem);
            c175488Hc.A0A(c8i5, effectItem, false);
        }
    }
}
