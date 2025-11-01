package p000X;

import com.facebook.payments.confirmation.ConfirmationData;
import com.facebook.payments.confirmation.ConfirmationViewParams;
import com.facebook.payments.confirmation.SimpleConfirmationData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nuk */
/* loaded from: classes9.dex */
public final class C49700Nuk implements OUC {
    @Override // p000X.OUC
    public /* bridge */ /* synthetic */ ImmutableList Aft(ConfirmationData confirmationData) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ConfirmationViewParams confirmationViewParams = ((SimpleConfirmationData) confirmationData).A00.A02.A02;
        Preconditions.checkNotNull(confirmationViewParams);
        C58462jc c58462jc = confirmationViewParams.A00;
        Preconditions.checkNotNull(c58462jc);
        C4GG it = c58462jc.A1K(947936814, 1325792274).iterator();
        while (it.hasNext()) {
            C4GG it2 = ECF.A0S(it).A1K(-447446250, 96187451).iterator();
            while (it2.hasNext()) {
                C58462jc c58462jcA0S = ECF.A0S(it2);
                C58462jc c58462jcA0K = C18N.A0K(c58462jcA0S, 281035123, -1406647334);
                C58462jc c58462jcA0K2 = C18N.A0K(c58462jcA0S, -324052173, 1851371179);
                C58462jc c58462jcA0K3 = C18N.A0K(c58462jcA0S, -612557761, 1675946283);
                C49697Nuh c49697Nuh = new C49697Nuh();
                c49697Nuh.A02 = c58462jcA0K;
                c49697Nuh.A01 = c58462jcA0K2;
                c49697Nuh.A00 = c58462jcA0K3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) c49697Nuh);
            }
        }
        return builderA0x.build();
    }
}
