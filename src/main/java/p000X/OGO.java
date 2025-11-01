package p000X;

import com.facebook.fury.context.ReqContext;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class OGO implements Runnable, InterfaceC08400Fb {
    public static final String __redex_internal_original_name = "IgRunnable";
    public final int A00;
    public final int A01;
    public final boolean A02;
    public final boolean A03;
    public volatile ReqContext A04;

    public OGO(int i, int i2, boolean z, boolean z2) {
        this.A01 = i;
        this.A00 = i2;
        this.A03 = z;
        this.A02 = z2;
    }

    @Override // p000X.C0M5
    public Object getInnerRunnable() {
        return this;
    }

    @Override // p000X.InterfaceC08400Fb
    public String getRunnableName() {
        int i = this.A01;
        Map map = NBG.A00;
        Integer numValueOf = Integer.valueOf(i);
        String strA0c = map.containsKey(numValueOf) ? AnonymousClass001.A0c(numValueOf, map) : OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        C24750yX.A0C(strA0c);
        return strA0c;
    }
}
