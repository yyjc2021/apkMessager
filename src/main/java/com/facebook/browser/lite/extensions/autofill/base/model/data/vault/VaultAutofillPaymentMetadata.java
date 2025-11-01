package com.facebook.browser.lite.extensions.autofill.base.model.data.vault;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.gson.annotations.SerializedName;
import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.OIO;

@Serializable
/* loaded from: classes9.dex */
public final class VaultAutofillPaymentMetadata extends C0JW {
    public static final Companion Companion = new Companion();

    @SerializedName(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY)
    public int A00;

    @SerializedName("credentialId")
    public String A01;

    @SerializedName("id")
    public String A02;

    @SerializedName("lastFour")
    public String A03;

    public final class Companion {
        public final C47R serializer() {
            return OIO.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VaultAutofillPaymentMetadata) {
                VaultAutofillPaymentMetadata vaultAutofillPaymentMetadata = (VaultAutofillPaymentMetadata) obj;
                if (!C24750yX.areEqual(this.A01, vaultAutofillPaymentMetadata.A01) || !C24750yX.areEqual(this.A03, vaultAutofillPaymentMetadata.A03) || this.A00 != vaultAutofillPaymentMetadata.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A01)) + this.A00;
    }
}
