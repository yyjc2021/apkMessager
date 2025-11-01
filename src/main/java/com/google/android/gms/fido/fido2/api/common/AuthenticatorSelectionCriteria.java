package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.C46684MLo;
import p000X.C46686MLq;
import p000X.MLj;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class AuthenticatorSelectionCriteria extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(12);
    public final Attachment A00;
    public final Boolean A01;
    public final ResidentKeyRequirement A02;
    public final UserVerificationRequirement A03;

    public AuthenticatorSelectionCriteria(String str, String str2, Boolean bool, String str3) {
        Attachment attachmentA00;
        if (str == null) {
            attachmentA00 = null;
        } else {
            try {
                attachmentA00 = Attachment.A00(str);
            } catch (MLj | C46684MLo | C46686MLq e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.A00 = attachmentA00;
        this.A01 = bool;
        this.A03 = str2 == null ? null : UserVerificationRequirement.A00(str2);
        this.A02 = str3 != null ? ResidentKeyRequirement.A00(str3) : null;
    }

    private ResidentKeyRequirement A00() {
        ResidentKeyRequirement residentKeyRequirement = this.A02;
        if (residentKeyRequirement != null) {
            return residentKeyRequirement;
        }
        Boolean bool = this.A01;
        if (bool == null || !bool.booleanValue()) {
            return null;
        }
        return ResidentKeyRequirement.RESIDENT_KEY_REQUIRED;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorSelectionCriteria)) {
            return false;
        }
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) obj;
        return AbstractC94814cG.A01(this.A00, authenticatorSelectionCriteria.A00) && AbstractC94814cG.A01(this.A01, authenticatorSelectionCriteria.A01) && AbstractC94814cG.A01(this.A03, authenticatorSelectionCriteria.A03) && AbstractC94814cG.A01(A00(), authenticatorSelectionCriteria.A00());
    }

    public int hashCode() {
        return AbstractC44814L6t.A03(this.A00, this.A01, this.A03, A00());
    }

    public final String toString() {
        ResidentKeyRequirement residentKeyRequirement = this.A02;
        UserVerificationRequirement userVerificationRequirement = this.A03;
        String strValueOf = String.valueOf(this.A00);
        String strValueOf2 = String.valueOf(userVerificationRequirement);
        String strValueOf3 = String.valueOf(residentKeyRequirement);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AuthenticatorSelectionCriteria{\n attachment=");
        sbA0k.append(strValueOf);
        sbA0k.append(", \n requireResidentKey=");
        sbA0k.append(this.A01);
        sbA0k.append(", \n requireUserVerification=");
        sbA0k.append(strValueOf2);
        sbA0k.append(", \n residentKeyRequirement=");
        sbA0k.append(strValueOf3);
        return AnonymousClass001.A0e("\n }", sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, AbstractC44814L6t.A0r(this.A00), 2);
        Boolean bool = this.A01;
        if (bool != null) {
            parcel.writeInt(262147);
            AbstractC44814L6t.A15(parcel, bool);
        }
        AbstractC48712Cu.A0A(parcel, AbstractC44814L6t.A0r(this.A03), 4);
        AbstractC48712Cu.A0A(parcel, AbstractC44814L6t.A0r(A00()), 5);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
