package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2iU */
/* loaded from: classes2.dex */
public abstract class AbstractC57862iU {
    public static final Map A01 = new HashMap();
    public static final InterfaceC75643dO A00 = new InterfaceC75643dO() { // from class: X.2iV
        @Override // p000X.InterfaceC75643dO
        public void CLd() {
        }
    };

    public static final void A00(Resources resources, InterfaceC75643dO interfaceC75643dO, int i) throws Resources.NotFoundException {
        AnonymousClass486 anonymousClass486;
        Drawable drawable = resources.getDrawable(i);
        if (!(drawable instanceof AnonymousClass486) || (anonymousClass486 = (AnonymousClass486) drawable) == null) {
            return;
        }
        if (anonymousClass486.A00.A02.A08 == null) {
            Map map = A01;
            synchronized (map) {
                map.put(anonymousClass486, interfaceC75643dO);
            }
            if (anonymousClass486.A09() || anonymousClass486.A00.A02.A08 == null) {
                return;
            }
        }
        interfaceC75643dO.CLd();
    }
}
