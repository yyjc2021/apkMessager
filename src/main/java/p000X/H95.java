package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class H95 implements InterfaceC44383Kvl {
    public FbUserSession A00;
    public C0Js A01;
    public GLS A02;

    @Override // p000X.InterfaceC44383Kvl
    public void ASW(C36509HWk c36509HWk, HUH huh) {
        String strA00;
        C18O.A1K(c36509HWk, 0, huh);
        Object obj = c36509HWk.A03;
        GL6 gl6 = (GL6) obj;
        if (gl6 == null || (strA00 = AbstractC33381Foa.A00(gl6)) == null) {
            return;
        }
        long jNow = this.A01.now();
        int iIntValue = huh.A03(c36509HWk).intValue();
        if (iIntValue != 0) {
            if (iIntValue == 2) {
                String.valueOf(obj);
                this.A02.A01(Long.valueOf(jNow), gl6, strA00);
                return;
            }
            return;
        }
        String.valueOf(obj);
        GLS gls = this.A02;
        Long lValueOf = Long.valueOf(jNow);
        Integer numA0r = AbstractC22354AkF.A0r();
        gls.A04(numA0r, numA0r, lValueOf, gl6, strA00);
    }
}
