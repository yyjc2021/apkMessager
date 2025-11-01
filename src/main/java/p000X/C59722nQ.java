package p000X;

import com.facebook.omnistore.Collection;
import com.facebook.omnistore.module.OmnistoreComponent;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: X.2nQ */
/* loaded from: classes2.dex */
public final class C59722nQ {
    public final C0M4 A02 = new C271818c(65750);
    public final C59732nR A01 = (C59732nR) AbstractC272018e.A05(16873);
    public final C59742nS A03 = (C59742nS) AbstractC272018e.A05(16874);
    public SettableFuture A00 = new SettableFuture();

    public Collection A00(String str) throws Exception {
        SettableFuture settableFuture;
        synchronized (this) {
            settableFuture = this.A00;
        }
        C0M4 c0m4 = this.A02;
        long jA0E = C18P.A0E(c0m4);
        try {
            if (settableFuture.isDone()) {
                this.A01.A00(str, 0L, "");
                return (Collection) settableFuture.get();
            }
            this.A03.A00((OmnistoreComponent) C272118f.A01(16863), AnonymousClass001.A0k());
            long jA0E2 = C18P.A0E(c0m4);
            if (!settableFuture.isDone()) {
                this.A01.A00(str, C18P.A0E(c0m4) - jA0E, "Failed to get contact collection because it's invalidated");
                throw new Exception() { // from class: X.39g
                };
            }
            Collection collection = (Collection) settableFuture.get();
            this.A01.A00(str, jA0E2 - jA0E, "");
            return collection;
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            this.A01.A00(str, C18P.A0E(c0m4) - jA0E, e.getMessage());
            throw new Exception("Couldn't get contacts collection.", e) { // from class: X.39g
            };
        }
    }
}
