package p000X;

import com.facebook.payments.p2p.model.PaymentCard;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Mzn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48350Mzn {
    public Optional A01;
    public Optional A00 = Absent.INSTANCE;
    public ImmutableList A02 = ImmutableList.m410of();

    public synchronized Optional A00(String str) {
        Optional present;
        if (this.A00.isPresent()) {
            C4GG it = ((ImmutableList) this.A00.get()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    present = Absent.INSTANCE;
                    break;
                }
                PaymentCard paymentCard = (PaymentCard) it.next();
                if (paymentCard.A07 == str) {
                    present = new Present(paymentCard);
                    break;
                }
            }
        } else {
            present = Absent.INSTANCE;
        }
        return present;
    }
}
