package p000X;

import android.content.res.Resources;
import com.facebook.common.locale.Country;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Nxy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49770Nxy implements InterfaceC50845OfH {
    public static final ImmutableList A02 = ImmutableList.m412of((Object) Country.A00(null, "GB"), (Object) Country.A00(null, "FR"));
    public final C49769Nxx A00 = (C49769Nxx) AbstractC272018e.A05(132259);
    public final Resources A01 = FbInjector.A00().getResources();

    @Override // p000X.InterfaceC50522OWq
    public String Amg(OUY ouy) {
        Resources resources;
        int i;
        Country country = Country.A01;
        Country country2 = ((C49758Nxm) ouy).A00;
        if (country.equals(country2)) {
            resources = this.A01;
            i = 2132017990;
        } else {
            boolean zContains = A02.contains(country2);
            resources = this.A01;
            i = 2132017989;
            if (zContains) {
                i = 2132017995;
            }
        }
        return resources.getString(i);
    }

    @Override // p000X.InterfaceC50845OfH
    public int Ay2(Country country) {
        return this.A00.Ay2(country);
    }

    @Override // p000X.InterfaceC50522OWq
    public boolean BYP(OUY ouy) {
        return this.A00.BYP(ouy);
    }
}
