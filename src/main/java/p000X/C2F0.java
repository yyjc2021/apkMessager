package p000X;

import android.content.Context;

/* renamed from: X.2F0, reason: invalid class name */
/* loaded from: classes2.dex */
public class C2F0 {
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final Context A04;
    public final InterfaceC89704Gj A05;
    public final InterfaceC90494Kf A06;
    public final C49232Ez A07;
    public final C4G8 A08;
    public final InterfaceC90384Js A09;
    public final String A0A;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2F0(C49222Ey c49222Ey) {
        boolean z;
        Context context = c49222Ey.A09;
        this.A04 = context;
        InterfaceC90384Js c63492u8 = c49222Ey.A07;
        if (c63492u8 == null) {
            z = context != null;
        }
        if (z) {
            if (c63492u8 == null && context != null) {
                c63492u8 = new C63492u8(this, 0);
                c49222Ey.A07 = c63492u8;
            }
            this.A00 = 1;
            this.A0A = c49222Ey.A08;
            if (c63492u8 != null) {
                this.A09 = c63492u8;
                this.A01 = c49222Ey.A00;
                this.A02 = c49222Ey.A01;
                this.A03 = c49222Ey.A02;
                this.A07 = c49222Ey.A05;
                InterfaceC89704Gj interfaceC89704Gj = c49222Ey.A03;
                if (interfaceC89704Gj == null) {
                    synchronized (C52752Wu.class) {
                        C52752Wu c52752Wu = C52752Wu.A00;
                        interfaceC89704Gj = c52752Wu;
                        if (c52752Wu == null) {
                            C52752Wu c52752Wu2 = new C52752Wu();
                            C52752Wu.A00 = c52752Wu2;
                            interfaceC89704Gj = c52752Wu2;
                        }
                    }
                }
                this.A05 = interfaceC89704Gj;
                InterfaceC90494Kf interfaceC90494Kf = c49222Ey.A04;
                if (interfaceC90494Kf == null) {
                    synchronized (C52762Wv.class) {
                        C52762Wv c52762Wv = C52762Wv.A00;
                        interfaceC90494Kf = c52762Wv;
                        if (c52762Wv == null) {
                            C52762Wv c52762Wv2 = new C52762Wv();
                            C52762Wv.A00 = c52762Wv2;
                            interfaceC90494Kf = c52762Wv2;
                        }
                    }
                }
                this.A06 = interfaceC90494Kf;
                C4G8 c4g8 = c49222Ey.A06;
                this.A08 = c4g8 == null ? C52782Wx.A00 : c4g8;
                return;
            }
            C0CO.A02(c63492u8);
        } else {
            C0CO.A06(z, "Either a non-null context or a base directory path or supplier must be provided.");
        }
        throw C0RU.createAndThrow();
    }
}
