package p000X;

import android.content.res.Resources;
import com.facebook.inject.FbInjector;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;

/* renamed from: X.Nxt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49765Nxt implements InterfaceC50522OWq {
    public final Resources A00 = FbInjector.A00().getResources();

    @Override // p000X.InterfaceC50522OWq
    public String Amg(OUY ouy) {
        return this.A00.getString(((C49760Nxo) ouy).A00 == FbPaymentCardType.A01 ? 2132017996 : 2132017997);
    }

    @Override // p000X.InterfaceC50522OWq
    public boolean BYP(OUY ouy) {
        C49760Nxo c49760Nxo = (C49760Nxo) ouy;
        String str = c49760Nxo.A01;
        if (!AbstractC29281Ij.A0A(str) && str.matches("\\d{3,4}")) {
            FbPaymentCardType fbPaymentCardType = c49760Nxo.A00;
            int length = str.length();
            int iOrdinal = fbPaymentCardType.ordinal();
            if (iOrdinal != 1) {
                if ((iOrdinal == 0 && length == 4) || length == 3) {
                    return true;
                }
            } else if (length == 4) {
                return true;
            }
        }
        return false;
    }
}
