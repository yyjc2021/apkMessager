package p000X;

import android.content.Context;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.facebook.payments.p2m.nux.P2mBuyerValuePropBottomSheetActivity;

/* loaded from: classes6.dex */
public final class DUD implements E8X {

    /* renamed from: $t */
    public final int f1358$t;
    public final Object A00;
    public final Object A01;

    public DUD(Object obj, Object obj2, int i) {
        this.f1358$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.E8X
    public void Buc() {
        switch (this.f1358$t) {
            case 0:
                Context context = (Context) this.A01;
                AbstractC22354AkF.A10(context, C18N.A0E(context, P2mBuyerValuePropBottomSheetActivity.class), (C06I) ((C38949Ict) this.A00).A01.get());
                break;
            case 1:
                ((NLB) this.A00).A02(((C24149Bb8) this.A01).A00, ML0.INIT, ML2.BUYER_EDUCATION, new McomThreadIds(null, "", "", 0, "", null, ""), null, "bae_open_help_center");
                break;
            default:
                ((NLB) this.A00).A02(((C24149Bb8) this.A01).A00, ML0.INIT, ML2.BUYER_EDUCATION, new McomThreadIds(null, "", "", 0, "", null, ""), null, "bae_call_kbank");
                break;
        }
    }
}
