package p000X;

import android.net.Uri;

/* renamed from: X.53r */
/* loaded from: classes4.dex */
public final class C1076453r {
    public final C1076353q A00;

    public C1076453r(C1076353q c1076353q) {
        C24750yX.A0G(c1076353q, 1);
        this.A00 = c1076353q;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0047 A[PHI: r0
      0x0047: PHI (r0v20 X.2C8) = (r0v11 X.2C8), (r0v21 X.2C8) binds: [B:115:0x00a7, B:85:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2F8 A00(C1076453r c1076453r, HTG htg, C2F8 c2f8) {
        C2CA c2ca;
        C53V c53v;
        C1076253p c1076253p;
        C2C8 c2c8;
        C78303kQ c78303kQ = htg.A07;
        if (c78303kQ != null) {
            c2f8.A06 = c78303kQ;
        }
        EnumC48592Cb enumC48592Cb = htg.A09;
        if (enumC48592Cb != null) {
            c2f8.A08 = enumC48592Cb;
        }
        C49272Fd c49272Fd = htg.A08;
        if (c49272Fd != null) {
            c2f8.A07 = c49272Fd;
        }
        C1076353q c1076353q = c1076453r.A00;
        EnumC1287164q enumC1287164q = htg.A03;
        C2C8 c2c82 = htg.A06;
        C27803D5d c27803D5d = htg.A02;
        boolean z = false;
        if (c27803D5d != null && c27803D5d.A02) {
            z = true;
        }
        InterfaceC75693dT interfaceC75693dT = null;
        if (enumC1287164q != null) {
            if (htg.A05 == null && htg.A0A == null) {
                c2ca = new C2CA();
                c2ca.A00(enumC1287164q.A00());
                if (c2c82 != null) {
                    interfaceC75693dT = c2c82.A06;
                }
                c2ca.A06 = interfaceC75693dT;
                c2ca.A0A = z;
                c2c8 = new C2C8(c2ca);
                c2f8.A04 = c2c8;
            } else {
                AbstractC17300kB.A07("DefaultImageOptionsProvider", "Trying to use bitmap config incompatible with rounding.");
                c53v = htg.A05;
                c1076253p = c1076353q.A00;
                if (c53v != null && !c53v.A03 && c53v.A02 && c1076253p != null && enumC1287164q != EnumC1287164q.A03) {
                    c2c8 = (C2C8) (!c53v.A01 ? c1076253p.A02 : c1076253p.A01).getValue();
                    if (c2c8 != null) {
                        c2f8.A04 = c2c8;
                    }
                }
            }
        } else if (c2c82 == null || (interfaceC75693dT = c2c82.A06) == null) {
            if (z) {
                c2ca = new C2CA();
                c2ca.A0A = true;
                c2c8 = new C2C8(c2ca);
                c2f8.A04 = c2c8;
            }
            c53v = htg.A05;
            c1076253p = c1076353q.A00;
            if (c53v != null) {
                c2c8 = (C2C8) (!c53v.A01 ? c1076253p.A02 : c1076253p.A01).getValue();
                if (c2c8 != null) {
                }
            }
        } else {
            c2ca = new C2CA();
            c2ca.A06 = interfaceC75693dT;
            c2ca.A0A = z;
            c2c8 = new C2C8(c2ca);
            c2f8.A04 = c2c8;
        }
        c2f8.A0I = htg.A0E;
        c2f8.A0H = htg.A0D;
        C4ZN c4zn = htg.A0A;
        if (c4zn != null) {
            c2f8.A0C = c4zn;
        }
        Boolean bool = htg.A0B;
        if (bool != null) {
            c2f8.A0J = bool.booleanValue();
        }
        c2f8.A0E = Boolean.valueOf(htg.A0C);
        return c2f8;
    }

    public C2CD A01(Uri uri, HTG htg) {
        C2F8 c2f8A01 = C2F8.A01(uri);
        EnumC49262Fc enumC49262Fc = ((HTH) htg).A00;
        if (enumC49262Fc != null) {
            c2f8A01.A05 = enumC49262Fc;
        }
        EnumC49252Fb enumC49252Fb = ((HTH) htg).A01;
        if (enumC49252Fb != null) {
            c2f8A01.A0A = enumC49252Fb;
        }
        String str = ((HTH) htg).A02;
        if (str != null) {
            c2f8A01.A0G = str;
        }
        return A00(this, htg, c2f8A01).A04();
    }
}
