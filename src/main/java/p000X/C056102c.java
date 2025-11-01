package p000X;

import android.content.Context;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: X.02c */
/* loaded from: classes.dex */
public final class C056102c {
    public int A00;
    public Set A01;
    public InterfaceC12750aj A02;
    public boolean A03;
    public final Context A04;

    public C056102c(Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = new HashSet();
        Context applicationContext = context.getApplicationContext();
        this.A04 = applicationContext != null ? applicationContext : context;
    }

    public final C056302e A00() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C24750yX.A0C(executorServiceNewSingleThreadExecutor);
        InterfaceC12750aj c22580tc = this.A02;
        if (c22580tc == null) {
            c22580tc = new C22580tc(this, 1);
        }
        return new C056302e(this.A01, executorServiceNewSingleThreadExecutor, c22580tc, this.A00, this.A03);
    }
}
