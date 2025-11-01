package p000X;

import android.content.Context;
import com.facebook.common.locale.Country;
import com.facebook.inject.FbInjector;

/* renamed from: X.Nxx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49769Nxx implements InterfaceC50845OfH {
    public final Context A00 = FbInjector.A00();

    @Override // p000X.InterfaceC50522OWq
    public String Amg(OUY ouy) {
        return this.A00.getResources().getString(Country.A01.equals(((C49758Nxm) ouy).A00) ? 2132035715 : 2132035714);
    }

    @Override // p000X.InterfaceC50845OfH
    public int Ay2(Country country) {
        return Country.A01.equals(country) ? 5 : 12;
    }

    @Override // p000X.InterfaceC50522OWq
    public boolean BYP(OUY ouy) {
        C49758Nxm c49758Nxm = (C49758Nxm) ouy;
        return AbstractC47331MgJ.A00(c49758Nxm.A00, c49758Nxm.A01);
    }
}
