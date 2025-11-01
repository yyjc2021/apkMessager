package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;
import java.util.List;

/* renamed from: X.ASk, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21586ASk implements Runnable {
    public static final String __redex_internal_original_name = "RtcCircularEffectViewHolder$setData$1";
    public final /* synthetic */ C92Q A00;
    public final /* synthetic */ C9AT A01;

    public RunnableC21586ASk(C92Q c92q, C9AT c9at) {
        this.A01 = c9at;
        this.A00 = c92q;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        double dDoubleValue;
        C9AT c9at = this.A01;
        List list = C44C.A0J;
        if (c9at.A04 != null) {
            C175488Hc c175488Hc = (C175488Hc) AbstractC29061Hl.A04(c9at.A00, c9at.A09, 67691);
            EffectItem effectItemA01 = this.A00.A01();
            EnumC39817IvO enumC39817IvOA05 = c175488Hc.A05(effectItemA01);
            if (effectItemA01 != null) {
                Number number = (Number) ((A0L) C273418w.A0D(c175488Hc.A0F)).A00.get(Long.valueOf(effectItemA01.A01()));
                dDoubleValue = number != null ? number.doubleValue() : 0.0d;
            }
            AbstractC93754aD.A0I(c9at.A0K).post(new AUD(enumC39817IvOA05, c9at, dDoubleValue));
        }
    }
}
