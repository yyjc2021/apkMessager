package p000X;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.List;
import java.util.concurrent.Future;

/* renamed from: X.5pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC122575pp implements Runnable {
    public static final String __redex_internal_original_name = "ShortcutInfoCompatSaverImpl$2";
    public final /* synthetic */ C0I5 A00;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl A01;
    public final /* synthetic */ List A02;

    public RunnableC122575pp(C0I5 c0i5, ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, List list) {
        this.A01 = shortcutInfoCompatSaverImpl;
        this.A02 = list;
        this.A00 = c0i5;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (Object obj : this.A02) {
            ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = this.A01;
            shortcutInfoCompatSaverImpl.A04.remove(obj);
            Future future = (Future) shortcutInfoCompatSaverImpl.A03.remove(obj);
            if (future != null) {
                future.cancel(false);
            }
        }
        this.A01.A02(this.A00);
    }
}
