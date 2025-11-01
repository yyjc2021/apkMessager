package com.facebook.browser.lite.extensions.autofill.base.model.data.vault;

import com.google.gson.annotations.SerializedName;
import kotlinx.serialization.Serializable;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C47R;
import p000X.OIN;

@Serializable
/* loaded from: classes9.dex */
public final class VaultAutofillPaymentItem extends C0JW {
    public static final Companion Companion = new Companion();

    @SerializedName("metadata")
    public VaultAutofillPaymentMetadata A00;

    @SerializedName("secret")
    public VaultAutofillPaymentSecret A01;

    public final class Companion {
        public final C47R serializer() {
            return OIN.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VaultAutofillPaymentItem) {
                VaultAutofillPaymentItem vaultAutofillPaymentItem = (VaultAutofillPaymentItem) obj;
                if (!C24750yX.areEqual(this.A00, vaultAutofillPaymentItem.A00) || !C24750yX.areEqual(this.A01, vaultAutofillPaymentItem.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + AnonymousClass001.A00(this.A01);
    }
}
