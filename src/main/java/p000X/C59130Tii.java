package p000X;

import android.content.Context;
import com.facebook.common.locale.Country;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Tii, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59130Tii implements InterfaceC50522OWq {
    public static final ImmutableList A02;
    public Country A00;
    public final Context A01 = FbInjector.A00();

    static {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        builder.add((Object) "AL");
        builder.add((Object) "AK");
        builder.add((Object) "AZ");
        builder.add((Object) "AR");
        builder.add((Object) "CA");
        builder.add((Object) "CO");
        builder.add((Object) "CT");
        builder.add((Object) "DC");
        builder.add((Object) "DE");
        builder.add((Object) "FL");
        builder.add((Object) "GA");
        builder.add((Object) "HI");
        builder.add((Object) "ID");
        builder.add((Object) "IL");
        builder.add((Object) "IN");
        builder.add((Object) "IA");
        builder.add((Object) "KS");
        builder.add((Object) "KY");
        builder.add((Object) "LA");
        builder.add((Object) "ME");
        builder.add((Object) "MD");
        builder.add((Object) "MA");
        builder.add((Object) "MI");
        builder.add((Object) "MN");
        builder.add((Object) "MS");
        builder.add((Object) "MO");
        builder.add((Object) "MT");
        builder.add((Object) "NE");
        builder.add((Object) "NV");
        builder.add((Object) "NH");
        builder.add((Object) "NJ");
        builder.add((Object) "NM");
        builder.add((Object) "NY");
        builder.add((Object) "NC");
        builder.add((Object) "ND");
        builder.add((Object) "OH");
        builder.add((Object) "OK");
        builder.add((Object) "OR");
        builder.add((Object) "PA");
        builder.add((Object) "RI");
        builder.add((Object) "SC");
        builder.add((Object) "SD");
        builder.add((Object) "TN");
        builder.add((Object) "TX");
        builder.add((Object) "UT");
        builder.add((Object) "VT");
        builder.add((Object) "VA");
        builder.add((Object) "WA");
        builder.add((Object) "WV");
        builder.add((Object) "WI");
        builder.add((Object) "WY");
        A02 = builder.build();
    }

    @Override // p000X.InterfaceC50522OWq
    public String Amg(OUY ouy) {
        return this.A01.getResources().getString(2132018051);
    }

    @Override // p000X.InterfaceC50522OWq
    public boolean BYP(OUY ouy) {
        String strAtM = ouy.AtM();
        if (AbstractC29281Ij.A0A(strAtM)) {
            return false;
        }
        if (Country.A01.equals(this.A00)) {
            return A02.contains(strAtM);
        }
        return true;
    }
}
