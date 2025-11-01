package p000X;

import android.graphics.Bitmap;

/* renamed from: X.3DP, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3DP {
    public static final C4Hb A00(Bitmap.Config config, C4Hb c4Hb) {
        C2CD c2cd = ((C46J) c4Hb).A07;
        C2C8 c2c8 = c2cd.A07;
        C24750yX.A0C(c2c8);
        if (config == c2c8.A03) {
            return c4Hb;
        }
        C2F8 c2f8A02 = C2F8.A02(c2cd);
        C2CA c2ca = new C2CA();
        c2ca.A01(c2c8);
        c2ca.A00(config);
        c2f8A02.A04 = new C2C8(c2ca);
        return new C50602Ku(c4Hb, c2f8A02.A04());
    }
}
