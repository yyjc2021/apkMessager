package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class AUF implements Runnable {
    public static final String __redex_internal_original_name = "RtcExpressionCircularEffectsAdapter$onBindViewHolder$2";
    public final /* synthetic */ C92Q A00;
    public final /* synthetic */ C9AT A01;
    public final /* synthetic */ C9AM A02;

    public AUF(C92Q c92q, C9AT c9at, C9AM c9am) {
        this.A02 = c9am;
        this.A00 = c92q;
        this.A01 = c9at;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        double dDoubleValue;
        C9AM c9am = this.A02;
        C175488Hc c175488Hc = (C175488Hc) AbstractC165617oR.A0n(c9am, 67691);
        C92Q c92q = this.A00;
        EffectItem effectItemA01 = c92q.A01();
        EnumC39817IvO enumC39817IvOA05 = c175488Hc.A05(effectItemA01);
        if (effectItemA01 != null) {
            Number number = (Number) ((A0L) C273418w.A0D(c175488Hc.A0F)).A00.get(Long.valueOf(effectItemA01.A01()));
            dDoubleValue = number != null ? number.doubleValue() : 0.0d;
        }
        AbstractC93754aD.A0I(c9am.A0G).post(new AVF(c92q, enumC39817IvOA05, this.A01, c9am, dDoubleValue));
    }
}
