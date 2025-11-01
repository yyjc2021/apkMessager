package p000X;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;

/* renamed from: X.5p3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC122135p3 implements Runnable {
    public static final String __redex_internal_original_name = "ShortcutInfoCompatSaverImpl$9";
    public final /* synthetic */ C0I5 A00;
    public final /* synthetic */ ShortcutInfoCompatSaverImpl A01;
    public final /* synthetic */ Runnable A02;

    public RunnableC122135p3(C0I5 c0i5, ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, Runnable runnable) {
        this.A01 = shortcutInfoCompatSaverImpl;
        this.A00 = c0i5;
        this.A02 = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        C0I5 c0i5 = this.A00;
        if (c0i5.isCancelled()) {
            return;
        }
        try {
            this.A02.run();
            c0i5.A06(null);
        } catch (Exception e) {
            c0i5.A07(e);
        }
    }
}
