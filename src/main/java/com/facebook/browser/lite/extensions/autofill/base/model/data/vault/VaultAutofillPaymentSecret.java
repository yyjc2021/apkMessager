package com.facebook.browser.lite.extensions.autofill.base.model.data.vault;

import com.google.gson.annotations.SerializedName;
import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.OIP;

@Serializable
/* loaded from: classes9.dex */
public final class VaultAutofillPaymentSecret extends C0JW {
    public static final Companion Companion = new Companion();

    @SerializedName("expiryMonth")
    public Integer A00;

    @SerializedName("expiryYear")
    public Integer A01;

    @SerializedName("cardNumber")
    public String A02;

    @SerializedName("cvv")
    public String A03;

    public final class Companion {
        public final C47R serializer() {
            return OIP.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VaultAutofillPaymentSecret) {
                VaultAutofillPaymentSecret vaultAutofillPaymentSecret = (VaultAutofillPaymentSecret) obj;
                if (!C24750yX.areEqual(this.A02, vaultAutofillPaymentSecret.A02) || !C24750yX.areEqual(this.A03, vaultAutofillPaymentSecret.A03) || !C24750yX.areEqual(this.A00, vaultAutofillPaymentSecret.A00) || !C24750yX.areEqual(this.A01, vaultAutofillPaymentSecret.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC93734aB.A03(this.A02) + C18P.A05(this.A03)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A01);
    }
}
