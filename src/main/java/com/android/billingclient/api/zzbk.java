package com.android.billingclient.api;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.internal.play_billing.zzj;
import com.google.android.gms.internal.play_billing.zzw;
import org.json.JSONException;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22714AqG;
import p000X.AbstractC47632Mlb;
import p000X.BTR;
import p000X.C0DX;
import p000X.C104524v2;
import p000X.C104674vK;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C47948Mqz;
import p000X.EnumC46653MKf;
import p000X.MG3;
import p000X.MGn;
import p000X.N0H;
import p000X.N6B;
import p000X.NEj;
import p000X.NGU;
import p000X.NH8;
import p000X.NNw;
import p000X.NQ8;
import p000X.Nv2;
import p000X.OZV;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class zzbk extends zzw implements zzj {
    public final int A00;
    public final OZV A01;
    public final N0H A02;

    public /* synthetic */ zzbk(OZV ozv, N0H n0h, int i) {
        this();
        int iA03 = C0DX.A03(-45982390);
        this.A02 = n0h;
        this.A01 = ozv;
        this.A00 = i;
        C0DX.A09(1792479808, iA03);
    }

    public static void A00(NEj nEj, zzbk zzbkVar, OZV ozv, int i) {
        ozv.DNo(NH8.A00(nEj, i, 13), zzbkVar.A00);
        zzbkVar.A02.A00(nEj);
    }

    private final void A02(Bundle bundle) {
        int i;
        int iA03 = C0DX.A03(-546216533);
        if (bundle == null) {
            A00(AbstractC47632Mlb.A0C, this, this.A01, 63);
            i = -788773236;
        } else {
            int iA02 = NQ8.A02(bundle, "BillingClient");
            String strA07 = NQ8.A07(bundle, "BillingClient");
            if (iA02 != 0) {
                NQ8.A0A("BillingClient", AbstractC10760Rg.A0V("getBillingConfig() failed. Response code: ", iA02));
                A00(NEj.A00(strA07, iA02), this, this.A01, 23);
                i = 1666505825;
            } else if (bundle.containsKey("BILLING_CONFIG")) {
                try {
                    String strOptString = C18N.A18(bundle.getString("BILLING_CONFIG")).optString("countryCode");
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    N0H n0h = this.A02;
                    NEj nEjA00 = NEj.A00(strA07, iA02);
                    C24750yX.A0C(strOptString);
                    NGU ngu = n0h.A01;
                    ngu.A02.A00 = strOptString;
                    Nv2 nv2 = new Nv2(nEjA00);
                    MGn mGnA01 = N6B.A01(nEjA00.A00);
                    MGn mGn = MGn.A0A;
                    C104524v2 c104524v2 = ngu.A02;
                    EnumC46653MKf enumC46653MKf = EnumC46653MKf.GET_BILLING_CONFIG_ASYNC;
                    long j = n0h.A00;
                    if (mGnA01 == mGn) {
                        c104524v2.A0K(enumC46653MKf, Long.valueOf(j), n0h.A03, null, null);
                    } else {
                        c104524v2.A0J(enumC46653MKf, nv2, Long.valueOf(j), n0h.A03, null, null);
                    }
                    C47948Mqz c47948Mqz = n0h.A02;
                    if (c47948Mqz != null) {
                        MG3 mg3 = nv2.A01 == mGn ? MG3.A03 : MG3.A02;
                        C104674vK c104674vK = c47948Mqz.A01;
                        String strValueOf = String.valueOf(strOptString);
                        C24750yX.A0G(strValueOf, 0);
                        ((AbstractC22714AqG) c104674vK).A00.A05 = strValueOf;
                        c47948Mqz.A00.A00.resumeWith(new BTR(mg3, String.valueOf(strOptString)));
                    }
                    i = -1519154401;
                } catch (JSONException e) {
                    NQ8.A0B("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e);
                    A00(AbstractC47632Mlb.A0C, this, this.A01, 65);
                    C0DX.A09(1857800867, iA03);
                    return;
                }
            } else {
                NQ8.A0A("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
                NEj nEj = new NEj();
                nEj.A00 = 6;
                nEj.A01 = strA07;
                A00(nEj, this, this.A01, 64);
                i = 1511660187;
            }
        }
        C0DX.A09(i, iA03);
    }

    @Override // com.google.android.gms.internal.play_billing.zzw
    public final boolean A01(Parcel parcel, Parcel parcel2, int i) {
        int iA03 = C0DX.A03(535980062);
        if (i != 1) {
            C0DX.A09(-828596391, iA03);
            return false;
        }
        Bundle bundle = (Bundle) NNw.A00(parcel, Bundle.CREATOR);
        NNw.A01(parcel);
        A02(bundle);
        parcel2.writeNoException();
        C0DX.A09(-2042482779, iA03);
        return true;
    }

    public zzbk() {
        C0DX.A09(326389771, C0DX.A03(-1108656948));
    }
}
