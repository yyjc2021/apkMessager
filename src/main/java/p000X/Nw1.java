package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.facebook.inject.FbInjector;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.facebook.payments.paymentmethods.model.VerifyField;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class Nw1 implements InterfaceC50564OYy {
    public final Context A00 = FbInjector.A00();

    @Override // p000X.InterfaceC50564OYy
    public String AeD(CardFormParams cardFormParams) {
        Resources resources;
        int i;
        Object[] objArr;
        NewCreditCardOption newCreditCardOption = cardFormParams.AeC().newCreditCardOption;
        if (newCreditCardOption != null) {
            ImmutableList<FbPaymentCardType> immutableList = newCreditCardOption.mAvailableFbPaymentCardTypes;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            C4GG it = immutableList.iterator();
            String str = "";
            while (it.hasNext()) {
                FbPaymentCardType fbPaymentCardType = (FbPaymentCardType) it.next();
                sbA0k.append(str);
                sbA0k.append(fbPaymentCardType.mPaymentCardType.humanReadableName);
                str = ", ";
            }
            String string = sbA0k.toString();
            if (immutableList.size() == 1) {
                resources = this.A00.getResources();
                i = 2132017994;
                objArr = new Object[]{string};
            } else {
                int iLastIndexOf = string.lastIndexOf(", ");
                if (iLastIndexOf >= 0) {
                    resources = this.A00.getResources();
                    i = 2132017993;
                    objArr = new Object[]{string.substring(0, iLastIndexOf), string.substring(iLastIndexOf + 2)};
                }
            }
            return resources.getString(i, objArr);
        }
        return this.A00.getResources().getString(2132017991);
    }

    @Override // p000X.InterfaceC50564OYy
    public Intent Atz(CardFormParams cardFormParams) {
        return null;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BVc(CardFormParams cardFormParams) {
        return true;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BVd(CardFormParams cardFormParams) {
        return false;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BXH(CardFormParams cardFormParams) {
        return true;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean BXS(CardFormParams cardFormParams, FbPaymentCardType fbPaymentCardType) {
        NewCreditCardOption newCreditCardOption = cardFormParams.AeC().newCreditCardOption;
        if (newCreditCardOption != null) {
            return newCreditCardOption.mAvailableFbPaymentCardTypes.contains(fbPaymentCardType);
        }
        int iOrdinal = fbPaymentCardType.ordinal();
        return iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 6;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean Bb4(CardFormParams cardFormParams) {
        return true;
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean D9I(CardFormParams cardFormParams) {
        if (cardFormParams.AeC().fbPaymentCard == null) {
            return false;
        }
        return !r0.Bck();
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean D9J(CardFormParams cardFormParams) {
        FbPaymentCard fbPaymentCard = cardFormParams.AeC().fbPaymentCard;
        if (fbPaymentCard == null) {
            return false;
        }
        return fbPaymentCard.BRL();
    }

    @Override // p000X.InterfaceC50564OYy
    public boolean D9K(CardFormParams cardFormParams) {
        FbPaymentCard fbPaymentCard = cardFormParams.AeC().fbPaymentCard;
        if (D9J(cardFormParams) || D9I(cardFormParams)) {
            return true;
        }
        return fbPaymentCard != null && fbPaymentCard.BN0().contains(VerifyField.CSC);
    }
}
