package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9NR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NR extends C1H4 {
    public final C44101wk A00;
    public final FbUserSession A01;
    public final MigColorScheme A02;
    public final C9HW A03;
    public final Integer A04;
    public final boolean A05;

    public C9NR(FbUserSession fbUserSession, C44101wk c44101wk, MigColorScheme migColorScheme, C9HW c9hw, Integer num) {
        AbstractC93764aE.A0j(1, fbUserSession, c44101wk, migColorScheme);
        C24750yX.A0G(num, 5);
        this.A01 = fbUserSession;
        this.A00 = c44101wk;
        this.A02 = migColorScheme;
        this.A03 = c9hw;
        this.A04 = num;
        this.A05 = true;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int i = 0;
        C167377sO c167377sO = (C167377sO) C187658sI.A01(c479229a, this, new Object[0], 3);
        AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(this.A00);
        anonymousClass837A05.A2R(this.A02);
        C9HW c9hw = this.A03;
        String str = c9hw.A07;
        AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
        anonymousClass835.A0P = str;
        anonymousClass835.A0D = C29V.A09;
        anonymousClass835.A0E = C29T.A03;
        anonymousClass835.A0O = c9hw.A06;
        anonymousClass837A05.A2Q(c9hw.A00);
        anonymousClass835.A0H = c9hw.A01;
        anonymousClass835.A0V = c9hw.A08;
        anonymousClass835.A0K = c9hw.A04;
        if (this.A05) {
            anonymousClass835.A04 = 3;
            anonymousClass837A05.A0p(226.0f);
            anonymousClass835.A0Q = Float.valueOf(AbstractC165607oQ.A02(EnumC45451zD.A04));
        }
        int iIntValue = this.A04.intValue();
        if (iIntValue == 0) {
            i = 9;
        } else if (iIntValue == 1) {
            i = 8;
        } else if (iIntValue != 2) {
            if (iIntValue != 3) {
                if (iIntValue == 4) {
                    return anonymousClass837A05.A2N();
                }
                throw C18N.A16();
            }
            i = 6;
        }
        return new C169417vu(anonymousClass837A05.A2N(), null, c167377sO.A00(i));
    }
}
