package p000X;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.6ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137666ce {
    public final Context A01;
    public final C137656cd A06;
    public ListenableFuture A00 = null;
    public final C0M4 A02 = new C271818c(16424);
    public final C0M4 A05 = new C271818c(16398);
    public final C0M4 A04 = new C271818c(16445);
    public final C0M4 A03 = new C271818c(101072);

    public C137666ce(Context context, C137656cd c137656cd) {
        this.A01 = context;
        this.A06 = c137656cd;
    }

    public void A00() {
        ((C1CI) this.A02.get()).A01();
        ListenableFuture listenableFuture = this.A00;
        if (listenableFuture != null) {
            listenableFuture.cancel(false);
            this.A00 = null;
        }
    }
}
