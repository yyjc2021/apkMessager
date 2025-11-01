package p000X;

import android.os.Parcelable;
import com.facebook.payments.auth.pin.model.PaymentPinStatus;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nog */
/* loaded from: classes9.dex */
public final class C49460Nog implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FetchPaymentPinStatusMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("q", "viewer() {  peer_to_peer_payments {    peer_to_peer_payment_pin {      id,      payments_protected,      protected_thread_profiles {        id      },      unprotected_thread_profiles {        id      }    }  }}"), arrayListA0t);
        AbstractC44810L6p.A1F(c864640tA0M, C18M.A00(424));
        ECH.A1H(c864640tA0M, "graphql", arrayListA0t);
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0h.A0G("viewer");
        Preconditions.checkNotNull(abstractC38141kxA0G, "field %s was not found in parent %s", "viewer", abstractC38141kxA0h);
        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA0G.A0G("peer_to_peer_payments");
        Preconditions.checkNotNull(abstractC38141kxA0G2, "field %s was not found in parent %s", "peer_to_peer_payments", abstractC38141kxA0G);
        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA0G2.A0G("peer_to_peer_payment_pin");
        Preconditions.checkNotNull(abstractC38141kxA0G3, "field %s was not found in parent %s", "peer_to_peer_payment_pin", abstractC38141kxA0G2);
        AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA0G3.A0G("id");
        if (abstractC38141kxA0G4 == null) {
            return PaymentPinStatus.A04;
        }
        String strA0L = abstractC38141kxA0G4.A0L();
        Parcelable.Creator creator = PaymentPinStatus.CREATOR;
        Preconditions.checkNotNull(strA0L);
        ImmutableList.m410of();
        ImmutableList.m410of();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kxA0G3.A0G("payments_protected");
        Preconditions.checkNotNull(abstractC38141kxA0G5, "field %s was not found in parent %s", "payments_protected", abstractC38141kxA0G3);
        boolean zA0R = abstractC38141kxA0G5.A0R();
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = C0FA.A0G(abstractC38141kxA0G3, "protected_thread_profiles").iterator();
        while (it.hasNext()) {
            builder.add((Object) AbstractC93754aD.A0r(AbstractC44810L6p.A0V(it), "id"));
        }
        ImmutableList immutableListBuild = builder.build();
        ImmutableList.Builder builder2 = ImmutableList.builder();
        Iterator it2 = C0FA.A0G(abstractC38141kxA0G3, "unprotected_thread_profiles").iterator();
        while (it2.hasNext()) {
            builder2.add((Object) AbstractC93754aD.A0r(AbstractC44810L6p.A0V(it2), "id"));
        }
        ImmutableList immutableListBuild2 = builder2.build();
        PaymentPinStatus paymentPinStatus = new PaymentPinStatus();
        paymentPinStatus.A02 = strA0L;
        paymentPinStatus.A03 = zA0R;
        Preconditions.checkNotNull(immutableListBuild);
        paymentPinStatus.A00 = immutableListBuild;
        Preconditions.checkNotNull(immutableListBuild2);
        paymentPinStatus.A01 = immutableListBuild2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return paymentPinStatus;
    }
}
