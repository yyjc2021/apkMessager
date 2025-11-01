package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Gyu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35696Gyu implements C4GU, InterfaceC75403cz {

    /* renamed from: $t */
    public final int f1999$t;
    public final Object A00;
    public final Object A01;

    public C35696Gyu(Object obj, Object obj2, int i) {
        this.f1999$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        C1CI c1ciA07;
        Runnable hdz;
        if (this.f1999$t != 0) {
            c1ciA07 = C273418w.A07(((C34425GQr) this.A01).A0C);
            hdz = new H9V((InterfaceC36308HNj) this.A00);
        } else {
            C24750yX.A0I(fbSharedPreferences, c28051Cd);
            c1ciA07 = (C1CI) this.A00;
            hdz = new HDZ((C32136Eza) this.A01, fbSharedPreferences, c28051Cd);
        }
        c1ciA07.A06(hdz);
    }
}
