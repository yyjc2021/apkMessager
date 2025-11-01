package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DN6 implements EAV {

    /* renamed from: $t */
    public final int f1252$t;
    public final Object A00;
    public final Object A01;

    public DN6(Object obj, Object obj2, int i) {
        this.f1252$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.EAV
    public void BtD(String str) throws NumberFormatException {
        String str2;
        if (this.f1252$t != 0) {
            C24750yX.A0G(str, 0);
            C27809D5j c27809D5j = (C27809D5j) this.A00;
            FbUserSession fbUserSession = ((B4V) this.A01).A01;
            if (fbUserSession != null) {
                c27809D5j.A06(fbUserSession, str, Pj5.A08.toString());
                return;
            }
            str2 = "fbUserSession";
        } else {
            C24750yX.A0G(str, 0);
            B60 b60 = (B60) this.A01;
            C273418w.A0G(b60.A0I);
            str2 = "fbUserSession";
            if (b60.A02 != null) {
                boolean zA1X = C18N.A1X(C1CO.A03(), 72341465606396855L);
                C27809D5j c27809D5j2 = (C27809D5j) this.A00;
                FbUserSession fbUserSession2 = b60.A02;
                if (zA1X) {
                    if (fbUserSession2 != null) {
                        c27809D5j2.A06(fbUserSession2, str, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV");
                        B60.A01(EnumC81693qi.A0O, b60);
                        return;
                    }
                } else if (fbUserSession2 != null) {
                    C27809D5j.A00(fbUserSession2, c27809D5j2, str, null, 8);
                    B60.A01(EnumC81693qi.A0O, b60);
                    return;
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x009a  */
    @Override // p000X.EAV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CAS(String str) throws NumberFormatException {
        String str2;
        int i = this.f1252$t;
        C24750yX.A0G(str, 0);
        Object obj = this.A01;
        if (i != 0) {
            B4V b4v = (B4V) obj;
            C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(b4v.A0I);
            long j = Long.parseLong(str);
            C21D c21d = b4v.A04;
            if (c21d != null) {
                c22833AsRA0R.A04(j, "PYMK_MESSENGER_JEWEL", AbstractC22355AkG.A0s(c21d));
                C37601jo c37601joA0W = AbstractC22357AkI.A0W(b4v.A0H);
                str2 = "fbUserSession";
                if (b4v.A01 != null) {
                    boolean zA1X = C18N.A1X(C37601jo.A00(c37601joA0W), 36324011596403818L);
                    C27809D5j c27809D5j = (C27809D5j) this.A00;
                    if (zA1X) {
                        EnumC131656Hr enumC131656Hr = EnumC131656Hr.A0b;
                        FbUserSession fbUserSession = b4v.A01;
                        if (fbUserSession != null) {
                            c27809D5j.A02(enumC131656Hr, fbUserSession, str);
                            return;
                        }
                    } else {
                        FbUserSession fbUserSession2 = b4v.A01;
                        if (fbUserSession2 != null) {
                            c27809D5j.A05(fbUserSession2, str);
                            return;
                        }
                    }
                }
            } else {
                str2 = "inboxPymkRepository";
            }
        } else {
            B60 b60 = (B60) obj;
            C22833AsR c22833AsRA0R2 = AbstractC22356AkH.A0R(b60.A0L);
            long j2 = Long.parseLong(str);
            C21D c21d2 = b60.A05;
            if (c21d2 != null) {
                c22833AsRA0R2.A04(j2, "pymk_messenger_friend_requests_left_nav", AbstractC22355AkG.A0s(c21d2));
                C37601jo c37601joA0W2 = AbstractC22357AkI.A0W(b60.A0K);
                str2 = "fbUserSession";
                if (b60.A02 != null) {
                    boolean zA1G = AbstractC22364AkP.A1G(c37601joA0W2);
                    C27809D5j c27809D5j2 = (C27809D5j) this.A00;
                    if (zA1G) {
                        EnumC131656Hr enumC131656Hr2 = EnumC131656Hr.A0c;
                        FbUserSession fbUserSession3 = b60.A02;
                        if (fbUserSession3 != null) {
                            c27809D5j2.A02(enumC131656Hr2, fbUserSession3, str);
                            B60.A01(EnumC81693qi.A1Q, b60);
                            return;
                        }
                    } else {
                        FbUserSession fbUserSession4 = b60.A02;
                        if (fbUserSession4 != null) {
                            c27809D5j2.A05(fbUserSession4, str);
                            B60.A01(EnumC81693qi.A1Q, b60);
                            return;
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
        FbUserSession fbUserSession;
        Function0 c29678DwX;
        String str;
        int i = this.f1252$t;
        C24750yX.A0I(c22614AoY, migColorScheme);
        C27809D5j c27809D5j = (C27809D5j) this.A00;
        Object obj = this.A01;
        if (i != 0) {
            B4V b4v = (B4V) obj;
            fbUserSession = b4v.A01;
            if (fbUserSession != null) {
                c29678DwX = C29691Dwk.A01(b4v, c22614AoY, 4);
                str = "PYMK_MESSENGER_JEWEL";
                c27809D5j.A03(fbUserSession, c22614AoY, migColorScheme, str, c29678DwX);
                return;
            }
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        B60 b60 = (B60) obj;
        fbUserSession = b60.A02;
        if (fbUserSession != null) {
            c29678DwX = new C29678DwX(2, b60, c22614AoY);
            str = "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV";
            c27809D5j.A03(fbUserSession, c22614AoY, migColorScheme, str, c29678DwX);
            return;
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EAV
    public void CPl(C22614AoY c22614AoY, String str) throws NumberFormatException {
        String str2;
        if (this.f1252$t != 0) {
            C24750yX.A0G(str, 0);
            B4V b4v = (B4V) this.A01;
            C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(b4v.A0I);
            if (b4v.A01 == null) {
                str2 = "fbUserSession";
            } else {
                long j = Long.parseLong(str);
                C21D c21d = b4v.A04;
                if (c21d != null) {
                    c22833AsRA0R.A08("PYMK_MESSENGER_JEWEL", c21d.A02, j);
                    ((C27809D5j) this.A00).A08(str, Pj5.A08.toString(), "PYMK_MESSENGER_JEWEL", null, null);
                    return;
                }
                str2 = "inboxPymkRepository";
            }
        } else {
            C24750yX.A0I(str, c22614AoY);
            B60 b60 = (B60) this.A01;
            C22833AsR c22833AsRA0R2 = AbstractC22356AkH.A0R(b60.A0L);
            str2 = "fbUserSession";
            if (b60.A02 != null) {
                long j2 = Long.parseLong(str);
                C21D c21d2 = b60.A05;
                if (c21d2 != null) {
                    c22833AsRA0R2.A08("pymk_messenger_friend_requests_left_nav", AbstractC22355AkG.A0s(c21d2), j2);
                    ((C27809D5j) this.A00).A08(str, "PYMK_MESSENGER_FRIEND_REQUESTS_LEFT_NAV", b60.A01 == EnumC131656Hr.A08 ? "NOTIF_FRIEND_REQUEST_PUSH_MESSENGER" : null, null, null);
                    B60.A01(EnumC81693qi.A05, b60);
                    FbUserSession fbUserSession = b60.A02;
                    if (fbUserSession != null) {
                        b60.requireContext();
                        if (!AbstractC33223Flz.A00(fbUserSession)) {
                            return;
                        }
                        C273418w.A0G(b60.A0J);
                        FbUserSession fbUserSession2 = b60.A02;
                        if (fbUserSession2 != null) {
                            if (!C2Yz.A00(fbUserSession2)) {
                                return;
                            }
                            Context contextRequireContext = b60.requireContext();
                            MigColorScheme migColorScheme = b60.A08;
                            if (migColorScheme == null) {
                                str2 = "colorScheme";
                            } else {
                                FbUserSession fbUserSession3 = b60.A02;
                                if (fbUserSession3 != null) {
                                    new GBW(contextRequireContext, null, C39E.LEFT_NAV, fbUserSession3, migColorScheme, c22614AoY.A06).A00();
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    str2 = "inboxPymkRepository";
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
