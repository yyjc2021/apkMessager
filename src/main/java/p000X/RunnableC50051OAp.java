package p000X;

import android.net.Uri;
import java.net.URISyntaxException;

/* renamed from: X.OAp */
/* loaded from: classes9.dex */
public final class RunnableC50051OAp implements Runnable {
    public static final String __redex_internal_original_name = "BugReporterFileUtil$startDeleteDirectory$1";
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ NNX A01;

    public RunnableC50051OAp(Uri uri, NNX nnx) {
        this.A01 = nnx;
        this.A00 = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.A01.A06(AbstractC44814L6t.A0g(this.A00.toString()));
        } catch (URISyntaxException e) {
            C18960nH.A05(NNX.class, "Cannot parse Bug Report Directory URI", e);
        }
    }
}
