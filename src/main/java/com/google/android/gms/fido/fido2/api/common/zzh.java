package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC48712Cu;
import p000X.AbstractC93744aC;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.NRw;
import p000X.RKU;

/* loaded from: classes9.dex */
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(8);
    public RKU A00;
    public boolean A01;

    public final JSONObject A00() throws JSONException {
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            if (this.A01) {
                jSONObjectA15.put("enabled", true);
            }
            RKU rku = this.A00;
            byte[] bArrA05 = rku == null ? null : rku.A05();
            if (bArrA05 != null) {
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                jSONObjectA152.put("first", Base64.encodeToString(Arrays.copyOf(bArrA05, 32), 11));
                if (bArrA05.length == 64) {
                    jSONObjectA152.put("second", Base64.encodeToString(Arrays.copyOfRange(bArrA05, 32, 64), 11));
                }
                jSONObjectA15.put("results", jSONObjectA152);
            }
            return jSONObjectA15;
        } catch (JSONException e) {
            throw C18N.A0r("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzh)) {
            return false;
        }
        zzh zzhVar = (zzh) obj;
        return this.A01 == zzhVar.A01 && AbstractC94814cG.A01(this.A00, zzhVar.A00);
    }

    public final int hashCode() {
        return AbstractC93744aC.A03(Boolean.valueOf(this.A01), this.A00);
    }

    public final String toString() {
        return AbstractC10760Rg.A0k("AuthenticationExtensionsPrfOutputs{", A00().toString(), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        boolean z = this.A01;
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A08(parcel, 1, z);
        AbstractC48712Cu.A0D(parcel, AbstractC44814L6t.A1Z(this.A00), 2);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
