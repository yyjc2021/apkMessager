package p000X;

import java.util.Locale;

/* renamed from: X.3JJ */
/* loaded from: classes2.dex */
public final class C3JJ {
    public final /* synthetic */ C3Cb A00;
    public final /* synthetic */ C61352qL A01;

    public C3JJ(C3Cb c3Cb, C61352qL c61352qL) {
        this.A01 = c61352qL;
        this.A00 = c3Cb;
    }

    public void A00(Throwable th) {
        this.A01.A00.A01(AbstractC10760Rg.A0Z("sonarprober_error_", AnonymousClass001.A0X(th).toLowerCase(Locale.US)));
        this.A00.A00("Probing interrupted", th.getMessage());
    }
}
