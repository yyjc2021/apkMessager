package p000X;

import android.graphics.Bitmap;

/* renamed from: X.9yb */
/* loaded from: classes5.dex */
public final class C209809yb {
    public static final void A00(C2F8 c2f8) {
        C2CA c2ca = new C2CA();
        c2ca.A01(c2f8.A04);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C24750yX.A0G(interfaceC90164IoA08, 0);
        if ((AbstractC53952aj.A00() && C18N.A1X(interfaceC90164IoA08, 36313939898802132L)) || (AbstractC53952aj.A00 && C18N.A1X(interfaceC90164IoA08, 36313939899719639L))) {
            c2ca.A00(Bitmap.Config.RGB_565);
        }
        if ((AbstractC53952aj.A00() && C18N.A1X(interfaceC90164IoA08, 36313939898736595L)) || (AbstractC53952aj.A00 && C18N.A1X(interfaceC90164IoA08, 36313939899785176L))) {
            c2ca.A02 = Bitmap.Config.RGB_565;
        }
        c2f8.A04 = new C2C8(c2ca);
    }
}
