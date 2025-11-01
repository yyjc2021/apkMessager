package p000X;

import android.graphics.Color;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9M1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9M1 extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C194979Hm A02;
    public MigColorScheme A03;
    public EnumC139026fD A04;
    public boolean A05;
    public boolean A06;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0062  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String strA08;
        int i;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A0B(c479229a, 0);
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36326094655478703L);
        float fAkJ = (float) mobileConfigUnsafeContext.AkJ(37170519585784623L);
        float fAkJ2 = (float) mobileConfigUnsafeContext.AkJ(37170519585915696L);
        int iA01 = AbstractC165617oR.A01((int) mobileConfigUnsafeContext.AxI(36607569632567549L));
        C2HE c2heA05 = C2H9.A05(c479229a.A06, 0);
        EnumC139026fD enumC139026fD = this.A04;
        if (this.A05) {
            i = 2132031482;
        } else if (enumC139026fD == EnumC139026fD.A05) {
            i = 2132031481;
        } else {
            if (!this.A02.A01) {
                strA08 = "";
                c2heA05.A2q(strA08);
                c2heA05.A2W();
                AbstractC165617oR.A1R(c2heA05, this.A00);
                c2heA05.A2p(this.A03);
                c2heA05.A2Q();
                c2heA05.A2H(true);
                if (!this.A02.A00) {
                    c2heA05.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f190014);
                    c2heA05.A21(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f190014);
                }
                if (this.A06 && zAc4) {
                    C2H9 c2h9 = c2heA05.A01;
                    c2h9.A02 = ((AbstractC88894Cm) c2heA05).A02.A01(fAkJ);
                    c2h9.A0K = C29V.A03;
                    c2heA05.A2f(fAkJ2);
                    c2h9.A0B = Color.argb(iA01, 0, 0, 0);
                }
                return c2heA05.A2N();
            }
            i = 2132032650;
        }
        strA08 = AbstractC480029j.A08(c479229a, i);
        c2heA05.A2q(strA08);
        c2heA05.A2W();
        AbstractC165617oR.A1R(c2heA05, this.A00);
        c2heA05.A2p(this.A03);
        c2heA05.A2Q();
        c2heA05.A2H(true);
        if (!this.A02.A00) {
        }
        if (this.A06) {
            C2H9 c2h92 = c2heA05.A01;
            c2h92.A02 = ((AbstractC88894Cm) c2heA05).A02.A01(fAkJ);
            c2h92.A0K = C29V.A03;
            c2heA05.A2f(fAkJ2);
            c2h92.A0B = Color.argb(iA01, 0, 0, 0);
        }
        return c2heA05.A2N();
    }
}
