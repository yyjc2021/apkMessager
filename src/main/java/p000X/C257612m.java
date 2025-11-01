package p000X;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.SSLSocketFactory;
import redex.C$StoreFenceHelper;

/* renamed from: X.12m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C257612m {
    public final C257412k A00;
    public final ExecutorService A01 = Executors.newFixedThreadPool(2);
    public final SSLSocketFactory A02 = (SSLSocketFactory) SSLSocketFactory.getDefault();

    public C257612m() {
        C07X c07x = new C07X();
        C257412k c257412k = new C257412k();
        c257412k.A00 = c07x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c257412k;
    }
}
