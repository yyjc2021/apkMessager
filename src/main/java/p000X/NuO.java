package p000X;

import android.os.Parcelable;
import com.facebook.payments.currency.CurrencyAmount;

/* loaded from: classes9.dex */
public final class NuO implements OZM {
    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        AbstractC44814L6t.A1N(abstractC38141kx, "currency");
        AbstractC44814L6t.A1N(abstractC38141kx, "amount");
        Parcelable.Creator creator = CurrencyAmount.CREATOR;
        return AbstractC44812L6r.A0j(AbstractC93744aC.A0q(abstractC38141kx, "amount", null), C0FA.A0J(abstractC38141kx.A0G("currency"), null));
    }
}
