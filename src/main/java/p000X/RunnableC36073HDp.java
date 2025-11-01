package p000X;

import java.util.List;

/* renamed from: X.HDp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36073HDp implements Runnable {
    public static final String __redex_internal_original_name = "ArtItemLoader$onFetchFailed$1";
    public final /* synthetic */ C92154So A00;
    public final /* synthetic */ C34700Gds A01;
    public final /* synthetic */ Throwable A02;

    public RunnableC36073HDp(C92154So c92154So, C34700Gds c34700Gds, Throwable th) {
        this.A01 = c34700Gds;
        this.A00 = c92154So;
        this.A02 = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34700Gds c34700Gds = this.A01;
        List list = C34700Gds.A08;
        C4G2 c4g2 = c34700Gds.A01;
        if (c4g2 != null) {
            c4g2.CCM(this.A00, this.A02);
        }
    }
}
