package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes11.dex */
public final class TF2 {
    public static final C865641e A04 = C865641e.A01();
    public View A00;
    public FbUserSession A01;
    public C113475Ty A02;
    public SettableFuture A03;

    public ListenableFuture A00(double d) {
        C113475Ty c113475Ty = this.A02;
        if (c113475Ty.A01 != d) {
            SettableFuture settableFuture = this.A03;
            if (settableFuture != null) {
                settableFuture.cancel(false);
                this.A03 = null;
            }
            this.A03 = C18N.A0f();
            c113475Ty.A07(d);
        }
        SettableFuture settableFuture2 = this.A03;
        if (settableFuture2 == null) {
            return C1FJ.A01;
        }
        settableFuture2.set(null);
        return this.A03;
    }
}
