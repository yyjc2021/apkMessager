package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.DhN */
/* loaded from: classes6.dex */
public final class RunnableC28824DhN implements Runnable {
    public static final String __redex_internal_original_name = "SharedMessageContentTabHostFragment$createPageContentAsync$1";
    public final /* synthetic */ B68 A00;
    public final /* synthetic */ SettableFuture A01;
    public final /* synthetic */ String A02;

    public RunnableC28824DhN(B68 b68, SettableFuture settableFuture, String str) {
        this.A01 = settableFuture;
        this.A00 = b68;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        SettableFuture settableFuture = this.A01;
        B68 b68 = this.A00;
        CRW crw = b68.A07;
        if (crw == null) {
            str = "tabContentInterface";
        } else {
            String str2 = this.A02;
            MigColorScheme migColorScheme = b68.A0A;
            if (migColorScheme != null) {
                settableFuture.set(crw.A00.A00.ALK(migColorScheme, str2));
                return;
            }
            str = "colorScheme";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
