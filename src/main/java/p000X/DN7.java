package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DN7 implements EAV {
    public final /* synthetic */ int A00;
    public final /* synthetic */ EnumC131656Hr A01;
    public final /* synthetic */ C27809D5j A02;
    public final /* synthetic */ C23352B4y A03;

    public DN7(EnumC131656Hr enumC131656Hr, C27809D5j c27809D5j, C23352B4y c23352B4y, int i) {
        this.A03 = c23352B4y;
        this.A02 = c27809D5j;
        this.A01 = enumC131656Hr;
        this.A00 = i;
    }

    @Override // p000X.EAV
    public void BtD(String str) throws NumberFormatException {
        C24750yX.A0G(str, 0);
        C27809D5j c27809D5j = this.A02;
        C23352B4y c23352B4y = this.A03;
        FbUserSession fbUserSession = c23352B4y.A01;
        String str2 = "fbUserSession";
        if (fbUserSession != null) {
            C27809D5j.A00(fbUserSession, c27809D5j, str, C23352B4y.A01(c23352B4y), this.A00);
            if (CK9.A02 != c23352B4y.A02) {
                return;
            }
            C22710AqA c22710AqA = c23352B4y.A05;
            if (c22710AqA == null) {
                str2 = "highlightsLogger";
            } else if (c23352B4y.A01 != null) {
                c22710AqA.A0G(CO4.A07, CO2.A0J);
                return;
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // p000X.EAV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CAS(String str) throws NumberFormatException {
        C24750yX.A0G(str, 0);
        C23352B4y c23352B4y = this.A03;
        C37601jo c37601joA0W = AbstractC22357AkI.A0W(c23352B4y.A0D);
        String str2 = "fbUserSession";
        if (c23352B4y.A01 != null) {
            boolean zA1X = C18N.A1X(C37601jo.A00(c37601joA0W), 36324011596403818L);
            C27809D5j c27809D5j = this.A02;
            if (zA1X) {
                EnumC131656Hr enumC131656Hr = this.A01;
                FbUserSession fbUserSession = c23352B4y.A01;
                if (fbUserSession != null) {
                    c27809D5j.A02(enumC131656Hr, fbUserSession, str);
                    if (CK9.A02 == c23352B4y.A02) {
                        return;
                    }
                    C22710AqA c22710AqA = c23352B4y.A05;
                    if (c22710AqA == null) {
                        str2 = "highlightsLogger";
                    } else if (c23352B4y.A01 != null) {
                        c22710AqA.A0G(CO4.A0O, CO2.A0J);
                        return;
                    }
                }
            } else {
                FbUserSession fbUserSession2 = c23352B4y.A01;
                if (fbUserSession2 != null) {
                    c27809D5j.A05(fbUserSession2, str);
                    C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(c23352B4y.A0E);
                    long j = Long.parseLong(str);
                    C21D c21d = c23352B4y.A04;
                    if (c21d == null) {
                        str2 = "inboxPymkRepository";
                    } else {
                        c22833AsRA0R.A04(j, "pymk_messenger", AbstractC22355AkG.A0s(c21d));
                        if (CK9.A02 == c23352B4y.A02) {
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EAV
    public void CAY(C22614AoY c22614AoY, MigColorScheme migColorScheme) {
        C24750yX.A0I(c22614AoY, migColorScheme);
        C27809D5j c27809D5j = this.A02;
        C23352B4y c23352B4y = this.A03;
        FbUserSession fbUserSession = c23352B4y.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c27809D5j.A03(fbUserSession, c22614AoY, migColorScheme, C23352B4y.A01(c23352B4y), new C29678DwX(25, c23352B4y, c22614AoY));
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0059  */
    @Override // p000X.EAV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CPl(C22614AoY c22614AoY, String str) throws NumberFormatException {
        FbUserSession fbUserSession;
        C24750yX.A0I(str, c22614AoY);
        C27809D5j c27809D5j = this.A02;
        C23352B4y c23352B4y = this.A03;
        FbUserSession fbUserSession2 = c23352B4y.A01;
        String str2 = "fbUserSession";
        if (fbUserSession2 != null) {
            C27809D5j.A01(fbUserSession2, c27809D5j, str, C23352B4y.A01(c23352B4y), this.A00);
            C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(c23352B4y.A0E);
            if (c23352B4y.A01 != null) {
                long j = Long.parseLong(str);
                C21D c21d = c23352B4y.A04;
                if (c21d == null) {
                    str2 = "inboxPymkRepository";
                } else {
                    c22833AsRA0R.A08("pymk_messenger", AbstractC22355AkG.A0s(c21d), j);
                    if (CK9.A02 != c23352B4y.A02) {
                        fbUserSession = c23352B4y.A01;
                        if (fbUserSession != null) {
                            c23352B4y.requireContext();
                            if (!AbstractC33223Flz.A00(fbUserSession)) {
                                return;
                            }
                            C273418w.A0G(c23352B4y.A0C);
                            FbUserSession fbUserSession3 = c23352B4y.A01;
                            if (fbUserSession3 != null) {
                                if (!C2Yz.A00(fbUserSession3)) {
                                    return;
                                }
                                Context contextRequireContext = c23352B4y.requireContext();
                                MigColorScheme migColorScheme = c23352B4y.A06;
                                if (migColorScheme == null) {
                                    str2 = "colorScheme";
                                } else {
                                    FbUserSession fbUserSession4 = c23352B4y.A01;
                                    if (fbUserSession4 != null) {
                                        new GBW(contextRequireContext, null, C39E.PYMK_VIEW, fbUserSession4, migColorScheme, str).A00();
                                        return;
                                    }
                                }
                            }
                        }
                    } else {
                        C22710AqA c22710AqA = c23352B4y.A05;
                        if (c22710AqA == null) {
                            str2 = "highlightsLogger";
                        } else if (c23352B4y.A01 != null) {
                            c22710AqA.A0G(CO4.A0L, CO2.A0J);
                            fbUserSession = c23352B4y.A01;
                            if (fbUserSession != null) {
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
