package p000X;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Future;

/* renamed from: X.O9p */
/* loaded from: classes9.dex */
public final class RunnableC50033O9p implements Runnable {
    public static final String __redex_internal_original_name = "ShortcutInfoCompatSaverImpl$3";
    public final /* synthetic */ C0I5 A00;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl A01;

    public RunnableC50033O9p(C0I5 c0i5, ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl) {
        this.A01 = shortcutInfoCompatSaverImpl;
        this.A00 = c0i5;
    }

    @Override // java.lang.Runnable
    public void run() {
        ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = this.A01;
        shortcutInfoCompatSaverImpl.A04.clear();
        Map map = shortcutInfoCompatSaverImpl.A03;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            ((Future) itA0u.next()).cancel(false);
        }
        map.clear();
        shortcutInfoCompatSaverImpl.A02(this.A00);
    }
}
