package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC37481ja;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C48761NRv;
import p000X.RKU;

/* loaded from: classes9.dex */
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(85);
    public int A00;
    public RKU A01;
    public RKU A02;
    public RKU A03;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzai)) {
            return false;
        }
        zzai zzaiVar = (zzai) obj;
        return AbstractC94814cG.A01(this.A01, zzaiVar.A01) && AbstractC94814cG.A01(this.A02, zzaiVar.A02) && AbstractC94814cG.A01(this.A03, zzaiVar.A03) && this.A00 == zzaiVar.A00;
    }

    public final int hashCode() {
        return AbstractC44814L6t.A03(this.A01, this.A02, this.A03, Integer.valueOf(this.A00));
    }

    public final String toString() {
        String strA00 = AbstractC37481ja.A00(AbstractC44814L6t.A1Z(this.A01));
        String strA002 = AbstractC37481ja.A00(AbstractC44814L6t.A1Z(this.A02));
        String strA003 = AbstractC37481ja.A00(AbstractC44814L6t.A1Z(this.A03));
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HmacSecretExtension{coseKeyAgreement=");
        sbA0k.append(strA00);
        sbA0k.append(", saltEnc=");
        sbA0k.append(strA002);
        sbA0k.append(", saltAuth=");
        sbA0k.append(strA003);
        sbA0k.append(", getPinUvAuthProtocol=");
        sbA0k.append(this.A00);
        return C18O.A0n(sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0D(parcel, AbstractC44814L6t.A1Z(this.A01), 1);
        AbstractC48712Cu.A0D(parcel, AbstractC44814L6t.A1Z(this.A02), 2);
        AbstractC48712Cu.A0D(parcel, AbstractC44814L6t.A1Z(this.A03), 3);
        AbstractC48712Cu.A06(parcel, 4, this.A00);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
