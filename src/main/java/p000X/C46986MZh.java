package p000X;

import android.preference.Preference;

/* renamed from: X.MZh */
/* loaded from: classes9.dex */
public final class C46986MZh {
    public Preference A00;
    public C273418w A01;
    public NRF A02;
    public C4GU A03;

    public String A00(String str) {
        String strBGH = C273418w.A0B(this.A01).BGH(AbstractC44812L6r.A0m(this.A00));
        return (str == null || strBGH != null) ? strBGH : str;
    }

    public void A01(InterfaceC50465OUa interfaceC50465OUa) {
        String key = this.A00.getKey();
        if (key != null) {
            Ny6 ny6 = new Ny6(interfaceC50465OUa, 2);
            this.A03 = ny6;
            ((C19F) C273418w.A0B(this.A01)).A08.A00.A00(new C28051Cd(key), ny6);
        }
    }

    public boolean A02(String str) {
        Preference preference = this.A00;
        if (!preference.hasKey() || C24750yX.areEqual(str, C273418w.A0B(this.A01).BGH(AbstractC44812L6r.A0m(preference)))) {
            return true;
        }
        C48c c48cA0A = C273418w.A0A(this.A01);
        c48cA0A.CkF(AbstractC44812L6r.A0m(preference), str);
        c48cA0A.commit();
        return true;
    }

    public boolean A03(boolean z) {
        return C273418w.A0B(this.A01).Ac7(AbstractC44812L6r.A0m(this.A00), z);
    }
}
