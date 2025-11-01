package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class AuthenticationExtensionsClientOutputs extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(4);
    public AuthenticationExtensionsCredPropsOutputs A00;
    public UvmEntries A01;
    public zzf A02;
    public zzh A03;
    public String A04;

    public final JSONObject A00() {
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            AuthenticationExtensionsCredPropsOutputs authenticationExtensionsCredPropsOutputs = this.A00;
            if (authenticationExtensionsCredPropsOutputs != null) {
                try {
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    jSONObjectA152.put("rk", authenticationExtensionsCredPropsOutputs.A00);
                    jSONObjectA15.put("credProps", jSONObjectA152);
                } catch (JSONException e) {
                    throw C18N.A0r("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            UvmEntries uvmEntries = this.A01;
            if (uvmEntries != null) {
                try {
                    JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                    List list = uvmEntries.A00;
                    if (list != null) {
                        for (int i = 0; i < list.size(); i++) {
                            UvmEntry uvmEntry = (UvmEntry) list.get(i);
                            JSONArray jSONArrayA122 = AbstractC44810L6p.A12();
                            jSONArrayA122.put((int) uvmEntry.A02);
                            jSONArrayA122.put((int) uvmEntry.A01);
                            jSONArrayA122.put((int) uvmEntry.A02);
                            jSONArrayA12.put(i, jSONArrayA122);
                        }
                    }
                    jSONObjectA15.put("uvm", jSONArrayA12);
                } catch (JSONException e2) {
                    throw C18N.A0r("Error encoding UvmEntries to JSON object", e2);
                }
            }
            zzh zzhVar = this.A03;
            if (zzhVar != null) {
                jSONObjectA15.put("prf", zzhVar.A00());
            }
            Object obj = this.A04;
            if (obj != null) {
                jSONObjectA15.put("txAuthSimple", obj);
            }
            return jSONObjectA15;
        } catch (JSONException e3) {
            throw C18N.A0r("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e3);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensionsClientOutputs)) {
            return false;
        }
        AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = (AuthenticationExtensionsClientOutputs) obj;
        return AbstractC94814cG.A01(this.A01, authenticationExtensionsClientOutputs.A01) && AbstractC94814cG.A01(this.A02, authenticationExtensionsClientOutputs.A02) && AbstractC94814cG.A01(this.A00, authenticationExtensionsClientOutputs.A00) && AbstractC94814cG.A01(this.A03, authenticationExtensionsClientOutputs.A03) && AbstractC94814cG.A01(this.A04, authenticationExtensionsClientOutputs.A04);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A02, this.A00, this.A03, this.A04});
    }

    public final String toString() {
        return AbstractC10760Rg.A0k("AuthenticationExtensionsClientOutputs{", A00().toString(), "}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A09(parcel, this.A01, 1, i);
        AbstractC48712Cu.A09(parcel, this.A02, 2, i);
        AbstractC48712Cu.A09(parcel, this.A00, 3, i);
        AbstractC48712Cu.A09(parcel, this.A03, 4, i);
        AbstractC48712Cu.A0A(parcel, this.A04, 5);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
